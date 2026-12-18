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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.hexBinary;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/hexBinary/jaxb}.
 */
public class HexBinaryTest extends MultiSchemaTestSupport {

    public HexBinaryTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.hexbinary");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration001_1305() throws Exception {
        checkSignature("hexBinary_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 and document value=adf789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration002_1306() throws Exception {
        checkSignature("hexBinary_enumeration002.xsd");
    }

    /**
     * Legacy test case: hexBinary_enumeration002_1306.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_enumeration002_1306_document() throws Exception {
        validDocument("hexBinary_enumeration002.xsd",
                "hexBinary_enumeration002.xml", "hexbinary_enumeration002_1306-hexBinary_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_enumeration002_1306_validationCheck() throws Exception {
        validationCheck("hexBinary_enumeration002.xsd", "hexBinary_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 abcedf 0123456789 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration003_1307() throws Exception {
        checkSignature("hexBinary_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 abcedf 0123456789 and document value=adf789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration004_1308() throws Exception {
        checkSignature("hexBinary_enumeration004.xsd");
    }

    /**
     * Legacy test case: hexBinary_enumeration004_1308.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_enumeration004_1308_document() throws Exception {
        validDocument("hexBinary_enumeration004.xsd",
                "hexBinary_enumeration004.xml", "hexbinary_enumeration004_1308-hexBinary_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_enumeration004_1308_validationCheck() throws Exception {
        validationCheck("hexBinary_enumeration004.xsd", "hexBinary_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_length001_1295() throws Exception {
        checkSignature("hexBinary_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=abcdefabcd where 5 Octets are [ab cd
     * ef ab cd]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_length002_1296() throws Exception {
        checkSignature("hexBinary_length002.xsd");
    }

    /**
     * Legacy test case: hexBinary_length002_1296.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_length002_1296_document() throws Exception {
        validDocument("hexBinary_length002.xsd",
                "hexBinary_length002.xml", "hexbinary_length002_1296-hexBinary_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_length002_1296_validationCheck() throws Exception {
        validationCheck("hexBinary_length002.xsd", "hexBinary_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_length003_1297() throws Exception {
        checkSignature("hexBinary_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_maxLength001_1302() throws Exception {
        checkSignature("hexBinary_maxLength001.xsd");
    }

    /**
     * Legacy test case: hexBinary_maxLength001_1302.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_maxLength001_1302_document() throws Exception {
        validDocument("hexBinary_maxLength001.xsd",
                "hexBinary_maxLength001.xml", "hexbinary_maxlength001_1302-hexBinary_maxLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_maxLength001_1302_validationCheck() throws Exception {
        validationCheck("hexBinary_maxLength001.xsd", "hexBinary_maxLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_maxLength002_1303() throws Exception {
        checkSignature("hexBinary_maxLength002.xsd");
    }

    /**
     * Legacy test case: hexBinary_maxLength002_1303.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_maxLength002_1303_document() throws Exception {
        validDocument("hexBinary_maxLength002.xsd",
                "hexBinary_maxLength002.xml", "hexbinary_maxlength002_1303-hexBinary_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_maxLength002_1303_validationCheck() throws Exception {
        validationCheck("hexBinary_maxLength002.xsd", "hexBinary_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_maxLength003_1304() throws Exception {
        checkSignature("hexBinary_maxLength003.xsd");
    }

    /**
     * Legacy test case: hexBinary_maxLength003_1304.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_maxLength003_1304_document() throws Exception {
        validDocument("hexBinary_maxLength003.xsd",
                "hexBinary_maxLength003.xml", "hexbinary_maxlength003_1304-hexBinary_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_maxLength003_1304_validationCheck() throws Exception {
        validationCheck("hexBinary_maxLength003.xsd", "hexBinary_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=abcdefab 4 Octets are [ab cd ef ab]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength001_1298() throws Exception {
        checkSignature("hexBinary_minLength001.xsd");
    }

    /**
     * Legacy test case: hexBinary_minLength001_1298.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_minLength001_1298_document() throws Exception {
        validDocument("hexBinary_minLength001.xsd",
                "hexBinary_minLength001.xml", "hexbinary_minlength001_1298-hexBinary_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_minLength001_1298_validationCheck() throws Exception {
        validationCheck("hexBinary_minLength001.xsd", "hexBinary_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=abcdef123456. Let's try 6 Octets
     * [ab cd ef 12 34 56]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength002_1299() throws Exception {
        checkSignature("hexBinary_minLength002.xsd");
    }

    /**
     * Legacy test case: hexBinary_minLength002_1299.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_minLength002_1299_document() throws Exception {
        validDocument("hexBinary_minLength002.xsd",
                "hexBinary_minLength002.xml", "hexbinary_minlength002_1299-hexBinary_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_minLength002_1299_validationCheck() throws Exception {
        validationCheck("hexBinary_minLength002.xsd", "hexBinary_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=abcde
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength003_1300() throws Exception {
        checkSignature("hexBinary_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=abcdef1234 (let's try 5 Octets [ab cd ef 12 34]
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength004_1301() throws Exception {
        checkSignature("hexBinary_minLength004.xsd");
    }

    /**
     * Legacy test case: hexBinary_minLength004_1301.v
     */
    @Test
    @Tag("positive")
    public void hexBinary_minLength004_1301_document() throws Exception {
        validDocument("hexBinary_minLength004.xsd",
                "hexBinary_minLength004.xml", "hexbinary_minlength004_1301-hexBinary_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary_minLength004_1301_validationCheck() throws Exception {
        validationCheck("hexBinary_minLength004.xsd", "hexBinary_minLength004.xml");
    }
}
