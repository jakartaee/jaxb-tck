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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.float_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/float/jaxb}.
 */
public class FloatTest extends MultiSchemaTestSupport {

    public FloatTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.float_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_enumeration001_1062() throws Exception {
        checkSignature("float_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_enumeration002_1063() throws Exception {
        checkSignature("float_enumeration002.xsd");
    }

    /**
     * Legacy test case: float_enumeration002_1063.v
     */
    @Test
    @Tag("positive")
    public void float_enumeration002_1063_document() throws Exception {
        validDocument("float_enumeration002.xsd",
                "float_enumeration002.xml", "float_enumeration002_1063-float_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_enumeration002_1063_validationCheck() throws Exception {
        validationCheck("float_enumeration002.xsd", "float_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_enumeration003_1064() throws Exception {
        checkSignature("float_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_enumeration004_1065() throws Exception {
        checkSignature("float_enumeration004.xsd");
    }

    /**
     * Legacy test case: float_enumeration004_1065.v
     */
    @Test
    @Tag("positive")
    public void float_enumeration004_1065_document() throws Exception {
        validDocument("float_enumeration004.xsd",
                "float_enumeration004.xml", "float_enumeration004_1065-float_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_enumeration004_1065_validationCheck() throws Exception {
        validationCheck("float_enumeration004.xsd", "float_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxExclusive001_1069() throws Exception {
        checkSignature("float_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxExclusive002_1070() throws Exception {
        checkSignature("float_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxExclusive003_1071() throws Exception {
        checkSignature("float_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: float_maxExclusive003_1071.v
     */
    @Test
    @Tag("positive")
    public void float_maxExclusive003_1071_document() throws Exception {
        validDocument("float_maxExclusive003.xsd",
                "float_maxExclusive003.xml", "float_maxexclusive003_1071-float_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_maxExclusive003_1071_validationCheck() throws Exception {
        validationCheck("float_maxExclusive003.xsd", "float_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxInclusive001_1066() throws Exception {
        checkSignature("float_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: float_maxInclusive001_1066.v
     */
    @Test
    @Tag("positive")
    public void float_maxInclusive001_1066_document() throws Exception {
        validDocument("float_maxInclusive001.xsd",
                "float_maxInclusive001.xml", "float_maxinclusive001_1066-float_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_maxInclusive001_1066_validationCheck() throws Exception {
        validationCheck("float_maxInclusive001.xsd", "float_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxInclusive002_1067() throws Exception {
        checkSignature("float_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7.7 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxInclusive003_1068() throws Exception {
        checkSignature("float_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: float_maxInclusive003_1068.v
     */
    @Test
    @Tag("positive")
    public void float_maxInclusive003_1068_document() throws Exception {
        validDocument("float_maxInclusive003.xsd",
                "float_maxInclusive003.xml", "float_maxinclusive003_1068-float_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_maxInclusive003_1068_validationCheck() throws Exception {
        validationCheck("float_maxInclusive003.xsd", "float_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive001_1077() throws Exception {
        checkSignature("float_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive002_1078() throws Exception {
        checkSignature("float_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive003_1079() throws Exception {
        checkSignature("float_minExclusive003.xsd");
    }

    /**
     * Legacy test case: float_minExclusive003_1079.v
     */
    @Test
    @Tag("positive")
    public void float_minExclusive003_1079_document() throws Exception {
        validDocument("float_minExclusive003.xsd",
                "float_minExclusive003.xml", "float_minexclusive003_1079-float_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minExclusive003_1079_validationCheck() throws Exception {
        validationCheck("float_minExclusive003.xsd", "float_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive004_1080() throws Exception {
        checkSignature("float_minExclusive004.xsd");
    }

    /**
     * Legacy test case: float_minExclusive004_1080.v
     */
    @Test
    @Tag("positive")
    public void float_minExclusive004_1080_document() throws Exception {
        validDocument("float_minExclusive004.xsd",
                "float_minExclusive004.xml", "float_minexclusive004_1080-float_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minExclusive004_1080_validationCheck() throws Exception {
        validationCheck("float_minExclusive004.xsd", "float_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive005_1081() throws Exception {
        checkSignature("float_minExclusive005.xsd");
    }

    /**
     * Legacy test case: float_minExclusive005_1081.v
     */
    @Test
    @Tag("positive")
    public void float_minExclusive005_1081_document() throws Exception {
        validDocument("float_minExclusive005.xsd",
                "float_minExclusive005.xml", "float_minexclusive005_1081-float_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minExclusive005_1081_validationCheck() throws Exception {
        validationCheck("float_minExclusive005.xsd", "float_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive001_1072() throws Exception {
        checkSignature("float_minInclusive001.xsd");
    }

    /**
     * Legacy test case: float_minInclusive001_1072.v
     */
    @Test
    @Tag("positive")
    public void float_minInclusive001_1072_document() throws Exception {
        validDocument("float_minInclusive001.xsd",
                "float_minInclusive001.xml", "float_mininclusive001_1072-float_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minInclusive001_1072_validationCheck() throws Exception {
        validationCheck("float_minInclusive001.xsd", "float_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55 and document value=1.1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive002_1073() throws Exception {
        checkSignature("float_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1.1 and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive003_1074() throws Exception {
        checkSignature("float_minInclusive003.xsd");
    }

    /**
     * Legacy test case: float_minInclusive003_1074.v
     */
    @Test
    @Tag("positive")
    public void float_minInclusive003_1074_document() throws Exception {
        validDocument("float_minInclusive003.xsd",
                "float_minInclusive003.xml", "float_mininclusive003_1074-float_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minInclusive003_1074_validationCheck() throws Exception {
        validationCheck("float_minInclusive003.xsd", "float_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxInclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive004_1075() throws Exception {
        checkSignature("float_minInclusive004.xsd");
    }

    /**
     * Legacy test case: float_minInclusive004_1075.v
     */
    @Test
    @Tag("positive")
    public void float_minInclusive004_1075_document() throws Exception {
        validDocument("float_minInclusive004.xsd",
                "float_minInclusive004.xml", "float_mininclusive004_1075-float_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minInclusive004_1075_validationCheck() throws Exception {
        validationCheck("float_minInclusive004.xsd", "float_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1.1 and facet=maxExclusive and value=7.7) and
     * document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive005_1076() throws Exception {
        checkSignature("float_minInclusive005.xsd");
    }

    /**
     * Legacy test case: float_minInclusive005_1076.v
     */
    @Test
    @Tag("positive")
    public void float_minInclusive005_1076_document() throws Exception {
        validDocument("float_minInclusive005.xsd",
                "float_minInclusive005.xml", "float_mininclusive005_1076-float_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_minInclusive005_1076_validationCheck() throws Exception {
        validationCheck("float_minInclusive005.xsd", "float_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2} and document value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_pattern001_1061() throws Exception {
        checkSignature("float_pattern001.xsd");
    }

    /**
     * Legacy test case: float_pattern001_1061.v
     */
    @Test
    @Tag("positive")
    public void float_pattern001_1061_document() throws Exception {
        validDocument("float_pattern001.xsd", "float_pattern001.xml", "float_pattern001_1061-float_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void float_pattern001_1061_validationCheck() throws Exception {
        validationCheck("float_pattern001.xsd", "float_pattern001.xml");
    }
}
