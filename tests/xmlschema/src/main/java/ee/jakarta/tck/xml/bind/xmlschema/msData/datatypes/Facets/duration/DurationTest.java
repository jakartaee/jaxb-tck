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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.duration;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/duration/jaxb}.
 */
public class DurationTest extends MultiSchemaTestSupport {

    public DurationTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.duration");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=P1347Y and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration001_1104() throws Exception {
        checkSignature("duration_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=P1347Y and document value=P1347Y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration002_1105() throws Exception {
        checkSignature("duration_enumeration002.xsd");
    }

    /**
     * Legacy test case: duration_enumeration002_1105.v
     */
    @Test
    @Tag("positive")
    public void duration_enumeration002_1105_document() throws Exception {
        validDocument("duration_enumeration002.xsd",
                "duration_enumeration002.xml", "duration_enumeration002_1105-duration_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_enumeration002_1105_validationCheck() throws Exception {
        validationCheck("duration_enumeration002.xsd", "duration_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=P1347Y P1347M P1Y2MT2H and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration003_1106() throws Exception {
        checkSignature("duration_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=P1347Y P1347M P1Y2MT2H and document value=P1347Y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration004_1107() throws Exception {
        checkSignature("duration_enumeration004.xsd");
    }

    /**
     * Legacy test case: duration_enumeration004_1107.v
     */
    @Test
    @Tag("positive")
    public void duration_enumeration004_1107_document() throws Exception {
        validDocument("duration_enumeration004.xsd",
                "duration_enumeration004.xml", "duration_enumeration004_1107-duration_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_enumeration004_1107_validationCheck() throws Exception {
        validationCheck("duration_enumeration004.xsd", "duration_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=P1Y1MT1H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxExclusive001_1111() throws Exception {
        checkSignature("duration_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=P1Y1MT1H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxExclusive002_1112() throws Exception {
        checkSignature("duration_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=P2Y3MT2H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxExclusive003_1113() throws Exception {
        checkSignature("duration_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: duration_maxExclusive003_1113.v
     */
    @Test
    @Tag("positive")
    public void duration_maxExclusive003_1113_document() throws Exception {
        validDocument("duration_maxExclusive003.xsd",
                "duration_maxExclusive003.xml", "duration_maxexclusive003_1113-duration_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_maxExclusive003_1113_validationCheck() throws Exception {
        validationCheck("duration_maxExclusive003.xsd", "duration_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=P1Y1MT1H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxInclusive001_1108() throws Exception {
        checkSignature("duration_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: duration_maxInclusive001_1108.v
     */
    @Test
    @Tag("positive")
    public void duration_maxInclusive001_1108_document() throws Exception {
        validDocument("duration_maxInclusive001.xsd",
                "duration_maxInclusive001.xml", "duration_maxinclusive001_1108-duration_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_maxInclusive001_1108_validationCheck() throws Exception {
        validationCheck("duration_maxInclusive001.xsd", "duration_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=P1Y1MT1H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxInclusive002_1109() throws Exception {
        checkSignature("duration_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=P2Y3MT2H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxInclusive003_1110() throws Exception {
        checkSignature("duration_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: duration_maxInclusive003_1110.v
     */
    @Test
    @Tag("positive")
    public void duration_maxInclusive003_1110_document() throws Exception {
        validDocument("duration_maxInclusive003.xsd",
                "duration_maxInclusive003.xml", "duration_maxinclusive003_1110-duration_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_maxInclusive003_1110_validationCheck() throws Exception {
        validationCheck("duration_maxInclusive003.xsd", "duration_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=P1Y1MT1H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive001_1119() throws Exception {
        checkSignature("duration_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=P1Y2MT2H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive002_1120() throws Exception {
        checkSignature("duration_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=P1Y1MT1H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive003_1121() throws Exception {
        checkSignature("duration_minExclusive003.xsd");
    }

    /**
     * Legacy test case: duration_minExclusive003_1121.v
     */
    @Test
    @Tag("positive")
    public void duration_minExclusive003_1121_document() throws Exception {
        validDocument("duration_minExclusive003.xsd",
                "duration_minExclusive003.xml", "duration_minexclusive003_1121-duration_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minExclusive003_1121_validationCheck() throws Exception {
        validationCheck("duration_minExclusive003.xsd", "duration_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=P1Y1MT1H and facet=maxInclusive and value=P2Y3MT2H)
     * and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive004_1122() throws Exception {
        checkSignature("duration_minExclusive004.xsd");
    }

    /**
     * Legacy test case: duration_minExclusive004_1122.v
     */
    @Test
    @Tag("positive")
    public void duration_minExclusive004_1122_document() throws Exception {
        validDocument("duration_minExclusive004.xsd",
                "duration_minExclusive004.xml", "duration_minexclusive004_1122-duration_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minExclusive004_1122_validationCheck() throws Exception {
        validationCheck("duration_minExclusive004.xsd", "duration_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=P1Y1MT1H and facet=maxExclusive and value=P2Y3MT2H)
     * and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive005_1123() throws Exception {
        checkSignature("duration_minExclusive005.xsd");
    }

    /**
     * Legacy test case: duration_minExclusive005_1123.v
     */
    @Test
    @Tag("positive")
    public void duration_minExclusive005_1123_document() throws Exception {
        validDocument("duration_minExclusive005.xsd",
                "duration_minExclusive005.xml", "duration_minexclusive005_1123-duration_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minExclusive005_1123_validationCheck() throws Exception {
        validationCheck("duration_minExclusive005.xsd", "duration_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=P1Y1MT1H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive001_1114() throws Exception {
        checkSignature("duration_minInclusive001.xsd");
    }

    /**
     * Legacy test case: duration_minInclusive001_1114.v
     */
    @Test
    @Tag("positive")
    public void duration_minInclusive001_1114_document() throws Exception {
        validDocument("duration_minInclusive001.xsd",
                "duration_minInclusive001.xml", "duration_mininclusive001_1114-duration_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minInclusive001_1114_validationCheck() throws Exception {
        validationCheck("duration_minInclusive001.xsd", "duration_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=P1Y2MT2H and document value=P1Y1MT1H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive002_1115() throws Exception {
        checkSignature("duration_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=P1Y1MT1H and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive003_1116() throws Exception {
        checkSignature("duration_minInclusive003.xsd");
    }

    /**
     * Legacy test case: duration_minInclusive003_1116.v
     */
    @Test
    @Tag("positive")
    public void duration_minInclusive003_1116_document() throws Exception {
        validDocument("duration_minInclusive003.xsd",
                "duration_minInclusive003.xml", "duration_mininclusive003_1116-duration_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minInclusive003_1116_validationCheck() throws Exception {
        validationCheck("duration_minInclusive003.xsd", "duration_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=P1Y1MT1H and facet=maxInclusive and value=P2Y3MT2H)
     * and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive004_1117() throws Exception {
        checkSignature("duration_minInclusive004.xsd");
    }

    /**
     * Legacy test case: duration_minInclusive004_1117.v
     */
    @Test
    @Tag("positive")
    public void duration_minInclusive004_1117_document() throws Exception {
        validDocument("duration_minInclusive004.xsd",
                "duration_minInclusive004.xml", "duration_mininclusive004_1117-duration_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minInclusive004_1117_validationCheck() throws Exception {
        validationCheck("duration_minInclusive004.xsd", "duration_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=P1Y1MT1H and facet=maxExclusive and value=P2Y3MT2H)
     * and document value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive005_1118() throws Exception {
        checkSignature("duration_minInclusive005.xsd");
    }

    /**
     * Legacy test case: duration_minInclusive005_1118.v
     */
    @Test
    @Tag("positive")
    public void duration_minInclusive005_1118_document() throws Exception {
        validDocument("duration_minInclusive005.xsd",
                "duration_minInclusive005.xml", "duration_mininclusive005_1118-duration_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_minInclusive005_1118_validationCheck() throws Exception {
        validationCheck("duration_minInclusive005.xsd", "duration_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=P\p{Nd}{1,4}Y\p{Nd}{1,2}MT\p{Nd}{1,2}H and document
     * value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_pattern001_1103() throws Exception {
        checkSignature("duration_pattern001.xsd");
    }

    /**
     * Legacy test case: duration_pattern001_1103.v
     */
    @Test
    @Tag("positive")
    public void duration_pattern001_1103_document() throws Exception {
        validDocument("duration_pattern001.xsd",
                "duration_pattern001.xml", "duration_pattern001_1103-duration_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void duration_pattern001_1103_validationCheck() throws Exception {
        validationCheck("duration_pattern001.xsd", "duration_pattern001.xml");
    }
}
