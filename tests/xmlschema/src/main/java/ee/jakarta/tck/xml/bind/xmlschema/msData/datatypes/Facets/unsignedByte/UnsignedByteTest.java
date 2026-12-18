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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.unsignedByte;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/unsignedByte/jaxb}.
 */
public class UnsignedByteTest extends MultiSchemaTestSupport {

    public UnsignedByteTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.unsignedbyte");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_enumeration001_1803() throws Exception {
        checkSignature("unsignedByte_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_enumeration002_1804() throws Exception {
        checkSignature("unsignedByte_enumeration002.xsd");
    }

    /**
     * Legacy test case: unsignedByte_enumeration002_1804.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_enumeration002_1804_document() throws Exception {
        validDocument("unsignedByte_enumeration002.xsd",
                "unsignedByte_enumeration002.xml", "unsignedbyte_enumeration002_1804-unsignedByte_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_enumeration002_1804_validationCheck() throws Exception {
        validationCheck("unsignedByte_enumeration002.xsd", "unsignedByte_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_enumeration003_1805() throws Exception {
        checkSignature("unsignedByte_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_enumeration004_1806() throws Exception {
        checkSignature("unsignedByte_enumeration004.xsd");
    }

    /**
     * Legacy test case: unsignedByte_enumeration004_1806.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_enumeration004_1806_document() throws Exception {
        validDocument("unsignedByte_enumeration004.xsd",
                "unsignedByte_enumeration004.xml", "unsignedbyte_enumeration004_1806-unsignedByte_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_enumeration004_1806_validationCheck() throws Exception {
        validationCheck("unsignedByte_enumeration004.xsd", "unsignedByte_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxExclusive001_1810() throws Exception {
        checkSignature("unsignedByte_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxExclusive002_1811() throws Exception {
        checkSignature("unsignedByte_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxExclusive003_1812() throws Exception {
        checkSignature("unsignedByte_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedByte_maxExclusive003_1812.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_maxExclusive003_1812_document() throws Exception {
        validDocument("unsignedByte_maxExclusive003.xsd",
                "unsignedByte_maxExclusive003.xml", "unsignedbyte_maxexclusive003_1812-unsignedByte_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_maxExclusive003_1812_validationCheck() throws Exception {
        validationCheck("unsignedByte_maxExclusive003.xsd", "unsignedByte_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxInclusive001_1807() throws Exception {
        checkSignature("unsignedByte_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedByte_maxInclusive001_1807.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_maxInclusive001_1807_document() throws Exception {
        validDocument("unsignedByte_maxInclusive001.xsd",
                "unsignedByte_maxInclusive001.xml", "unsignedbyte_maxinclusive001_1807-unsignedByte_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_maxInclusive001_1807_validationCheck() throws Exception {
        validationCheck("unsignedByte_maxInclusive001.xsd", "unsignedByte_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxInclusive002_1808() throws Exception {
        checkSignature("unsignedByte_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxInclusive003_1809() throws Exception {
        checkSignature("unsignedByte_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedByte_maxInclusive003_1809.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_maxInclusive003_1809_document() throws Exception {
        validDocument("unsignedByte_maxInclusive003.xsd",
                "unsignedByte_maxInclusive003.xml", "unsignedbyte_maxinclusive003_1809-unsignedByte_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_maxInclusive003_1809_validationCheck() throws Exception {
        validationCheck("unsignedByte_maxInclusive003.xsd", "unsignedByte_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive001_1818() throws Exception {
        checkSignature("unsignedByte_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive002_1819() throws Exception {
        checkSignature("unsignedByte_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive003_1820() throws Exception {
        checkSignature("unsignedByte_minExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minExclusive003_1820.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minExclusive003_1820_document() throws Exception {
        validDocument("unsignedByte_minExclusive003.xsd",
                "unsignedByte_minExclusive003.xml", "unsignedbyte_minexclusive003_1820-unsignedByte_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minExclusive003_1820_validationCheck() throws Exception {
        validationCheck("unsignedByte_minExclusive003.xsd", "unsignedByte_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive004_1821() throws Exception {
        checkSignature("unsignedByte_minExclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minExclusive004_1821.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minExclusive004_1821_document() throws Exception {
        validDocument("unsignedByte_minExclusive004.xsd",
                "unsignedByte_minExclusive004.xml", "unsignedbyte_minexclusive004_1821-unsignedByte_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minExclusive004_1821_validationCheck() throws Exception {
        validationCheck("unsignedByte_minExclusive004.xsd", "unsignedByte_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive005_1822() throws Exception {
        checkSignature("unsignedByte_minExclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minExclusive005_1822.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minExclusive005_1822_document() throws Exception {
        validDocument("unsignedByte_minExclusive005.xsd",
                "unsignedByte_minExclusive005.xml", "unsignedbyte_minexclusive005_1822-unsignedByte_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minExclusive005_1822_validationCheck() throws Exception {
        validationCheck("unsignedByte_minExclusive005.xsd", "unsignedByte_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive001_1813() throws Exception {
        checkSignature("unsignedByte_minInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minInclusive001_1813.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minInclusive001_1813_document() throws Exception {
        validDocument("unsignedByte_minInclusive001.xsd",
                "unsignedByte_minInclusive001.xml", "unsignedbyte_mininclusive001_1813-unsignedByte_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minInclusive001_1813_validationCheck() throws Exception {
        validationCheck("unsignedByte_minInclusive001.xsd", "unsignedByte_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive002_1814() throws Exception {
        checkSignature("unsignedByte_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive003_1815() throws Exception {
        checkSignature("unsignedByte_minInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minInclusive003_1815.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minInclusive003_1815_document() throws Exception {
        validDocument("unsignedByte_minInclusive003.xsd",
                "unsignedByte_minInclusive003.xml", "unsignedbyte_mininclusive003_1815-unsignedByte_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minInclusive003_1815_validationCheck() throws Exception {
        validationCheck("unsignedByte_minInclusive003.xsd", "unsignedByte_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive004_1816() throws Exception {
        checkSignature("unsignedByte_minInclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minInclusive004_1816.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minInclusive004_1816_document() throws Exception {
        validDocument("unsignedByte_minInclusive004.xsd",
                "unsignedByte_minInclusive004.xml", "unsignedbyte_mininclusive004_1816-unsignedByte_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minInclusive004_1816_validationCheck() throws Exception {
        validationCheck("unsignedByte_minInclusive004.xsd", "unsignedByte_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive005_1817() throws Exception {
        checkSignature("unsignedByte_minInclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedByte_minInclusive005_1817.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_minInclusive005_1817_document() throws Exception {
        validDocument("unsignedByte_minInclusive005.xsd",
                "unsignedByte_minInclusive005.xml", "unsignedbyte_mininclusive005_1817-unsignedByte_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_minInclusive005_1817_validationCheck() throws Exception {
        validationCheck("unsignedByte_minInclusive005.xsd", "unsignedByte_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_pattern001_1802() throws Exception {
        checkSignature("unsignedByte_pattern001.xsd");
    }

    /**
     * Legacy test case: unsignedByte_pattern001_1802.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_pattern001_1802_document() throws Exception {
        validDocument("unsignedByte_pattern001.xsd",
                "unsignedByte_pattern001.xml", "unsignedbyte_pattern001_1802-unsignedByte_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_pattern001_1802_validationCheck() throws Exception {
        validationCheck("unsignedByte_pattern001.xsd", "unsignedByte_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_totalDigits001_1823() throws Exception {
        checkSignature("unsignedByte_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_totalDigits002_1824() throws Exception {
        checkSignature("unsignedByte_totalDigits002.xsd");
    }

    /**
     * Legacy test case: unsignedByte_totalDigits002_1824.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_totalDigits002_1824_document() throws Exception {
        validDocument("unsignedByte_totalDigits002.xsd",
                "unsignedByte_totalDigits002.xml", "unsignedbyte_totaldigits002_1824-unsignedByte_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_totalDigits002_1824_validationCheck() throws Exception {
        validationCheck("unsignedByte_totalDigits002.xsd", "unsignedByte_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_totalDigits003_1825() throws Exception {
        checkSignature("unsignedByte_totalDigits003.xsd");
    }

    /**
     * Legacy test case: unsignedByte_totalDigits003_1825.v
     */
    @Test
    @Tag("positive")
    public void unsignedByte_totalDigits003_1825_document() throws Exception {
        validDocument("unsignedByte_totalDigits003.xsd",
                "unsignedByte_totalDigits003.xml", "unsignedbyte_totaldigits003_1825-unsignedByte_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedByte_totalDigits003_1825_validationCheck() throws Exception {
        validationCheck("unsignedByte_totalDigits003.xsd", "unsignedByte_totalDigits003.xml");
    }
}
