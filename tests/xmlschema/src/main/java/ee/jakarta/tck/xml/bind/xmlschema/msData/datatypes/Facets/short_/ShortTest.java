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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.short_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/short/jaxb}.
 */
public class ShortTest extends MultiSchemaTestSupport {

    public ShortTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.short_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_enumeration001_1659() throws Exception {
        checkSignature("short_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_enumeration002_1660() throws Exception {
        checkSignature("short_enumeration002.xsd");
    }

    /**
     * Legacy test case: short_enumeration002_1660.v
     */
    @Test
    @Tag("positive")
    public void short_enumeration002_1660_document() throws Exception {
        validDocument("short_enumeration002.xsd",
                "short_enumeration002.xml", "short_enumeration002_1660-short_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_enumeration002_1660_validationCheck() throws Exception {
        validationCheck("short_enumeration002.xsd", "short_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_enumeration003_1661() throws Exception {
        checkSignature("short_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_enumeration004_1662() throws Exception {
        checkSignature("short_enumeration004.xsd");
    }

    /**
     * Legacy test case: short_enumeration004_1662.v
     */
    @Test
    @Tag("positive")
    public void short_enumeration004_1662_document() throws Exception {
        validDocument("short_enumeration004.xsd",
                "short_enumeration004.xml", "short_enumeration004_1662-short_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_enumeration004_1662_validationCheck() throws Exception {
        validationCheck("short_enumeration004.xsd", "short_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxExclusive001_1666() throws Exception {
        checkSignature("short_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxExclusive002_1667() throws Exception {
        checkSignature("short_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxExclusive003_1668() throws Exception {
        checkSignature("short_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: short_maxExclusive003_1668.v
     */
    @Test
    @Tag("positive")
    public void short_maxExclusive003_1668_document() throws Exception {
        validDocument("short_maxExclusive003.xsd",
                "short_maxExclusive003.xml", "short_maxexclusive003_1668-short_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_maxExclusive003_1668_validationCheck() throws Exception {
        validationCheck("short_maxExclusive003.xsd", "short_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxInclusive001_1663() throws Exception {
        checkSignature("short_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: short_maxInclusive001_1663.v
     */
    @Test
    @Tag("positive")
    public void short_maxInclusive001_1663_document() throws Exception {
        validDocument("short_maxInclusive001.xsd",
                "short_maxInclusive001.xml", "short_maxinclusive001_1663-short_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_maxInclusive001_1663_validationCheck() throws Exception {
        validationCheck("short_maxInclusive001.xsd", "short_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxInclusive002_1664() throws Exception {
        checkSignature("short_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_maxInclusive003_1665() throws Exception {
        checkSignature("short_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: short_maxInclusive003_1665.v
     */
    @Test
    @Tag("positive")
    public void short_maxInclusive003_1665_document() throws Exception {
        validDocument("short_maxInclusive003.xsd",
                "short_maxInclusive003.xml", "short_maxinclusive003_1665-short_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_maxInclusive003_1665_validationCheck() throws Exception {
        validationCheck("short_maxInclusive003.xsd", "short_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minExclusive001_1674() throws Exception {
        checkSignature("short_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minExclusive002_1675() throws Exception {
        checkSignature("short_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minExclusive003_1676() throws Exception {
        checkSignature("short_minExclusive003.xsd");
    }

    /**
     * Legacy test case: short_minExclusive003_1676.v
     */
    @Test
    @Tag("positive")
    public void short_minExclusive003_1676_document() throws Exception {
        validDocument("short_minExclusive003.xsd",
                "short_minExclusive003.xml", "short_minexclusive003_1676-short_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minExclusive003_1676_validationCheck() throws Exception {
        validationCheck("short_minExclusive003.xsd", "short_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minExclusive004_1677() throws Exception {
        checkSignature("short_minExclusive004.xsd");
    }

    /**
     * Legacy test case: short_minExclusive004_1677.v
     */
    @Test
    @Tag("positive")
    public void short_minExclusive004_1677_document() throws Exception {
        validDocument("short_minExclusive004.xsd",
                "short_minExclusive004.xml", "short_minexclusive004_1677-short_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minExclusive004_1677_validationCheck() throws Exception {
        validationCheck("short_minExclusive004.xsd", "short_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minExclusive005_1678() throws Exception {
        checkSignature("short_minExclusive005.xsd");
    }

    /**
     * Legacy test case: short_minExclusive005_1678.v
     */
    @Test
    @Tag("positive")
    public void short_minExclusive005_1678_document() throws Exception {
        validDocument("short_minExclusive005.xsd",
                "short_minExclusive005.xml", "short_minexclusive005_1678-short_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minExclusive005_1678_validationCheck() throws Exception {
        validationCheck("short_minExclusive005.xsd", "short_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minInclusive001_1669() throws Exception {
        checkSignature("short_minInclusive001.xsd");
    }

    /**
     * Legacy test case: short_minInclusive001_1669.v
     */
    @Test
    @Tag("positive")
    public void short_minInclusive001_1669_document() throws Exception {
        validDocument("short_minInclusive001.xsd",
                "short_minInclusive001.xml", "short_mininclusive001_1669-short_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minInclusive001_1669_validationCheck() throws Exception {
        validationCheck("short_minInclusive001.xsd", "short_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minInclusive002_1670() throws Exception {
        checkSignature("short_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minInclusive003_1671() throws Exception {
        checkSignature("short_minInclusive003.xsd");
    }

    /**
     * Legacy test case: short_minInclusive003_1671.v
     */
    @Test
    @Tag("positive")
    public void short_minInclusive003_1671_document() throws Exception {
        validDocument("short_minInclusive003.xsd",
                "short_minInclusive003.xml", "short_mininclusive003_1671-short_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minInclusive003_1671_validationCheck() throws Exception {
        validationCheck("short_minInclusive003.xsd", "short_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minInclusive004_1672() throws Exception {
        checkSignature("short_minInclusive004.xsd");
    }

    /**
     * Legacy test case: short_minInclusive004_1672.v
     */
    @Test
    @Tag("positive")
    public void short_minInclusive004_1672_document() throws Exception {
        validDocument("short_minInclusive004.xsd",
                "short_minInclusive004.xml", "short_mininclusive004_1672-short_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minInclusive004_1672_validationCheck() throws Exception {
        validationCheck("short_minInclusive004.xsd", "short_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_minInclusive005_1673() throws Exception {
        checkSignature("short_minInclusive005.xsd");
    }

    /**
     * Legacy test case: short_minInclusive005_1673.v
     */
    @Test
    @Tag("positive")
    public void short_minInclusive005_1673_document() throws Exception {
        validDocument("short_minInclusive005.xsd",
                "short_minInclusive005.xml", "short_mininclusive005_1673-short_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_minInclusive005_1673_validationCheck() throws Exception {
        validationCheck("short_minInclusive005.xsd", "short_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_pattern001_1658() throws Exception {
        checkSignature("short_pattern001.xsd");
    }

    /**
     * Legacy test case: short_pattern001_1658.v
     */
    @Test
    @Tag("positive")
    public void short_pattern001_1658_document() throws Exception {
        validDocument("short_pattern001.xsd", "short_pattern001.xml", "short_pattern001_1658-short_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_pattern001_1658_validationCheck() throws Exception {
        validationCheck("short_pattern001.xsd", "short_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_totalDigits001_1679() throws Exception {
        checkSignature("short_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_totalDigits002_1680() throws Exception {
        checkSignature("short_totalDigits002.xsd");
    }

    /**
     * Legacy test case: short_totalDigits002_1680.v
     */
    @Test
    @Tag("positive")
    public void short_totalDigits002_1680_document() throws Exception {
        validDocument("short_totalDigits002.xsd",
                "short_totalDigits002.xml", "short_totaldigits002_1680-short_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_totalDigits002_1680_validationCheck() throws Exception {
        validationCheck("short_totalDigits002.xsd", "short_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void short_totalDigits003_1681() throws Exception {
        checkSignature("short_totalDigits003.xsd");
    }

    /**
     * Legacy test case: short_totalDigits003_1681.v
     */
    @Test
    @Tag("positive")
    public void short_totalDigits003_1681_document() throws Exception {
        validDocument("short_totalDigits003.xsd",
                "short_totalDigits003.xml", "short_totaldigits003_1681-short_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void short_totalDigits003_1681_validationCheck() throws Exception {
        validationCheck("short_totalDigits003.xsd", "short_totalDigits003.xml");
    }
}
