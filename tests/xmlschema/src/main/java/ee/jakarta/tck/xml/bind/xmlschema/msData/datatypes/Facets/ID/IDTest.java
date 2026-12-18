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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.ID;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/ID/jaxb}.
 */
public class IDTest extends MultiSchemaTestSupport {

    public IDTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.id");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_enumeration001_1518() throws Exception {
        checkSignature("ID_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_enumeration002_1519() throws Exception {
        checkSignature("ID_enumeration002.xsd");
    }

    /**
     * Legacy test case: ID_enumeration002_1519.v
     */
    @Test
    @Tag("positive")
    public void ID_enumeration002_1519_document() throws Exception {
        validDocument("ID_enumeration002.xsd", "ID_enumeration002.xml", "id_enumeration002_1519-ID_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_enumeration002_1519_validationCheck() throws Exception {
        validationCheck("ID_enumeration002.xsd", "ID_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_enumeration003_1520() throws Exception {
        checkSignature("ID_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_enumeration004_1521() throws Exception {
        checkSignature("ID_enumeration004.xsd");
    }

    /**
     * Legacy test case: ID_enumeration004_1521.v
     */
    @Test
    @Tag("positive")
    public void ID_enumeration004_1521_document() throws Exception {
        validDocument("ID_enumeration004.xsd", "ID_enumeration004.xml", "id_enumeration004_1521-ID_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_enumeration004_1521_validationCheck() throws Exception {
        validationCheck("ID_enumeration004.xsd", "ID_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_length001_1507() throws Exception {
        checkSignature("ID_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_length002_1508() throws Exception {
        checkSignature("ID_length002.xsd");
    }

    /**
     * Legacy test case: ID_length002_1508.v
     */
    @Test
    @Tag("positive")
    public void ID_length002_1508_document() throws Exception {
        validDocument("ID_length002.xsd", "ID_length002.xml", "id_length002_1508-ID_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_length002_1508_validationCheck() throws Exception {
        validationCheck("ID_length002.xsd", "ID_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_length003_1509() throws Exception {
        checkSignature("ID_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_maxLength001_1514() throws Exception {
        checkSignature("ID_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_maxLength002_1515() throws Exception {
        checkSignature("ID_maxLength002.xsd");
    }

    /**
     * Legacy test case: ID_maxLength002_1515.v
     */
    @Test
    @Tag("positive")
    public void ID_maxLength002_1515_document() throws Exception {
        validDocument("ID_maxLength002.xsd", "ID_maxLength002.xml", "id_maxlength002_1515-ID_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_maxLength002_1515_validationCheck() throws Exception {
        validationCheck("ID_maxLength002.xsd", "ID_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_maxLength003_1516() throws Exception {
        checkSignature("ID_maxLength003.xsd");
    }

    /**
     * Legacy test case: ID_maxLength003_1516.v
     */
    @Test
    @Tag("positive")
    public void ID_maxLength003_1516_document() throws Exception {
        validDocument("ID_maxLength003.xsd", "ID_maxLength003.xml", "id_maxlength003_1516-ID_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_maxLength003_1516_validationCheck() throws Exception {
        validationCheck("ID_maxLength003.xsd", "ID_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength001_1510() throws Exception {
        checkSignature("ID_minLength001.xsd");
    }

    /**
     * Legacy test case: ID_minLength001_1510.v
     */
    @Test
    @Tag("positive")
    public void ID_minLength001_1510_document() throws Exception {
        validDocument("ID_minLength001.xsd", "ID_minLength001.xml", "id_minlength001_1510-ID_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_minLength001_1510_validationCheck() throws Exception {
        validationCheck("ID_minLength001.xsd", "ID_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength002_1511() throws Exception {
        checkSignature("ID_minLength002.xsd");
    }

    /**
     * Legacy test case: ID_minLength002_1511.v
     */
    @Test
    @Tag("positive")
    public void ID_minLength002_1511_document() throws Exception {
        validDocument("ID_minLength002.xsd", "ID_minLength002.xml", "id_minlength002_1511-ID_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_minLength002_1511_validationCheck() throws Exception {
        validationCheck("ID_minLength002.xsd", "ID_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength003_1512() throws Exception {
        checkSignature("ID_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength004_1513() throws Exception {
        checkSignature("ID_minLength004.xsd");
    }

    /**
     * Legacy test case: ID_minLength004_1513.v
     */
    @Test
    @Tag("positive")
    public void ID_minLength004_1513_document() throws Exception {
        validDocument("ID_minLength004.xsd", "ID_minLength004.xml", "id_minlength004_1513-ID_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_minLength004_1513_validationCheck() throws Exception {
        validationCheck("ID_minLength004.xsd", "ID_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_pattern001_1517() throws Exception {
        checkSignature("ID_pattern001.xsd");
    }

    /**
     * Legacy test case: ID_pattern001_1517.v
     */
    @Test
    @Tag("positive")
    public void ID_pattern001_1517_document() throws Exception {
        validDocument("ID_pattern001.xsd", "ID_pattern001.xml", "id_pattern001_1517-ID_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_pattern001_1517_validationCheck() throws Exception {
        validationCheck("ID_pattern001.xsd", "ID_pattern001.xml");
    }
}
