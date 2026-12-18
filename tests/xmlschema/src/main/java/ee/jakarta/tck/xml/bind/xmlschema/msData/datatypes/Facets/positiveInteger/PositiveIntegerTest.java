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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.positiveInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/positiveInteger/jaxb}.
 */
public class PositiveIntegerTest extends MultiSchemaTestSupport {

    public PositiveIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.positiveinteger");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=567 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_enumeration001_1827() throws Exception {
        checkSignature("positiveInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=567 and document value=567
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_enumeration002_1828() throws Exception {
        checkSignature("positiveInteger_enumeration002.xsd");
    }

    /**
     * Legacy test case: positiveInteger_enumeration002_1828.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_enumeration002_1828_document() throws Exception {
        validDocument("positiveInteger_enumeration002.xsd",
                "positiveInteger_enumeration002.xml", "positiveinteger_enumeration002_1828-positiveInteger_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_enumeration002_1828_validationCheck() throws Exception {
        validationCheck("positiveInteger_enumeration002.xsd", "positiveInteger_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=567 1 234 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_enumeration003_1829() throws Exception {
        checkSignature("positiveInteger_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=567 1 234 and document value=567
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_enumeration004_1830() throws Exception {
        checkSignature("positiveInteger_enumeration004.xsd");
    }

    /**
     * Legacy test case: positiveInteger_enumeration004_1830.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_enumeration004_1830_document() throws Exception {
        validDocument("positiveInteger_enumeration004.xsd",
                "positiveInteger_enumeration004.xml", "positiveinteger_enumeration004_1830-positiveInteger_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_enumeration004_1830_validationCheck() throws Exception {
        validationCheck("positiveInteger_enumeration004.xsd", "positiveInteger_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxExclusive001_1834() throws Exception {
        checkSignature("positiveInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxExclusive002_1835() throws Exception {
        checkSignature("positiveInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxExclusive003_1836() throws Exception {
        checkSignature("positiveInteger_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: positiveInteger_maxExclusive003_1836.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_maxExclusive003_1836_document() throws Exception {
        validDocument("positiveInteger_maxExclusive003.xsd",
                "positiveInteger_maxExclusive003.xml", "positiveinteger_maxexclusive003_1836-positiveInteger_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_maxExclusive003_1836_validationCheck() throws Exception {
        validationCheck("positiveInteger_maxExclusive003.xsd", "positiveInteger_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxInclusive001_1831() throws Exception {
        checkSignature("positiveInteger_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: positiveInteger_maxInclusive001_1831.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_maxInclusive001_1831_document() throws Exception {
        validDocument("positiveInteger_maxInclusive001.xsd",
                "positiveInteger_maxInclusive001.xml", "positiveinteger_maxinclusive001_1831-positiveInteger_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_maxInclusive001_1831_validationCheck() throws Exception {
        validationCheck("positiveInteger_maxInclusive001.xsd", "positiveInteger_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxInclusive002_1832() throws Exception {
        checkSignature("positiveInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxInclusive003_1833() throws Exception {
        checkSignature("positiveInteger_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: positiveInteger_maxInclusive003_1833.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_maxInclusive003_1833_document() throws Exception {
        validDocument("positiveInteger_maxInclusive003.xsd",
                "positiveInteger_maxInclusive003.xml", "positiveinteger_maxinclusive003_1833-positiveInteger_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_maxInclusive003_1833_validationCheck() throws Exception {
        validationCheck("positiveInteger_maxInclusive003.xsd", "positiveInteger_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive001_1842() throws Exception {
        checkSignature("positiveInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive002_1843() throws Exception {
        checkSignature("positiveInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive003_1844() throws Exception {
        checkSignature("positiveInteger_minExclusive003.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minExclusive003_1844.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minExclusive003_1844_document() throws Exception {
        validDocument("positiveInteger_minExclusive003.xsd",
                "positiveInteger_minExclusive003.xml", "positiveinteger_minexclusive003_1844-positiveInteger_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minExclusive003_1844_validationCheck() throws Exception {
        validationCheck("positiveInteger_minExclusive003.xsd", "positiveInteger_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive004_1845() throws Exception {
        checkSignature("positiveInteger_minExclusive004.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minExclusive004_1845.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minExclusive004_1845_document() throws Exception {
        validDocument("positiveInteger_minExclusive004.xsd",
                "positiveInteger_minExclusive004.xml", "positiveinteger_minexclusive004_1845-positiveInteger_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minExclusive004_1845_validationCheck() throws Exception {
        validationCheck("positiveInteger_minExclusive004.xsd", "positiveInteger_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive005_1846() throws Exception {
        checkSignature("positiveInteger_minExclusive005.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minExclusive005_1846.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minExclusive005_1846_document() throws Exception {
        validDocument("positiveInteger_minExclusive005.xsd",
                "positiveInteger_minExclusive005.xml", "positiveinteger_minexclusive005_1846-positiveInteger_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minExclusive005_1846_validationCheck() throws Exception {
        validationCheck("positiveInteger_minExclusive005.xsd", "positiveInteger_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive001_1837() throws Exception {
        checkSignature("positiveInteger_minInclusive001.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minInclusive001_1837.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minInclusive001_1837_document() throws Exception {
        validDocument("positiveInteger_minInclusive001.xsd",
                "positiveInteger_minInclusive001.xml", "positiveinteger_mininclusive001_1837-positiveInteger_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minInclusive001_1837_validationCheck() throws Exception {
        validationCheck("positiveInteger_minInclusive001.xsd", "positiveInteger_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive002_1838() throws Exception {
        checkSignature("positiveInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive003_1839() throws Exception {
        checkSignature("positiveInteger_minInclusive003.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minInclusive003_1839.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minInclusive003_1839_document() throws Exception {
        validDocument("positiveInteger_minInclusive003.xsd",
                "positiveInteger_minInclusive003.xml", "positiveinteger_mininclusive003_1839-positiveInteger_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minInclusive003_1839_validationCheck() throws Exception {
        validationCheck("positiveInteger_minInclusive003.xsd", "positiveInteger_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive004_1840() throws Exception {
        checkSignature("positiveInteger_minInclusive004.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minInclusive004_1840.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minInclusive004_1840_document() throws Exception {
        validDocument("positiveInteger_minInclusive004.xsd",
                "positiveInteger_minInclusive004.xml", "positiveinteger_mininclusive004_1840-positiveInteger_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minInclusive004_1840_validationCheck() throws Exception {
        validationCheck("positiveInteger_minInclusive004.xsd", "positiveInteger_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive005_1841() throws Exception {
        checkSignature("positiveInteger_minInclusive005.xsd");
    }

    /**
     * Legacy test case: positiveInteger_minInclusive005_1841.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_minInclusive005_1841_document() throws Exception {
        validDocument("positiveInteger_minInclusive005.xsd",
                "positiveInteger_minInclusive005.xml", "positiveinteger_mininclusive005_1841-positiveInteger_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_minInclusive005_1841_validationCheck() throws Exception {
        validationCheck("positiveInteger_minInclusive005.xsd", "positiveInteger_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_pattern001_1826() throws Exception {
        checkSignature("positiveInteger_pattern001.xsd");
    }

    /**
     * Legacy test case: positiveInteger_pattern001_1826.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_pattern001_1826_document() throws Exception {
        validDocument("positiveInteger_pattern001.xsd",
                "positiveInteger_pattern001.xml", "positiveinteger_pattern001_1826-positiveInteger_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_pattern001_1826_validationCheck() throws Exception {
        validationCheck("positiveInteger_pattern001.xsd", "positiveInteger_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_totalDigits001_1847() throws Exception {
        checkSignature("positiveInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_totalDigits002_1848() throws Exception {
        checkSignature("positiveInteger_totalDigits002.xsd");
    }

    /**
     * Legacy test case: positiveInteger_totalDigits002_1848.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_totalDigits002_1848_document() throws Exception {
        validDocument("positiveInteger_totalDigits002.xsd",
                "positiveInteger_totalDigits002.xml", "positiveinteger_totaldigits002_1848-positiveInteger_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_totalDigits002_1848_validationCheck() throws Exception {
        validationCheck("positiveInteger_totalDigits002.xsd", "positiveInteger_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_totalDigits003_1849() throws Exception {
        checkSignature("positiveInteger_totalDigits003.xsd");
    }

    /**
     * Legacy test case: positiveInteger_totalDigits003_1849.v
     */
    @Test
    @Tag("positive")
    public void positiveInteger_totalDigits003_1849_document() throws Exception {
        validDocument("positiveInteger_totalDigits003.xsd",
                "positiveInteger_totalDigits003.xml", "positiveinteger_totaldigits003_1849-positiveInteger_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void positiveInteger_totalDigits003_1849_validationCheck() throws Exception {
        validationCheck("positiveInteger_totalDigits003.xsd", "positiveInteger_totalDigits003.xml");
    }
}
