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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.nonNegativeInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/nonNegativeInteger/jaxb}.
 */
public class NonNegativeIntegerTest extends MultiSchemaTestSupport {

    public NonNegativeIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.nonnegativeinteger");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=456 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_enumeration001_1707() throws Exception {
        checkSignature("nonNegativeInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=456 and document value=456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_enumeration002_1708() throws Exception {
        checkSignature("nonNegativeInteger_enumeration002.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_enumeration002_1708.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_enumeration002_1708_document() throws Exception {
        validDocument("nonNegativeInteger_enumeration002.xsd",
                "nonNegativeInteger_enumeration002.xml", "nonnegativeinteger_enumeration002_1708-nonNegativeInteger_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_enumeration002_1708_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_enumeration002.xsd", "nonNegativeInteger_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=456 789 0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_enumeration003_1709() throws Exception {
        checkSignature("nonNegativeInteger_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=456 789 0 and document value=456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_enumeration004_1710() throws Exception {
        checkSignature("nonNegativeInteger_enumeration004.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_enumeration004_1710.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_enumeration004_1710_document() throws Exception {
        validDocument("nonNegativeInteger_enumeration004.xsd",
                "nonNegativeInteger_enumeration004.xml", "nonnegativeinteger_enumeration004_1710-nonNegativeInteger_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_enumeration004_1710_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_enumeration004.xsd", "nonNegativeInteger_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxExclusive001_1714() throws Exception {
        checkSignature("nonNegativeInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxExclusive002_1715() throws Exception {
        checkSignature("nonNegativeInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxExclusive003_1716() throws Exception {
        checkSignature("nonNegativeInteger_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_maxExclusive003_1716.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_maxExclusive003_1716_document() throws Exception {
        validDocument("nonNegativeInteger_maxExclusive003.xsd",
                "nonNegativeInteger_maxExclusive003.xml", "nonnegativeinteger_maxexclusive003_1716-nonNegativeInteger_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_maxExclusive003_1716_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_maxExclusive003.xsd", "nonNegativeInteger_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxInclusive001_1711() throws Exception {
        checkSignature("nonNegativeInteger_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_maxInclusive001_1711.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_maxInclusive001_1711_document() throws Exception {
        validDocument("nonNegativeInteger_maxInclusive001.xsd",
                "nonNegativeInteger_maxInclusive001.xml", "nonnegativeinteger_maxinclusive001_1711-nonNegativeInteger_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_maxInclusive001_1711_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_maxInclusive001.xsd", "nonNegativeInteger_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxInclusive002_1712() throws Exception {
        checkSignature("nonNegativeInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxInclusive003_1713() throws Exception {
        checkSignature("nonNegativeInteger_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_maxInclusive003_1713.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_maxInclusive003_1713_document() throws Exception {
        validDocument("nonNegativeInteger_maxInclusive003.xsd",
                "nonNegativeInteger_maxInclusive003.xml", "nonnegativeinteger_maxinclusive003_1713-nonNegativeInteger_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_maxInclusive003_1713_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_maxInclusive003.xsd", "nonNegativeInteger_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive001_1722() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive002_1723() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive003_1724() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive003.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minExclusive003_1724.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minExclusive003_1724_document() throws Exception {
        validDocument("nonNegativeInteger_minExclusive003.xsd",
                "nonNegativeInteger_minExclusive003.xml", "nonnegativeinteger_minexclusive003_1724-nonNegativeInteger_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minExclusive003_1724_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minExclusive003.xsd", "nonNegativeInteger_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive004_1725() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive004.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minExclusive004_1725.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minExclusive004_1725_document() throws Exception {
        validDocument("nonNegativeInteger_minExclusive004.xsd",
                "nonNegativeInteger_minExclusive004.xml", "nonnegativeinteger_minexclusive004_1725-nonNegativeInteger_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minExclusive004_1725_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minExclusive004.xsd", "nonNegativeInteger_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive005_1726() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive005.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minExclusive005_1726.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minExclusive005_1726_document() throws Exception {
        validDocument("nonNegativeInteger_minExclusive005.xsd",
                "nonNegativeInteger_minExclusive005.xml", "nonnegativeinteger_minexclusive005_1726-nonNegativeInteger_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minExclusive005_1726_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minExclusive005.xsd", "nonNegativeInteger_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive001_1717() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive001.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minInclusive001_1717.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minInclusive001_1717_document() throws Exception {
        validDocument("nonNegativeInteger_minInclusive001.xsd",
                "nonNegativeInteger_minInclusive001.xml", "nonnegativeinteger_mininclusive001_1717-nonNegativeInteger_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minInclusive001_1717_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minInclusive001.xsd", "nonNegativeInteger_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive002_1718() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive003_1719() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive003.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minInclusive003_1719.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minInclusive003_1719_document() throws Exception {
        validDocument("nonNegativeInteger_minInclusive003.xsd",
                "nonNegativeInteger_minInclusive003.xml", "nonnegativeinteger_mininclusive003_1719-nonNegativeInteger_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minInclusive003_1719_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minInclusive003.xsd", "nonNegativeInteger_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive004_1720() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive004.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minInclusive004_1720.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minInclusive004_1720_document() throws Exception {
        validDocument("nonNegativeInteger_minInclusive004.xsd",
                "nonNegativeInteger_minInclusive004.xml", "nonnegativeinteger_mininclusive004_1720-nonNegativeInteger_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minInclusive004_1720_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minInclusive004.xsd", "nonNegativeInteger_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive005_1721() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive005.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_minInclusive005_1721.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_minInclusive005_1721_document() throws Exception {
        validDocument("nonNegativeInteger_minInclusive005.xsd",
                "nonNegativeInteger_minInclusive005.xml", "nonnegativeinteger_mininclusive005_1721-nonNegativeInteger_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_minInclusive005_1721_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_minInclusive005.xsd", "nonNegativeInteger_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_pattern001_1706() throws Exception {
        checkSignature("nonNegativeInteger_pattern001.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_pattern001_1706.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_pattern001_1706_document() throws Exception {
        validDocument("nonNegativeInteger_pattern001.xsd",
                "nonNegativeInteger_pattern001.xml", "nonnegativeinteger_pattern001_1706-nonNegativeInteger_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_pattern001_1706_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_pattern001.xsd", "nonNegativeInteger_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_totalDigits001_1727() throws Exception {
        checkSignature("nonNegativeInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_totalDigits002_1728() throws Exception {
        checkSignature("nonNegativeInteger_totalDigits002.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_totalDigits002_1728.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_totalDigits002_1728_document() throws Exception {
        validDocument("nonNegativeInteger_totalDigits002.xsd",
                "nonNegativeInteger_totalDigits002.xml", "nonnegativeinteger_totaldigits002_1728-nonNegativeInteger_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_totalDigits002_1728_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_totalDigits002.xsd", "nonNegativeInteger_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_totalDigits003_1729() throws Exception {
        checkSignature("nonNegativeInteger_totalDigits003.xsd");
    }

    /**
     * Legacy test case: nonNegativeInteger_totalDigits003_1729.v
     */
    @Test
    @Tag("positive")
    public void nonNegativeInteger_totalDigits003_1729_document() throws Exception {
        validDocument("nonNegativeInteger_totalDigits003.xsd",
                "nonNegativeInteger_totalDigits003.xml", "nonnegativeinteger_totaldigits003_1729-nonNegativeInteger_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonNegativeInteger_totalDigits003_1729_validationCheck() throws Exception {
        validationCheck("nonNegativeInteger_totalDigits003.xsd", "nonNegativeInteger_totalDigits003.xml");
    }
}
