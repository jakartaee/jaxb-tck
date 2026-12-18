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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.base64Binary;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/base64Binary/jaxb}.
 */
public class Base64BinaryTest extends MultiSchemaTestSupport {

    public Base64BinaryTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.base64binary");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=MS0yLTM= and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_enumeration001_1319() throws Exception {
        checkSignature("base64Binary_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=MS0yLTM= and document value=MS0yLTM=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_enumeration002_1320() throws Exception {
        checkSignature("base64Binary_enumeration002.xsd");
    }

    /**
     * Legacy test case: base64Binary_enumeration002_1320.v
     */
    @Test
    @Tag("positive")
    public void base64Binary_enumeration002_1320_document() throws Exception {
        validDocument("base64Binary_enumeration002.xsd",
                "base64Binary_enumeration002.xml", "base64binary_enumeration002_1320-base64Binary_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary_enumeration002_1320_validationCheck() throws Exception {
        validationCheck("base64Binary_enumeration002.xsd", "base64Binary_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=MS0yLTM= M0SyLMT= MyS0LTM= and document value=
     */
    @Test
    @Tag("positive")
    public void base64Binary_enumeration003_1321() {
        assertCompiles("base64Binary_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_length001_1309() throws Exception {
        checkSignature("base64Binary_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=MS0yLTM=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_length002_1310() throws Exception {
        checkSignature("base64Binary_length002.xsd");
    }

    /**
     * Legacy test case: base64Binary_length002_1310.v
     */
    @Test
    @Tag("positive")
    public void base64Binary_length002_1310_document() throws Exception {
        validDocument("base64Binary_length002.xsd",
                "base64Binary_length002.xml", "base64binary_length002_1310-base64Binary_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary_length002_1310_validationCheck() throws Exception {
        validationCheck("base64Binary_length002.xsd", "base64Binary_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_length003_1311() throws Exception {
        checkSignature("base64Binary_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_maxLength001_1316() throws Exception {
        checkSignature("base64Binary_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_maxLength002_1317() throws Exception {
        checkSignature("base64Binary_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_maxLength003_1318() throws Exception {
        checkSignature("base64Binary_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=MS0yLTM=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength001_1312() throws Exception {
        checkSignature("base64Binary_minLength001.xsd");
    }

    /**
     * Legacy test case: base64Binary_minLength001_1312.v
     */
    @Test
    @Tag("positive")
    public void base64Binary_minLength001_1312_document() throws Exception {
        validDocument("base64Binary_minLength001.xsd",
                "base64Binary_minLength001.xml", "base64binary_minlength001_1312-base64Binary_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary_minLength001_1312_validationCheck() throws Exception {
        validationCheck("base64Binary_minLength001.xsd", "base64Binary_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=MS0yLTM=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength002_1313() throws Exception {
        checkSignature("base64Binary_minLength002.xsd");
    }

    /**
     * Legacy test case: base64Binary_minLength002_1313.v
     */
    @Test
    @Tag("positive")
    public void base64Binary_minLength002_1313_document() throws Exception {
        validDocument("base64Binary_minLength002.xsd",
                "base64Binary_minLength002.xml", "base64binary_minlength002_1313-base64Binary_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary_minLength002_1313_validationCheck() throws Exception {
        validationCheck("base64Binary_minLength002.xsd", "base64Binary_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength003_1314() throws Exception {
        checkSignature("base64Binary_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=MS0yLTM=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength004_1315() throws Exception {
        checkSignature("base64Binary_minLength004.xsd");
    }

    /**
     * Legacy test case: base64Binary_minLength004_1315.v
     */
    @Test
    @Tag("positive")
    public void base64Binary_minLength004_1315_document() throws Exception {
        validDocument("base64Binary_minLength004.xsd",
                "base64Binary_minLength004.xml", "base64binary_minlength004_1315-base64Binary_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary_minLength004_1315_validationCheck() throws Exception {
        validationCheck("base64Binary_minLength004.xsd", "base64Binary_minLength004.xml");
    }
}
