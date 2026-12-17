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

package ee.jakarta.tck.xml.bind.commons;

import ee.jakarta.tck.xml.bind.tools.SchemaCompilerTool;

import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.tools.JavaCompiler;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/**
 * Compiles the schema of a test, usually one file: the schema compiler (xjc) generates Java sources, and the
 * JDK's compiler compiles them into the same directory.
 */
public class SchemaCompilation implements AutoCloseable {

    /** The command that runs xjc; with the suffix {@code .class}: the class that runs it in this JVM. */
    static final String XJC_PROPERTY = "jakarta.xml.bind.tck.xjc";

    /** Directory of the generated sources and classes. */
    public final Path dir;
    /** Whether the schema compiler reported success. */
    public final boolean generated;
    /** Generated Java sources. */
    public final List<Path> sources;
    /** Whether the generated sources were compiled without errors. */
    public final boolean compiled;
    /** Output of both compilers. */
    public final String output;

    private final boolean temporary;
    private GeneratedClassLoader loader;

    /**
     * Compiles the schemas in a temporary directory, which is deleted by {@link #close()}.
     * Throws an exception if one of the compilers can't be started.
     */
    SchemaCompilation(List<Path> schemas, String packageName) throws IOException, InterruptedException {
        this(schemas, packageName, TempFiles.createDirectory("jaxb-tck-xjc-"), true);
    }

    /** Compiles the schemas in an existing, empty directory, which is kept. */
    public SchemaCompilation(List<Path> schemas, String packageName, Path directory) throws IOException, InterruptedException {
        this(schemas, packageName, directory, false);
    }

    private SchemaCompilation(List<Path> schemas, String packageName, Path directory, boolean temporary)
            throws IOException, InterruptedException {
        this.dir = directory;
        this.temporary = temporary;
        if (temporary) {
            dir.toFile().deleteOnExit();      // if a compiler can't be started; otherwise see close()
        }
        String[] names = schemas.stream().map(Path::toString).toArray(String[]::new);
        ToolLauncher.Result xjc = ToolLauncher.run(XJC_PROPERTY, "",
                Stream.concat(Stream.of("-p", packageName, "-d", dir.toString()), Stream.of(names)).toList(),
                (tool, out, err) -> ((SchemaCompilerTool) tool).compile(names, packageName, dir.toFile(), out, err));
        generated = xjc.rc == 0;
        try (Stream<Path> files = Files.walk(dir)) {
            sources = files.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
        }
        StringWriter out = new StringWriter().append(xjc.output).append('\n');
        compiled = generated && !sources.isEmpty() && javac(out);
        output = out.toString();
    }

    private boolean javac(StringWriter out) throws IOException {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        if (javac == null) {
            throw new IllegalStateException("The tests must run on a JDK: there is no system Java compiler");
        }
        try (StandardJavaFileManager fm = javac.getStandardFileManager(null, null, null)) {
            return javac.getTask(out, fm, null, List.of("-proc:none", "-d", dir.toString()), null,
                    fm.getJavaFileObjectsFromPaths(sources)).call();
        }
    }

    /** Loads the generated classes. */
    synchronized GeneratedClassLoader loader() throws IOException {
        if (loader == null) {
            loader = new GeneratedClassLoader(dir.toUri().toURL(), SchemaCompilation.class.getClassLoader());
        }
        return loader;
    }

    @Override
    public void close() throws IOException {
        if (loader != null) {
            loader.close();
        }
        if (temporary) {
            delete(dir);
        }
    }

    /** Deletes the directory with its content. */
    public static void delete(Path directory) throws IOException {
        try (Stream<Path> files = Files.walk(directory)) {
            files.sorted(Comparator.reverseOrder()).map(Path::toFile).forEach(File::delete);
        }
    }
}
