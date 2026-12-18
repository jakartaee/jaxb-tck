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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.gYearMonth;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/gYearMonth/jaxb}.
 */
public class GYearMonthTest extends MultiSchemaTestSupport {

    public GYearMonthTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.gyearmonth");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2001-03 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_enumeration001_1191() throws Exception {
        checkSignature("gYearMonth_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2001-03 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_enumeration002_1192() throws Exception {
        checkSignature("gYearMonth_enumeration002.xsd");
    }

    /**
     * Legacy test case: gYearMonth_enumeration002_1192.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_enumeration002_1192_document() throws Exception {
        validDocument("gYearMonth_enumeration002.xsd",
                "gYearMonth_enumeration002.xml", "gyearmonth_enumeration002_1192-gYearMonth_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_enumeration002_1192_validationCheck() throws Exception {
        validationCheck("gYearMonth_enumeration002.xsd", "gYearMonth_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2001-03 2000-10 2001-12 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_enumeration003_1193() throws Exception {
        checkSignature("gYearMonth_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2001-03 2000-10 2001-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_enumeration004_1194() throws Exception {
        checkSignature("gYearMonth_enumeration004.xsd");
    }

    /**
     * Legacy test case: gYearMonth_enumeration004_1194.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_enumeration004_1194_document() throws Exception {
        validDocument("gYearMonth_enumeration004.xsd",
                "gYearMonth_enumeration004.xml", "gyearmonth_enumeration004_1194-gYearMonth_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_enumeration004_1194_validationCheck() throws Exception {
        validationCheck("gYearMonth_enumeration004.xsd", "gYearMonth_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2000-12 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxExclusive001_1198() throws Exception {
        checkSignature("gYearMonth_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2000-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxExclusive002_1199() throws Exception {
        checkSignature("gYearMonth_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2001-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxExclusive003_1200() throws Exception {
        checkSignature("gYearMonth_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: gYearMonth_maxExclusive003_1200.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_maxExclusive003_1200_document() throws Exception {
        validDocument("gYearMonth_maxExclusive003.xsd",
                "gYearMonth_maxExclusive003.xml", "gyearmonth_maxexclusive003_1200-gYearMonth_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_maxExclusive003_1200_validationCheck() throws Exception {
        validationCheck("gYearMonth_maxExclusive003.xsd", "gYearMonth_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2000-12 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxInclusive001_1195() throws Exception {
        checkSignature("gYearMonth_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: gYearMonth_maxInclusive001_1195.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_maxInclusive001_1195_document() throws Exception {
        validDocument("gYearMonth_maxInclusive001.xsd",
                "gYearMonth_maxInclusive001.xml", "gyearmonth_maxinclusive001_1195-gYearMonth_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_maxInclusive001_1195_validationCheck() throws Exception {
        validationCheck("gYearMonth_maxInclusive001.xsd", "gYearMonth_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2000-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxInclusive002_1196() throws Exception {
        checkSignature("gYearMonth_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2001-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxInclusive003_1197() throws Exception {
        checkSignature("gYearMonth_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: gYearMonth_maxInclusive003_1197.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_maxInclusive003_1197_document() throws Exception {
        validDocument("gYearMonth_maxInclusive003.xsd",
                "gYearMonth_maxInclusive003.xml", "gyearmonth_maxinclusive003_1197-gYearMonth_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_maxInclusive003_1197_validationCheck() throws Exception {
        validationCheck("gYearMonth_maxInclusive003.xsd", "gYearMonth_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2000-12 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive001_1206() throws Exception {
        checkSignature("gYearMonth_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2001-03 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive002_1207() throws Exception {
        checkSignature("gYearMonth_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2000-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive003_1208() throws Exception {
        checkSignature("gYearMonth_minExclusive003.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minExclusive003_1208.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minExclusive003_1208_document() throws Exception {
        validDocument("gYearMonth_minExclusive003.xsd",
                "gYearMonth_minExclusive003.xml", "gyearmonth_minexclusive003_1208-gYearMonth_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minExclusive003_1208_validationCheck() throws Exception {
        validationCheck("gYearMonth_minExclusive003.xsd", "gYearMonth_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=2000-12 and facet=maxInclusive and value=2001-12)
     * and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive004_1209() throws Exception {
        checkSignature("gYearMonth_minExclusive004.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minExclusive004_1209.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minExclusive004_1209_document() throws Exception {
        validDocument("gYearMonth_minExclusive004.xsd",
                "gYearMonth_minExclusive004.xml", "gyearmonth_minexclusive004_1209-gYearMonth_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minExclusive004_1209_validationCheck() throws Exception {
        validationCheck("gYearMonth_minExclusive004.xsd", "gYearMonth_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=2000-12 and facet=maxExclusive and value=2001-12)
     * and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive005_1210() throws Exception {
        checkSignature("gYearMonth_minExclusive005.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minExclusive005_1210.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minExclusive005_1210_document() throws Exception {
        validDocument("gYearMonth_minExclusive005.xsd",
                "gYearMonth_minExclusive005.xml", "gyearmonth_minexclusive005_1210-gYearMonth_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minExclusive005_1210_validationCheck() throws Exception {
        validationCheck("gYearMonth_minExclusive005.xsd", "gYearMonth_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2000-12 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive001_1201() throws Exception {
        checkSignature("gYearMonth_minInclusive001.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minInclusive001_1201.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minInclusive001_1201_document() throws Exception {
        validDocument("gYearMonth_minInclusive001.xsd",
                "gYearMonth_minInclusive001.xml", "gyearmonth_mininclusive001_1201-gYearMonth_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minInclusive001_1201_validationCheck() throws Exception {
        validationCheck("gYearMonth_minInclusive001.xsd", "gYearMonth_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2001-03 and document value=2000-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive002_1202() throws Exception {
        checkSignature("gYearMonth_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2000-12 and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive003_1203() throws Exception {
        checkSignature("gYearMonth_minInclusive003.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minInclusive003_1203.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minInclusive003_1203_document() throws Exception {
        validDocument("gYearMonth_minInclusive003.xsd",
                "gYearMonth_minInclusive003.xml", "gyearmonth_mininclusive003_1203-gYearMonth_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minInclusive003_1203_validationCheck() throws Exception {
        validationCheck("gYearMonth_minInclusive003.xsd", "gYearMonth_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=2000-12 and facet=maxInclusive and value=2001-12)
     * and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive004_1204() throws Exception {
        checkSignature("gYearMonth_minInclusive004.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minInclusive004_1204.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minInclusive004_1204_document() throws Exception {
        validDocument("gYearMonth_minInclusive004.xsd",
                "gYearMonth_minInclusive004.xml", "gyearmonth_mininclusive004_1204-gYearMonth_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minInclusive004_1204_validationCheck() throws Exception {
        validationCheck("gYearMonth_minInclusive004.xsd", "gYearMonth_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=2000-12 and facet=maxExclusive and value=2001-12)
     * and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive005_1205() throws Exception {
        checkSignature("gYearMonth_minInclusive005.xsd");
    }

    /**
     * Legacy test case: gYearMonth_minInclusive005_1205.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_minInclusive005_1205_document() throws Exception {
        validDocument("gYearMonth_minInclusive005.xsd",
                "gYearMonth_minInclusive005.xml", "gyearmonth_mininclusive005_1205-gYearMonth_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_minInclusive005_1205_validationCheck() throws Exception {
        validationCheck("gYearMonth_minInclusive005.xsd", "gYearMonth_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2} and document value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_pattern001_1190() throws Exception {
        checkSignature("gYearMonth_pattern001.xsd");
    }

    /**
     * Legacy test case: gYearMonth_pattern001_1190.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth_pattern001_1190_document() throws Exception {
        validDocument("gYearMonth_pattern001.xsd",
                "gYearMonth_pattern001.xml", "gyearmonth_pattern001_1190-gYearMonth_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth_pattern001_1190_validationCheck() throws Exception {
        validationCheck("gYearMonth_pattern001.xsd", "gYearMonth_pattern001.xml");
    }
}
