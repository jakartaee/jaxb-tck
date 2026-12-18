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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.time;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/time/jaxb}.
 */
public class TimeTest extends MultiSchemaTestSupport {

    public TimeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.time");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=13:20:00-05:00 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_enumeration001_1148() throws Exception {
        checkSignature("time_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=13:20:00-05:00 and document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_enumeration002_1149() throws Exception {
        checkSignature("time_enumeration002.xsd");
    }

    /**
     * Legacy test case: time_enumeration002_1149.v
     */
    @Test
    @Tag("positive")
    public void time_enumeration002_1149_document() throws Exception {
        validDocument("time_enumeration002.xsd",
                "time_enumeration002.xml", "time_enumeration002_1149-time_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_enumeration002_1149_validationCheck() throws Exception {
        validationCheck("time_enumeration002.xsd", "time_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=13:20:00-05:00 13:20:00 01:50:40 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_enumeration003_1150() throws Exception {
        checkSignature("time_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=13:20:00-05:00 13:20:00 01:50:40 and document
     * value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_enumeration004_1151() throws Exception {
        checkSignature("time_enumeration004.xsd");
    }

    /**
     * Legacy test case: time_enumeration004_1151.v
     */
    @Test
    @Tag("positive")
    public void time_enumeration004_1151_document() throws Exception {
        validDocument("time_enumeration004.xsd",
                "time_enumeration004.xml", "time_enumeration004_1151-time_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_enumeration004_1151_validationCheck() throws Exception {
        validationCheck("time_enumeration004.xsd", "time_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=10:21:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxExclusive001_1155() throws Exception {
        checkSignature("time_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=10:21:00-05:00 and document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxExclusive002_1156() throws Exception {
        checkSignature("time_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=13:20:00-04:00 and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxExclusive003_1157() throws Exception {
        checkSignature("time_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: time_maxExclusive003_1157.v
     */
    @Test
    @Tag("positive")
    public void time_maxExclusive003_1157_document() throws Exception {
        validDocument("time_maxExclusive003.xsd",
                "time_maxExclusive003.xml", "time_maxexclusive003_1157-time_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_maxExclusive003_1157_validationCheck() throws Exception {
        validationCheck("time_maxExclusive003.xsd", "time_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=10:21:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxInclusive001_1152() throws Exception {
        checkSignature("time_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: time_maxInclusive001_1152.v
     */
    @Test
    @Tag("positive")
    public void time_maxInclusive001_1152_document() throws Exception {
        validDocument("time_maxInclusive001.xsd",
                "time_maxInclusive001.xml", "time_maxinclusive001_1152-time_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_maxInclusive001_1152_validationCheck() throws Exception {
        validationCheck("time_maxInclusive001.xsd", "time_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=10:21:00-05:00 and document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxInclusive002_1153() throws Exception {
        checkSignature("time_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=13:20:00-04:00 and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxInclusive003_1154() throws Exception {
        checkSignature("time_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: time_maxInclusive003_1154.v
     */
    @Test
    @Tag("positive")
    public void time_maxInclusive003_1154_document() throws Exception {
        validDocument("time_maxInclusive003.xsd",
                "time_maxInclusive003.xml", "time_maxinclusive003_1154-time_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_maxInclusive003_1154_validationCheck() throws Exception {
        validationCheck("time_maxInclusive003.xsd", "time_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=10:21:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive001_1164() throws Exception {
        checkSignature("time_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=13:20:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive002_1165() throws Exception {
        checkSignature("time_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=10:21:00-05:00 and document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive003_1166() throws Exception {
        checkSignature("time_minExclusive003.xsd");
    }

    /**
     * Legacy test case: time_minExclusive003_1166.v
     */
    @Test
    @Tag("positive")
    public void time_minExclusive003_1166_document() throws Exception {
        validDocument("time_minExclusive003.xsd",
                "time_minExclusive003.xml", "time_minexclusive003_1166-time_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minExclusive003_1166_validationCheck() throws Exception {
        validationCheck("time_minExclusive003.xsd", "time_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=10:21:00-05:00 and facet=maxInclusive and
     * value=13:20:00-04:00) and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive004_1167() throws Exception {
        checkSignature("time_minExclusive004.xsd");
    }

    /**
     * Legacy test case: time_minExclusive004_1167.v
     */
    @Test
    @Tag("positive")
    public void time_minExclusive004_1167_document() throws Exception {
        validDocument("time_minExclusive004.xsd",
                "time_minExclusive004.xml", "time_minexclusive004_1167-time_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minExclusive004_1167_validationCheck() throws Exception {
        validationCheck("time_minExclusive004.xsd", "time_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=10:21:00-05:00 and facet=maxExclusive and
     * value=13:20:00-04:00) and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive005_1168() throws Exception {
        checkSignature("time_minExclusive005.xsd");
    }

    /**
     * Legacy test case: time_minExclusive005_1168.v
     */
    @Test
    @Tag("positive")
    public void time_minExclusive005_1168_document() throws Exception {
        validDocument("time_minExclusive005.xsd",
                "time_minExclusive005.xml", "time_minexclusive005_1168-time_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minExclusive005_1168_validationCheck() throws Exception {
        validationCheck("time_minExclusive005.xsd", "time_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=10:21:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive001_1158() throws Exception {
        checkSignature("time_minInclusive001.xsd");
    }

    /**
     * Legacy test case: time_minInclusive001_1158.v
     */
    @Test
    @Tag("positive")
    public void time_minInclusive001_1158_document() throws Exception {
        validDocument("time_minInclusive001.xsd",
                "time_minInclusive001.xml", "time_mininclusive001_1158-time_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minInclusive001_1158_validationCheck() throws Exception {
        validationCheck("time_minInclusive001.xsd", "time_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=13:20:00-05:00 and document value=10:21:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive002_1159() throws Exception {
        checkSignature("time_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=10:21:00-05:00 and document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive003_1160() throws Exception {
        checkSignature("time_minInclusive003.xsd");
    }

    /**
     * Legacy test case: time_minInclusive003_1160.v
     */
    @Test
    @Tag("positive")
    public void time_minInclusive003_1160_document() throws Exception {
        validDocument("time_minInclusive003.xsd",
                "time_minInclusive003.xml", "time_mininclusive003_1160-time_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minInclusive003_1160_validationCheck() throws Exception {
        validationCheck("time_minInclusive003.xsd", "time_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=10:21:00-05:00 and facet=maxInclusive and
     * value=13:20:00-04:00) and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive004_1161() throws Exception {
        checkSignature("time_minInclusive004.xsd");
    }

    /**
     * Legacy test case: time_minInclusive004_1161.v
     */
    @Test
    @Tag("positive")
    public void time_minInclusive004_1161_document() throws Exception {
        validDocument("time_minInclusive004.xsd",
                "time_minInclusive004.xml", "time_mininclusive004_1161-time_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minInclusive004_1161_validationCheck() throws Exception {
        validationCheck("time_minInclusive004.xsd", "time_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=10:21:00-05:00 and facet=maxExclusive and
     * value=13:20:00-04:00) and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive005_1162() throws Exception {
        checkSignature("time_minInclusive005.xsd");
    }

    /**
     * Legacy test case: time_minInclusive005_1162.v
     */
    @Test
    @Tag("positive")
    public void time_minInclusive005_1162_document() throws Exception {
        validDocument("time_minInclusive005.xsd",
                "time_minInclusive005.xml", "time_mininclusive005_1162-time_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_minInclusive005_1162_validationCheck() throws Exception {
        validationCheck("time_minInclusive005.xsd", "time_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=10:21:00-05:00 and facet=maxInclusive and
     * value=13:20:00-04:00) and document value=13:20:00-03:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive006_1163() throws Exception {
        checkSignature("time_minInclusive006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{1,2}:[0-9]{2}:[0-9]{2}-[0-9]{2}:[0-9]{2} and
     * document value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_pattern001_1147() throws Exception {
        checkSignature("time_pattern001.xsd");
    }

    /**
     * Legacy test case: time_pattern001_1147.v
     */
    @Test
    @Tag("positive")
    public void time_pattern001_1147_document() throws Exception {
        validDocument("time_pattern001.xsd", "time_pattern001.xml", "time_pattern001_1147-time_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time_pattern001_1147_validationCheck() throws Exception {
        validationCheck("time_pattern001.xsd", "time_pattern001.xml");
    }
}
