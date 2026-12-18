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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.NMTOKEN;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/NMTOKEN/jaxb}.
 */
public class NMTOKENTest extends MultiSchemaTestSupport {

    public NMTOKENTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.nmtoken");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_enumeration001_1457() throws Exception {
        checkSignature("NMTOKEN_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_enumeration002_1458() throws Exception {
        checkSignature("NMTOKEN_enumeration002.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_enumeration002_1458.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_enumeration002_1458_document() throws Exception {
        validDocument("NMTOKEN_enumeration002.xsd",
                "NMTOKEN_enumeration002.xml", "nmtoken_enumeration002_1458-NMTOKEN_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_enumeration002_1458_validationCheck() throws Exception {
        validationCheck("NMTOKEN_enumeration002.xsd", "NMTOKEN_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_enumeration003_1459() throws Exception {
        checkSignature("NMTOKEN_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_enumeration004_1460() throws Exception {
        checkSignature("NMTOKEN_enumeration004.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_enumeration004_1460.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_enumeration004_1460_document() throws Exception {
        validDocument("NMTOKEN_enumeration004.xsd",
                "NMTOKEN_enumeration004.xml", "nmtoken_enumeration004_1460-NMTOKEN_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_enumeration004_1460_validationCheck() throws Exception {
        validationCheck("NMTOKEN_enumeration004.xsd", "NMTOKEN_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_length001_1446() throws Exception {
        checkSignature("NMTOKEN_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_length002_1447() throws Exception {
        checkSignature("NMTOKEN_length002.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_length002_1447.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_length002_1447_document() throws Exception {
        validDocument("NMTOKEN_length002.xsd", "NMTOKEN_length002.xml", "nmtoken_length002_1447-NMTOKEN_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_length002_1447_validationCheck() throws Exception {
        validationCheck("NMTOKEN_length002.xsd", "NMTOKEN_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_length003_1448() throws Exception {
        checkSignature("NMTOKEN_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_maxLength001_1453() throws Exception {
        checkSignature("NMTOKEN_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_maxLength002_1454() throws Exception {
        checkSignature("NMTOKEN_maxLength002.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_maxLength002_1454.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_maxLength002_1454_document() throws Exception {
        validDocument("NMTOKEN_maxLength002.xsd",
                "NMTOKEN_maxLength002.xml", "nmtoken_maxlength002_1454-NMTOKEN_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_maxLength002_1454_validationCheck() throws Exception {
        validationCheck("NMTOKEN_maxLength002.xsd", "NMTOKEN_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_maxLength003_1455() throws Exception {
        checkSignature("NMTOKEN_maxLength003.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_maxLength003_1455.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_maxLength003_1455_document() throws Exception {
        validDocument("NMTOKEN_maxLength003.xsd",
                "NMTOKEN_maxLength003.xml", "nmtoken_maxlength003_1455-NMTOKEN_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_maxLength003_1455_validationCheck() throws Exception {
        validationCheck("NMTOKEN_maxLength003.xsd", "NMTOKEN_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength001_1449() throws Exception {
        checkSignature("NMTOKEN_minLength001.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_minLength001_1449.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_minLength001_1449_document() throws Exception {
        validDocument("NMTOKEN_minLength001.xsd",
                "NMTOKEN_minLength001.xml", "nmtoken_minlength001_1449-NMTOKEN_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_minLength001_1449_validationCheck() throws Exception {
        validationCheck("NMTOKEN_minLength001.xsd", "NMTOKEN_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength002_1450() throws Exception {
        checkSignature("NMTOKEN_minLength002.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_minLength002_1450.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_minLength002_1450_document() throws Exception {
        validDocument("NMTOKEN_minLength002.xsd",
                "NMTOKEN_minLength002.xml", "nmtoken_minlength002_1450-NMTOKEN_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_minLength002_1450_validationCheck() throws Exception {
        validationCheck("NMTOKEN_minLength002.xsd", "NMTOKEN_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength003_1451() throws Exception {
        checkSignature("NMTOKEN_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength004_1452() throws Exception {
        checkSignature("NMTOKEN_minLength004.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_minLength004_1452.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_minLength004_1452_document() throws Exception {
        validDocument("NMTOKEN_minLength004.xsd",
                "NMTOKEN_minLength004.xml", "nmtoken_minlength004_1452-NMTOKEN_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_minLength004_1452_validationCheck() throws Exception {
        validationCheck("NMTOKEN_minLength004.xsd", "NMTOKEN_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_pattern001_1456() throws Exception {
        checkSignature("NMTOKEN_pattern001.xsd");
    }

    /**
     * Legacy test case: NMTOKEN_pattern001_1456.v
     */
    @Test
    @Tag("positive")
    public void NMTOKEN_pattern001_1456_document() throws Exception {
        validDocument("NMTOKEN_pattern001.xsd",
                "NMTOKEN_pattern001.xml", "nmtoken_pattern001_1456-NMTOKEN_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NMTOKEN_pattern001_1456_validationCheck() throws Exception {
        validationCheck("NMTOKEN_pattern001.xsd", "NMTOKEN_pattern001.xml");
    }
}
