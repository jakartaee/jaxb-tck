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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.NMTOKENS;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/NMTOKENS/jaxb}.
 */
public class NMTOKENSTest extends MultiSchemaTestSupport {

    public NMTOKENSTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.nmtokens");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_enumeration001_1471() throws Exception {
        checkSignature("NMTOKENS_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_enumeration002_1472() throws Exception {
        checkSignature("NMTOKENS_enumeration002.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_enumeration002_1472.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_enumeration002_1472_document() throws Exception {
        validDocument("NMTOKENS_enumeration002.xsd",
                "NMTOKENS_enumeration002.xml", "nmtokens_enumeration002_1472-NMTOKENS_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_enumeration002_1472_validationCheck() throws Exception {
        validationCheck("NMTOKENS_enumeration002.xsd", "NMTOKENS_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_enumeration003_1473() throws Exception {
        checkSignature("NMTOKENS_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_enumeration004_1474() throws Exception {
        checkSignature("NMTOKENS_enumeration004.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_enumeration004_1474.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_enumeration004_1474_document() throws Exception {
        validDocument("NMTOKENS_enumeration004.xsd",
                "NMTOKENS_enumeration004.xml", "nmtokens_enumeration004_1474-NMTOKENS_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_enumeration004_1474_validationCheck() throws Exception {
        validationCheck("NMTOKENS_enumeration004.xsd", "NMTOKENS_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_length001_1461() throws Exception {
        checkSignature("NMTOKENS_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_length002_1462() throws Exception {
        checkSignature("NMTOKENS_length002.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_length002_1462.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_length002_1462_document() throws Exception {
        validDocument("NMTOKENS_length002.xsd",
                "NMTOKENS_length002.xml", "nmtokens_length002_1462-NMTOKENS_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_length002_1462_validationCheck() throws Exception {
        validationCheck("NMTOKENS_length002.xsd", "NMTOKENS_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_length003_1463() throws Exception {
        checkSignature("NMTOKENS_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_maxLength001_1468() {
        assertCompiles("NMTOKENS_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_maxLength002_1469() throws Exception {
        checkSignature("NMTOKENS_maxLength002.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_maxLength002_1469.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_maxLength002_1469_document() throws Exception {
        validDocument("NMTOKENS_maxLength002.xsd",
                "NMTOKENS_maxLength002.xml", "nmtokens_maxlength002_1469-NMTOKENS_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_maxLength002_1469_validationCheck() throws Exception {
        validationCheck("NMTOKENS_maxLength002.xsd", "NMTOKENS_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_maxLength003_1470() throws Exception {
        checkSignature("NMTOKENS_maxLength003.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_maxLength003_1470.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_maxLength003_1470_document() throws Exception {
        validDocument("NMTOKENS_maxLength003.xsd",
                "NMTOKENS_maxLength003.xml", "nmtokens_maxlength003_1470-NMTOKENS_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_maxLength003_1470_validationCheck() throws Exception {
        validationCheck("NMTOKENS_maxLength003.xsd", "NMTOKENS_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_minLength001_1464() {
        assertCompiles("NMTOKENS_minLength001.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_minLength001_1464.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_minLength001_1464_document() throws Exception {
        validDocument("NMTOKENS_minLength001.xsd", "NMTOKENS_minLength001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_minLength001_1464_validationCheck() throws Exception {
        validationCheck("NMTOKENS_minLength001.xsd", "NMTOKENS_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_minLength002_1465() throws Exception {
        checkSignature("NMTOKENS_minLength002.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_minLength002_1465.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_minLength002_1465_document() throws Exception {
        validDocument("NMTOKENS_minLength002.xsd",
                "NMTOKENS_minLength002.xml", "nmtokens_minlength002_1465-NMTOKENS_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_minLength002_1465_validationCheck() throws Exception {
        validationCheck("NMTOKENS_minLength002.xsd", "NMTOKENS_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_minLength003_1466() throws Exception {
        checkSignature("NMTOKENS_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_minLength004_1467() {
        assertCompiles("NMTOKENS_minLength004.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_minLength004_1467.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_minLength004_1467_document() throws Exception {
        validDocument("NMTOKENS_minLength004.xsd", "NMTOKENS_minLength004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_minLength004_1467_validationCheck() throws Exception {
        validationCheck("NMTOKENS_minLength004.xsd", "NMTOKENS_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD: NMTOKENS, IDREFS, and ENTITIES now allow the pattern facet
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_pattern001_1475() {
        assertCompiles("NMTOKENS_pattern001.xsd");
    }

    /**
     * Legacy test case: NMTOKENS_pattern001_1475.v
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_pattern001_1475_document() throws Exception {
        validDocument("NMTOKENS_pattern001.xsd",
                "NMTOKENS_pattern001.xml", "nmtokens_pattern001_1475-NMTOKENS_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKENS_pattern001_1475_validationCheck() throws Exception {
        validationCheck("NMTOKENS_pattern001.xsd", "NMTOKENS_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD: NMTOKENS, IDREFS, and ENTITIES now allow the pattern facet
     */
    @Test
    @Tag("positive")
    public void NMTOKENS_pattern002_1476() {
        assertCompiles("NMTOKENS_pattern001.xsd");
    }
}
