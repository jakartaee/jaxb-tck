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
public class AnyURITest extends MultiSchemaTestSupport {

    public AnyURITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI001_2073() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI001_2073.v
     */
    @Test
    @Tag("positive")
    public void anyURI001_2073_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI001.xml", "anyuri001_2073-anyURI001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI001_2073_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI001.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=mailto:davebrow&#64;microsoft.com
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI002_2074() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI002_2074.v
     */
    @Test
    @Tag("positive")
    public void anyURI002_2074_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI002.xml", "anyuri002_2074-anyURI002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI002_2074_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=http://www.w3.org/1999/XMLSchema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI003_2075() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI003_2075.v
     */
    @Test
    @Tag("positive")
    public void anyURI003_2075_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI003.xml", "anyuri003_2075-anyURI003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI003_2075_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI003.xml");
    }

    /**
     * TEST :Facet Schemas for string :
     * value=http://www.w3.org/XML/Group/xmlschema-current/datatypes/datatypes.html#uriReference
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI004_2076() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI004_2076.v
     */
    @Test
    @Tag("positive")
    public void anyURI004_2076_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI004.xml", "anyuri004_2076-anyURI004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI004_2076_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=ftp://ftp.is.co.za/rfc/rfc1808.txt
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI005_2077() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI005_2077.v
     */
    @Test
    @Tag("positive")
    public void anyURI005_2077_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI005.xml", "anyuri005_2077-anyURI005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI005_2077_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=gopher://spinaltap.micro.umn.edu/00/Weather/California/Los%20Angeles
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI006_2078() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI006_2078.v
     */
    @Test
    @Tag("positive")
    public void anyURI006_2078_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI006.xml", "anyuri006_2078-anyURI006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI006_2078_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=news:comp.infosystems.www.servers.unix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI007_2079() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI007_2079.v
     */
    @Test
    @Tag("positive")
    public void anyURI007_2079_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI007.xml", "anyuri007_2079-anyURI007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI007_2079_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=telnet://melvyl.ucop.edu/
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI008_2080() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI008_2080.v
     */
    @Test
    @Tag("positive")
    public void anyURI008_2080_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI008.xml", "anyuri008_2080-anyURI008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI008_2080_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI008.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=file:///C:/TestSuites/XSD%20Spec/CR-xmlschema-2-20001024.htm#dc-minInclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI009_2081() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI009_2081.v
     */
    @Test
    @Tag("positive")
    public void anyURI009_2081_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI009.xml", "anyuri009_2081-anyURI009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI009_2081_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=C:/TestSuites/XSD%20Spec/CR-xmlschema-2-20001024.htm#dc-minInclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI010_2082() throws Exception {
        checkSignature("anyURI.xsd");
    }

    /**
     * Legacy test case: anyURI010_2082.v
     */
    @Test
    @Tag("positive")
    public void anyURI010_2082_document() throws Exception {
        validDocument("anyURI.xsd", "anyURI010.xml", "anyuri010_2082-anyURI010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI010_2082_validationCheck() throws Exception {
        validationCheck("anyURI.xsd", "anyURI010.xml");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of anyURI
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI011_2083() throws Exception {
        checkSignature("anyURI011.xsd");
    }

    /**
     * Legacy test case: anyURI011_2083.v
     */
    @Test
    @Tag("positive")
    public void anyURI011_2083_document() throws Exception {
        validDocument("anyURI011.xsd", "anyURI011.xml", "anyuri011_2083-anyURI011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI011_2083_validationCheck() throws Exception {
        validationCheck("anyURI011.xsd", "anyURI011.xml");
    }
}
