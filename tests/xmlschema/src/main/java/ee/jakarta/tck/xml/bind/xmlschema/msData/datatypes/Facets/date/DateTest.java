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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.date;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/date/jaxb}.
 */
public class DateTest extends MultiSchemaTestSupport {

    public DateTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.date");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1999-05-31 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_enumeration001_1170() throws Exception {
        checkSignature("date_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1999-05-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_enumeration002_1171() throws Exception {
        checkSignature("date_enumeration002.xsd");
    }

    /**
     * Legacy test case: date_enumeration002_1171.v
     */
    @Test
    @Tag("positive")
    public void date_enumeration002_1171_document() throws Exception {
        validDocument("date_enumeration002.xsd",
                "date_enumeration002.xml", "date_enumeration002_1171-date_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_enumeration002_1171_validationCheck() throws Exception {
        validationCheck("date_enumeration002.xsd", "date_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1999-05-31 1999-07-31 2000-03-10 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_enumeration003_1172() throws Exception {
        checkSignature("date_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1999-05-31 1999-07-31 2000-03-10 and document
     * value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_enumeration004_1173() throws Exception {
        checkSignature("date_enumeration004.xsd");
    }

    /**
     * Legacy test case: date_enumeration004_1173.v
     */
    @Test
    @Tag("positive")
    public void date_enumeration004_1173_document() throws Exception {
        validDocument("date_enumeration004.xsd",
                "date_enumeration004.xml", "date_enumeration004_1173-date_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_enumeration004_1173_validationCheck() throws Exception {
        validationCheck("date_enumeration004.xsd", "date_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1999-01-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxExclusive001_1177() throws Exception {
        checkSignature("date_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1999-01-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxExclusive002_1178() throws Exception {
        checkSignature("date_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2000-05-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxExclusive003_1179() throws Exception {
        checkSignature("date_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: date_maxExclusive003_1179.v
     */
    @Test
    @Tag("positive")
    public void date_maxExclusive003_1179_document() throws Exception {
        validDocument("date_maxExclusive003.xsd",
                "date_maxExclusive003.xml", "date_maxexclusive003_1179-date_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_maxExclusive003_1179_validationCheck() throws Exception {
        validationCheck("date_maxExclusive003.xsd", "date_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1999-01-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxInclusive001_1174() throws Exception {
        checkSignature("date_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: date_maxInclusive001_1174.v
     */
    @Test
    @Tag("positive")
    public void date_maxInclusive001_1174_document() throws Exception {
        validDocument("date_maxInclusive001.xsd",
                "date_maxInclusive001.xml", "date_maxinclusive001_1174-date_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_maxInclusive001_1174_validationCheck() throws Exception {
        validationCheck("date_maxInclusive001.xsd", "date_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1999-01-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxInclusive002_1175() throws Exception {
        checkSignature("date_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2000-05-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxInclusive003_1176() throws Exception {
        checkSignature("date_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: date_maxInclusive003_1176.v
     */
    @Test
    @Tag("positive")
    public void date_maxInclusive003_1176_document() throws Exception {
        validDocument("date_maxInclusive003.xsd",
                "date_maxInclusive003.xml", "date_maxinclusive003_1176-date_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_maxInclusive003_1176_validationCheck() throws Exception {
        validationCheck("date_maxInclusive003.xsd", "date_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1999-01-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive001_1185() throws Exception {
        checkSignature("date_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1999-05-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive002_1186() throws Exception {
        checkSignature("date_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1999-01-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive003_1187() throws Exception {
        checkSignature("date_minExclusive003.xsd");
    }

    /**
     * Legacy test case: date_minExclusive003_1187.v
     */
    @Test
    @Tag("positive")
    public void date_minExclusive003_1187_document() throws Exception {
        validDocument("date_minExclusive003.xsd",
                "date_minExclusive003.xml", "date_minexclusive003_1187-date_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minExclusive003_1187_validationCheck() throws Exception {
        validationCheck("date_minExclusive003.xsd", "date_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1999-01-31 and facet=maxInclusive and
     * value=2000-05-31) and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive004_1188() throws Exception {
        checkSignature("date_minExclusive004.xsd");
    }

    /**
     * Legacy test case: date_minExclusive004_1188.v
     */
    @Test
    @Tag("positive")
    public void date_minExclusive004_1188_document() throws Exception {
        validDocument("date_minExclusive004.xsd",
                "date_minExclusive004.xml", "date_minexclusive004_1188-date_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minExclusive004_1188_validationCheck() throws Exception {
        validationCheck("date_minExclusive004.xsd", "date_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1999-01-31 and facet=maxExclusive and
     * value=2000-05-31) and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive005_1189() throws Exception {
        checkSignature("date_minExclusive005.xsd");
    }

    /**
     * Legacy test case: date_minExclusive005_1189.v
     */
    @Test
    @Tag("positive")
    public void date_minExclusive005_1189_document() throws Exception {
        validDocument("date_minExclusive005.xsd",
                "date_minExclusive005.xml", "date_minexclusive005_1189-date_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minExclusive005_1189_validationCheck() throws Exception {
        validationCheck("date_minExclusive005.xsd", "date_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1999-01-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive001_1180() throws Exception {
        checkSignature("date_minInclusive001.xsd");
    }

    /**
     * Legacy test case: date_minInclusive001_1180.v
     */
    @Test
    @Tag("positive")
    public void date_minInclusive001_1180_document() throws Exception {
        validDocument("date_minInclusive001.xsd",
                "date_minInclusive001.xml", "date_mininclusive001_1180-date_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minInclusive001_1180_validationCheck() throws Exception {
        validationCheck("date_minInclusive001.xsd", "date_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1999-05-31 and document value=1999-01-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive002_1181() throws Exception {
        checkSignature("date_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1999-01-31 and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive003_1182() throws Exception {
        checkSignature("date_minInclusive003.xsd");
    }

    /**
     * Legacy test case: date_minInclusive003_1182.v
     */
    @Test
    @Tag("positive")
    public void date_minInclusive003_1182_document() throws Exception {
        validDocument("date_minInclusive003.xsd",
                "date_minInclusive003.xml", "date_mininclusive003_1182-date_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minInclusive003_1182_validationCheck() throws Exception {
        validationCheck("date_minInclusive003.xsd", "date_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1999-01-31 and facet=maxInclusive and
     * value=2000-05-31) and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive004_1183() throws Exception {
        checkSignature("date_minInclusive004.xsd");
    }

    /**
     * Legacy test case: date_minInclusive004_1183.v
     */
    @Test
    @Tag("positive")
    public void date_minInclusive004_1183_document() throws Exception {
        validDocument("date_minInclusive004.xsd",
                "date_minInclusive004.xml", "date_mininclusive004_1183-date_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minInclusive004_1183_validationCheck() throws Exception {
        validationCheck("date_minInclusive004.xsd", "date_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1999-01-31 and facet=maxExclusive and
     * value=2000-05-31) and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive005_1184() throws Exception {
        checkSignature("date_minInclusive005.xsd");
    }

    /**
     * Legacy test case: date_minInclusive005_1184.v
     */
    @Test
    @Tag("positive")
    public void date_minInclusive005_1184_document() throws Exception {
        validDocument("date_minInclusive005.xsd",
                "date_minInclusive005.xml", "date_mininclusive005_1184-date_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_minInclusive005_1184_validationCheck() throws Exception {
        validationCheck("date_minInclusive005.xsd", "date_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2}-[0-9]{2} and document value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_pattern001_1169() throws Exception {
        checkSignature("date_pattern001.xsd");
    }

    /**
     * Legacy test case: date_pattern001_1169.v
     */
    @Test
    @Tag("positive")
    public void date_pattern001_1169_document() throws Exception {
        validDocument("date_pattern001.xsd", "date_pattern001.xml", "date_pattern001_1169-date_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date_pattern001_1169_validationCheck() throws Exception {
        validationCheck("date_pattern001.xsd", "date_pattern001.xml");
    }
}
