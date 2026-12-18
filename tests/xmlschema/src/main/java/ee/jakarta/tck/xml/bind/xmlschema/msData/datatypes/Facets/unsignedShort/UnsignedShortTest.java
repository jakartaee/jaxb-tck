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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.unsignedShort;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/unsignedShort/jaxb}.
 */
public class UnsignedShortTest extends MultiSchemaTestSupport {

    public UnsignedShortTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.unsignedshort");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_enumeration001_1779() throws Exception {
        checkSignature("unsignedShort_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_enumeration002_1780() throws Exception {
        checkSignature("unsignedShort_enumeration002.xsd");
    }

    /**
     * Legacy test case: unsignedShort_enumeration002_1780.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_enumeration002_1780_document() throws Exception {
        validDocument("unsignedShort_enumeration002.xsd",
                "unsignedShort_enumeration002.xml", "unsignedshort_enumeration002_1780-unsignedShort_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_enumeration002_1780_validationCheck() throws Exception {
        validationCheck("unsignedShort_enumeration002.xsd", "unsignedShort_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_enumeration003_1781() throws Exception {
        checkSignature("unsignedShort_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_enumeration004_1782() throws Exception {
        checkSignature("unsignedShort_enumeration004.xsd");
    }

    /**
     * Legacy test case: unsignedShort_enumeration004_1782.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_enumeration004_1782_document() throws Exception {
        validDocument("unsignedShort_enumeration004.xsd",
                "unsignedShort_enumeration004.xml", "unsignedshort_enumeration004_1782-unsignedShort_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_enumeration004_1782_validationCheck() throws Exception {
        validationCheck("unsignedShort_enumeration004.xsd", "unsignedShort_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxExclusive001_1786() throws Exception {
        checkSignature("unsignedShort_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxExclusive002_1787() throws Exception {
        checkSignature("unsignedShort_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxExclusive003_1788() throws Exception {
        checkSignature("unsignedShort_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedShort_maxExclusive003_1788.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_maxExclusive003_1788_document() throws Exception {
        validDocument("unsignedShort_maxExclusive003.xsd",
                "unsignedShort_maxExclusive003.xml", "unsignedshort_maxexclusive003_1788-unsignedShort_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_maxExclusive003_1788_validationCheck() throws Exception {
        validationCheck("unsignedShort_maxExclusive003.xsd", "unsignedShort_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxInclusive001_1783() throws Exception {
        checkSignature("unsignedShort_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedShort_maxInclusive001_1783.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_maxInclusive001_1783_document() throws Exception {
        validDocument("unsignedShort_maxInclusive001.xsd",
                "unsignedShort_maxInclusive001.xml", "unsignedshort_maxinclusive001_1783-unsignedShort_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_maxInclusive001_1783_validationCheck() throws Exception {
        validationCheck("unsignedShort_maxInclusive001.xsd", "unsignedShort_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxInclusive002_1784() throws Exception {
        checkSignature("unsignedShort_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxInclusive003_1785() throws Exception {
        checkSignature("unsignedShort_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedShort_maxInclusive003_1785.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_maxInclusive003_1785_document() throws Exception {
        validDocument("unsignedShort_maxInclusive003.xsd",
                "unsignedShort_maxInclusive003.xml", "unsignedshort_maxinclusive003_1785-unsignedShort_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_maxInclusive003_1785_validationCheck() throws Exception {
        validationCheck("unsignedShort_maxInclusive003.xsd", "unsignedShort_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive001_1794() throws Exception {
        checkSignature("unsignedShort_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive002_1795() throws Exception {
        checkSignature("unsignedShort_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive003_1796() throws Exception {
        checkSignature("unsignedShort_minExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minExclusive003_1796.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minExclusive003_1796_document() throws Exception {
        validDocument("unsignedShort_minExclusive003.xsd",
                "unsignedShort_minExclusive003.xml", "unsignedshort_minexclusive003_1796-unsignedShort_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minExclusive003_1796_validationCheck() throws Exception {
        validationCheck("unsignedShort_minExclusive003.xsd", "unsignedShort_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive004_1797() throws Exception {
        checkSignature("unsignedShort_minExclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minExclusive004_1797.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minExclusive004_1797_document() throws Exception {
        validDocument("unsignedShort_minExclusive004.xsd",
                "unsignedShort_minExclusive004.xml", "unsignedshort_minexclusive004_1797-unsignedShort_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minExclusive004_1797_validationCheck() throws Exception {
        validationCheck("unsignedShort_minExclusive004.xsd", "unsignedShort_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive005_1798() throws Exception {
        checkSignature("unsignedShort_minExclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minExclusive005_1798.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minExclusive005_1798_document() throws Exception {
        validDocument("unsignedShort_minExclusive005.xsd",
                "unsignedShort_minExclusive005.xml", "unsignedshort_minexclusive005_1798-unsignedShort_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minExclusive005_1798_validationCheck() throws Exception {
        validationCheck("unsignedShort_minExclusive005.xsd", "unsignedShort_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive001_1789() throws Exception {
        checkSignature("unsignedShort_minInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minInclusive001_1789.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minInclusive001_1789_document() throws Exception {
        validDocument("unsignedShort_minInclusive001.xsd",
                "unsignedShort_minInclusive001.xml", "unsignedshort_mininclusive001_1789-unsignedShort_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minInclusive001_1789_validationCheck() throws Exception {
        validationCheck("unsignedShort_minInclusive001.xsd", "unsignedShort_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive002_1790() throws Exception {
        checkSignature("unsignedShort_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive003_1791() throws Exception {
        checkSignature("unsignedShort_minInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minInclusive003_1791.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minInclusive003_1791_document() throws Exception {
        validDocument("unsignedShort_minInclusive003.xsd",
                "unsignedShort_minInclusive003.xml", "unsignedshort_mininclusive003_1791-unsignedShort_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minInclusive003_1791_validationCheck() throws Exception {
        validationCheck("unsignedShort_minInclusive003.xsd", "unsignedShort_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive004_1792() throws Exception {
        checkSignature("unsignedShort_minInclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minInclusive004_1792.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minInclusive004_1792_document() throws Exception {
        validDocument("unsignedShort_minInclusive004.xsd",
                "unsignedShort_minInclusive004.xml", "unsignedshort_mininclusive004_1792-unsignedShort_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minInclusive004_1792_validationCheck() throws Exception {
        validationCheck("unsignedShort_minInclusive004.xsd", "unsignedShort_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive005_1793() throws Exception {
        checkSignature("unsignedShort_minInclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedShort_minInclusive005_1793.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_minInclusive005_1793_document() throws Exception {
        validDocument("unsignedShort_minInclusive005.xsd",
                "unsignedShort_minInclusive005.xml", "unsignedshort_mininclusive005_1793-unsignedShort_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_minInclusive005_1793_validationCheck() throws Exception {
        validationCheck("unsignedShort_minInclusive005.xsd", "unsignedShort_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_pattern001_1778() throws Exception {
        checkSignature("unsignedShort_pattern001.xsd");
    }

    /**
     * Legacy test case: unsignedShort_pattern001_1778.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_pattern001_1778_document() throws Exception {
        validDocument("unsignedShort_pattern001.xsd",
                "unsignedShort_pattern001.xml", "unsignedshort_pattern001_1778-unsignedShort_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_pattern001_1778_validationCheck() throws Exception {
        validationCheck("unsignedShort_pattern001.xsd", "unsignedShort_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_totalDigits001_1799() throws Exception {
        checkSignature("unsignedShort_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_totalDigits002_1800() throws Exception {
        checkSignature("unsignedShort_totalDigits002.xsd");
    }

    /**
     * Legacy test case: unsignedShort_totalDigits002_1800.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_totalDigits002_1800_document() throws Exception {
        validDocument("unsignedShort_totalDigits002.xsd",
                "unsignedShort_totalDigits002.xml", "unsignedshort_totaldigits002_1800-unsignedShort_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_totalDigits002_1800_validationCheck() throws Exception {
        validationCheck("unsignedShort_totalDigits002.xsd", "unsignedShort_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_totalDigits003_1801() throws Exception {
        checkSignature("unsignedShort_totalDigits003.xsd");
    }

    /**
     * Legacy test case: unsignedShort_totalDigits003_1801.v
     */
    @Test
    @Tag("positive")
    public void unsignedShort_totalDigits003_1801_document() throws Exception {
        validDocument("unsignedShort_totalDigits003.xsd",
                "unsignedShort_totalDigits003.xml", "unsignedshort_totaldigits003_1801-unsignedShort_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedShort_totalDigits003_1801_validationCheck() throws Exception {
        validationCheck("unsignedShort_totalDigits003.xsd", "unsignedShort_totalDigits003.xml");
    }
}
