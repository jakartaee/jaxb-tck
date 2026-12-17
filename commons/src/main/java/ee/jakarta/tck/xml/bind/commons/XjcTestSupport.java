/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2005, 2021 Oracle and/or its affiliates. All rights reserved.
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

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;

import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.assertAll;

/**
 * Base class of the tests that compile a schema with the schema compiler (xjc) of the implementation.
 *
 * <p>Replaces the JavaTest classes {@code JAXBTest} (both, documents and signatures) and the schema
 * compiler part of {@code JaxbTckScript}. The schema is compiled once per test class, when the first
 * test needs it.
 */
public abstract class XjcTestSupport extends CTTestSupport {

    /**
     * System property: whether the schema compiler runs in its default operation mode; {@code true} if
     * it isn't set or empty. With {@code false}, the generated classes may have an additional API. Any
     * other value is an error.
     */
    public static final String DEFAULT_MODE_PROPERTY = "jakarta.xml.bind.tck.xjc.defaultMode";

    private static final String[] IGNORED_JDK_CLASSES = {
        "java.util.Map", "java.lang.Object", "java.io.ByteArrayInputStream", "java.io.InputStream",
        "java.lang.Deprecated", "java.io.Writer", "java.io.OutputStream", "java.util.List",
        "java.util.Collection", "java.lang.instrument.IllegalClassFormatException",
        "javax.transaction.xa.XAException", "javax.xml.transform.sax", "java.lang.annotation.Repeatable",
        "java.lang.InterruptedException", "java.lang.CloneNotSupportedException", "java.lang.Throwable",
        "java.lang.Thread", "java.lang.Enum", "org.xml.sax"
    };

    /** The result for a schema, or the problem. */
    private record Compiled(SchemaCompilation compilation, Exception problem) {
    }

    /** The results for the schemas of the test class; each test class runs in its own JVM or after cleanUp. */
    private static final Map<List<String>, Compiled> COMPILED = new HashMap<>();

    /** Package of the generated classes. Also read by {@code SignatureGenerator}. */
    public final String packageName;
    /** The schemas, next to the test class. Also read by {@code SignatureGenerator}. */
    public final List<String> schemaNames;

    /**
     * @param packageName package of the generated classes
     * @param schema name of the schema, next to the test class
     * @param validationSchemas schemas for the validation of documents
     */
    protected XjcTestSupport(String packageName, String schema, String... validationSchemas) {
        super(validationSchemas);
        this.packageName = packageName;
        this.schemaNames = List.of(schema);
    }

    /** For {@link MultiSchemaTestSupport}: the schemas are compiled together, and all files are next to a class. */
    XjcTestSupport(Class<?> location, String packageName, List<String> schemas, String... validationSchemas) {
        super(location, validationSchemas);
        this.packageName = packageName;
        this.schemaNames = schemas;
    }

    @AfterAll
    static void cleanUp() throws IOException {
        List<Compiled> all = List.copyOf(COMPILED.values());
        COMPILED.clear();
        for (Compiled c : all) {
            if (c.compilation != null) {
                c.compilation.close();
            }
        }
    }

    private static Path path(URL url) {
        return new File(URI.create(url.toExternalForm())).toPath();
    }

    /** Compiles the schema. A tool that can't be started is an error, never a "failed" result. */
    private SchemaCompilation compile() {
        Compiled c = COMPILED.computeIfAbsent(schemaNames, names -> {
            try {
                List<Path> schemas = names.stream().map(name -> path(getDocumentURL(name))).toList();
                return new Compiled(new SchemaCompilation(schemas, packageName), null);
            } catch (Exception e) {
                return new Compiled(null, e);
            }
        });
        if (c.problem != null) {
            throw new IllegalStateException(c.problem.getMessage(), c.problem);
        }
        ref.println(c.compilation.output);
        return c.compilation;
    }

    private SchemaCompilation compileSuccessfully() {
        SchemaCompilation c = compile();
        if (!c.generated) {
            throw new AssertionFailedError("The schema compiler failed\n" + c.output);
        }
        if (c.sources.isEmpty()) {
            throw new AssertionFailedError("No Java sources were generated");
        }
        if (!c.compiled) {
            throw new AssertionFailedError("The generated sources don't compile\n" + c.output);
        }
        return c;
    }

    /** Class loader with the generated classes. */
    GeneratedClassLoader generatedClassLoader() throws IOException {
        return compileSuccessfully().loader();
    }

    private static boolean isDefaultMode() {
        String value = System.getProperty(DEFAULT_MODE_PROPERTY, "").trim();
        switch (value) {
            case "":
            case "true":
                return true;
            case "false":
                return false;
            default:
                throw new IllegalStateException("The system property " + DEFAULT_MODE_PROPERTY
                        + " must be true or false: " + value);
        }
    }

    /**
     * Compiles the schema and compares the API of the generated classes with a signature file.
     * The signature files are generated with the reference implementation when the TCK is built.
     */
    protected void checkSignature(String signatureFile) throws Exception {
        boolean defaultMode = isDefaultMode();
        SchemaCompilation c = compileSuccessfully();
        List<String> args = new ArrayList<>(Arrays.asList(
                "-Plugin", "ee.jakarta.tck.xml.bind.sigtest.JaxbPlugin",
                "-FileName", path(getDocumentURL(signatureFile)).toString(),
                "-PackageWithoutSubpackages", packageName));
        // TODO: additional classes aren't reported. Kept for now to have the same behaviour as the JavaTest
        // version; to find them, add "-Classpath" with the directory of the generated classes.
        if (!defaultMode) {
            args.add("-EnableSuperSet");
        }
        for (String name : IGNORED_JDK_CLASSES) {
            args.add("-IgnoreJDKClass");
            args.add(name);
        }
        Class<?> type = c.loader().loadClass("com.sun.tdk.signaturetest.SignatureTest");
        Object test = type.getDeclaredConstructor().newInstance();
        StringWriter log = new StringWriter();
        PrintWriter writer = new PrintWriter(log, true);
        try {
            type.getMethod("run", String[].class, PrintWriter.class, PrintWriter.class)
                    .invoke(test, args.toArray(new String[0]), writer, writer);
        } catch (InvocationTargetException e) {
            throw new IllegalStateException("The signature test failed to run\n" + log, e.getCause());
        }
        ref.println(log);
        if (!(Boolean) type.getMethod("isPassed").invoke(test)) {
            throw new AssertionFailedError("The generated API differs from " + signatureFile + "\n" + log);
        }
    }

    /** Checks that the schema can be compiled. */
    void assertCompiles() {
        compileSuccessfully();
    }

    /**
     * Checks that the schema can't be compiled.
     *
     * <p>As in the JavaTest version, the test also passes if the schema compiler succeeds and only
     * the generated sources don't compile.
     */
    // TODO: is a compile error an accepted result? Kept for now to have the same behaviour as the
    // JavaTest version (the command xjc.sh ran both compilers).
    protected void assertCompilationFails() {
        SchemaCompilation c = compile();
        if (c.generated && c.sources.isEmpty()) {
            throw new AssertionFailedError("The schema compiler succeeded, but generated no Java sources");
        }
        if (c.compiled) {
            throw new AssertionFailedError("The schema compiler unexpectedly succeeded");
        }
        ref.println(c.generated ? "NEGATIVE: the generated sources don't compile"
                : "NEGATIVE: the schema compiler failed as expected");
    }

    /** Checks that the schema compiler succeeds and generates no Java sources. */
    protected void assertNoSources() {
        SchemaCompilation c = compile();
        if (!c.generated) {
            throw new AssertionFailedError("The schema compiler failed\n" + c.output);
        }
        if (!c.sources.isEmpty()) {
            throw new AssertionFailedError("Unexpected Java sources were generated: " + c.sources);
        }
    }

    /** Context for the generated classes. */
    @Override
    public JAXBContext getJAXBContext() throws JAXBException {
        try {
            return JAXBContext.newInstance(packageName, compileSuccessfully().loader());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * Unmarshals a valid document, marshals the result, and compares the content with the expected one.
     *
     * @param document name of the document, next to the test class
     * @param content name of the .jbx file with the expected content, or {@code null} if there is none
     */
    // TODO: the comparison doesn't look at the elements of lists, only whether a list is empty.
    // Kept for now to have the same behaviour as the JavaTest version.
    protected void validDocument(String document, String content) throws Exception {
        JAXBContext jc = getJAXBContext();
        URL url = getDocumentURL(document);
        assertAll(
            () -> {
                ErrorCollector eh = new ErrorCollector();
                try {
                    unmarshal(jc, url, eh);
                } finally {
                    eh.printEvents(ref);
                }
                if (eh.hasEvents()) {
                    throw new AssertionFailedError("No exception is thrown but some error events are handled");
                }
            },
            () -> {
                ErrorCollector eh = new ErrorCollector();
                Unmarshaller u = jc.createUnmarshaller();
                u.setEventHandler(eh);
                Object tree = u.unmarshal(url);
                Marshaller m = jc.createMarshaller();
                m.setEventHandler(eh);
                m.marshal(tree, getOut());
            },
            () -> {
                if (content == null) {
                    return;
                }
                Object tree = unmarshal(jc, url, new ErrorCollector());
                try (InputStream golden = getDocumentURL(content).openStream()) {
                    String difference = Comparator.compare(golden, tree, generatedClassLoader());
                    if (difference != null) {
                        throw new AssertionFailedError("The content comparison failed: " + difference);
                    }
                }
            });
    }

    /** Checks that an invalid document is rejected. */
    protected void invalidDocument(String document) throws Exception {
        JAXBContext jc = getJAXBContext();
        URL url = getDocumentURL(document);
        ErrorCollector eh = new ErrorCollector();
        try {
            unmarshal(jc, url, eh);
        } catch (JAXBException e) {
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("No error events are handled but " + e + " is thrown", e);
            }
            ref.println("Failed as expected with " + eh.getFirstEventString());
            return;
        } catch (RuntimeException e) {
            // TODO: this should be a failure. Kept for now to have the same behaviour as the JavaTest version.
            ref.println("Failed as expected with a Runtime Exception: " + e);
            return;
        }
        throw new AssertionFailedError(eh.hasEvents()
                ? "No exception is thrown but some error events are handled" : "The invalid document was accepted");
    }

    private Object unmarshal(JAXBContext jc, URL url, ErrorCollector eh) throws JAXBException {
        Unmarshaller u = jc.createUnmarshaller();
        u.setEventHandler(eh);
        u.setSchema(schema);
        return u.unmarshal(url);
    }
}
