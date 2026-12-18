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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.gMonth;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/gMonth/jaxb}.
 */
public class GMonthTest extends MultiSchemaTestSupport {

    public GMonthTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.gmonth");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -10- - and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_enumeration001_1275() throws Exception {
        checkSignature("gMonth_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -10- - and document value=- -10- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_enumeration002_1276() throws Exception {
        checkSignature("gMonth_enumeration002.xsd");
    }

    /**
     * Legacy test case: gMonth_enumeration002_1276.v
     */
    @Test
    @Tag("positive")
    public void gMonth_enumeration002_1276_document() throws Exception {
        validDocument("gMonth_enumeration002.xsd",
                "gMonth_enumeration002.xml", "gmonth_enumeration002_1276-gMonth_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_enumeration002_1276_validationCheck() throws Exception {
        validationCheck("gMonth_enumeration002.xsd", "gMonth_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -10- - - -01- - - -11- - and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_enumeration003_1277() throws Exception {
        checkSignature("gMonth_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -10- - - -01- - - -11- - and document value=- -10- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_enumeration004_1278() throws Exception {
        checkSignature("gMonth_enumeration004.xsd");
    }

    /**
     * Legacy test case: gMonth_enumeration004_1278.v
     */
    @Test
    @Tag("positive")
    public void gMonth_enumeration004_1278_document() throws Exception {
        validDocument("gMonth_enumeration004.xsd",
                "gMonth_enumeration004.xml", "gmonth_enumeration004_1278-gMonth_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_enumeration004_1278_validationCheck() throws Exception {
        validationCheck("gMonth_enumeration004.xsd", "gMonth_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -01- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxExclusive001_1282() throws Exception {
        checkSignature("gMonth_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -01- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxExclusive002_1283() throws Exception {
        checkSignature("gMonth_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -10- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxExclusive003_1284() throws Exception {
        checkSignature("gMonth_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: gMonth_maxExclusive003_1284.v
     */
    @Test
    @Tag("positive")
    public void gMonth_maxExclusive003_1284_document() throws Exception {
        validDocument("gMonth_maxExclusive003.xsd",
                "gMonth_maxExclusive003.xml", "gmonth_maxexclusive003_1284-gMonth_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_maxExclusive003_1284_validationCheck() throws Exception {
        validationCheck("gMonth_maxExclusive003.xsd", "gMonth_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -01- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxInclusive001_1279() throws Exception {
        checkSignature("gMonth_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: gMonth_maxInclusive001_1279.v
     */
    @Test
    @Tag("positive")
    public void gMonth_maxInclusive001_1279_document() throws Exception {
        validDocument("gMonth_maxInclusive001.xsd",
                "gMonth_maxInclusive001.xml", "gmonth_maxinclusive001_1279-gMonth_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_maxInclusive001_1279_validationCheck() throws Exception {
        validationCheck("gMonth_maxInclusive001.xsd", "gMonth_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -01- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxInclusive002_1280() throws Exception {
        checkSignature("gMonth_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -10- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxInclusive003_1281() throws Exception {
        checkSignature("gMonth_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: gMonth_maxInclusive003_1281.v
     */
    @Test
    @Tag("positive")
    public void gMonth_maxInclusive003_1281_document() throws Exception {
        validDocument("gMonth_maxInclusive003.xsd",
                "gMonth_maxInclusive003.xml", "gmonth_maxinclusive003_1281-gMonth_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_maxInclusive003_1281_validationCheck() throws Exception {
        validationCheck("gMonth_maxInclusive003.xsd", "gMonth_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -01- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive001_1290() throws Exception {
        checkSignature("gMonth_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -03- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive002_1291() throws Exception {
        checkSignature("gMonth_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -01- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive003_1292() throws Exception {
        checkSignature("gMonth_minExclusive003.xsd");
    }

    /**
     * Legacy test case: gMonth_minExclusive003_1292.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minExclusive003_1292_document() throws Exception {
        validDocument("gMonth_minExclusive003.xsd",
                "gMonth_minExclusive003.xml", "gmonth_minexclusive003_1292-gMonth_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minExclusive003_1292_validationCheck() throws Exception {
        validationCheck("gMonth_minExclusive003.xsd", "gMonth_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- -01- - and facet=maxInclusive and value=- -10- -)
     * and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive004_1293() throws Exception {
        checkSignature("gMonth_minExclusive004.xsd");
    }

    /**
     * Legacy test case: gMonth_minExclusive004_1293.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minExclusive004_1293_document() throws Exception {
        validDocument("gMonth_minExclusive004.xsd",
                "gMonth_minExclusive004.xml", "gmonth_minexclusive004_1293-gMonth_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minExclusive004_1293_validationCheck() throws Exception {
        validationCheck("gMonth_minExclusive004.xsd", "gMonth_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=- -01- - and facet=maxExclusive and value=- -10- -)
     * and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive005_1294() throws Exception {
        checkSignature("gMonth_minExclusive005.xsd");
    }

    /**
     * Legacy test case: gMonth_minExclusive005_1294.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minExclusive005_1294_document() throws Exception {
        validDocument("gMonth_minExclusive005.xsd",
                "gMonth_minExclusive005.xml", "gmonth_minexclusive005_1294-gMonth_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minExclusive005_1294_validationCheck() throws Exception {
        validationCheck("gMonth_minExclusive005.xsd", "gMonth_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -01- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive001_1285() throws Exception {
        checkSignature("gMonth_minInclusive001.xsd");
    }

    /**
     * Legacy test case: gMonth_minInclusive001_1285.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minInclusive001_1285_document() throws Exception {
        validDocument("gMonth_minInclusive001.xsd",
                "gMonth_minInclusive001.xml", "gmonth_mininclusive001_1285-gMonth_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minInclusive001_1285_validationCheck() throws Exception {
        validationCheck("gMonth_minInclusive001.xsd", "gMonth_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -03- - and document value=- -01- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive002_1286() throws Exception {
        checkSignature("gMonth_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -01- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive003_1287() throws Exception {
        checkSignature("gMonth_minInclusive003.xsd");
    }

    /**
     * Legacy test case: gMonth_minInclusive003_1287.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minInclusive003_1287_document() throws Exception {
        validDocument("gMonth_minInclusive003.xsd",
                "gMonth_minInclusive003.xml", "gmonth_mininclusive003_1287-gMonth_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minInclusive003_1287_validationCheck() throws Exception {
        validationCheck("gMonth_minInclusive003.xsd", "gMonth_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- -01- - and facet=maxInclusive and value=- -10- -)
     * and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive004_1288() throws Exception {
        checkSignature("gMonth_minInclusive004.xsd");
    }

    /**
     * Legacy test case: gMonth_minInclusive004_1288.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minInclusive004_1288_document() throws Exception {
        validDocument("gMonth_minInclusive004.xsd",
                "gMonth_minInclusive004.xml", "gmonth_mininclusive004_1288-gMonth_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minInclusive004_1288_validationCheck() throws Exception {
        validationCheck("gMonth_minInclusive004.xsd", "gMonth_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=- -01- - and facet=maxExclusive and value=- -10- -)
     * and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive005_1289() throws Exception {
        checkSignature("gMonth_minInclusive005.xsd");
    }

    /**
     * Legacy test case: gMonth_minInclusive005_1289.v
     */
    @Test
    @Tag("positive")
    public void gMonth_minInclusive005_1289_document() throws Exception {
        validDocument("gMonth_minInclusive005.xsd",
                "gMonth_minInclusive005.xml", "gmonth_mininclusive005_1289-gMonth_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_minInclusive005_1289_validationCheck() throws Exception {
        validationCheck("gMonth_minInclusive005.xsd", "gMonth_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- -[0-9]{2}- - and document value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_pattern001_1274() throws Exception {
        checkSignature("gMonth_pattern001.xsd");
    }

    /**
     * Legacy test case: gMonth_pattern001_1274.v
     */
    @Test
    @Tag("positive")
    public void gMonth_pattern001_1274_document() throws Exception {
        validDocument("gMonth_pattern001.xsd", "gMonth_pattern001.xml", "gmonth_pattern001_1274-gMonth_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth_pattern001_1274_validationCheck() throws Exception {
        validationCheck("gMonth_pattern001.xsd", "gMonth_pattern001.xml");
    }
}
