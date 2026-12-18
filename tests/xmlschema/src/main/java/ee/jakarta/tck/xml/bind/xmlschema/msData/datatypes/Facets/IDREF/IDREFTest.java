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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.IDREF;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/IDREF/jaxb}.
 */
public class IDREFTest extends MultiSchemaTestSupport {

    public IDREFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.idref");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_enumeration001_1533() throws Exception {
        checkSignature("IDREF_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_enumeration002_1534() throws Exception {
        checkSignature("IDREF_enumeration002.xsd");
    }

    /**
     * Legacy test case: IDREF_enumeration002_1534.v
     */
    @Test
    @Tag("positive")
    public void IDREF_enumeration002_1534_document() throws Exception {
        validDocument("IDREF_enumeration002.xsd",
                "IDREF_enumeration002.xml", "idref_enumeration002_1534-IDREF_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_enumeration002_1534_validationCheck() throws Exception {
        validationCheck("IDREF_enumeration002.xsd", "IDREF_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_enumeration003_1535() throws Exception {
        checkSignature("IDREF_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_enumeration004_1536() throws Exception {
        checkSignature("IDREF_enumeration004.xsd");
    }

    /**
     * Legacy test case: IDREF_enumeration004_1536.v
     */
    @Test
    @Tag("positive")
    public void IDREF_enumeration004_1536_document() throws Exception {
        validDocument("IDREF_enumeration004.xsd",
                "IDREF_enumeration004.xml", "idref_enumeration004_1536-IDREF_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_enumeration004_1536_validationCheck() throws Exception {
        validationCheck("IDREF_enumeration004.xsd", "IDREF_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_length001_1522() throws Exception {
        checkSignature("IDREF_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_length002_1523() throws Exception {
        checkSignature("IDREF_length002.xsd");
    }

    /**
     * Legacy test case: IDREF_length002_1523.v
     */
    @Test
    @Tag("positive")
    public void IDREF_length002_1523_document() throws Exception {
        validDocument("IDREF_length002.xsd", "IDREF_length002.xml", "idref_length002_1523-IDREF_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_length002_1523_validationCheck() throws Exception {
        validationCheck("IDREF_length002.xsd", "IDREF_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_length003_1524() throws Exception {
        checkSignature("IDREF_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_maxLength001_1529() throws Exception {
        checkSignature("IDREF_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_maxLength002_1530() throws Exception {
        checkSignature("IDREF_maxLength002.xsd");
    }

    /**
     * Legacy test case: IDREF_maxLength002_1530.v
     */
    @Test
    @Tag("positive")
    public void IDREF_maxLength002_1530_document() throws Exception {
        validDocument("IDREF_maxLength002.xsd",
                "IDREF_maxLength002.xml", "idref_maxlength002_1530-IDREF_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_maxLength002_1530_validationCheck() throws Exception {
        validationCheck("IDREF_maxLength002.xsd", "IDREF_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_maxLength003_1531() throws Exception {
        checkSignature("IDREF_maxLength003.xsd");
    }

    /**
     * Legacy test case: IDREF_maxLength003_1531.v
     */
    @Test
    @Tag("positive")
    public void IDREF_maxLength003_1531_document() throws Exception {
        validDocument("IDREF_maxLength003.xsd",
                "IDREF_maxLength003.xml", "idref_maxlength003_1531-IDREF_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_maxLength003_1531_validationCheck() throws Exception {
        validationCheck("IDREF_maxLength003.xsd", "IDREF_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength001_1525() throws Exception {
        checkSignature("IDREF_minLength001.xsd");
    }

    /**
     * Legacy test case: IDREF_minLength001_1525.v
     */
    @Test
    @Tag("positive")
    public void IDREF_minLength001_1525_document() throws Exception {
        validDocument("IDREF_minLength001.xsd",
                "IDREF_minLength001.xml", "idref_minlength001_1525-IDREF_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_minLength001_1525_validationCheck() throws Exception {
        validationCheck("IDREF_minLength001.xsd", "IDREF_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength002_1526() throws Exception {
        checkSignature("IDREF_minLength002.xsd");
    }

    /**
     * Legacy test case: IDREF_minLength002_1526.v
     */
    @Test
    @Tag("positive")
    public void IDREF_minLength002_1526_document() throws Exception {
        validDocument("IDREF_minLength002.xsd",
                "IDREF_minLength002.xml", "idref_minlength002_1526-IDREF_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_minLength002_1526_validationCheck() throws Exception {
        validationCheck("IDREF_minLength002.xsd", "IDREF_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength003_1527() throws Exception {
        checkSignature("IDREF_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength004_1528() throws Exception {
        checkSignature("IDREF_minLength004.xsd");
    }

    /**
     * Legacy test case: IDREF_minLength004_1528.v
     */
    @Test
    @Tag("positive")
    public void IDREF_minLength004_1528_document() throws Exception {
        validDocument("IDREF_minLength004.xsd",
                "IDREF_minLength004.xml", "idref_minlength004_1528-IDREF_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_minLength004_1528_validationCheck() throws Exception {
        validationCheck("IDREF_minLength004.xsd", "IDREF_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_pattern001_1532() throws Exception {
        checkSignature("IDREF_pattern001.xsd");
    }

    /**
     * Legacy test case: IDREF_pattern001_1532.v
     */
    @Test
    @Tag("positive")
    public void IDREF_pattern001_1532_document() throws Exception {
        validDocument("IDREF_pattern001.xsd", "IDREF_pattern001.xml", "idref_pattern001_1532-IDREF_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREF_pattern001_1532_validationCheck() throws Exception {
        validationCheck("IDREF_pattern001.xsd", "IDREF_pattern001.xml");
    }
}
