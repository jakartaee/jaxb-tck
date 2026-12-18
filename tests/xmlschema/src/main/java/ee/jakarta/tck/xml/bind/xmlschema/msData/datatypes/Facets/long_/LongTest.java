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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.long_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/long/jaxb}.
 */
public class LongTest extends MultiSchemaTestSupport {

    public LongTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.long_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_enumeration001_1610() throws Exception {
        checkSignature("long_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_enumeration002_1611() throws Exception {
        checkSignature("long_enumeration002.xsd");
    }

    /**
     * Legacy test case: long_enumeration002_1611.v
     */
    @Test
    @Tag("positive")
    public void long_enumeration002_1611_document() throws Exception {
        validDocument("long_enumeration002.xsd",
                "long_enumeration002.xml", "long_enumeration002_1611-long_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_enumeration002_1611_validationCheck() throws Exception {
        validationCheck("long_enumeration002.xsd", "long_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_enumeration003_1612() throws Exception {
        checkSignature("long_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_enumeration004_1613() throws Exception {
        checkSignature("long_enumeration004.xsd");
    }

    /**
     * Legacy test case: long_enumeration004_1613.v
     */
    @Test
    @Tag("positive")
    public void long_enumeration004_1613_document() throws Exception {
        validDocument("long_enumeration004.xsd",
                "long_enumeration004.xml", "long_enumeration004_1613-long_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_enumeration004_1613_validationCheck() throws Exception {
        validationCheck("long_enumeration004.xsd", "long_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxExclusive001_1617() throws Exception {
        checkSignature("long_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxExclusive002_1618() throws Exception {
        checkSignature("long_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxExclusive003_1619() throws Exception {
        checkSignature("long_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: long_maxExclusive003_1619.v
     */
    @Test
    @Tag("positive")
    public void long_maxExclusive003_1619_document() throws Exception {
        validDocument("long_maxExclusive003.xsd",
                "long_maxExclusive003.xml", "long_maxexclusive003_1619-long_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_maxExclusive003_1619_validationCheck() throws Exception {
        validationCheck("long_maxExclusive003.xsd", "long_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxInclusive001_1614() throws Exception {
        checkSignature("long_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: long_maxInclusive001_1614.v
     */
    @Test
    @Tag("positive")
    public void long_maxInclusive001_1614_document() throws Exception {
        validDocument("long_maxInclusive001.xsd",
                "long_maxInclusive001.xml", "long_maxinclusive001_1614-long_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_maxInclusive001_1614_validationCheck() throws Exception {
        validationCheck("long_maxInclusive001.xsd", "long_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxInclusive002_1615() throws Exception {
        checkSignature("long_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxInclusive003_1616() throws Exception {
        checkSignature("long_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: long_maxInclusive003_1616.v
     */
    @Test
    @Tag("positive")
    public void long_maxInclusive003_1616_document() throws Exception {
        validDocument("long_maxInclusive003.xsd",
                "long_maxInclusive003.xml", "long_maxinclusive003_1616-long_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_maxInclusive003_1616_validationCheck() throws Exception {
        validationCheck("long_maxInclusive003.xsd", "long_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive001_1625() throws Exception {
        checkSignature("long_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive002_1626() throws Exception {
        checkSignature("long_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive003_1627() throws Exception {
        checkSignature("long_minExclusive003.xsd");
    }

    /**
     * Legacy test case: long_minExclusive003_1627.v
     */
    @Test
    @Tag("positive")
    public void long_minExclusive003_1627_document() throws Exception {
        validDocument("long_minExclusive003.xsd",
                "long_minExclusive003.xml", "long_minexclusive003_1627-long_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minExclusive003_1627_validationCheck() throws Exception {
        validationCheck("long_minExclusive003.xsd", "long_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive004_1628() throws Exception {
        checkSignature("long_minExclusive004.xsd");
    }

    /**
     * Legacy test case: long_minExclusive004_1628.v
     */
    @Test
    @Tag("positive")
    public void long_minExclusive004_1628_document() throws Exception {
        validDocument("long_minExclusive004.xsd",
                "long_minExclusive004.xml", "long_minexclusive004_1628-long_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minExclusive004_1628_validationCheck() throws Exception {
        validationCheck("long_minExclusive004.xsd", "long_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive005_1629() throws Exception {
        checkSignature("long_minExclusive005.xsd");
    }

    /**
     * Legacy test case: long_minExclusive005_1629.v
     */
    @Test
    @Tag("positive")
    public void long_minExclusive005_1629_document() throws Exception {
        validDocument("long_minExclusive005.xsd",
                "long_minExclusive005.xml", "long_minexclusive005_1629-long_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minExclusive005_1629_validationCheck() throws Exception {
        validationCheck("long_minExclusive005.xsd", "long_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive001_1620() throws Exception {
        checkSignature("long_minInclusive001.xsd");
    }

    /**
     * Legacy test case: long_minInclusive001_1620.v
     */
    @Test
    @Tag("positive")
    public void long_minInclusive001_1620_document() throws Exception {
        validDocument("long_minInclusive001.xsd",
                "long_minInclusive001.xml", "long_mininclusive001_1620-long_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minInclusive001_1620_validationCheck() throws Exception {
        validationCheck("long_minInclusive001.xsd", "long_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive002_1621() throws Exception {
        checkSignature("long_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive003_1622() throws Exception {
        checkSignature("long_minInclusive003.xsd");
    }

    /**
     * Legacy test case: long_minInclusive003_1622.v
     */
    @Test
    @Tag("positive")
    public void long_minInclusive003_1622_document() throws Exception {
        validDocument("long_minInclusive003.xsd",
                "long_minInclusive003.xml", "long_mininclusive003_1622-long_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minInclusive003_1622_validationCheck() throws Exception {
        validationCheck("long_minInclusive003.xsd", "long_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive004_1623() throws Exception {
        checkSignature("long_minInclusive004.xsd");
    }

    /**
     * Legacy test case: long_minInclusive004_1623.v
     */
    @Test
    @Tag("positive")
    public void long_minInclusive004_1623_document() throws Exception {
        validDocument("long_minInclusive004.xsd",
                "long_minInclusive004.xml", "long_mininclusive004_1623-long_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minInclusive004_1623_validationCheck() throws Exception {
        validationCheck("long_minInclusive004.xsd", "long_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive005_1624() throws Exception {
        checkSignature("long_minInclusive005.xsd");
    }

    /**
     * Legacy test case: long_minInclusive005_1624.v
     */
    @Test
    @Tag("positive")
    public void long_minInclusive005_1624_document() throws Exception {
        validDocument("long_minInclusive005.xsd",
                "long_minInclusive005.xml", "long_mininclusive005_1624-long_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_minInclusive005_1624_validationCheck() throws Exception {
        validationCheck("long_minInclusive005.xsd", "long_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_pattern001_1609() throws Exception {
        checkSignature("long_pattern001.xsd");
    }

    /**
     * Legacy test case: long_pattern001_1609.v
     */
    @Test
    @Tag("positive")
    public void long_pattern001_1609_document() throws Exception {
        validDocument("long_pattern001.xsd", "long_pattern001.xml", "long_pattern001_1609-long_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_pattern001_1609_validationCheck() throws Exception {
        validationCheck("long_pattern001.xsd", "long_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_totalDigits001_1630() throws Exception {
        checkSignature("long_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_totalDigits002_1631() throws Exception {
        checkSignature("long_totalDigits002.xsd");
    }

    /**
     * Legacy test case: long_totalDigits002_1631.v
     */
    @Test
    @Tag("positive")
    public void long_totalDigits002_1631_document() throws Exception {
        validDocument("long_totalDigits002.xsd",
                "long_totalDigits002.xml", "long_totaldigits002_1631-long_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_totalDigits002_1631_validationCheck() throws Exception {
        validationCheck("long_totalDigits002.xsd", "long_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_totalDigits003_1632() throws Exception {
        checkSignature("long_totalDigits003.xsd");
    }

    /**
     * Legacy test case: long_totalDigits003_1632.v
     */
    @Test
    @Tag("positive")
    public void long_totalDigits003_1632_document() throws Exception {
        validDocument("long_totalDigits003.xsd",
                "long_totalDigits003.xml", "long_totaldigits003_1632-long_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void long_totalDigits003_1632_validationCheck() throws Exception {
        validationCheck("long_totalDigits003.xsd", "long_totalDigits003.xml");
    }
}
