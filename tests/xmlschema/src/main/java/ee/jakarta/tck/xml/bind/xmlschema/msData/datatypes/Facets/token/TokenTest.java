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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.token;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/token/jaxb}.
 */
public class TokenTest extends MultiSchemaTestSupport {

    public TokenTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.token");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration001_1413() throws Exception {
        checkSignature("token_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration002_1414() throws Exception {
        checkSignature("token_enumeration002.xsd");
    }

    /**
     * Legacy test case: token_enumeration002_1414.v
     */
    @Test
    @Tag("positive")
    public void token_enumeration002_1414_document() throws Exception {
        validDocument("token_enumeration002.xsd",
                "token_enumeration002.xml", "token_enumeration002_1414-token_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_enumeration002_1414_validationCheck() throws Exception {
        validationCheck("token_enumeration002.xsd", "token_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration003_1415() throws Exception {
        checkSignature("token_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration004_1416() throws Exception {
        checkSignature("token_enumeration004.xsd");
    }

    /**
     * Legacy test case: token_enumeration004_1416.v
     */
    @Test
    @Tag("positive")
    public void token_enumeration004_1416_document() throws Exception {
        validDocument("token_enumeration004.xsd",
                "token_enumeration004.xml", "token_enumeration004_1416-token_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_enumeration004_1416_validationCheck() throws Exception {
        validationCheck("token_enumeration004.xsd", "token_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_length001_1402() throws Exception {
        checkSignature("token_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_length002_1403() throws Exception {
        checkSignature("token_length002.xsd");
    }

    /**
     * Legacy test case: token_length002_1403.v
     */
    @Test
    @Tag("positive")
    public void token_length002_1403_document() throws Exception {
        validDocument("token_length002.xsd", "token_length002.xml", "token_length002_1403-token_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_length002_1403_validationCheck() throws Exception {
        validationCheck("token_length002.xsd", "token_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_length003_1404() throws Exception {
        checkSignature("token_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_maxLength001_1409() throws Exception {
        checkSignature("token_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_maxLength002_1410() throws Exception {
        checkSignature("token_maxLength002.xsd");
    }

    /**
     * Legacy test case: token_maxLength002_1410.v
     */
    @Test
    @Tag("positive")
    public void token_maxLength002_1410_document() throws Exception {
        validDocument("token_maxLength002.xsd",
                "token_maxLength002.xml", "token_maxlength002_1410-token_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_maxLength002_1410_validationCheck() throws Exception {
        validationCheck("token_maxLength002.xsd", "token_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_maxLength003_1411() throws Exception {
        checkSignature("token_maxLength003.xsd");
    }

    /**
     * Legacy test case: token_maxLength003_1411.v
     */
    @Test
    @Tag("positive")
    public void token_maxLength003_1411_document() throws Exception {
        validDocument("token_maxLength003.xsd",
                "token_maxLength003.xml", "token_maxlength003_1411-token_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_maxLength003_1411_validationCheck() throws Exception {
        validationCheck("token_maxLength003.xsd", "token_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength001_1405() throws Exception {
        checkSignature("token_minLength001.xsd");
    }

    /**
     * Legacy test case: token_minLength001_1405.v
     */
    @Test
    @Tag("positive")
    public void token_minLength001_1405_document() throws Exception {
        validDocument("token_minLength001.xsd",
                "token_minLength001.xml", "token_minlength001_1405-token_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_minLength001_1405_validationCheck() throws Exception {
        validationCheck("token_minLength001.xsd", "token_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength002_1406() throws Exception {
        checkSignature("token_minLength002.xsd");
    }

    /**
     * Legacy test case: token_minLength002_1406.v
     */
    @Test
    @Tag("positive")
    public void token_minLength002_1406_document() throws Exception {
        validDocument("token_minLength002.xsd",
                "token_minLength002.xml", "token_minlength002_1406-token_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_minLength002_1406_validationCheck() throws Exception {
        validationCheck("token_minLength002.xsd", "token_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength003_1407() throws Exception {
        checkSignature("token_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength004_1408() throws Exception {
        checkSignature("token_minLength004.xsd");
    }

    /**
     * Legacy test case: token_minLength004_1408.v
     */
    @Test
    @Tag("positive")
    public void token_minLength004_1408_document() throws Exception {
        validDocument("token_minLength004.xsd",
                "token_minLength004.xml", "token_minlength004_1408-token_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_minLength004_1408_validationCheck() throws Exception {
        validationCheck("token_minLength004.xsd", "token_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_pattern001_1412() throws Exception {
        checkSignature("token_pattern001.xsd");
    }

    /**
     * Legacy test case: token_pattern001_1412.v
     */
    @Test
    @Tag("positive")
    public void token_pattern001_1412_document() throws Exception {
        validDocument("token_pattern001.xsd", "token_pattern001.xml", "token_pattern001_1412-token_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void token_pattern001_1412_validationCheck() throws Exception {
        validationCheck("token_pattern001.xsd", "token_pattern001.xml");
    }
}
