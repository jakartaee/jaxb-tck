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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.negativeInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/negativeInteger/jaxb}.
 */
public class NegativeIntegerTest extends MultiSchemaTestSupport {

    public NegativeIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.negativeinteger");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_enumeration001_1586() throws Exception {
        checkSignature("negativeInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 and document value=-456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_enumeration002_1587() throws Exception {
        checkSignature("negativeInteger_enumeration002.xsd");
    }

    /**
     * Legacy test case: negativeInteger_enumeration002_1587.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_enumeration002_1587_document() throws Exception {
        validDocument("negativeInteger_enumeration002.xsd",
                "negativeInteger_enumeration002.xml", "negativeinteger_enumeration002_1587-negativeInteger_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_enumeration002_1587_validationCheck() throws Exception {
        validationCheck("negativeInteger_enumeration002.xsd", "negativeInteger_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 -1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_enumeration003_1588() throws Exception {
        checkSignature("negativeInteger_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 -1 and document value=-456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_enumeration004_1589() throws Exception {
        checkSignature("negativeInteger_enumeration004.xsd");
    }

    /**
     * Legacy test case: negativeInteger_enumeration004_1589.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_enumeration004_1589_document() throws Exception {
        validDocument("negativeInteger_enumeration004.xsd",
                "negativeInteger_enumeration004.xml", "negativeinteger_enumeration004_1589-negativeInteger_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_enumeration004_1589_validationCheck() throws Exception {
        validationCheck("negativeInteger_enumeration004.xsd", "negativeInteger_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxExclusive001_1593() throws Exception {
        checkSignature("negativeInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxExclusive002_1594() throws Exception {
        checkSignature("negativeInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxExclusive003_1595() throws Exception {
        checkSignature("negativeInteger_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: negativeInteger_maxExclusive003_1595.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_maxExclusive003_1595_document() throws Exception {
        validDocument("negativeInteger_maxExclusive003.xsd",
                "negativeInteger_maxExclusive003.xml", "negativeinteger_maxexclusive003_1595-negativeInteger_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_maxExclusive003_1595_validationCheck() throws Exception {
        validationCheck("negativeInteger_maxExclusive003.xsd", "negativeInteger_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxInclusive001_1590() throws Exception {
        checkSignature("negativeInteger_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: negativeInteger_maxInclusive001_1590.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_maxInclusive001_1590_document() throws Exception {
        validDocument("negativeInteger_maxInclusive001.xsd",
                "negativeInteger_maxInclusive001.xml", "negativeinteger_maxinclusive001_1590-negativeInteger_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_maxInclusive001_1590_validationCheck() throws Exception {
        validationCheck("negativeInteger_maxInclusive001.xsd", "negativeInteger_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxInclusive002_1591() throws Exception {
        checkSignature("negativeInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxInclusive003_1592() throws Exception {
        checkSignature("negativeInteger_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: negativeInteger_maxInclusive003_1592.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_maxInclusive003_1592_document() throws Exception {
        validDocument("negativeInteger_maxInclusive003.xsd",
                "negativeInteger_maxInclusive003.xml", "negativeinteger_maxinclusive003_1592-negativeInteger_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_maxInclusive003_1592_validationCheck() throws Exception {
        validationCheck("negativeInteger_maxInclusive003.xsd", "negativeInteger_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive001_1601() throws Exception {
        checkSignature("negativeInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-5 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive002_1602() throws Exception {
        checkSignature("negativeInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive003_1603() throws Exception {
        checkSignature("negativeInteger_minExclusive003.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minExclusive003_1603.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minExclusive003_1603_document() throws Exception {
        validDocument("negativeInteger_minExclusive003.xsd",
                "negativeInteger_minExclusive003.xml", "negativeinteger_minexclusive003_1603-negativeInteger_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minExclusive003_1603_validationCheck() throws Exception {
        validationCheck("negativeInteger_minExclusive003.xsd", "negativeInteger_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=-7 and facet=maxInclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive004_1604() throws Exception {
        checkSignature("negativeInteger_minExclusive004.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minExclusive004_1604.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minExclusive004_1604_document() throws Exception {
        validDocument("negativeInteger_minExclusive004.xsd",
                "negativeInteger_minExclusive004.xml", "negativeinteger_minexclusive004_1604-negativeInteger_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minExclusive004_1604_validationCheck() throws Exception {
        validationCheck("negativeInteger_minExclusive004.xsd", "negativeInteger_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=-7 and facet=maxExclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive005_1605() throws Exception {
        checkSignature("negativeInteger_minExclusive005.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minExclusive005_1605.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minExclusive005_1605_document() throws Exception {
        validDocument("negativeInteger_minExclusive005.xsd",
                "negativeInteger_minExclusive005.xml", "negativeinteger_minexclusive005_1605-negativeInteger_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minExclusive005_1605_validationCheck() throws Exception {
        validationCheck("negativeInteger_minExclusive005.xsd", "negativeInteger_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive001_1596() throws Exception {
        checkSignature("negativeInteger_minInclusive001.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minInclusive001_1596.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minInclusive001_1596_document() throws Exception {
        validDocument("negativeInteger_minInclusive001.xsd",
                "negativeInteger_minInclusive001.xml", "negativeinteger_mininclusive001_1596-negativeInteger_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minInclusive001_1596_validationCheck() throws Exception {
        validationCheck("negativeInteger_minInclusive001.xsd", "negativeInteger_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-5 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive002_1597() throws Exception {
        checkSignature("negativeInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive003_1598() throws Exception {
        checkSignature("negativeInteger_minInclusive003.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minInclusive003_1598.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minInclusive003_1598_document() throws Exception {
        validDocument("negativeInteger_minInclusive003.xsd",
                "negativeInteger_minInclusive003.xml", "negativeinteger_mininclusive003_1598-negativeInteger_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minInclusive003_1598_validationCheck() throws Exception {
        validationCheck("negativeInteger_minInclusive003.xsd", "negativeInteger_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=-7 and facet=maxInclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive004_1599() throws Exception {
        checkSignature("negativeInteger_minInclusive004.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minInclusive004_1599.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minInclusive004_1599_document() throws Exception {
        validDocument("negativeInteger_minInclusive004.xsd",
                "negativeInteger_minInclusive004.xml", "negativeinteger_mininclusive004_1599-negativeInteger_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minInclusive004_1599_validationCheck() throws Exception {
        validationCheck("negativeInteger_minInclusive004.xsd", "negativeInteger_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=-7 and facet=maxExclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive005_1600() throws Exception {
        checkSignature("negativeInteger_minInclusive005.xsd");
    }

    /**
     * Legacy test case: negativeInteger_minInclusive005_1600.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_minInclusive005_1600_document() throws Exception {
        validDocument("negativeInteger_minInclusive005.xsd",
                "negativeInteger_minInclusive005.xml", "negativeinteger_mininclusive005_1600-negativeInteger_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_minInclusive005_1600_validationCheck() throws Exception {
        validationCheck("negativeInteger_minInclusive005.xsd", "negativeInteger_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=-\p{Nd}{1,3} and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_pattern001_1585() throws Exception {
        checkSignature("negativeInteger_pattern001.xsd");
    }

    /**
     * Legacy test case: negativeInteger_pattern001_1585.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_pattern001_1585_document() throws Exception {
        validDocument("negativeInteger_pattern001.xsd",
                "negativeInteger_pattern001.xml", "negativeinteger_pattern001_1585-negativeInteger_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_pattern001_1585_validationCheck() throws Exception {
        validationCheck("negativeInteger_pattern001.xsd", "negativeInteger_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_totalDigits001_1606() throws Exception {
        checkSignature("negativeInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_totalDigits002_1607() throws Exception {
        checkSignature("negativeInteger_totalDigits002.xsd");
    }

    /**
     * Legacy test case: negativeInteger_totalDigits002_1607.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_totalDigits002_1607_document() throws Exception {
        validDocument("negativeInteger_totalDigits002.xsd",
                "negativeInteger_totalDigits002.xml", "negativeinteger_totaldigits002_1607-negativeInteger_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_totalDigits002_1607_validationCheck() throws Exception {
        validationCheck("negativeInteger_totalDigits002.xsd", "negativeInteger_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_totalDigits003_1608() throws Exception {
        checkSignature("negativeInteger_totalDigits003.xsd");
    }

    /**
     * Legacy test case: negativeInteger_totalDigits003_1608.v
     */
    @Test
    @Tag("positive")
    public void negativeInteger_totalDigits003_1608_document() throws Exception {
        validDocument("negativeInteger_totalDigits003.xsd",
                "negativeInteger_totalDigits003.xml", "negativeinteger_totaldigits003_1608-negativeInteger_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void negativeInteger_totalDigits003_1608_validationCheck() throws Exception {
        validationCheck("negativeInteger_totalDigits003.xsd", "negativeInteger_totalDigits003.xml");
    }
}
