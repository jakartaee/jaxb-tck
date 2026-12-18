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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.byte_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/byte/jaxb}.
 */
public class ByteTest extends MultiSchemaTestSupport {

    public ByteTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.byte_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_enumeration001_1683() throws Exception {
        checkSignature("byte_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_enumeration002_1684() throws Exception {
        checkSignature("byte_enumeration002.xsd");
    }

    /**
     * Legacy test case: byte_enumeration002_1684.v
     */
    @Test
    @Tag("positive")
    public void byte_enumeration002_1684_document() throws Exception {
        validDocument("byte_enumeration002.xsd",
                "byte_enumeration002.xml", "byte_enumeration002_1684-byte_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_enumeration002_1684_validationCheck() throws Exception {
        validationCheck("byte_enumeration002.xsd", "byte_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_enumeration003_1685() throws Exception {
        checkSignature("byte_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_enumeration004_1686() throws Exception {
        checkSignature("byte_enumeration004.xsd");
    }

    /**
     * Legacy test case: byte_enumeration004_1686.v
     */
    @Test
    @Tag("positive")
    public void byte_enumeration004_1686_document() throws Exception {
        validDocument("byte_enumeration004.xsd",
                "byte_enumeration004.xml", "byte_enumeration004_1686-byte_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_enumeration004_1686_validationCheck() throws Exception {
        validationCheck("byte_enumeration004.xsd", "byte_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxExclusive001_1690() throws Exception {
        checkSignature("byte_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxExclusive002_1691() throws Exception {
        checkSignature("byte_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxExclusive003_1692() throws Exception {
        checkSignature("byte_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: byte_maxExclusive003_1692.v
     */
    @Test
    @Tag("positive")
    public void byte_maxExclusive003_1692_document() throws Exception {
        validDocument("byte_maxExclusive003.xsd",
                "byte_maxExclusive003.xml", "byte_maxexclusive003_1692-byte_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_maxExclusive003_1692_validationCheck() throws Exception {
        validationCheck("byte_maxExclusive003.xsd", "byte_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxInclusive001_1687() throws Exception {
        checkSignature("byte_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: byte_maxInclusive001_1687.v
     */
    @Test
    @Tag("positive")
    public void byte_maxInclusive001_1687_document() throws Exception {
        validDocument("byte_maxInclusive001.xsd",
                "byte_maxInclusive001.xml", "byte_maxinclusive001_1687-byte_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_maxInclusive001_1687_validationCheck() throws Exception {
        validationCheck("byte_maxInclusive001.xsd", "byte_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxInclusive002_1688() throws Exception {
        checkSignature("byte_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxInclusive003_1689() throws Exception {
        checkSignature("byte_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: byte_maxInclusive003_1689.v
     */
    @Test
    @Tag("positive")
    public void byte_maxInclusive003_1689_document() throws Exception {
        validDocument("byte_maxInclusive003.xsd",
                "byte_maxInclusive003.xml", "byte_maxinclusive003_1689-byte_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_maxInclusive003_1689_validationCheck() throws Exception {
        validationCheck("byte_maxInclusive003.xsd", "byte_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive001_1698() throws Exception {
        checkSignature("byte_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive002_1699() throws Exception {
        checkSignature("byte_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive003_1700() throws Exception {
        checkSignature("byte_minExclusive003.xsd");
    }

    /**
     * Legacy test case: byte_minExclusive003_1700.v
     */
    @Test
    @Tag("positive")
    public void byte_minExclusive003_1700_document() throws Exception {
        validDocument("byte_minExclusive003.xsd",
                "byte_minExclusive003.xml", "byte_minexclusive003_1700-byte_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minExclusive003_1700_validationCheck() throws Exception {
        validationCheck("byte_minExclusive003.xsd", "byte_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive004_1701() throws Exception {
        checkSignature("byte_minExclusive004.xsd");
    }

    /**
     * Legacy test case: byte_minExclusive004_1701.v
     */
    @Test
    @Tag("positive")
    public void byte_minExclusive004_1701_document() throws Exception {
        validDocument("byte_minExclusive004.xsd",
                "byte_minExclusive004.xml", "byte_minexclusive004_1701-byte_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minExclusive004_1701_validationCheck() throws Exception {
        validationCheck("byte_minExclusive004.xsd", "byte_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive005_1702() throws Exception {
        checkSignature("byte_minExclusive005.xsd");
    }

    /**
     * Legacy test case: byte_minExclusive005_1702.v
     */
    @Test
    @Tag("positive")
    public void byte_minExclusive005_1702_document() throws Exception {
        validDocument("byte_minExclusive005.xsd",
                "byte_minExclusive005.xml", "byte_minexclusive005_1702-byte_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minExclusive005_1702_validationCheck() throws Exception {
        validationCheck("byte_minExclusive005.xsd", "byte_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive001_1693() throws Exception {
        checkSignature("byte_minInclusive001.xsd");
    }

    /**
     * Legacy test case: byte_minInclusive001_1693.v
     */
    @Test
    @Tag("positive")
    public void byte_minInclusive001_1693_document() throws Exception {
        validDocument("byte_minInclusive001.xsd",
                "byte_minInclusive001.xml", "byte_mininclusive001_1693-byte_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minInclusive001_1693_validationCheck() throws Exception {
        validationCheck("byte_minInclusive001.xsd", "byte_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive002_1694() throws Exception {
        checkSignature("byte_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive003_1695() throws Exception {
        checkSignature("byte_minInclusive003.xsd");
    }

    /**
     * Legacy test case: byte_minInclusive003_1695.v
     */
    @Test
    @Tag("positive")
    public void byte_minInclusive003_1695_document() throws Exception {
        validDocument("byte_minInclusive003.xsd",
                "byte_minInclusive003.xml", "byte_mininclusive003_1695-byte_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minInclusive003_1695_validationCheck() throws Exception {
        validationCheck("byte_minInclusive003.xsd", "byte_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive004_1696() throws Exception {
        checkSignature("byte_minInclusive004.xsd");
    }

    /**
     * Legacy test case: byte_minInclusive004_1696.v
     */
    @Test
    @Tag("positive")
    public void byte_minInclusive004_1696_document() throws Exception {
        validDocument("byte_minInclusive004.xsd",
                "byte_minInclusive004.xml", "byte_mininclusive004_1696-byte_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minInclusive004_1696_validationCheck() throws Exception {
        validationCheck("byte_minInclusive004.xsd", "byte_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive005_1697() throws Exception {
        checkSignature("byte_minInclusive005.xsd");
    }

    /**
     * Legacy test case: byte_minInclusive005_1697.v
     */
    @Test
    @Tag("positive")
    public void byte_minInclusive005_1697_document() throws Exception {
        validDocument("byte_minInclusive005.xsd",
                "byte_minInclusive005.xml", "byte_mininclusive005_1697-byte_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_minInclusive005_1697_validationCheck() throws Exception {
        validationCheck("byte_minInclusive005.xsd", "byte_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_pattern001_1682() throws Exception {
        checkSignature("byte_pattern001.xsd");
    }

    /**
     * Legacy test case: byte_pattern001_1682.v
     */
    @Test
    @Tag("positive")
    public void byte_pattern001_1682_document() throws Exception {
        validDocument("byte_pattern001.xsd", "byte_pattern001.xml", "byte_pattern001_1682-byte_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_pattern001_1682_validationCheck() throws Exception {
        validationCheck("byte_pattern001.xsd", "byte_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_totalDigits001_1703() throws Exception {
        checkSignature("byte_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_totalDigits002_1704() throws Exception {
        checkSignature("byte_totalDigits002.xsd");
    }

    /**
     * Legacy test case: byte_totalDigits002_1704.v
     */
    @Test
    @Tag("positive")
    public void byte_totalDigits002_1704_document() throws Exception {
        validDocument("byte_totalDigits002.xsd",
                "byte_totalDigits002.xml", "byte_totaldigits002_1704-byte_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_totalDigits002_1704_validationCheck() throws Exception {
        validationCheck("byte_totalDigits002.xsd", "byte_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_totalDigits003_1705() throws Exception {
        checkSignature("byte_totalDigits003.xsd");
    }

    /**
     * Legacy test case: byte_totalDigits003_1705.v
     */
    @Test
    @Tag("positive")
    public void byte_totalDigits003_1705_document() throws Exception {
        validDocument("byte_totalDigits003.xsd",
                "byte_totalDigits003.xml", "byte_totaldigits003_1705-byte_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte_totalDigits003_1705_validationCheck() throws Exception {
        validationCheck("byte_totalDigits003.xsd", "byte_totalDigits003.xml");
    }
}
