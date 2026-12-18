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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.unsignedInt;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/unsignedInt/jaxb}.
 */
public class UnsignedIntTest extends MultiSchemaTestSupport {

    public UnsignedIntTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.unsignedint");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_enumeration001_1755() throws Exception {
        checkSignature("unsignedInt_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_enumeration002_1756() throws Exception {
        checkSignature("unsignedInt_enumeration002.xsd");
    }

    /**
     * Legacy test case: unsignedInt_enumeration002_1756.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_enumeration002_1756_document() throws Exception {
        validDocument("unsignedInt_enumeration002.xsd",
                "unsignedInt_enumeration002.xml", "unsignedint_enumeration002_1756-unsignedInt_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_enumeration002_1756_validationCheck() throws Exception {
        validationCheck("unsignedInt_enumeration002.xsd", "unsignedInt_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_enumeration003_1757() throws Exception {
        checkSignature("unsignedInt_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_enumeration004_1758() throws Exception {
        checkSignature("unsignedInt_enumeration004.xsd");
    }

    /**
     * Legacy test case: unsignedInt_enumeration004_1758.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_enumeration004_1758_document() throws Exception {
        validDocument("unsignedInt_enumeration004.xsd",
                "unsignedInt_enumeration004.xml", "unsignedint_enumeration004_1758-unsignedInt_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_enumeration004_1758_validationCheck() throws Exception {
        validationCheck("unsignedInt_enumeration004.xsd", "unsignedInt_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxExclusive001_1762() throws Exception {
        checkSignature("unsignedInt_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxExclusive002_1763() throws Exception {
        checkSignature("unsignedInt_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxExclusive003_1764() throws Exception {
        checkSignature("unsignedInt_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedInt_maxExclusive003_1764.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_maxExclusive003_1764_document() throws Exception {
        validDocument("unsignedInt_maxExclusive003.xsd",
                "unsignedInt_maxExclusive003.xml", "unsignedint_maxexclusive003_1764-unsignedInt_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_maxExclusive003_1764_validationCheck() throws Exception {
        validationCheck("unsignedInt_maxExclusive003.xsd", "unsignedInt_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxInclusive001_1759() throws Exception {
        checkSignature("unsignedInt_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedInt_maxInclusive001_1759.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_maxInclusive001_1759_document() throws Exception {
        validDocument("unsignedInt_maxInclusive001.xsd",
                "unsignedInt_maxInclusive001.xml", "unsignedint_maxinclusive001_1759-unsignedInt_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_maxInclusive001_1759_validationCheck() throws Exception {
        validationCheck("unsignedInt_maxInclusive001.xsd", "unsignedInt_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxInclusive002_1760() throws Exception {
        checkSignature("unsignedInt_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxInclusive003_1761() throws Exception {
        checkSignature("unsignedInt_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedInt_maxInclusive003_1761.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_maxInclusive003_1761_document() throws Exception {
        validDocument("unsignedInt_maxInclusive003.xsd",
                "unsignedInt_maxInclusive003.xml", "unsignedint_maxinclusive003_1761-unsignedInt_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_maxInclusive003_1761_validationCheck() throws Exception {
        validationCheck("unsignedInt_maxInclusive003.xsd", "unsignedInt_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive001_1770() throws Exception {
        checkSignature("unsignedInt_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive002_1771() throws Exception {
        checkSignature("unsignedInt_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive003_1772() throws Exception {
        checkSignature("unsignedInt_minExclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minExclusive003_1772.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minExclusive003_1772_document() throws Exception {
        validDocument("unsignedInt_minExclusive003.xsd",
                "unsignedInt_minExclusive003.xml", "unsignedint_minexclusive003_1772-unsignedInt_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minExclusive003_1772_validationCheck() throws Exception {
        validationCheck("unsignedInt_minExclusive003.xsd", "unsignedInt_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive004_1773() throws Exception {
        checkSignature("unsignedInt_minExclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minExclusive004_1773.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minExclusive004_1773_document() throws Exception {
        validDocument("unsignedInt_minExclusive004.xsd",
                "unsignedInt_minExclusive004.xml", "unsignedint_minexclusive004_1773-unsignedInt_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minExclusive004_1773_validationCheck() throws Exception {
        validationCheck("unsignedInt_minExclusive004.xsd", "unsignedInt_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive005_1774() throws Exception {
        checkSignature("unsignedInt_minExclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minExclusive005_1774.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minExclusive005_1774_document() throws Exception {
        validDocument("unsignedInt_minExclusive005.xsd",
                "unsignedInt_minExclusive005.xml", "unsignedint_minexclusive005_1774-unsignedInt_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minExclusive005_1774_validationCheck() throws Exception {
        validationCheck("unsignedInt_minExclusive005.xsd", "unsignedInt_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive001_1765() throws Exception {
        checkSignature("unsignedInt_minInclusive001.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minInclusive001_1765.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minInclusive001_1765_document() throws Exception {
        validDocument("unsignedInt_minInclusive001.xsd",
                "unsignedInt_minInclusive001.xml", "unsignedint_mininclusive001_1765-unsignedInt_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minInclusive001_1765_validationCheck() throws Exception {
        validationCheck("unsignedInt_minInclusive001.xsd", "unsignedInt_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive002_1766() throws Exception {
        checkSignature("unsignedInt_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive003_1767() throws Exception {
        checkSignature("unsignedInt_minInclusive003.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minInclusive003_1767.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minInclusive003_1767_document() throws Exception {
        validDocument("unsignedInt_minInclusive003.xsd",
                "unsignedInt_minInclusive003.xml", "unsignedint_mininclusive003_1767-unsignedInt_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minInclusive003_1767_validationCheck() throws Exception {
        validationCheck("unsignedInt_minInclusive003.xsd", "unsignedInt_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive004_1768() throws Exception {
        checkSignature("unsignedInt_minInclusive004.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minInclusive004_1768.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minInclusive004_1768_document() throws Exception {
        validDocument("unsignedInt_minInclusive004.xsd",
                "unsignedInt_minInclusive004.xml", "unsignedint_mininclusive004_1768-unsignedInt_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minInclusive004_1768_validationCheck() throws Exception {
        validationCheck("unsignedInt_minInclusive004.xsd", "unsignedInt_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive005_1769() throws Exception {
        checkSignature("unsignedInt_minInclusive005.xsd");
    }

    /**
     * Legacy test case: unsignedInt_minInclusive005_1769.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_minInclusive005_1769_document() throws Exception {
        validDocument("unsignedInt_minInclusive005.xsd",
                "unsignedInt_minInclusive005.xml", "unsignedint_mininclusive005_1769-unsignedInt_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_minInclusive005_1769_validationCheck() throws Exception {
        validationCheck("unsignedInt_minInclusive005.xsd", "unsignedInt_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_pattern001_1754() throws Exception {
        checkSignature("unsignedInt_pattern001.xsd");
    }

    /**
     * Legacy test case: unsignedInt_pattern001_1754.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_pattern001_1754_document() throws Exception {
        validDocument("unsignedInt_pattern001.xsd",
                "unsignedInt_pattern001.xml", "unsignedint_pattern001_1754-unsignedInt_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_pattern001_1754_validationCheck() throws Exception {
        validationCheck("unsignedInt_pattern001.xsd", "unsignedInt_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_totalDigits001_1775() throws Exception {
        checkSignature("unsignedInt_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_totalDigits002_1776() throws Exception {
        checkSignature("unsignedInt_totalDigits002.xsd");
    }

    /**
     * Legacy test case: unsignedInt_totalDigits002_1776.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_totalDigits002_1776_document() throws Exception {
        validDocument("unsignedInt_totalDigits002.xsd",
                "unsignedInt_totalDigits002.xml", "unsignedint_totaldigits002_1776-unsignedInt_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_totalDigits002_1776_validationCheck() throws Exception {
        validationCheck("unsignedInt_totalDigits002.xsd", "unsignedInt_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_totalDigits003_1777() throws Exception {
        checkSignature("unsignedInt_totalDigits003.xsd");
    }

    /**
     * Legacy test case: unsignedInt_totalDigits003_1777.v
     */
    @Test
    @Tag("positive")
    public void unsignedInt_totalDigits003_1777_document() throws Exception {
        validDocument("unsignedInt_totalDigits003.xsd",
                "unsignedInt_totalDigits003.xml", "unsignedint_totaldigits003_1777-unsignedInt_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void unsignedInt_totalDigits003_1777_validationCheck() throws Exception {
        validationCheck("unsignedInt_totalDigits003.xsd", "unsignedInt_totalDigits003.xml");
    }
}
