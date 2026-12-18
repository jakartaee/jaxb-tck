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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.Name;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/Name/jaxb}.
 */
public class NameTest extends MultiSchemaTestSupport {

    public NameTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.name");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_enumeration001_1488() throws Exception {
        checkSignature("Name_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_enumeration002_1489() throws Exception {
        checkSignature("Name_enumeration002.xsd");
    }

    /**
     * Legacy test case: Name_enumeration002_1489.v
     */
    @Test
    @Tag("positive")
    public void Name_enumeration002_1489_document() throws Exception {
        validDocument("Name_enumeration002.xsd",
                "Name_enumeration002.xml", "name_enumeration002_1489-Name_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_enumeration002_1489_validationCheck() throws Exception {
        validationCheck("Name_enumeration002.xsd", "Name_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_enumeration003_1490() throws Exception {
        checkSignature("Name_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_enumeration004_1491() throws Exception {
        checkSignature("Name_enumeration004.xsd");
    }

    /**
     * Legacy test case: Name_enumeration004_1491.v
     */
    @Test
    @Tag("positive")
    public void Name_enumeration004_1491_document() throws Exception {
        validDocument("Name_enumeration004.xsd",
                "Name_enumeration004.xml", "name_enumeration004_1491-Name_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_enumeration004_1491_validationCheck() throws Exception {
        validationCheck("Name_enumeration004.xsd", "Name_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_length001_1477() throws Exception {
        checkSignature("Name_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_length002_1478() throws Exception {
        checkSignature("Name_length002.xsd");
    }

    /**
     * Legacy test case: Name_length002_1478.v
     */
    @Test
    @Tag("positive")
    public void Name_length002_1478_document() throws Exception {
        validDocument("Name_length002.xsd", "Name_length002.xml", "name_length002_1478-Name_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_length002_1478_validationCheck() throws Exception {
        validationCheck("Name_length002.xsd", "Name_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_length003_1479() throws Exception {
        checkSignature("Name_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_maxLength001_1484() throws Exception {
        checkSignature("Name_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_maxLength002_1485() throws Exception {
        checkSignature("Name_maxLength002.xsd");
    }

    /**
     * Legacy test case: Name_maxLength002_1485.v
     */
    @Test
    @Tag("positive")
    public void Name_maxLength002_1485_document() throws Exception {
        validDocument("Name_maxLength002.xsd", "Name_maxLength002.xml", "name_maxlength002_1485-Name_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_maxLength002_1485_validationCheck() throws Exception {
        validationCheck("Name_maxLength002.xsd", "Name_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_maxLength003_1486() throws Exception {
        checkSignature("Name_maxLength003.xsd");
    }

    /**
     * Legacy test case: Name_maxLength003_1486.v
     */
    @Test
    @Tag("positive")
    public void Name_maxLength003_1486_document() throws Exception {
        validDocument("Name_maxLength003.xsd", "Name_maxLength003.xml", "name_maxlength003_1486-Name_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_maxLength003_1486_validationCheck() throws Exception {
        validationCheck("Name_maxLength003.xsd", "Name_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength001_1480() throws Exception {
        checkSignature("Name_minLength001.xsd");
    }

    /**
     * Legacy test case: Name_minLength001_1480.v
     */
    @Test
    @Tag("positive")
    public void Name_minLength001_1480_document() throws Exception {
        validDocument("Name_minLength001.xsd", "Name_minLength001.xml", "name_minlength001_1480-Name_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_minLength001_1480_validationCheck() throws Exception {
        validationCheck("Name_minLength001.xsd", "Name_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength002_1481() throws Exception {
        checkSignature("Name_minLength002.xsd");
    }

    /**
     * Legacy test case: Name_minLength002_1481.v
     */
    @Test
    @Tag("positive")
    public void Name_minLength002_1481_document() throws Exception {
        validDocument("Name_minLength002.xsd", "Name_minLength002.xml", "name_minlength002_1481-Name_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_minLength002_1481_validationCheck() throws Exception {
        validationCheck("Name_minLength002.xsd", "Name_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength003_1482() throws Exception {
        checkSignature("Name_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength004_1483() throws Exception {
        checkSignature("Name_minLength004.xsd");
    }

    /**
     * Legacy test case: Name_minLength004_1483.v
     */
    @Test
    @Tag("positive")
    public void Name_minLength004_1483_document() throws Exception {
        validDocument("Name_minLength004.xsd", "Name_minLength004.xml", "name_minlength004_1483-Name_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_minLength004_1483_validationCheck() throws Exception {
        validationCheck("Name_minLength004.xsd", "Name_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_pattern001_1487() throws Exception {
        checkSignature("Name_pattern001.xsd");
    }

    /**
     * Legacy test case: Name_pattern001_1487.v
     */
    @Test
    @Tag("positive")
    public void Name_pattern001_1487_document() throws Exception {
        validDocument("Name_pattern001.xsd", "Name_pattern001.xml", "name_pattern001_1487-Name_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Name_pattern001_1487_validationCheck() throws Exception {
        validationCheck("Name_pattern001.xsd", "Name_pattern001.xml");
    }
}
