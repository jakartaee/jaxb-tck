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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.NCName;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/NCName/jaxb}.
 */
public class NCNameTest extends MultiSchemaTestSupport {

    public NCNameTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.ncname");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_enumeration001_1503() throws Exception {
        checkSignature("NCName_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_enumeration002_1504() throws Exception {
        checkSignature("NCName_enumeration002.xsd");
    }

    /**
     * Legacy test case: NCName_enumeration002_1504.v
     */
    @Test
    @Tag("positive")
    public void NCName_enumeration002_1504_document() throws Exception {
        validDocument("NCName_enumeration002.xsd",
                "NCName_enumeration002.xml", "ncname_enumeration002_1504-NCName_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_enumeration002_1504_validationCheck() throws Exception {
        validationCheck("NCName_enumeration002.xsd", "NCName_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_enumeration003_1505() throws Exception {
        checkSignature("NCName_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_enumeration004_1506() throws Exception {
        checkSignature("NCName_enumeration004.xsd");
    }

    /**
     * Legacy test case: NCName_enumeration004_1506.v
     */
    @Test
    @Tag("positive")
    public void NCName_enumeration004_1506_document() throws Exception {
        validDocument("NCName_enumeration004.xsd",
                "NCName_enumeration004.xml", "ncname_enumeration004_1506-NCName_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_enumeration004_1506_validationCheck() throws Exception {
        validationCheck("NCName_enumeration004.xsd", "NCName_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_length001_1492() throws Exception {
        checkSignature("NCName_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_length002_1493() throws Exception {
        checkSignature("NCName_length002.xsd");
    }

    /**
     * Legacy test case: NCName_length002_1493.v
     */
    @Test
    @Tag("positive")
    public void NCName_length002_1493_document() throws Exception {
        validDocument("NCName_length002.xsd", "NCName_length002.xml", "ncname_length002_1493-NCName_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_length002_1493_validationCheck() throws Exception {
        validationCheck("NCName_length002.xsd", "NCName_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_length003_1494() throws Exception {
        checkSignature("NCName_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_maxLength001_1499() throws Exception {
        checkSignature("NCName_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_maxLength002_1500() throws Exception {
        checkSignature("NCName_maxLength002.xsd");
    }

    /**
     * Legacy test case: NCName_maxLength002_1500.v
     */
    @Test
    @Tag("positive")
    public void NCName_maxLength002_1500_document() throws Exception {
        validDocument("NCName_maxLength002.xsd",
                "NCName_maxLength002.xml", "ncname_maxlength002_1500-NCName_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_maxLength002_1500_validationCheck() throws Exception {
        validationCheck("NCName_maxLength002.xsd", "NCName_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_maxLength003_1501() throws Exception {
        checkSignature("NCName_maxLength003.xsd");
    }

    /**
     * Legacy test case: NCName_maxLength003_1501.v
     */
    @Test
    @Tag("positive")
    public void NCName_maxLength003_1501_document() throws Exception {
        validDocument("NCName_maxLength003.xsd",
                "NCName_maxLength003.xml", "ncname_maxlength003_1501-NCName_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_maxLength003_1501_validationCheck() throws Exception {
        validationCheck("NCName_maxLength003.xsd", "NCName_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength001_1495() throws Exception {
        checkSignature("NCName_minLength001.xsd");
    }

    /**
     * Legacy test case: NCName_minLength001_1495.v
     */
    @Test
    @Tag("positive")
    public void NCName_minLength001_1495_document() throws Exception {
        validDocument("NCName_minLength001.xsd",
                "NCName_minLength001.xml", "ncname_minlength001_1495-NCName_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_minLength001_1495_validationCheck() throws Exception {
        validationCheck("NCName_minLength001.xsd", "NCName_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength002_1496() throws Exception {
        checkSignature("NCName_minLength002.xsd");
    }

    /**
     * Legacy test case: NCName_minLength002_1496.v
     */
    @Test
    @Tag("positive")
    public void NCName_minLength002_1496_document() throws Exception {
        validDocument("NCName_minLength002.xsd",
                "NCName_minLength002.xml", "ncname_minlength002_1496-NCName_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_minLength002_1496_validationCheck() throws Exception {
        validationCheck("NCName_minLength002.xsd", "NCName_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength003_1497() throws Exception {
        checkSignature("NCName_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength004_1498() throws Exception {
        checkSignature("NCName_minLength004.xsd");
    }

    /**
     * Legacy test case: NCName_minLength004_1498.v
     */
    @Test
    @Tag("positive")
    public void NCName_minLength004_1498_document() throws Exception {
        validDocument("NCName_minLength004.xsd",
                "NCName_minLength004.xml", "ncname_minlength004_1498-NCName_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_minLength004_1498_validationCheck() throws Exception {
        validationCheck("NCName_minLength004.xsd", "NCName_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_pattern001_1502() throws Exception {
        checkSignature("NCName_pattern001.xsd");
    }

    /**
     * Legacy test case: NCName_pattern001_1502.v
     */
    @Test
    @Tag("positive")
    public void NCName_pattern001_1502_document() throws Exception {
        validDocument("NCName_pattern001.xsd", "NCName_pattern001.xml", "ncname_pattern001_1502-NCName_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName_pattern001_1502_validationCheck() throws Exception {
        validationCheck("NCName_pattern001.xsd", "NCName_pattern001.xml");
    }
}
