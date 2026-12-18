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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.gYear;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/gYear/jaxb}.
 */
public class GYearTest extends MultiSchemaTestSupport {

    public GYearTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.gyear");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2000 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_enumeration001_1212() throws Exception {
        checkSignature("gYear_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2000 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_enumeration002_1213() throws Exception {
        checkSignature("gYear_enumeration002.xsd");
    }

    /**
     * Legacy test case: gYear_enumeration002_1213.v
     */
    @Test
    @Tag("positive")
    public void gYear_enumeration002_1213_document() throws Exception {
        validDocument("gYear_enumeration002.xsd",
                "gYear_enumeration002.xml", "gyear_enumeration002_1213-gYear_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_enumeration002_1213_validationCheck() throws Exception {
        validationCheck("gYear_enumeration002.xsd", "gYear_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2000 1999 2038 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_enumeration003_1214() throws Exception {
        checkSignature("gYear_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2000 1999 2038 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_enumeration004_1215() throws Exception {
        checkSignature("gYear_enumeration004.xsd");
    }

    /**
     * Legacy test case: gYear_enumeration004_1215.v
     */
    @Test
    @Tag("positive")
    public void gYear_enumeration004_1215_document() throws Exception {
        validDocument("gYear_enumeration004.xsd",
                "gYear_enumeration004.xml", "gyear_enumeration004_1215-gYear_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_enumeration004_1215_validationCheck() throws Exception {
        validationCheck("gYear_enumeration004.xsd", "gYear_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1998 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxExclusive001_1219() throws Exception {
        checkSignature("gYear_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1998 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxExclusive002_1220() throws Exception {
        checkSignature("gYear_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2002 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxExclusive003_1221() throws Exception {
        checkSignature("gYear_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: gYear_maxExclusive003_1221.v
     */
    @Test
    @Tag("positive")
    public void gYear_maxExclusive003_1221_document() throws Exception {
        validDocument("gYear_maxExclusive003.xsd",
                "gYear_maxExclusive003.xml", "gyear_maxexclusive003_1221-gYear_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_maxExclusive003_1221_validationCheck() throws Exception {
        validationCheck("gYear_maxExclusive003.xsd", "gYear_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1998 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxInclusive001_1216() throws Exception {
        checkSignature("gYear_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: gYear_maxInclusive001_1216.v
     */
    @Test
    @Tag("positive")
    public void gYear_maxInclusive001_1216_document() throws Exception {
        validDocument("gYear_maxInclusive001.xsd",
                "gYear_maxInclusive001.xml", "gyear_maxinclusive001_1216-gYear_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_maxInclusive001_1216_validationCheck() throws Exception {
        validationCheck("gYear_maxInclusive001.xsd", "gYear_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1998 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxInclusive002_1217() throws Exception {
        checkSignature("gYear_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2002 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxInclusive003_1218() throws Exception {
        checkSignature("gYear_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: gYear_maxInclusive003_1218.v
     */
    @Test
    @Tag("positive")
    public void gYear_maxInclusive003_1218_document() throws Exception {
        validDocument("gYear_maxInclusive003.xsd",
                "gYear_maxInclusive003.xml", "gyear_maxinclusive003_1218-gYear_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_maxInclusive003_1218_validationCheck() throws Exception {
        validationCheck("gYear_maxInclusive003.xsd", "gYear_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1998 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive001_1227() throws Exception {
        checkSignature("gYear_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2000 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive002_1228() throws Exception {
        checkSignature("gYear_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1998 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive003_1229() throws Exception {
        checkSignature("gYear_minExclusive003.xsd");
    }

    /**
     * Legacy test case: gYear_minExclusive003_1229.v
     */
    @Test
    @Tag("positive")
    public void gYear_minExclusive003_1229_document() throws Exception {
        validDocument("gYear_minExclusive003.xsd",
                "gYear_minExclusive003.xml", "gyear_minexclusive003_1229-gYear_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minExclusive003_1229_validationCheck() throws Exception {
        validationCheck("gYear_minExclusive003.xsd", "gYear_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1998 and facet=maxInclusive and value=2002) and
     * document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive004_1230() throws Exception {
        checkSignature("gYear_minExclusive004.xsd");
    }

    /**
     * Legacy test case: gYear_minExclusive004_1230.v
     */
    @Test
    @Tag("positive")
    public void gYear_minExclusive004_1230_document() throws Exception {
        validDocument("gYear_minExclusive004.xsd",
                "gYear_minExclusive004.xml", "gyear_minexclusive004_1230-gYear_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minExclusive004_1230_validationCheck() throws Exception {
        validationCheck("gYear_minExclusive004.xsd", "gYear_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1998 and facet=maxExclusive and value=2002) and
     * document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive005_1231() throws Exception {
        checkSignature("gYear_minExclusive005.xsd");
    }

    /**
     * Legacy test case: gYear_minExclusive005_1231.v
     */
    @Test
    @Tag("positive")
    public void gYear_minExclusive005_1231_document() throws Exception {
        validDocument("gYear_minExclusive005.xsd",
                "gYear_minExclusive005.xml", "gyear_minexclusive005_1231-gYear_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minExclusive005_1231_validationCheck() throws Exception {
        validationCheck("gYear_minExclusive005.xsd", "gYear_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1998 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive001_1222() throws Exception {
        checkSignature("gYear_minInclusive001.xsd");
    }

    /**
     * Legacy test case: gYear_minInclusive001_1222.v
     */
    @Test
    @Tag("positive")
    public void gYear_minInclusive001_1222_document() throws Exception {
        validDocument("gYear_minInclusive001.xsd",
                "gYear_minInclusive001.xml", "gyear_mininclusive001_1222-gYear_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minInclusive001_1222_validationCheck() throws Exception {
        validationCheck("gYear_minInclusive001.xsd", "gYear_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2000 and document value=1998
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive002_1223() throws Exception {
        checkSignature("gYear_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1998 and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive003_1224() throws Exception {
        checkSignature("gYear_minInclusive003.xsd");
    }

    /**
     * Legacy test case: gYear_minInclusive003_1224.v
     */
    @Test
    @Tag("positive")
    public void gYear_minInclusive003_1224_document() throws Exception {
        validDocument("gYear_minInclusive003.xsd",
                "gYear_minInclusive003.xml", "gyear_mininclusive003_1224-gYear_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minInclusive003_1224_validationCheck() throws Exception {
        validationCheck("gYear_minInclusive003.xsd", "gYear_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1998 and facet=maxInclusive and value=2002) and
     * document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive004_1225() throws Exception {
        checkSignature("gYear_minInclusive004.xsd");
    }

    /**
     * Legacy test case: gYear_minInclusive004_1225.v
     */
    @Test
    @Tag("positive")
    public void gYear_minInclusive004_1225_document() throws Exception {
        validDocument("gYear_minInclusive004.xsd",
                "gYear_minInclusive004.xml", "gyear_mininclusive004_1225-gYear_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minInclusive004_1225_validationCheck() throws Exception {
        validationCheck("gYear_minInclusive004.xsd", "gYear_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1998 and facet=maxExclusive and value=2002) and
     * document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive005_1226() throws Exception {
        checkSignature("gYear_minInclusive005.xsd");
    }

    /**
     * Legacy test case: gYear_minInclusive005_1226.v
     */
    @Test
    @Tag("positive")
    public void gYear_minInclusive005_1226_document() throws Exception {
        validDocument("gYear_minInclusive005.xsd",
                "gYear_minInclusive005.xml", "gyear_mininclusive005_1226-gYear_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_minInclusive005_1226_validationCheck() throws Exception {
        validationCheck("gYear_minInclusive005.xsd", "gYear_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4} and document value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_pattern001_1211() throws Exception {
        checkSignature("gYear_pattern001.xsd");
    }

    /**
     * Legacy test case: gYear_pattern001_1211.v
     */
    @Test
    @Tag("positive")
    public void gYear_pattern001_1211_document() throws Exception {
        validDocument("gYear_pattern001.xsd", "gYear_pattern001.xml", "gyear_pattern001_1211-gYear_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear_pattern001_1211_validationCheck() throws Exception {
        validationCheck("gYear_pattern001.xsd", "gYear_pattern001.xml");
    }
}
