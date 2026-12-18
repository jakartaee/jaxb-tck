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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.unsignedLong;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/unsignedLong/jaxb}.
 */
public class UnsignedLongTest extends MultiSchemaTestSupport {

    public UnsignedLongTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.unsignedlong");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_enumeration001_1731() throws Exception {
        checkSignature("unsignedLong_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_enumeration002_1732() throws Exception {
        checkSignature("unsignedLong_enumeration002.xsd");
    }

    /**
     * Legacy test case: unsignedLong_enumeration002_1732.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_enumeration002_1732_document() throws Exception {
        validDocument("unsignedLong_enumeration002.xsd",
                "unsignedLong_enumeration002.xml", "unsignedlong_enumeration002_1732-unsignedLong_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_enumeration002_1732_validationCheck() throws Exception {
        validationCheck("unsignedLong_enumeration002.xsd", "unsignedLong_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_enumeration003_1733() throws Exception {
        checkSignature("unsignedLong_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_enumeration004_1734() throws Exception {
        checkSignature("unsignedLong_enumeration004.xsd");
    }

    /**
     * Legacy test case: unsignedLong_enumeration004_1734.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_enumeration004_1734_document() throws Exception {
        validDocument("unsignedLong_enumeration004.xsd",
                "unsignedLong_enumeration004.xml", "unsignedlong_enumeration004_1734-unsignedLong_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_enumeration004_1734_validationCheck() throws Exception {
        validationCheck("unsignedLong_enumeration004.xsd", "unsignedLong_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxExclusive001_1738() throws Exception {
        checkSignature("unsignedLong_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxExclusive002_1739() throws Exception {
        checkSignature("unsignedLong_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxExclusive003_1740() throws Exception {
        checkSignature("unsignedLong_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedLong_maxExclusive003_1740.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_maxExclusive003_1740_document() throws Exception {
        validDocument("unsignedLong_maxExclusive003.xsd",
                "unsignedLong_maxExclusive003.xml", "unsignedlong_maxexclusive003_1740-unsignedLong_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_maxExclusive003_1740_validationCheck() throws Exception {
        validationCheck("unsignedLong_maxExclusive003.xsd", "unsignedLong_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxInclusive001_1735() throws Exception {
        checkSignature("unsignedLong_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedLong_maxInclusive001_1735.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_maxInclusive001_1735_document() throws Exception {
        validDocument("unsignedLong_maxInclusive001.xsd",
                "unsignedLong_maxInclusive001.xml", "unsignedlong_maxinclusive001_1735-unsignedLong_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_maxInclusive001_1735_validationCheck() throws Exception {
        validationCheck("unsignedLong_maxInclusive001.xsd", "unsignedLong_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxInclusive002_1736() throws Exception {
        checkSignature("unsignedLong_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxInclusive003_1737() throws Exception {
        checkSignature("unsignedLong_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedLong_maxInclusive003_1737.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_maxInclusive003_1737_document() throws Exception {
        validDocument("unsignedLong_maxInclusive003.xsd",
                "unsignedLong_maxInclusive003.xml", "unsignedlong_maxinclusive003_1737-unsignedLong_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_maxInclusive003_1737_validationCheck() throws Exception {
        validationCheck("unsignedLong_maxInclusive003.xsd", "unsignedLong_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive001_1746() throws Exception {
        checkSignature("unsignedLong_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive002_1747() throws Exception {
        checkSignature("unsignedLong_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive003_1748() throws Exception {
        checkSignature("unsignedLong_minExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minExclusive003_1748.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minExclusive003_1748_document() throws Exception {
        validDocument("unsignedLong_minExclusive003.xsd",
                "unsignedLong_minExclusive003.xml", "unsignedlong_minexclusive003_1748-unsignedLong_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minExclusive003_1748_validationCheck() throws Exception {
        validationCheck("unsignedLong_minExclusive003.xsd", "unsignedLong_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive004_1749() throws Exception {
        checkSignature("unsignedLong_minExclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minExclusive004_1749.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minExclusive004_1749_document() throws Exception {
        validDocument("unsignedLong_minExclusive004.xsd",
                "unsignedLong_minExclusive004.xml", "unsignedlong_minexclusive004_1749-unsignedLong_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minExclusive004_1749_validationCheck() throws Exception {
        validationCheck("unsignedLong_minExclusive004.xsd", "unsignedLong_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive005_1750() throws Exception {
        checkSignature("unsignedLong_minExclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minExclusive005_1750.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minExclusive005_1750_document() throws Exception {
        validDocument("unsignedLong_minExclusive005.xsd",
                "unsignedLong_minExclusive005.xml", "unsignedlong_minexclusive005_1750-unsignedLong_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minExclusive005_1750_validationCheck() throws Exception {
        validationCheck("unsignedLong_minExclusive005.xsd", "unsignedLong_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive001_1741() throws Exception {
        checkSignature("unsignedLong_minInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minInclusive001_1741.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minInclusive001_1741_document() throws Exception {
        validDocument("unsignedLong_minInclusive001.xsd",
                "unsignedLong_minInclusive001.xml", "unsignedlong_mininclusive001_1741-unsignedLong_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minInclusive001_1741_validationCheck() throws Exception {
        validationCheck("unsignedLong_minInclusive001.xsd", "unsignedLong_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive002_1742() throws Exception {
        checkSignature("unsignedLong_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive003_1743() throws Exception {
        checkSignature("unsignedLong_minInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minInclusive003_1743.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minInclusive003_1743_document() throws Exception {
        validDocument("unsignedLong_minInclusive003.xsd",
                "unsignedLong_minInclusive003.xml", "unsignedlong_mininclusive003_1743-unsignedLong_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minInclusive003_1743_validationCheck() throws Exception {
        validationCheck("unsignedLong_minInclusive003.xsd", "unsignedLong_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive004_1744() throws Exception {
        checkSignature("unsignedLong_minInclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minInclusive004_1744.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minInclusive004_1744_document() throws Exception {
        validDocument("unsignedLong_minInclusive004.xsd",
                "unsignedLong_minInclusive004.xml", "unsignedlong_mininclusive004_1744-unsignedLong_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minInclusive004_1744_validationCheck() throws Exception {
        validationCheck("unsignedLong_minInclusive004.xsd", "unsignedLong_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive005_1745() throws Exception {
        checkSignature("unsignedLong_minInclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedLong_minInclusive005_1745.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_minInclusive005_1745_document() throws Exception {
        validDocument("unsignedLong_minInclusive005.xsd",
                "unsignedLong_minInclusive005.xml", "unsignedlong_mininclusive005_1745-unsignedLong_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_minInclusive005_1745_validationCheck() throws Exception {
        validationCheck("unsignedLong_minInclusive005.xsd", "unsignedLong_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_pattern001_1730() throws Exception {
        checkSignature("unsignedLong_pattern001.xsd");
    }

    /**
     * Legacy test case: unsignedLong_pattern001_1730.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_pattern001_1730_document() throws Exception {
        validDocument("unsignedLong_pattern001.xsd",
                "unsignedLong_pattern001.xml", "unsignedlong_pattern001_1730-unsignedLong_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_pattern001_1730_validationCheck() throws Exception {
        validationCheck("unsignedLong_pattern001.xsd", "unsignedLong_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_totalDigits001_1751() throws Exception {
        checkSignature("unsignedLong_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_totalDigits002_1752() throws Exception {
        checkSignature("unsignedLong_totalDigits002.xsd");
    }

    /**
     * Legacy test case: unsignedLong_totalDigits002_1752.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_totalDigits002_1752_document() throws Exception {
        validDocument("unsignedLong_totalDigits002.xsd",
                "unsignedLong_totalDigits002.xml", "unsignedlong_totaldigits002_1752-unsignedLong_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_totalDigits002_1752_validationCheck() throws Exception {
        validationCheck("unsignedLong_totalDigits002.xsd", "unsignedLong_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_totalDigits003_1753() throws Exception {
        checkSignature("unsignedLong_totalDigits003.xsd");
    }

    /**
     * Legacy test case: unsignedLong_totalDigits003_1753.v
     */
    @Test
    @Tag("positive")
    public void unsignedLong_totalDigits003_1753_document() throws Exception {
        validDocument("unsignedLong_totalDigits003.xsd",
                "unsignedLong_totalDigits003.xml", "unsignedlong_totaldigits003_1753-unsignedLong_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedLong_totalDigits003_1753_validationCheck() throws Exception {
        validationCheck("unsignedLong_totalDigits003.xsd", "unsignedLong_totalDigits003.xml");
    }
}
