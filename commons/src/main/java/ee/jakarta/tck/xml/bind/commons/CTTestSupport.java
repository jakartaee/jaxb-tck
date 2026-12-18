/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2008, 2020 Oracle and/or its affiliates. All rights reserved.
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
import jakarta.xml.bind.ValidationException;
import jakarta.xml.bind.util.JAXBSource;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * Base class of the schema-based ("CT") API tests.
 *
 * <p>Replaces the JavaTest classes {@code CTTest}, {@code JAXBTestBase},
 * {@code MultiTestExt} and {@code SchemaLoader}. Instead of harness arguments
 * ({@code -TestURL}, {@code -package}, {@code -schema}) it uses the test class itself:
 * <ul>
 *   <li>the JAXB context path is the subpackage {@code binding} of the package of the test class,</li>
 *   <li>documents and schemas are classpath resources next to the test class.</li>
 * </ul>
 */
public abstract class CTTestSupport {

    /** Output of the test (was the JavaTest "ref" writer). */
    protected final PrintWriter ref = new PrintWriter(System.out, true);

    /** Output of the test (was the JavaTest "log" writer). */
    protected final PrintWriter log = ref;

    /** Schema(s) of the test, used for validation; {@code null} if none were given. */
    protected final Schema schema;

    /** Sources of {@link #schema}. */
    protected final Source[] schemaSources;

    private final Writer out = Writer.nullWriter();

    /** The documents and schemas are next to this class. */
    private final Class<?> location;

    /**
     * @param schemaNames names of the schema resources, relative to the test class
     */
    protected CTTestSupport(String... schemaNames) {
        this(null, schemaNames);
    }

    /** @param location class next to the documents and schemas; {@code null} for the test class itself */
    CTTestSupport(Class<?> location, String... schemaNames) {
        this.location = location == null ? getClass() : location;
        List<Source> sources = new ArrayList<>();
        for (String name : schemaNames) {
            sources.add(new StreamSource(getDocumentURL(name).toExternalForm()));
        }
        schemaSources = sources.toArray(new Source[0]);
        schema = schemaSources.length == 0 ? null : loadSchema(schemaSources);
    }

    /**
     * Context for the binding classes of the test: the subpackage {@code binding} of the package
     * of the test class (was {@code -package $package}).
     */
    public JAXBContext getJAXBContext() throws JAXBException {
        return JAXBContext.newInstance(getClass().getPackageName() + ".binding",
                Thread.currentThread().getContextClassLoader());
    }

    /**
     * URL of a resource next to the test class (was {@code -TestURL $testURL}).
     *
     * <p>The legacy tests read their documents from the file system, so a resource
     * that is inside a jar is first extracted into a temporary directory and the
     * URL of the extracted file is returned. The schemas that it refers to are
     * extracted too.
     */
    public URL getDocumentURL(String docName) {
        URL url = location.getResource(docName);
        if (url == null) {
            fail("Missing test resource " + docName + " next to " + location.getName());
        }
        if ("file".equals(url.getProtocol())) {
            return url;
        }
        try {
            Path dir = EXTRACTED.computeIfAbsent(location.getPackageName(), CTTestSupport::createTempDir);
            Path file = dir.resolve(docName);
            if (!Files.exists(file)) {
                Files.createDirectories(file.getParent());
                try (InputStream in = url.openStream()) {
                    Files.copy(in, file);
                }
                file.toFile().deleteOnExit();
                extractReferences(file);
            }
            return file.toUri().toURL();
        } catch (IOException e) {
            return fail("Cannot extract test resource " + docName, e);
        }
    }

    /** Schemas that a schema includes, imports or redefines, and the DTD or schema of a document. */
    private static final Pattern REFERENCE =
            Pattern.compile("(?:schemaLocation|SYSTEM)\\s*=?\\s*[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE);

    /** A reference to a file that doesn't exist is left to the test: it can be what the test is about. */
    private void extractReferences(Path file) throws IOException {
        if (file.toString().endsWith(".sig") || file.toString().endsWith(".jbx")) {
            return;
        }
        Matcher m = REFERENCE.matcher(Files.readString(file, StandardCharsets.ISO_8859_1));
        while (m.find()) {
            for (String name : m.group(1).trim().split("\\s+")) {
                if (name.matches("[\\w.+-]+") && location.getResource(name) != null) {
                    getDocumentURL(name);
                }
            }
        }
    }

    private static final Map<String, Path> EXTRACTED = new ConcurrentHashMap<>();

    private static Path createTempDir(String pkg) {
        try {
            Path dir = TempFiles.createDirectory("jaxb-tck-" + pkg + "-");
            dir.toFile().deleteOnExit();
            return dir;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public String getDocumentPath(URL docURL) {
        // not URL.getPath(): it keeps the URL encoding, e.g. %20 for a space
        try {
            return Path.of(docURL.toURI()).toString();
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(docURL.toString(), e);
        }
    }

    /** Destination for marshalling whose result is not checked. */
    public Writer getOut() {
        return out;
    }

    /**
     * Unmarshals the given document with validation enabled. Fails the test if
     * unmarshalling fails or if any validation event is reported.
     */
    public Object unmarshal(String docName) {
        ErrorCollector eh = new ErrorCollector();
        try {
            Unmarshaller u = getJAXBContext().createUnmarshaller();
            eh.setParent(u.getEventHandler());
            u.setSchema(schema);
            u.setEventHandler(eh);
            Object obj = u.unmarshal(getDocumentURL(docName));
            if (!eh.hasEvents()) {
                return obj;
            }
            return fail("No exception is thrown but some error events are handled");
        } catch (JAXBException jaxbe) {
            if (!eh.hasEvents()) {
                return fail("no error events are handled but " + jaxbe + " is thrown", jaxbe);
            }
            return fail(jaxbe);
        } finally {
            eh.printEvents(ref);
        }
    }

    /**
     * Validates a content tree against the schema of the test (was {@code validate(..).isPassed()}).
     * Fails the test if the result and the reported validation events don't fit together.
     */
    public boolean isValid(Object tree) {
        ErrorCollector eh = new ErrorCollector();
        boolean valid;
        try {
            JAXBSource source = new JAXBSource(getJAXBContext(), tree);
            Validator v = schema.newValidator();
            v.setErrorHandler(eh);
            v.validate(source);
            valid = true;
        } catch (ValidationException | SAXException e) {
            e.printStackTrace(ref);
            valid = false;
        } catch (JAXBException e) {
            return fail(e);
        } catch (IOException e) {
            // TODO: this should be a failure. Kept for now to have the same behaviour as the JavaTest version.
            e.printStackTrace(ref);
            return false;
        } finally {
            eh.printEvents(ref);
        }
        if (valid == eh.hasEvents()) {
            return fail(valid ? "The validation passed but some error events are handled"
                    : "The validation failed but no error events are handled");
        }
        return valid;
    }

    /**
     * Validation check (was the generated {@code JAXBValidationCheckerTest} run).
     *
     * <p>Unmarshals the given document with the test's schema set on the
     * {@link Unmarshaller}, then marshals the result with the same schema set on the
     * {@link Marshaller}. Fails if either operation fails. Without a schema the
     * check runs without validation, as the JavaTest version did.
     */
    public void validationCheck(String docName) throws JAXBException {
        JAXBContext jc = getJAXBContext();
        Unmarshaller u = jc.createUnmarshaller();
        Marshaller m = jc.createMarshaller();
        Object element;
        try {
            u.setSchema(schema);
            element = u.unmarshal(getDocumentURL(docName));
        } catch (Exception x) {
            x.printStackTrace(ref);
            throw new AssertionFailedError(String.format("unmarshal operation failed (%s)", x.getMessage()), x);
        }
        try {
            m.setSchema(schema);
            m.marshal(element, OutputStream.nullOutputStream());
        } catch (Exception x) {
            x.printStackTrace(ref);
            throw new AssertionFailedError(String.format("marshal operation failed (%s)", x.getMessage()), x);
        }
        if (schema == null) {
            ref.println("OK. [Cannot load schemas. The test passed without XML schema validation]");
        }
    }

    private static Schema loadSchema(Source... sources) {
        SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        try {
            try {
                return sf.newSchema(sources);
            } catch (SAXParseException spe) {
                // same fallback as the JavaTest SchemaLoader: retry without secure processing
                sf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, false);
                return sf.newSchema(sources);
            }
        } catch (SAXException e) {
            return fail("Cannot load schema: " + e.getMessage(), e);
        }
    }
}
