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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.double_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/double/jaxb}.
 */
public class DoubleTest extends MultiSchemaTestSupport {

    public DoubleTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.double_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_enumeration001_1083() throws Exception {
        checkSignature("double_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_enumeration002_1084() throws Exception {
        checkSignature("double_enumeration002.xsd");
    }

    /**
     * Legacy test case: double_enumeration002_1084.v
     */
    @Test
    @Tag("positive")
    public void double_enumeration002_1084_document() throws Exception {
        validDocument("double_enumeration002.xsd",
                "double_enumeration002.xml", "double_enumeration002_1084-double_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_enumeration002_1084_validationCheck() throws Exception {
        validationCheck("double_enumeration002.xsd", "double_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_enumeration003_1085() throws Exception {
        checkSignature("double_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_enumeration004_1086() throws Exception {
        checkSignature("double_enumeration004.xsd");
    }

    /**
     * Legacy test case: double_enumeration004_1086.v
     */
    @Test
    @Tag("positive")
    public void double_enumeration004_1086_document() throws Exception {
        validDocument("double_enumeration004.xsd",
                "double_enumeration004.xml", "double_enumeration004_1086-double_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_enumeration004_1086_validationCheck() throws Exception {
        validationCheck("double_enumeration004.xsd", "double_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxExclusive001_1090() throws Exception {
        checkSignature("double_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxExclusive002_1091() throws Exception {
        checkSignature("double_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxExclusive003_1092() throws Exception {
        checkSignature("double_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: double_maxExclusive003_1092.v
     */
    @Test
    @Tag("positive")
    public void double_maxExclusive003_1092_document() throws Exception {
        validDocument("double_maxExclusive003.xsd",
                "double_maxExclusive003.xml", "double_maxexclusive003_1092-double_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_maxExclusive003_1092_validationCheck() throws Exception {
        validationCheck("double_maxExclusive003.xsd", "double_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxInclusive001_1087() throws Exception {
        checkSignature("double_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: double_maxInclusive001_1087.v
     */
    @Test
    @Tag("positive")
    public void double_maxInclusive001_1087_document() throws Exception {
        validDocument("double_maxInclusive001.xsd",
                "double_maxInclusive001.xml", "double_maxinclusive001_1087-double_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_maxInclusive001_1087_validationCheck() throws Exception {
        validationCheck("double_maxInclusive001.xsd", "double_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxInclusive002_1088() throws Exception {
        checkSignature("double_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxInclusive003_1089() throws Exception {
        checkSignature("double_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: double_maxInclusive003_1089.v
     */
    @Test
    @Tag("positive")
    public void double_maxInclusive003_1089_document() throws Exception {
        validDocument("double_maxInclusive003.xsd",
                "double_maxInclusive003.xml", "double_maxinclusive003_1089-double_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_maxInclusive003_1089_validationCheck() throws Exception {
        validationCheck("double_maxInclusive003.xsd", "double_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive001_1098() throws Exception {
        checkSignature("double_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive002_1099() throws Exception {
        checkSignature("double_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive003_1100() throws Exception {
        checkSignature("double_minExclusive003.xsd");
    }

    /**
     * Legacy test case: double_minExclusive003_1100.v
     */
    @Test
    @Tag("positive")
    public void double_minExclusive003_1100_document() throws Exception {
        validDocument("double_minExclusive003.xsd",
                "double_minExclusive003.xml", "double_minexclusive003_1100-double_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minExclusive003_1100_validationCheck() throws Exception {
        validationCheck("double_minExclusive003.xsd", "double_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive004_1101() throws Exception {
        checkSignature("double_minExclusive004.xsd");
    }

    /**
     * Legacy test case: double_minExclusive004_1101.v
     */
    @Test
    @Tag("positive")
    public void double_minExclusive004_1101_document() throws Exception {
        validDocument("double_minExclusive004.xsd",
                "double_minExclusive004.xml", "double_minexclusive004_1101-double_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minExclusive004_1101_validationCheck() throws Exception {
        validationCheck("double_minExclusive004.xsd", "double_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive005_1102() throws Exception {
        checkSignature("double_minExclusive005.xsd");
    }

    /**
     * Legacy test case: double_minExclusive005_1102.v
     */
    @Test
    @Tag("positive")
    public void double_minExclusive005_1102_document() throws Exception {
        validDocument("double_minExclusive005.xsd",
                "double_minExclusive005.xml", "double_minexclusive005_1102-double_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minExclusive005_1102_validationCheck() throws Exception {
        validationCheck("double_minExclusive005.xsd", "double_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive001_1093() throws Exception {
        checkSignature("double_minInclusive001.xsd");
    }

    /**
     * Legacy test case: double_minInclusive001_1093.v
     */
    @Test
    @Tag("positive")
    public void double_minInclusive001_1093_document() throws Exception {
        validDocument("double_minInclusive001.xsd",
                "double_minInclusive001.xml", "double_mininclusive001_1093-double_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minInclusive001_1093_validationCheck() throws Exception {
        validationCheck("double_minInclusive001.xsd", "double_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive002_1094() throws Exception {
        checkSignature("double_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive003_1095() throws Exception {
        checkSignature("double_minInclusive003.xsd");
    }

    /**
     * Legacy test case: double_minInclusive003_1095.v
     */
    @Test
    @Tag("positive")
    public void double_minInclusive003_1095_document() throws Exception {
        validDocument("double_minInclusive003.xsd",
                "double_minInclusive003.xml", "double_mininclusive003_1095-double_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minInclusive003_1095_validationCheck() throws Exception {
        validationCheck("double_minInclusive003.xsd", "double_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive004_1096() throws Exception {
        checkSignature("double_minInclusive004.xsd");
    }

    /**
     * Legacy test case: double_minInclusive004_1096.v
     */
    @Test
    @Tag("positive")
    public void double_minInclusive004_1096_document() throws Exception {
        validDocument("double_minInclusive004.xsd",
                "double_minInclusive004.xml", "double_mininclusive004_1096-double_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minInclusive004_1096_validationCheck() throws Exception {
        validationCheck("double_minInclusive004.xsd", "double_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive005_1097() throws Exception {
        checkSignature("double_minInclusive005.xsd");
    }

    /**
     * Legacy test case: double_minInclusive005_1097.v
     */
    @Test
    @Tag("positive")
    public void double_minInclusive005_1097_document() throws Exception {
        validDocument("double_minInclusive005.xsd",
                "double_minInclusive005.xml", "double_mininclusive005_1097-double_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_minInclusive005_1097_validationCheck() throws Exception {
        validationCheck("double_minInclusive005.xsd", "double_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2} and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_pattern001_1082() throws Exception {
        checkSignature("double_pattern001.xsd");
    }

    /**
     * Legacy test case: double_pattern001_1082.v
     */
    @Test
    @Tag("positive")
    public void double_pattern001_1082_document() throws Exception {
        validDocument("double_pattern001.xsd", "double_pattern001.xml", "double_pattern001_1082-double_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void double_pattern001_1082_validationCheck() throws Exception {
        validationCheck("double_pattern001.xsd", "double_pattern001.xml");
    }
}
