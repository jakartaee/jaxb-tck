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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.gDay;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/gDay/jaxb}.
 */
public class GDayTest extends MultiSchemaTestSupport {

    public GDayTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.gday");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- - -15 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_enumeration001_1254() throws Exception {
        checkSignature("gDay_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- - -15 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_enumeration002_1255() throws Exception {
        checkSignature("gDay_enumeration002.xsd");
    }

    /**
     * Legacy test case: gDay_enumeration002_1255.v
     */
    @Test
    @Tag("positive")
    public void gDay_enumeration002_1255_document() throws Exception {
        validDocument("gDay_enumeration002.xsd",
                "gDay_enumeration002.xml", "gday_enumeration002_1255-gDay_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_enumeration002_1255_validationCheck() throws Exception {
        validationCheck("gDay_enumeration002.xsd", "gDay_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- - -15 - - -01 - - -30 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_enumeration003_1256() throws Exception {
        checkSignature("gDay_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- - -15 - - -01 - - -30 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_enumeration004_1257() throws Exception {
        checkSignature("gDay_enumeration004.xsd");
    }

    /**
     * Legacy test case: gDay_enumeration004_1257.v
     */
    @Test
    @Tag("positive")
    public void gDay_enumeration004_1257_document() throws Exception {
        validDocument("gDay_enumeration004.xsd",
                "gDay_enumeration004.xml", "gday_enumeration004_1257-gDay_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_enumeration004_1257_validationCheck() throws Exception {
        validationCheck("gDay_enumeration004.xsd", "gDay_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- - -01 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxExclusive001_1261() throws Exception {
        checkSignature("gDay_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- - -01 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxExclusive002_1262() throws Exception {
        checkSignature("gDay_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- - -30 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxExclusive003_1263() throws Exception {
        checkSignature("gDay_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: gDay_maxExclusive003_1263.v
     */
    @Test
    @Tag("positive")
    public void gDay_maxExclusive003_1263_document() throws Exception {
        validDocument("gDay_maxExclusive003.xsd",
                "gDay_maxExclusive003.xml", "gday_maxexclusive003_1263-gDay_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_maxExclusive003_1263_validationCheck() throws Exception {
        validationCheck("gDay_maxExclusive003.xsd", "gDay_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- - -01 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxInclusive001_1258() throws Exception {
        checkSignature("gDay_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: gDay_maxInclusive001_1258.v
     */
    @Test
    @Tag("positive")
    public void gDay_maxInclusive001_1258_document() throws Exception {
        validDocument("gDay_maxInclusive001.xsd",
                "gDay_maxInclusive001.xml", "gday_maxinclusive001_1258-gDay_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_maxInclusive001_1258_validationCheck() throws Exception {
        validationCheck("gDay_maxInclusive001.xsd", "gDay_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- - -01 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxInclusive002_1259() throws Exception {
        checkSignature("gDay_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- - -30 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxInclusive003_1260() throws Exception {
        checkSignature("gDay_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: gDay_maxInclusive003_1260.v
     */
    @Test
    @Tag("positive")
    public void gDay_maxInclusive003_1260_document() throws Exception {
        validDocument("gDay_maxInclusive003.xsd",
                "gDay_maxInclusive003.xml", "gday_maxinclusive003_1260-gDay_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_maxInclusive003_1260_validationCheck() throws Exception {
        validationCheck("gDay_maxInclusive003.xsd", "gDay_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- - -01 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive001_1269() throws Exception {
        checkSignature("gDay_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- - -15 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive002_1270() throws Exception {
        checkSignature("gDay_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- - -01 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive003_1271() throws Exception {
        checkSignature("gDay_minExclusive003.xsd");
    }

    /**
     * Legacy test case: gDay_minExclusive003_1271.v
     */
    @Test
    @Tag("positive")
    public void gDay_minExclusive003_1271_document() throws Exception {
        validDocument("gDay_minExclusive003.xsd",
                "gDay_minExclusive003.xml", "gday_minexclusive003_1271-gDay_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minExclusive003_1271_validationCheck() throws Exception {
        validationCheck("gDay_minExclusive003.xsd", "gDay_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- - -01 and facet=maxInclusive and value=- - -30)
     * and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive004_1272() throws Exception {
        checkSignature("gDay_minExclusive004.xsd");
    }

    /**
     * Legacy test case: gDay_minExclusive004_1272.v
     */
    @Test
    @Tag("positive")
    public void gDay_minExclusive004_1272_document() throws Exception {
        validDocument("gDay_minExclusive004.xsd",
                "gDay_minExclusive004.xml", "gday_minexclusive004_1272-gDay_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minExclusive004_1272_validationCheck() throws Exception {
        validationCheck("gDay_minExclusive004.xsd", "gDay_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- - -01 and facet=maxExclusive and value=- - -30)
     * and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive005_1273() throws Exception {
        checkSignature("gDay_minExclusive005.xsd");
    }

    /**
     * Legacy test case: gDay_minExclusive005_1273.v
     */
    @Test
    @Tag("positive")
    public void gDay_minExclusive005_1273_document() throws Exception {
        validDocument("gDay_minExclusive005.xsd",
                "gDay_minExclusive005.xml", "gday_minexclusive005_1273-gDay_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minExclusive005_1273_validationCheck() throws Exception {
        validationCheck("gDay_minExclusive005.xsd", "gDay_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- - -01 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive001_1264() throws Exception {
        checkSignature("gDay_minInclusive001.xsd");
    }

    /**
     * Legacy test case: gDay_minInclusive001_1264.v
     */
    @Test
    @Tag("positive")
    public void gDay_minInclusive001_1264_document() throws Exception {
        validDocument("gDay_minInclusive001.xsd",
                "gDay_minInclusive001.xml", "gday_mininclusive001_1264-gDay_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minInclusive001_1264_validationCheck() throws Exception {
        validationCheck("gDay_minInclusive001.xsd", "gDay_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- - -15 and document value=- - -01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive002_1265() throws Exception {
        checkSignature("gDay_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- - -01 and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive003_1266() throws Exception {
        checkSignature("gDay_minInclusive003.xsd");
    }

    /**
     * Legacy test case: gDay_minInclusive003_1266.v
     */
    @Test
    @Tag("positive")
    public void gDay_minInclusive003_1266_document() throws Exception {
        validDocument("gDay_minInclusive003.xsd",
                "gDay_minInclusive003.xml", "gday_mininclusive003_1266-gDay_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minInclusive003_1266_validationCheck() throws Exception {
        validationCheck("gDay_minInclusive003.xsd", "gDay_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- - -01 and facet=maxInclusive and value=- - -30)
     * and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive004_1267() throws Exception {
        checkSignature("gDay_minInclusive004.xsd");
    }

    /**
     * Legacy test case: gDay_minInclusive004_1267.v
     */
    @Test
    @Tag("positive")
    public void gDay_minInclusive004_1267_document() throws Exception {
        validDocument("gDay_minInclusive004.xsd",
                "gDay_minInclusive004.xml", "gday_mininclusive004_1267-gDay_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minInclusive004_1267_validationCheck() throws Exception {
        validationCheck("gDay_minInclusive004.xsd", "gDay_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- - -01 and facet=maxExclusive and value=- - -30)
     * and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive005_1268() throws Exception {
        checkSignature("gDay_minInclusive005.xsd");
    }

    /**
     * Legacy test case: gDay_minInclusive005_1268.v
     */
    @Test
    @Tag("positive")
    public void gDay_minInclusive005_1268_document() throws Exception {
        validDocument("gDay_minInclusive005.xsd",
                "gDay_minInclusive005.xml", "gday_mininclusive005_1268-gDay_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_minInclusive005_1268_validationCheck() throws Exception {
        validationCheck("gDay_minInclusive005.xsd", "gDay_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- - -[0-9]{2} and document value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_pattern001_1253() throws Exception {
        checkSignature("gDay_pattern001.xsd");
    }

    /**
     * Legacy test case: gDay_pattern001_1253.v
     */
    @Test
    @Tag("positive")
    public void gDay_pattern001_1253_document() throws Exception {
        validDocument("gDay_pattern001.xsd", "gDay_pattern001.xml", "gday_pattern001_1253-gDay_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay_pattern001_1253_validationCheck() throws Exception {
        validationCheck("gDay_pattern001.xsd", "gDay_pattern001.xml");
    }
}
