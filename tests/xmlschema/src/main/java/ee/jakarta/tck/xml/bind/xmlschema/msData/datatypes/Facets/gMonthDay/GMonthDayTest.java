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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.gMonthDay;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/gMonthDay/jaxb}.
 */
public class GMonthDayTest extends MultiSchemaTestSupport {

    public GMonthDayTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.gmonthday");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -03-15 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_enumeration001_1233() throws Exception {
        checkSignature("gMonthDay_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -03-15 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_enumeration002_1234() throws Exception {
        checkSignature("gMonthDay_enumeration002.xsd");
    }

    /**
     * Legacy test case: gMonthDay_enumeration002_1234.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_enumeration002_1234_document() throws Exception {
        validDocument("gMonthDay_enumeration002.xsd",
                "gMonthDay_enumeration002.xml", "gmonthday_enumeration002_1234-gMonthDay_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_enumeration002_1234_validationCheck() throws Exception {
        validationCheck("gMonthDay_enumeration002.xsd", "gMonthDay_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -03-15 - -01-01 - -10-01 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_enumeration003_1235() throws Exception {
        checkSignature("gMonthDay_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -03-15 - -01-01 - -10-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_enumeration004_1236() throws Exception {
        checkSignature("gMonthDay_enumeration004.xsd");
    }

    /**
     * Legacy test case: gMonthDay_enumeration004_1236.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_enumeration004_1236_document() throws Exception {
        validDocument("gMonthDay_enumeration004.xsd",
                "gMonthDay_enumeration004.xml", "gmonthday_enumeration004_1236-gMonthDay_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_enumeration004_1236_validationCheck() throws Exception {
        validationCheck("gMonthDay_enumeration004.xsd", "gMonthDay_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -01-01 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxExclusive001_1240() throws Exception {
        checkSignature("gMonthDay_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -01-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxExclusive002_1241() throws Exception {
        checkSignature("gMonthDay_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -10-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxExclusive003_1242() throws Exception {
        checkSignature("gMonthDay_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: gMonthDay_maxExclusive003_1242.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_maxExclusive003_1242_document() throws Exception {
        validDocument("gMonthDay_maxExclusive003.xsd",
                "gMonthDay_maxExclusive003.xml", "gmonthday_maxexclusive003_1242-gMonthDay_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_maxExclusive003_1242_validationCheck() throws Exception {
        validationCheck("gMonthDay_maxExclusive003.xsd", "gMonthDay_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -01-01 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxInclusive001_1237() throws Exception {
        checkSignature("gMonthDay_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: gMonthDay_maxInclusive001_1237.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_maxInclusive001_1237_document() throws Exception {
        validDocument("gMonthDay_maxInclusive001.xsd",
                "gMonthDay_maxInclusive001.xml", "gmonthday_maxinclusive001_1237-gMonthDay_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_maxInclusive001_1237_validationCheck() throws Exception {
        validationCheck("gMonthDay_maxInclusive001.xsd", "gMonthDay_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -01-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxInclusive002_1238() throws Exception {
        checkSignature("gMonthDay_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -10-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxInclusive003_1239() throws Exception {
        checkSignature("gMonthDay_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: gMonthDay_maxInclusive003_1239.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_maxInclusive003_1239_document() throws Exception {
        validDocument("gMonthDay_maxInclusive003.xsd",
                "gMonthDay_maxInclusive003.xml", "gmonthday_maxinclusive003_1239-gMonthDay_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_maxInclusive003_1239_validationCheck() throws Exception {
        validationCheck("gMonthDay_maxInclusive003.xsd", "gMonthDay_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -01-01 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive001_1248() throws Exception {
        checkSignature("gMonthDay_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -03-15 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive002_1249() throws Exception {
        checkSignature("gMonthDay_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -01-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive003_1250() throws Exception {
        checkSignature("gMonthDay_minExclusive003.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minExclusive003_1250.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minExclusive003_1250_document() throws Exception {
        validDocument("gMonthDay_minExclusive003.xsd",
                "gMonthDay_minExclusive003.xml", "gmonthday_minexclusive003_1250-gMonthDay_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minExclusive003_1250_validationCheck() throws Exception {
        validationCheck("gMonthDay_minExclusive003.xsd", "gMonthDay_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- -01-01 and facet=maxInclusive and value=- -10-01)
     * and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive004_1251() throws Exception {
        checkSignature("gMonthDay_minExclusive004.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minExclusive004_1251.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minExclusive004_1251_document() throws Exception {
        validDocument("gMonthDay_minExclusive004.xsd",
                "gMonthDay_minExclusive004.xml", "gmonthday_minexclusive004_1251-gMonthDay_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minExclusive004_1251_validationCheck() throws Exception {
        validationCheck("gMonthDay_minExclusive004.xsd", "gMonthDay_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- -01-01 and facet=maxExclusive and value=- -10-01)
     * and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive005_1252() throws Exception {
        checkSignature("gMonthDay_minExclusive005.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minExclusive005_1252.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minExclusive005_1252_document() throws Exception {
        validDocument("gMonthDay_minExclusive005.xsd",
                "gMonthDay_minExclusive005.xml", "gmonthday_minexclusive005_1252-gMonthDay_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minExclusive005_1252_validationCheck() throws Exception {
        validationCheck("gMonthDay_minExclusive005.xsd", "gMonthDay_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -01-01 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive001_1243() throws Exception {
        checkSignature("gMonthDay_minInclusive001.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minInclusive001_1243.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minInclusive001_1243_document() throws Exception {
        validDocument("gMonthDay_minInclusive001.xsd",
                "gMonthDay_minInclusive001.xml", "gmonthday_mininclusive001_1243-gMonthDay_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minInclusive001_1243_validationCheck() throws Exception {
        validationCheck("gMonthDay_minInclusive001.xsd", "gMonthDay_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -03-15 and document value=- -01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive002_1244() throws Exception {
        checkSignature("gMonthDay_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -01-01 and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive003_1245() throws Exception {
        checkSignature("gMonthDay_minInclusive003.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minInclusive003_1245.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minInclusive003_1245_document() throws Exception {
        validDocument("gMonthDay_minInclusive003.xsd",
                "gMonthDay_minInclusive003.xml", "gmonthday_mininclusive003_1245-gMonthDay_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minInclusive003_1245_validationCheck() throws Exception {
        validationCheck("gMonthDay_minInclusive003.xsd", "gMonthDay_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- -01-01 and facet=maxInclusive and value=- -10-01)
     * and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive004_1246() throws Exception {
        checkSignature("gMonthDay_minInclusive004.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minInclusive004_1246.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minInclusive004_1246_document() throws Exception {
        validDocument("gMonthDay_minInclusive004.xsd",
                "gMonthDay_minInclusive004.xml", "gmonthday_mininclusive004_1246-gMonthDay_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minInclusive004_1246_validationCheck() throws Exception {
        validationCheck("gMonthDay_minInclusive004.xsd", "gMonthDay_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- -01-01 and facet=maxExclusive and value=- -10-01)
     * and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive005_1247() throws Exception {
        checkSignature("gMonthDay_minInclusive005.xsd");
    }

    /**
     * Legacy test case: gMonthDay_minInclusive005_1247.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_minInclusive005_1247_document() throws Exception {
        validDocument("gMonthDay_minInclusive005.xsd",
                "gMonthDay_minInclusive005.xml", "gmonthday_mininclusive005_1247-gMonthDay_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_minInclusive005_1247_validationCheck() throws Exception {
        validationCheck("gMonthDay_minInclusive005.xsd", "gMonthDay_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- -[0-9]{2}-[0-9]{2} and document value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_pattern001_1232() throws Exception {
        checkSignature("gMonthDay_pattern001.xsd");
    }

    /**
     * Legacy test case: gMonthDay_pattern001_1232.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay_pattern001_1232_document() throws Exception {
        validDocument("gMonthDay_pattern001.xsd",
                "gMonthDay_pattern001.xml", "gmonthday_pattern001_1232-gMonthDay_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay_pattern001_1232_validationCheck() throws Exception {
        validationCheck("gMonthDay_pattern001.xsd", "gMonthDay_pattern001.xml");
    }
}
