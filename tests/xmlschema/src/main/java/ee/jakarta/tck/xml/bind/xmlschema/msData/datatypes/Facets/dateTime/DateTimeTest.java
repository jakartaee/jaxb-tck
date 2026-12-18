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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.dateTime;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/dateTime/jaxb}.
 */
public class DateTimeTest extends MultiSchemaTestSupport {

    public DateTimeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.datetime");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1985-04-12T10:30:00 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_enumeration001_1125() throws Exception {
        checkSignature("dateTime_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1985-04-12T10:30:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_enumeration002_1126() throws Exception {
        checkSignature("dateTime_enumeration002.xsd");
    }

    /**
     * Legacy test case: dateTime_enumeration002_1126.v
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration002_1126_document() throws Exception {
        validDocument("dateTime_enumeration002.xsd",
                "dateTime_enumeration002.xml", "datetime_enumeration002_1126-dateTime_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_enumeration002_1126_validationCheck() throws Exception {
        validationCheck("dateTime_enumeration002.xsd", "dateTime_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1985-04-12T10:30:00 1985-04-12T12:00:00
     * 1999-07-31T01:00:00 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_enumeration003_1127() throws Exception {
        checkSignature("dateTime_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1985-04-12T10:30:00 1985-04-12T12:00:00
     * 1999-07-31T01:00:00 and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_enumeration004_1128() throws Exception {
        checkSignature("dateTime_enumeration004.xsd");
    }

    /**
     * Legacy test case: dateTime_enumeration004_1128.v
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration004_1128_document() throws Exception {
        validDocument("dateTime_enumeration004.xsd",
                "dateTime_enumeration004.xml", "datetime_enumeration004_1128-dateTime_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_enumeration004_1128_validationCheck() throws Exception {
        validationCheck("dateTime_enumeration004.xsd", "dateTime_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD: XsdDateTime comparison of identical representations of the time zones(a)
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration005a_1129() {
        assertCompiles("dateTime_enumeration005.xsd");
    }

    /**
     * Legacy test case: dateTime_enumeration005a_1129.v
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration005a_1129_document() throws Exception {
        validDocument("dateTime_enumeration005.xsd",
                "dateTime_enumeration005a.xml", "datetime_enumeration005a_1129-dateTime_enumeration005a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_enumeration005a_1129_validationCheck() throws Exception {
        validationCheck("dateTime_enumeration005.xsd", "dateTime_enumeration005a.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD: XsdDateTime comparison of identical representations of the time zones(b)
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration005b_1130() {
        assertCompiles("dateTime_enumeration005.xsd");
    }

    /**
     * Legacy test case: dateTime_enumeration005b_1130.v
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration005b_1130_document() throws Exception {
        validDocument("dateTime_enumeration005.xsd",
                "dateTime_enumeration005b.xml", "datetime_enumeration005b_1130-dateTime_enumeration005b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_enumeration005b_1130_validationCheck() throws Exception {
        validationCheck("dateTime_enumeration005.xsd", "dateTime_enumeration005b.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1981-03-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxExclusive001_1134() throws Exception {
        checkSignature("dateTime_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1981-03-12T10:30:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxExclusive002_1135() throws Exception {
        checkSignature("dateTime_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1999-05-12T10:31:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxExclusive003_1136() throws Exception {
        checkSignature("dateTime_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: dateTime_maxExclusive003_1136.v
     */
    @Test
    @Tag("positive")
    public void dateTime_maxExclusive003_1136_document() throws Exception {
        validDocument("dateTime_maxExclusive003.xsd",
                "dateTime_maxExclusive003.xml", "datetime_maxexclusive003_1136-dateTime_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_maxExclusive003_1136_validationCheck() throws Exception {
        validationCheck("dateTime_maxExclusive003.xsd", "dateTime_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1981-03-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxInclusive001_1131() throws Exception {
        checkSignature("dateTime_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: dateTime_maxInclusive001_1131.v
     */
    @Test
    @Tag("positive")
    public void dateTime_maxInclusive001_1131_document() throws Exception {
        validDocument("dateTime_maxInclusive001.xsd",
                "dateTime_maxInclusive001.xml", "datetime_maxinclusive001_1131-dateTime_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_maxInclusive001_1131_validationCheck() throws Exception {
        validationCheck("dateTime_maxInclusive001.xsd", "dateTime_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1981-03-12T10:30:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxInclusive002_1132() throws Exception {
        checkSignature("dateTime_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1999-05-12T10:31:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxInclusive003_1133() throws Exception {
        checkSignature("dateTime_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: dateTime_maxInclusive003_1133.v
     */
    @Test
    @Tag("positive")
    public void dateTime_maxInclusive003_1133_document() throws Exception {
        validDocument("dateTime_maxInclusive003.xsd",
                "dateTime_maxInclusive003.xml", "datetime_maxinclusive003_1133-dateTime_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_maxInclusive003_1133_validationCheck() throws Exception {
        validationCheck("dateTime_maxInclusive003.xsd", "dateTime_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1981-03-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive001_1142() throws Exception {
        checkSignature("dateTime_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1985-04-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive002_1143() throws Exception {
        checkSignature("dateTime_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1981-03-12T10:30:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive003_1144() throws Exception {
        checkSignature("dateTime_minExclusive003.xsd");
    }

    /**
     * Legacy test case: dateTime_minExclusive003_1144.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minExclusive003_1144_document() throws Exception {
        validDocument("dateTime_minExclusive003.xsd",
                "dateTime_minExclusive003.xml", "datetime_minexclusive003_1144-dateTime_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minExclusive003_1144_validationCheck() throws Exception {
        validationCheck("dateTime_minExclusive003.xsd", "dateTime_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1981-03-12T10:30:00 and facet=maxInclusive and
     * value=1999-05-12T10:31:00) and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive004_1145() throws Exception {
        checkSignature("dateTime_minExclusive004.xsd");
    }

    /**
     * Legacy test case: dateTime_minExclusive004_1145.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minExclusive004_1145_document() throws Exception {
        validDocument("dateTime_minExclusive004.xsd",
                "dateTime_minExclusive004.xml", "datetime_minexclusive004_1145-dateTime_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minExclusive004_1145_validationCheck() throws Exception {
        validationCheck("dateTime_minExclusive004.xsd", "dateTime_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1981-03-12T10:30:00 and facet=maxExclusive and
     * value=1999-05-12T10:31:00) and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive005_1146() throws Exception {
        checkSignature("dateTime_minExclusive005.xsd");
    }

    /**
     * Legacy test case: dateTime_minExclusive005_1146.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minExclusive005_1146_document() throws Exception {
        validDocument("dateTime_minExclusive005.xsd",
                "dateTime_minExclusive005.xml", "datetime_minexclusive005_1146-dateTime_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minExclusive005_1146_validationCheck() throws Exception {
        validationCheck("dateTime_minExclusive005.xsd", "dateTime_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1981-03-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive001_1137() throws Exception {
        checkSignature("dateTime_minInclusive001.xsd");
    }

    /**
     * Legacy test case: dateTime_minInclusive001_1137.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minInclusive001_1137_document() throws Exception {
        validDocument("dateTime_minInclusive001.xsd",
                "dateTime_minInclusive001.xml", "datetime_mininclusive001_1137-dateTime_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minInclusive001_1137_validationCheck() throws Exception {
        validationCheck("dateTime_minInclusive001.xsd", "dateTime_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1985-04-12T10:30:00 and document
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive002_1138() throws Exception {
        checkSignature("dateTime_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1981-03-12T10:30:00 and document
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive003_1139() throws Exception {
        checkSignature("dateTime_minInclusive003.xsd");
    }

    /**
     * Legacy test case: dateTime_minInclusive003_1139.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minInclusive003_1139_document() throws Exception {
        validDocument("dateTime_minInclusive003.xsd",
                "dateTime_minInclusive003.xml", "datetime_mininclusive003_1139-dateTime_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minInclusive003_1139_validationCheck() throws Exception {
        validationCheck("dateTime_minInclusive003.xsd", "dateTime_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1981-03-12T10:30:00 and facet=maxInclusive and
     * value=1999-05-12T10:31:00) and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive004_1140() throws Exception {
        checkSignature("dateTime_minInclusive004.xsd");
    }

    /**
     * Legacy test case: dateTime_minInclusive004_1140.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minInclusive004_1140_document() throws Exception {
        validDocument("dateTime_minInclusive004.xsd",
                "dateTime_minInclusive004.xml", "datetime_mininclusive004_1140-dateTime_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minInclusive004_1140_validationCheck() throws Exception {
        validationCheck("dateTime_minInclusive004.xsd", "dateTime_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1981-03-12T10:30:00 and facet=maxExclusive and
     * value=1999-05-12T10:31:00) and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive005_1141() throws Exception {
        checkSignature("dateTime_minInclusive005.xsd");
    }

    /**
     * Legacy test case: dateTime_minInclusive005_1141.v
     */
    @Test
    @Tag("positive")
    public void dateTime_minInclusive005_1141_document() throws Exception {
        validDocument("dateTime_minInclusive005.xsd",
                "dateTime_minInclusive005.xml", "datetime_mininclusive005_1141-dateTime_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_minInclusive005_1141_validationCheck() throws Exception {
        validationCheck("dateTime_minInclusive005.xsd", "dateTime_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2}-[0-9]{2}T[0-9]{1,2}:[0-9]{2}:[0-9]{2}
     * and document value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_pattern001_1124() throws Exception {
        checkSignature("dateTime_pattern001.xsd");
    }

    /**
     * Legacy test case: dateTime_pattern001_1124.v
     */
    @Test
    @Tag("positive")
    public void dateTime_pattern001_1124_document() throws Exception {
        validDocument("dateTime_pattern001.xsd",
                "dateTime_pattern001.xml", "datetime_pattern001_1124-dateTime_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dateTime_pattern001_1124_validationCheck() throws Exception {
        validationCheck("dateTime_pattern001.xsd", "dateTime_pattern001.xml");
    }
}
