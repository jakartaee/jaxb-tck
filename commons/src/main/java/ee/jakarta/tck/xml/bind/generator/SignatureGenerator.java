/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * https://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package ee.jakarta.tck.xml.bind.generator;

import com.sun.tdk.signaturetest.Setup;

import ee.jakarta.tck.xml.bind.commons.ExcludeList;
import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;
import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;
import ee.jakarta.tck.xml.bind.commons.SchemaCompilation;
import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

import org.junit.jupiter.api.Tag;

/**
 * Generates the signature files of the schema tests while the TCK is built.
 *
 * <p>Goes through the compiled test classes and takes the schema and the package of the generated
 * classes from each test. Compiles the schema with the schema compiler of the reference
 * implementation, and records the API of the result in a signature file in the package of the test. It
 * has the name of the schema, without {@code .bind.xsd} or {@code .xsd}. Tests with the tag
 * {@code negative}, test classes on the exclude list and tests that extend
 * {@link GeneratedCodeTestSupport} (they don't check a signature) are skipped, and a schema without
 * generated classes gets no signature file. Any other problem is an error.
 *
 * <p>A test class for many schemas ({@link MultiSchemaTestSupport}) has the tag {@code signature} on each method
 * that checks a signature. These methods are called to get their schemas; test methods on the exclude list are
 * skipped.
 *
 * <p>Not used by the tests. The options can be in any order; all except {@code --excludes}, {@code --checksums} and
 * {@code --update-checksums} are required:
 * <dl>
 * <dt>{@code --testclasses=<dir>}<dd>the compiled test classes and the schemas (only read)
 * <dt>{@code --sigdest=<dir>}<dd>where the signature files are written
 * <dt>{@code --work=<dir>}<dd>the output of the schema compiler; it is kept to see what a signature file was made from
 * <dt>{@code --release=<n>}<dd>the JDK release whose classes are recorded, independent of the JDK that runs the build
 * <dt>{@code --excludes=<file>}<dd>the exclude list, a Markdown file; the test classes on it get no signature file.
 * Without this option, no test is excluded
 * <dt>{@code --checksums=<file>}<dd>the checked-in list of the checksums of the signature files
 * ({@link SignatureChecksums}). The build fails if a signature file is new, missing or different. Without this
 * option, nothing is compared
 * <dt>{@code --update-checksums=true|false}<dd>with {@code true}, the list is rewritten instead of compared;
 * {@code false} by default
 * </dl>
 */
public final class SignatureGenerator {

    private static final List<String> REQUIRED = List.of("--testclasses", "--sigdest", "--work", "--release");
    private static final String EXCLUDES = "--excludes";
    private static final String CHECKSUMS = "--checksums";
    private static final String UPDATE = "--update-checksums";
    private static final List<String> OPTIONAL = List.of(EXCLUDES, CHECKSUMS, UPDATE);
    private static final String USAGE =
            "Usage: SignatureGenerator --testclasses=<dir> --sigdest=<dir> --work=<dir> --release=<n>"
                    + " [--excludes=<file>] [--checksums=<file> [--update-checksums=true|false]]";

    private final Path testClasses;
    private final Path sigDest;
    private final Path work;
    private final String release;
    /** {@code null} if there is no exclude list. */
    private final Path excludeList;
    private final Set<String> excludes;
    /** {@code null} if the checksums aren't compared. */
    private final Path checksums;
    private final boolean updateChecksums;
    /** The signature files written so far. */
    private final Set<Path> written = new TreeSet<>();

    private SignatureGenerator(Map<String, String> options) {
        testClasses = Path.of(options.get("--testclasses")).toAbsolutePath();
        if (!Files.isDirectory(testClasses)) {
            throw new IllegalArgumentException("--testclasses is not a directory: " + testClasses);
        }
        excludeList = excludeList(options.get(EXCLUDES));
        excludes = excludeList == null ? Set.of() : ExcludeList.read(excludeList.toString());
        release = release(options.get("--release"));
        sigDest = outputDirectory("--sigdest", options);
        work = outputDirectory("--work", options);
        checksums = options.containsKey(CHECKSUMS)
                ? Path.of(options.get(CHECKSUMS)).toAbsolutePath().normalize() : null;
        String update = options.getOrDefault(UPDATE, "false");
        if (!update.equals("true") && !update.equals("false")) {
            throw new IllegalArgumentException(UPDATE + " must be true or false: " + update);
        }
        updateChecksums = Boolean.parseBoolean(update);
        if (updateChecksums && checksums == null) {
            throw new IllegalArgumentException(UPDATE + "=true needs " + CHECKSUMS);
        }
    }

    private static Path excludeList(String value) {
        if (value == null) {
            return null;
        }
        Path file = Path.of(value).toAbsolutePath().normalize();
        if (!Files.isRegularFile(file) || !Files.isReadable(file)) {
            throw new IllegalArgumentException(EXCLUDES + " is not a readable file: " + file);
        }
        return file;
    }

    /** Accepts the releases that the JDK running the build supports. */
    private static String release(String value) {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        if (javac == null) {
            throw new IllegalArgumentException("A JDK is needed: there is no system Java compiler");
        }
        if (!value.matches("[1-9][0-9]*")) {
            throw new IllegalArgumentException("--release is not a number: " + value);
        }
        try {
            javac.getTask(null, null, null, List.of("--release", value), null, null);      // only checks the options
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("--release is not supported by JDK " + Runtime.version().feature()
                    + ": " + value, e);
        }
        return value;
    }

    private static Path outputDirectory(String name, Map<String, String> options) {
        Path dir = Path.of(options.get(name)).toAbsolutePath();
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new IllegalArgumentException(name + " can't be created: " + dir + " (" + e + ")", e);
        }
        if (!Files.isWritable(dir)) {
            throw new IllegalArgumentException(name + " is not writable: " + dir);
        }
        return dir;
    }

    /** Parses options of the form {@code --name=value}; none may be repeated. */
    private static Map<String, String> parse(String[] args) {
        Map<String, String> options = new HashMap<>();
        for (String arg : args) {
            int i = arg.indexOf('=');
            String name = i < 0 ? arg : arg.substring(0, i);
            if (!REQUIRED.contains(name) && !OPTIONAL.contains(name)) {
                throw new IllegalArgumentException("Unknown option: " + arg);
            }
            if (i < 0 || arg.substring(i + 1).isBlank()) {
                throw new IllegalArgumentException("No value for the option " + name);
            }
            if (options.put(name, arg.substring(i + 1)) != null) {
                throw new IllegalArgumentException("Repeated option: " + name);
            }
        }
        for (String name : REQUIRED) {
            if (!options.containsKey(name)) {
                throw new IllegalArgumentException("Missing option: " + name);
            }
        }
        return options;
    }

    public static void main(String[] args) throws Exception {
        SignatureGenerator generator;
        try {
            generator = new SignatureGenerator(parse(args));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println(USAGE);
            System.exit(1);
            return;
        }
        System.out.println("Test classes:    " + generator.testClasses);
        System.out.println("Signature files: " + generator.sigDest);
        System.out.println("Work directory:  " + generator.work);
        System.out.println("JDK release:     " + generator.release);
        System.out.println("Exclude list:    " + (generator.excludeList != null ? generator.excludeList
                : "none (no " + EXCLUDES + " option), no test is excluded"));
        int count = 0;
        for (Class<? extends XjcTestSupport> test : generator.findTests(XjcTestSupport.class)) {
            if (generator.generate(test)) {
                count++;
            }
        }
        for (Class<? extends MultiSchemaTestSupport> test : generator.findTests(MultiSchemaTestSupport.class)) {
            count += generator.generateAll(test);
        }
        if (count == 0) {
            throw new IllegalStateException("No signature file was generated for the tests in " + generator.testClasses);
        }
        System.out.println("Generated " + count + " signature files");
        if (generator.checksums != null) {
            generator.checkChecksums();
        }
    }

    /** Compares the checksums of the written signature files with the list, or rewrites the list. */
    private void checkChecksums() throws IOException {
        Map<String, String> actual = SignatureChecksums.compute(sigDest, written);
        if (updateChecksums) {
            SignatureChecksums.write(checksums, actual);
            System.out.println("Wrote the checksums of " + actual.size() + " signature files to " + checksums);
            return;
        }
        String update = "Check the generated files in the work directory, then rewrite the list with "
                + UPDATE + "=true (Maven: -Dtck.signatures.update=true) and review the change of " + checksums;
        if (!Files.isRegularFile(checksums)) {
            throw new IllegalStateException("There is no list of checksums: " + checksums + "\n" + update);
        }
        List<String> differences = SignatureChecksums.compare(SignatureChecksums.read(checksums), actual);
        if (!differences.isEmpty()) {
            throw new IllegalStateException(differences.size() + " signature files differ from " + checksums
                    + ", in " + sigDest + ":\n  " + String.join("\n  ", differences) + "\n" + update);
        }
        System.out.println("The checksums of all " + actual.size() + " signature files match " + checksums);
    }

    private <T> List<Class<? extends T>> findTests(Class<T> base) throws IOException, ClassNotFoundException {
        List<String> names;
        try (Stream<Path> files = Files.walk(testClasses)) {
            names = files.map(f -> testClasses.relativize(f).toString())
                    .filter(f -> f.endsWith(".class") && !f.endsWith("-info.class"))
                    .map(f -> f.substring(0, f.length() - ".class".length()).replace(File.separatorChar, '.'))
                    .sorted().collect(Collectors.toList());
        }
        List<Class<? extends T>> tests = new ArrayList<>();
        for (String name : names) {
            Class<?> type = Class.forName(name, false, SignatureGenerator.class.getClassLoader());
            boolean skipped = Arrays.stream(type.getAnnotationsByType(Tag.class))
                    .anyMatch(tag -> tag.value().equals("negative")) || excludes.contains(name);
            if (base.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers()) && !skipped
                    && !GeneratedCodeTestSupport.class.isAssignableFrom(type)) {
                tests.add(type.asSubclass(base));
            }
        }
        return tests;
    }

    /** Returns {@code false} if there is nothing to record. */
    private boolean generate(Class<? extends XjcTestSupport> type) throws Exception {
        XjcTestSupport test = type.getDeclaredConstructor().newInstance();
        return generate(type, type.getName(), test.packageName, test.schemaNames);
    }

    /** Returns the number of signature files. Several tests can use the same schema. */
    private int generateAll(Class<? extends MultiSchemaTestSupport> type) throws Exception {
        Map<String, List<String>> schemas = new TreeMap<>();
        MultiSchemaTestSupport test = type.getDeclaredConstructor().newInstance();
        test.signatureRecorder = schemas::put;
        for (Method m : type.getMethods()) {
            if (Arrays.stream(m.getAnnotationsByType(Tag.class)).anyMatch(tag -> tag.value().equals("signature"))
                    && !excludes.contains(type.getName() + "#" + m.getName())) {
                m.invoke(test);
            }
        }
        for (Map.Entry<String, List<String>> e : schemas.entrySet()) {
            if (!generate(type, e.getKey(), e.getKey(), e.getValue())) {
                throw new IllegalStateException(type.getName() + ": no classes generated from " + e.getValue());
            }
        }
        return schemas.size();
    }

    private boolean generate(Class<?> type, String workName, String packageName, List<String> schemaNames)
            throws Exception {
        String packagePath = type.getPackageName().replace('.', '/');
        List<Path> schemas = schemaNames.stream()
                .map(name -> testClasses.resolve(packagePath).resolve(name)).toList();
        Path dir = work.resolve(workName);
        if (Files.exists(dir)) {
            SchemaCompilation.delete(dir);
        }
        Files.createDirectories(dir);
        try (SchemaCompilation c = new SchemaCompilation(schemas, packageName, dir)) {
            if (c.generated && c.sources.isEmpty()) {
                return false;
            }
            if (!c.compiled) {
                throw new IllegalStateException(type.getName() + ": cannot compile " + schemas + "\n" + c.output);
            }
            Set<String> packages = packages(dir);
            if (!packages.equals(Set.of(packageName))) {
                throw new IllegalStateException(type.getName() + ": the classes generated from " + schemas
                        + " are in " + packages + ", expected " + packageName);
            }
            Path target = Files.createDirectories(sigDest.resolve(packagePath));
            Path signatureFile = target.resolve(MultiSchemaTestSupport.signatureFileName(schemaNames.get(0)));
            record(signatureFile, packageName, dir);
            written.add(signatureFile);
            return true;
        }
    }

    private static Set<String> packages(Path dir) throws IOException {
        try (Stream<Path> files = Files.walk(dir)) {
            return files.filter(f -> f.toString().endsWith(".class"))
                    .map(f -> dir.relativize(f.getParent()).toString().replace(File.separatorChar, '.'))
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    /** Tests can be in the package of the generated classes, and must not be recorded with them. */
    private String classpathWithoutTests() {
        return Arrays.stream(System.getProperty("java.class.path").split(File.pathSeparator))
                .filter(entry -> !Path.of(entry).toAbsolutePath().normalize().equals(testClasses.normalize()))
                .collect(Collectors.joining(File.pathSeparator));
    }

    private void record(Path signatureFile, String packageName, Path dir) {
        StringWriter log = new StringWriter();
        PrintWriter writer = new PrintWriter(log, true);
        Setup setup = new Setup();
        setup.run(new String[] {
            "-FileName", signatureFile.toString(),
            "-PackageWithoutSubpackages", packageName,
            "-Classpath", dir + File.pathSeparator + classpathWithoutTests(),
            "-BootCp", release,
            "-Exclude", packageName + ".ObjectFactory", packageName + ".package-info"
        }, writer, writer);
        if (!setup.isPassed()) {
            throw new IllegalStateException("Cannot write " + signatureFile + "\n" + log);
        }
    }
}
