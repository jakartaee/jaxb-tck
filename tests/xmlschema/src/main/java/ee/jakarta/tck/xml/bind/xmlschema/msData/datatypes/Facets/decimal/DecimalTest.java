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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.decimal;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/decimal/jaxb}.
 */
public class DecimalTest extends MultiSchemaTestSupport {

    public DecimalTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.decimal");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_enumeration001_1037() throws Exception {
        checkSignature("decimal_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_enumeration002_1038() throws Exception {
        checkSignature("decimal_enumeration002.xsd");
    }

    /**
     * Legacy test case: decimal_enumeration002_1038.v
     */
    @Test
    @Tag("positive")
    public void decimal_enumeration002_1038_document() throws Exception {
        validDocument("decimal_enumeration002.xsd",
                "decimal_enumeration002.xml", "decimal_enumeration002_1038-decimal_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_enumeration002_1038_validationCheck() throws Exception {
        validationCheck("decimal_enumeration002.xsd", "decimal_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_enumeration003_1039() throws Exception {
        checkSignature("decimal_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_enumeration004_1040() throws Exception {
        checkSignature("decimal_enumeration004.xsd");
    }

    /**
     * Legacy test case: decimal_enumeration004_1040.v
     */
    @Test
    @Tag("positive")
    public void decimal_enumeration004_1040_document() throws Exception {
        validDocument("decimal_enumeration004.xsd",
                "decimal_enumeration004.xml", "decimal_enumeration004_1040-decimal_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_enumeration004_1040_validationCheck() throws Exception {
        validationCheck("decimal_enumeration004.xsd", "decimal_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxExclusive001_1044() throws Exception {
        checkSignature("decimal_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxExclusive002_1045() throws Exception {
        checkSignature("decimal_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxExclusive003_1046() throws Exception {
        checkSignature("decimal_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: decimal_maxExclusive003_1046.v
     */
    @Test
    @Tag("positive")
    public void decimal_maxExclusive003_1046_document() throws Exception {
        validDocument("decimal_maxExclusive003.xsd",
                "decimal_maxExclusive003.xml", "decimal_maxexclusive003_1046-decimal_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_maxExclusive003_1046_validationCheck() throws Exception {
        validationCheck("decimal_maxExclusive003.xsd", "decimal_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxInclusive001_1041() throws Exception {
        checkSignature("decimal_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: decimal_maxInclusive001_1041.v
     */
    @Test
    @Tag("positive")
    public void decimal_maxInclusive001_1041_document() throws Exception {
        validDocument("decimal_maxInclusive001.xsd",
                "decimal_maxInclusive001.xml", "decimal_maxinclusive001_1041-decimal_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_maxInclusive001_1041_validationCheck() throws Exception {
        validationCheck("decimal_maxInclusive001.xsd", "decimal_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxInclusive002_1042() throws Exception {
        checkSignature("decimal_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxInclusive003_1043() throws Exception {
        checkSignature("decimal_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: decimal_maxInclusive003_1043.v
     */
    @Test
    @Tag("positive")
    public void decimal_maxInclusive003_1043_document() throws Exception {
        validDocument("decimal_maxInclusive003.xsd",
                "decimal_maxInclusive003.xml", "decimal_maxinclusive003_1043-decimal_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_maxInclusive003_1043_validationCheck() throws Exception {
        validationCheck("decimal_maxInclusive003.xsd", "decimal_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive001_1052() throws Exception {
        checkSignature("decimal_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive002_1053() throws Exception {
        checkSignature("decimal_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive003_1054() throws Exception {
        checkSignature("decimal_minExclusive003.xsd");
    }

    /**
     * Legacy test case: decimal_minExclusive003_1054.v
     */
    @Test
    @Tag("positive")
    public void decimal_minExclusive003_1054_document() throws Exception {
        validDocument("decimal_minExclusive003.xsd",
                "decimal_minExclusive003.xml", "decimal_minexclusive003_1054-decimal_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minExclusive003_1054_validationCheck() throws Exception {
        validationCheck("decimal_minExclusive003.xsd", "decimal_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive004_1055() throws Exception {
        checkSignature("decimal_minExclusive004.xsd");
    }

    /**
     * Legacy test case: decimal_minExclusive004_1055.v
     */
    @Test
    @Tag("positive")
    public void decimal_minExclusive004_1055_document() throws Exception {
        validDocument("decimal_minExclusive004.xsd",
                "decimal_minExclusive004.xml", "decimal_minexclusive004_1055-decimal_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minExclusive004_1055_validationCheck() throws Exception {
        validationCheck("decimal_minExclusive004.xsd", "decimal_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive005_1056() throws Exception {
        checkSignature("decimal_minExclusive005.xsd");
    }

    /**
     * Legacy test case: decimal_minExclusive005_1056.v
     */
    @Test
    @Tag("positive")
    public void decimal_minExclusive005_1056_document() throws Exception {
        validDocument("decimal_minExclusive005.xsd",
                "decimal_minExclusive005.xml", "decimal_minexclusive005_1056-decimal_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minExclusive005_1056_validationCheck() throws Exception {
        validationCheck("decimal_minExclusive005.xsd", "decimal_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive001_1047() throws Exception {
        checkSignature("decimal_minInclusive001.xsd");
    }

    /**
     * Legacy test case: decimal_minInclusive001_1047.v
     */
    @Test
    @Tag("positive")
    public void decimal_minInclusive001_1047_document() throws Exception {
        validDocument("decimal_minInclusive001.xsd",
                "decimal_minInclusive001.xml", "decimal_mininclusive001_1047-decimal_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minInclusive001_1047_validationCheck() throws Exception {
        validationCheck("decimal_minInclusive001.xsd", "decimal_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive002_1048() throws Exception {
        checkSignature("decimal_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive003_1049() throws Exception {
        checkSignature("decimal_minInclusive003.xsd");
    }

    /**
     * Legacy test case: decimal_minInclusive003_1049.v
     */
    @Test
    @Tag("positive")
    public void decimal_minInclusive003_1049_document() throws Exception {
        validDocument("decimal_minInclusive003.xsd",
                "decimal_minInclusive003.xml", "decimal_mininclusive003_1049-decimal_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minInclusive003_1049_validationCheck() throws Exception {
        validationCheck("decimal_minInclusive003.xsd", "decimal_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive004_1050() throws Exception {
        checkSignature("decimal_minInclusive004.xsd");
    }

    /**
     * Legacy test case: decimal_minInclusive004_1050.v
     */
    @Test
    @Tag("positive")
    public void decimal_minInclusive004_1050_document() throws Exception {
        validDocument("decimal_minInclusive004.xsd",
                "decimal_minInclusive004.xml", "decimal_mininclusive004_1050-decimal_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minInclusive004_1050_validationCheck() throws Exception {
        validationCheck("decimal_minInclusive004.xsd", "decimal_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive005_1051() throws Exception {
        checkSignature("decimal_minInclusive005.xsd");
    }

    /**
     * Legacy test case: decimal_minInclusive005_1051.v
     */
    @Test
    @Tag("positive")
    public void decimal_minInclusive005_1051_document() throws Exception {
        validDocument("decimal_minInclusive005.xsd",
                "decimal_minInclusive005.xml", "decimal_mininclusive005_1051-decimal_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_minInclusive005_1051_validationCheck() throws Exception {
        validationCheck("decimal_minInclusive005.xsd", "decimal_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2} and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_pattern001_1036() throws Exception {
        checkSignature("decimal_pattern001.xsd");
    }

    /**
     * Legacy test case: decimal_pattern001_1036.v
     */
    @Test
    @Tag("positive")
    public void decimal_pattern001_1036_document() throws Exception {
        validDocument("decimal_pattern001.xsd",
                "decimal_pattern001.xml", "decimal_pattern001_1036-decimal_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_pattern001_1036_validationCheck() throws Exception {
        validationCheck("decimal_pattern001.xsd", "decimal_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_totalDigits001_1057() throws Exception {
        checkSignature("decimal_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_totalDigits002_1058() throws Exception {
        checkSignature("decimal_totalDigits002.xsd");
    }

    /**
     * Legacy test case: decimal_totalDigits002_1058.v
     */
    @Test
    @Tag("positive")
    public void decimal_totalDigits002_1058_document() throws Exception {
        validDocument("decimal_totalDigits002.xsd",
                "decimal_totalDigits002.xml", "decimal_totaldigits002_1058-decimal_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_totalDigits002_1058_validationCheck() throws Exception {
        validationCheck("decimal_totalDigits002.xsd", "decimal_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_totalDigits003_1059() throws Exception {
        checkSignature("decimal_totalDigits003.xsd");
    }

    /**
     * Legacy test case: decimal_totalDigits003_1059.v
     */
    @Test
    @Tag("positive")
    public void decimal_totalDigits003_1059_document() throws Exception {
        validDocument("decimal_totalDigits003.xsd",
                "decimal_totalDigits003.xml", "decimal_totaldigits003_1059-decimal_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_totalDigits003_1059_validationCheck() throws Exception {
        validationCheck("decimal_totalDigits003.xsd", "decimal_totalDigits003.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD: totalDigits calculartion for xs:decimal
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_totalDigits004_1060() throws Exception {
        checkSignature("decimal_totalDigits004.xsd");
    }

    /**
     * Legacy test case: decimal_totalDigits004_1060.v
     */
    @Test
    @Tag("positive")
    public void decimal_totalDigits004_1060_document() throws Exception {
        validDocument("decimal_totalDigits004.xsd",
                "decimal_totalDigits004.xml", "decimal_totaldigits004_1060-decimal_totalDigits004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void decimal_totalDigits004_1060_validationCheck() throws Exception {
        validationCheck("decimal_totalDigits004.xsd", "decimal_totalDigits004.xml");
    }
}
