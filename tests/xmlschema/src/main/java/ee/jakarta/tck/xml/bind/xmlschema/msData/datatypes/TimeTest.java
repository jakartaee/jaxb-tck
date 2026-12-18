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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class TimeTest extends MultiSchemaTestSupport {

    public TimeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time001_2010() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31T13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time002_2011() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1985-04-12T10:30
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time003_2012() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time004_2013() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time004_2013.v
     */
    @Test
    @Tag("positive")
    public void time004_2013_document() throws Exception {
        validDocument("time.xsd", "time004.xml", "time004_2013-time004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time004_2013_validationCheck() throws Exception {
        validationCheck("time.xsd", "time004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00+05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time005_2014() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time005_2014.v
     */
    @Test
    @Tag("positive")
    public void time005_2014_document() throws Exception {
        validDocument("time.xsd", "time005.xml", "time005_2014-time005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time005_2014_validationCheck() throws Exception {
        validationCheck("time.xsd", "time005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time006_2015() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time006_2015.v
     */
    @Test
    @Tag("positive")
    public void time006_2015_document() throws Exception {
        validDocument("time.xsd", "time006.xml", "time006_2015-time006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time006_2015_validationCheck() throws Exception {
        validationCheck("time.xsd", "time006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00+05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time007_2016() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time007_2016.v
     */
    @Test
    @Tag("positive")
    public void time007_2016_document() throws Exception {
        validDocument("time.xsd", "time007.xml", "time007_2016-time007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time007_2016_validationCheck() throws Exception {
        validationCheck("time.xsd", "time007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00-05:59
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time008_2017() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time008_2017.v
     */
    @Test
    @Tag("positive")
    public void time008_2017_document() throws Exception {
        validDocument("time.xsd", "time008.xml", "time008_2017-time008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time008_2017_validationCheck() throws Exception {
        validationCheck("time.xsd", "time008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00+05:59
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time009_2018() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time009_2018.v
     */
    @Test
    @Tag("positive")
    public void time009_2018_document() throws Exception {
        validDocument("time.xsd", "time009.xml", "time009_2018-time009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time009_2018_validationCheck() throws Exception {
        validationCheck("time.xsd", "time009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00Z
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time011_2019() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time011_2019.v
     */
    @Test
    @Tag("positive")
    public void time011_2019_document() throws Exception {
        validDocument("time.xsd", "time011.xml", "time011_2019-time011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time011_2019_validationCheck() throws Exception {
        validationCheck("time.xsd", "time011.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time012_2020() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time012_2020.v
     */
    @Test
    @Tag("positive")
    public void time012_2020_document() throws Exception {
        validDocument("time.xsd", "time012.xml", "time012_2020-time012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time012_2020_validationCheck() throws Exception {
        validationCheck("time.xsd", "time012.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:00.34
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time013_2021() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * Legacy test case: time013_2021.v
     */
    @Test
    @Tag("positive")
    public void time013_2021_document() throws Exception {
        validDocument("time.xsd", "time013.xml", "time013_2021-time013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void time013_2021_validationCheck() throws Exception {
        validationCheck("time.xsd", "time013.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20.4:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time014_2022() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13.4:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time015_2023() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13:20:60
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time016_2024() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=13:60:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time017_2025() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=25:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time018_2026() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time019_2027() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=0:0:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time020_2028() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-13:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time021_2029() throws Exception {
        checkSignature("time.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=+13:20:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time022_2030() throws Exception {
        checkSignature("time.xsd");
    }
}
