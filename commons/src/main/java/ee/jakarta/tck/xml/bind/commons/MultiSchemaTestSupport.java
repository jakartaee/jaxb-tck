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

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;

import javax.lang.model.SourceVersion;

import org.junit.jupiter.api.AfterAll;

/**
 * Base class of test classes with tests for many schemas. The schemas and documents are next to the test class.
 *
 * <p>A schema is compiled when the first test needs it, and the result is kept until all tests of the class are
 * finished. See {@link XjcTestSupport} for what the tests check.
 */
public abstract class MultiSchemaTestSupport {

    /** The tests for one schema. */
    private static final class SchemaTest extends XjcTestSupport {
        SchemaTest(Class<?> location, String packageName, List<String> schemas, String... validationSchemas) {
            super(location, packageName, schemas, validationSchemas);
        }
    }

    private final String parentPackage;

    /** Set by {@code ee.jakarta.tck.xml.bind.generator.SignatureGenerator}: gets the package and the schemas instead of a check of the signature. */
    public BiConsumer<String, List<String>> signatureRecorder;

    /** @param parentPackage package of the generated classes, without the last part, which is the name of the schema */
    protected MultiSchemaTestSupport(String parentPackage) {
        this.parentPackage = parentPackage;
    }

    @AfterAll
    static void cleanUp() throws IOException {
        XjcTestSupport.cleanUp();
    }

    /** The name of the schema in lower case, as a Java name. */
    private String packageName(String schema) {
        String name = schema.toLowerCase(Locale.ROOT).replaceFirst("(\\.bind)?\\.xsd$", "")
                .replaceAll("[^a-z0-9.]", "_").replaceAll("\\.([0-9])", "._$1");
        if (Character.isDigit(name.charAt(0))) {
            name = "_" + name;
        } else if (SourceVersion.isKeyword(name)) {
            name += "_";
        }
        return parentPackage + "." + name;
    }

    private SchemaTest test(List<String> schemas, String... validationSchemas) {
        return new SchemaTest(getClass(), packageName(schemas.get(0)), schemas, validationSchemas);
    }

    /**
     * Compiles the schemas and compares the API of the generated classes with the signature file, which has the
     * name of the first schema. {@code SignatureGenerator} finds these tests by the tag {@code signature}.
     */
    protected void checkSignature(String... schemas) throws Exception {
        if (signatureRecorder != null) {
            signatureRecorder.accept(packageName(schemas[0]), List.of(schemas));
            return;
        }
        test(List.of(schemas)).checkSignature(signatureFileName(schemas[0]));
    }

    /** Name of the signature file for a schema. Also used by {@code SignatureGenerator}. */
    public static String signatureFileName(String schema) {
        return schema.replaceFirst("(\\.bind)?\\.xsd$", "") + ".sig";
    }

    /** Checks that the schemas can be compiled. For schemas without types, which have no classes to compare. */
    protected void assertCompiles(String... schemas) {
        test(List.of(schemas)).assertCompiles();
    }

    /** Checks that the schemas can't be compiled. */
    protected void assertCompilationFails(String... schemas) {
        test(List.of(schemas)).assertCompilationFails();
    }

    /** Checks that the schema compiler succeeds and generates no Java sources. */
    protected void assertNoSources(String... schemas) {
        test(List.of(schemas)).assertNoSources();
    }

    /**
     * Unmarshals a valid document, marshals the result, and compares the content with the expected one.
     *
     * @param content name of the .jbx file with the expected content, or {@code null} if there is none
     */
    protected void validDocument(String schema, String document, String content) throws Exception {
        validDocument(List.of(schema), document, content);
    }

    /** The same for schemas that are compiled together. */
    protected void validDocument(List<String> schemas, String document, String content) throws Exception {
        test(schemas, schemas.toArray(new String[0])).validDocument(document, content);
    }

    /** Unmarshals and marshals a document with the schema set. */
    protected void validationCheck(String schema, String document) throws Exception {
        validationCheck(List.of(schema), document, schema);
    }

    /** The same for schemas that are compiled together, with the schemas for the validation. */
    protected void validationCheck(List<String> schemas, String document, String... validationSchemas) throws Exception {
        test(schemas, validationSchemas).validationCheck(document);
    }
}
