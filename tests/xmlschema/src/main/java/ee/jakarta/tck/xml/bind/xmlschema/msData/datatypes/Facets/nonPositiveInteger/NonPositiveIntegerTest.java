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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.nonPositiveInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/nonPositiveInteger/jaxb}.
 */
public class NonPositiveIntegerTest extends MultiSchemaTestSupport {

    public NonPositiveIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.nonpositiveinteger");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_enumeration001_1562() throws Exception {
        checkSignature("nonPositiveInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 and document value=-456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_enumeration002_1563() throws Exception {
        checkSignature("nonPositiveInteger_enumeration002.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_enumeration002_1563.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_enumeration002_1563_document() throws Exception {
        validDocument("nonPositiveInteger_enumeration002.xsd",
                "nonPositiveInteger_enumeration002.xml", "nonpositiveinteger_enumeration002_1563-nonPositiveInteger_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_enumeration002_1563_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_enumeration002.xsd", "nonPositiveInteger_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_enumeration003_1564() throws Exception {
        checkSignature("nonPositiveInteger_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 0 and document value=-456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_enumeration004_1565() throws Exception {
        checkSignature("nonPositiveInteger_enumeration004.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_enumeration004_1565.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_enumeration004_1565_document() throws Exception {
        validDocument("nonPositiveInteger_enumeration004.xsd",
                "nonPositiveInteger_enumeration004.xml", "nonpositiveinteger_enumeration004_1565-nonPositiveInteger_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_enumeration004_1565_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_enumeration004.xsd", "nonPositiveInteger_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxExclusive001_1569() throws Exception {
        checkSignature("nonPositiveInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxExclusive002_1570() throws Exception {
        checkSignature("nonPositiveInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxExclusive003_1571() throws Exception {
        checkSignature("nonPositiveInteger_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_maxExclusive003_1571.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_maxExclusive003_1571_document() throws Exception {
        validDocument("nonPositiveInteger_maxExclusive003.xsd",
                "nonPositiveInteger_maxExclusive003.xml", "nonpositiveinteger_maxexclusive003_1571-nonPositiveInteger_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_maxExclusive003_1571_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_maxExclusive003.xsd", "nonPositiveInteger_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxInclusive001_1566() throws Exception {
        checkSignature("nonPositiveInteger_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_maxInclusive001_1566.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_maxInclusive001_1566_document() throws Exception {
        validDocument("nonPositiveInteger_maxInclusive001.xsd",
                "nonPositiveInteger_maxInclusive001.xml", "nonpositiveinteger_maxinclusive001_1566-nonPositiveInteger_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_maxInclusive001_1566_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_maxInclusive001.xsd", "nonPositiveInteger_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxInclusive002_1567() throws Exception {
        checkSignature("nonPositiveInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxInclusive003_1568() throws Exception {
        checkSignature("nonPositiveInteger_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_maxInclusive003_1568.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_maxInclusive003_1568_document() throws Exception {
        validDocument("nonPositiveInteger_maxInclusive003.xsd",
                "nonPositiveInteger_maxInclusive003.xml", "nonpositiveinteger_maxinclusive003_1568-nonPositiveInteger_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_maxInclusive003_1568_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_maxInclusive003.xsd", "nonPositiveInteger_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive001_1577() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-5 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive002_1578() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive003_1579() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive003.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minExclusive003_1579.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minExclusive003_1579_document() throws Exception {
        validDocument("nonPositiveInteger_minExclusive003.xsd",
                "nonPositiveInteger_minExclusive003.xml", "nonpositiveinteger_minexclusive003_1579-nonPositiveInteger_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minExclusive003_1579_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minExclusive003.xsd", "nonPositiveInteger_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=-7 and facet=maxInclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive004_1580() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive004.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minExclusive004_1580.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minExclusive004_1580_document() throws Exception {
        validDocument("nonPositiveInteger_minExclusive004.xsd",
                "nonPositiveInteger_minExclusive004.xml", "nonpositiveinteger_minexclusive004_1580-nonPositiveInteger_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minExclusive004_1580_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minExclusive004.xsd", "nonPositiveInteger_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=-7 and facet=maxExclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive005_1581() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive005.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minExclusive005_1581.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minExclusive005_1581_document() throws Exception {
        validDocument("nonPositiveInteger_minExclusive005.xsd",
                "nonPositiveInteger_minExclusive005.xml", "nonpositiveinteger_minexclusive005_1581-nonPositiveInteger_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minExclusive005_1581_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minExclusive005.xsd", "nonPositiveInteger_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-7 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive001_1572() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive001.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minInclusive001_1572.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minInclusive001_1572_document() throws Exception {
        validDocument("nonPositiveInteger_minInclusive001.xsd",
                "nonPositiveInteger_minInclusive001.xml", "nonpositiveinteger_mininclusive001_1572-nonPositiveInteger_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minInclusive001_1572_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minInclusive001.xsd", "nonPositiveInteger_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-5 and document value=-7
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive002_1573() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-7 and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive003_1574() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive003.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minInclusive003_1574.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minInclusive003_1574_document() throws Exception {
        validDocument("nonPositiveInteger_minInclusive003.xsd",
                "nonPositiveInteger_minInclusive003.xml", "nonpositiveinteger_mininclusive003_1574-nonPositiveInteger_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minInclusive003_1574_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minInclusive003.xsd", "nonPositiveInteger_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=-7 and facet=maxInclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive004_1575() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive004.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minInclusive004_1575.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minInclusive004_1575_document() throws Exception {
        validDocument("nonPositiveInteger_minInclusive004.xsd",
                "nonPositiveInteger_minInclusive004.xml", "nonpositiveinteger_mininclusive004_1575-nonPositiveInteger_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minInclusive004_1575_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minInclusive004.xsd", "nonPositiveInteger_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=-7 and facet=maxExclusive and value=-1) and document
     * value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive005_1576() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive005.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_minInclusive005_1576.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_minInclusive005_1576_document() throws Exception {
        validDocument("nonPositiveInteger_minInclusive005.xsd",
                "nonPositiveInteger_minInclusive005.xml", "nonpositiveinteger_mininclusive005_1576-nonPositiveInteger_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_minInclusive005_1576_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_minInclusive005.xsd", "nonPositiveInteger_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=-\p{Nd}{1,3} and document value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_pattern001_1561() throws Exception {
        checkSignature("nonPositiveInteger_pattern001.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_pattern001_1561.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_pattern001_1561_document() throws Exception {
        validDocument("nonPositiveInteger_pattern001.xsd",
                "nonPositiveInteger_pattern001.xml", "nonpositiveinteger_pattern001_1561-nonPositiveInteger_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_pattern001_1561_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_pattern001.xsd", "nonPositiveInteger_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_totalDigits001_1582() throws Exception {
        checkSignature("nonPositiveInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_totalDigits002_1583() throws Exception {
        checkSignature("nonPositiveInteger_totalDigits002.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_totalDigits002_1583.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_totalDigits002_1583_document() throws Exception {
        validDocument("nonPositiveInteger_totalDigits002.xsd",
                "nonPositiveInteger_totalDigits002.xml", "nonpositiveinteger_totaldigits002_1583-nonPositiveInteger_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_totalDigits002_1583_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_totalDigits002.xsd", "nonPositiveInteger_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=-123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_totalDigits003_1584() throws Exception {
        checkSignature("nonPositiveInteger_totalDigits003.xsd");
    }

    /**
     * Legacy test case: nonPositiveInteger_totalDigits003_1584.v
     */
    @Test
    @Tag("positive")
    public void nonPositiveInteger_totalDigits003_1584_document() throws Exception {
        validDocument("nonPositiveInteger_totalDigits003.xsd",
                "nonPositiveInteger_totalDigits003.xml", "nonpositiveinteger_totaldigits003_1584-nonPositiveInteger_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nonPositiveInteger_totalDigits003_1584_validationCheck() throws Exception {
        validationCheck("nonPositiveInteger_totalDigits003.xsd", "nonPositiveInteger_totalDigits003.xml");
    }
}
