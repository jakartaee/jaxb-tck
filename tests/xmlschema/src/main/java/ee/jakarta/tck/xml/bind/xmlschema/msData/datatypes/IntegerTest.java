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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class IntegerTest extends MultiSchemaTestSupport {

    public IntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer001_2141() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer002_2142() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=3.14159
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer003_2143() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=+0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer004_2144() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer004_2144.v
     */
    @Test
    @Tag("positive")
    public void integer004_2144_document() throws Exception {
        validDocument("integer.xsd", "integer004.xml", "integer004_2144-integer004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer004_2144_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer005_2145() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer005_2145.v
     */
    @Test
    @Tag("positive")
    public void integer005_2145_document() throws Exception {
        validDocument("integer.xsd", "integer005.xml", "integer005_2145-integer005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer005_2145_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+0.0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer006_2146() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer007_2147() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer007_2147.v
     */
    @Test
    @Tag("positive")
    public void integer007_2147_document() throws Exception {
        validDocument("integer.xsd", "integer007.xml", "integer007_2147-integer007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer007_2147_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer008_2148() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer008_2148.v
     */
    @Test
    @Tag("positive")
    public void integer008_2148_document() throws Exception {
        validDocument("integer.xsd", "integer008.xml", "integer008_2148-integer008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer008_2148_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12678967543233
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer009_2149() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer009_2149.v
     */
    @Test
    @Tag("positive")
    public void integer009_2149_document() throws Exception {
        validDocument("integer.xsd", "integer009.xml", "integer009_2149-integer009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer009_2149_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=10000000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer010_2150() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer010_2150.v
     */
    @Test
    @Tag("positive")
    public void integer010_2150_document() throws Exception {
        validDocument("integer.xsd", "integer010.xml", "integer010_2150-integer010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer010_2150_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=12345678901234567890123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer011_2151() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * Legacy test case: integer011_2151.v
     */
    @Test
    @Tag("positive")
    public void integer011_2151_document() throws Exception {
        validDocument("integer.xsd", "integer011.xml", "integer011_2151-integer011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer011_2151_validationCheck() throws Exception {
        validationCheck("integer.xsd", "integer011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-1E4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer012_2152() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer013_2153() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-INF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer014_2154() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=NaN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer015_2155() throws Exception {
        checkSignature("integer.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=ABCDEF
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer016_2156() throws Exception {
        checkSignature("integer.xsd");
    }
}
