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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.string;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/string/jaxb}.
 */
public class StringTest extends MultiSchemaTestSupport {

    public StringTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.string");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration001_1032() throws Exception {
        checkSignature("string_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration002_1033() throws Exception {
        checkSignature("string_enumeration002.xsd");
    }

    /**
     * Legacy test case: string_enumeration002_1033.v
     */
    @Test
    @Tag("positive")
    public void string_enumeration002_1033_document() throws Exception {
        validDocument("string_enumeration002.xsd",
                "string_enumeration002.xml", "string_enumeration002_1033-string_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_enumeration002_1033_validationCheck() throws Exception {
        validationCheck("string_enumeration002.xsd", "string_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo 123 foo123 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration003_1034() throws Exception {
        checkSignature("string_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo 123 foo123 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration004_1035() throws Exception {
        checkSignature("string_enumeration004.xsd");
    }

    /**
     * Legacy test case: string_enumeration004_1035.v
     */
    @Test
    @Tag("positive")
    public void string_enumeration004_1035_document() throws Exception {
        validDocument("string_enumeration004.xsd",
                "string_enumeration004.xml", "string_enumeration004_1035-string_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_enumeration004_1035_validationCheck() throws Exception {
        validationCheck("string_enumeration004.xsd", "string_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_length001_1020() throws Exception {
        checkSignature("string_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_length002_1021() throws Exception {
        checkSignature("string_length002.xsd");
    }

    /**
     * Legacy test case: string_length002_1021.v
     */
    @Test
    @Tag("positive")
    public void string_length002_1021_document() throws Exception {
        validDocument("string_length002.xsd", "string_length002.xml", "string_length002_1021-string_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_length002_1021_validationCheck() throws Exception {
        validationCheck("string_length002.xsd", "string_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_length003_1022() throws Exception {
        checkSignature("string_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_maxLength001_1027() throws Exception {
        checkSignature("string_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_maxLength002_1028() throws Exception {
        checkSignature("string_maxLength002.xsd");
    }

    /**
     * Legacy test case: string_maxLength002_1028.v
     */
    @Test
    @Tag("positive")
    public void string_maxLength002_1028_document() throws Exception {
        validDocument("string_maxLength002.xsd",
                "string_maxLength002.xml", "string_maxlength002_1028-string_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_maxLength002_1028_validationCheck() throws Exception {
        validationCheck("string_maxLength002.xsd", "string_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_maxLength003_1029() throws Exception {
        checkSignature("string_maxLength003.xsd");
    }

    /**
     * Legacy test case: string_maxLength003_1029.v
     */
    @Test
    @Tag("positive")
    public void string_maxLength003_1029_document() throws Exception {
        validDocument("string_maxLength003.xsd",
                "string_maxLength003.xml", "string_maxlength003_1029-string_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_maxLength003_1029_validationCheck() throws Exception {
        validationCheck("string_maxLength003.xsd", "string_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength001_1023() throws Exception {
        checkSignature("string_minLength001.xsd");
    }

    /**
     * Legacy test case: string_minLength001_1023.v
     */
    @Test
    @Tag("positive")
    public void string_minLength001_1023_document() throws Exception {
        validDocument("string_minLength001.xsd",
                "string_minLength001.xml", "string_minlength001_1023-string_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_minLength001_1023_validationCheck() throws Exception {
        validationCheck("string_minLength001.xsd", "string_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength002_1024() throws Exception {
        checkSignature("string_minLength002.xsd");
    }

    /**
     * Legacy test case: string_minLength002_1024.v
     */
    @Test
    @Tag("positive")
    public void string_minLength002_1024_document() throws Exception {
        validDocument("string_minLength002.xsd",
                "string_minLength002.xml", "string_minlength002_1024-string_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_minLength002_1024_validationCheck() throws Exception {
        validationCheck("string_minLength002.xsd", "string_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength003_1025() throws Exception {
        checkSignature("string_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength004_1026() throws Exception {
        checkSignature("string_minLength004.xsd");
    }

    /**
     * Legacy test case: string_minLength004_1026.v
     */
    @Test
    @Tag("positive")
    public void string_minLength004_1026_document() throws Exception {
        validDocument("string_minLength004.xsd",
                "string_minLength004.xml", "string_minlength004_1026-string_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_minLength004_1026_validationCheck() throws Exception {
        validationCheck("string_minLength004.xsd", "string_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_pattern001_1030() throws Exception {
        checkSignature("string_pattern001.xsd");
    }

    /**
     * Legacy test case: string_pattern001_1030.v
     */
    @Test
    @Tag("positive")
    public void string_pattern001_1030_document() throws Exception {
        validDocument("string_pattern001.xsd", "string_pattern001.xml", "string_pattern001_1030-string_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void string_pattern001_1030_validationCheck() throws Exception {
        validationCheck("string_pattern001.xsd", "string_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_pattern002_1031() throws Exception {
        checkSignature("string_pattern002.xsd");
    }
}
