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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.normalizedString;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/normalizedString/jaxb}.
 */
public class NormalizedStringTest extends MultiSchemaTestSupport {

    public NormalizedStringTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.normalizedstring");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration001_1398() throws Exception {
        checkSignature("normalizedString_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration002_1399() throws Exception {
        checkSignature("normalizedString_enumeration002.xsd");
    }

    /**
     * Legacy test case: normalizedString_enumeration002_1399.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_enumeration002_1399_document() throws Exception {
        validDocument("normalizedString_enumeration002.xsd",
                "normalizedString_enumeration002.xml", "normalizedstring_enumeration002_1399-normalizedString_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_enumeration002_1399_validationCheck() throws Exception {
        validationCheck("normalizedString_enumeration002.xsd", "normalizedString_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration003_1400() throws Exception {
        checkSignature("normalizedString_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration004_1401() throws Exception {
        checkSignature("normalizedString_enumeration004.xsd");
    }

    /**
     * Legacy test case: normalizedString_enumeration004_1401.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_enumeration004_1401_document() throws Exception {
        validDocument("normalizedString_enumeration004.xsd",
                "normalizedString_enumeration004.xml", "normalizedstring_enumeration004_1401-normalizedString_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_enumeration004_1401_validationCheck() throws Exception {
        validationCheck("normalizedString_enumeration004.xsd", "normalizedString_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_length001_1387() throws Exception {
        checkSignature("normalizedString_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_length002_1388() throws Exception {
        checkSignature("normalizedString_length002.xsd");
    }

    /**
     * Legacy test case: normalizedString_length002_1388.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_length002_1388_document() throws Exception {
        validDocument("normalizedString_length002.xsd",
                "normalizedString_length002.xml", "normalizedstring_length002_1388-normalizedString_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_length002_1388_validationCheck() throws Exception {
        validationCheck("normalizedString_length002.xsd", "normalizedString_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_length003_1389() throws Exception {
        checkSignature("normalizedString_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_maxLength001_1394() throws Exception {
        checkSignature("normalizedString_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_maxLength002_1395() throws Exception {
        checkSignature("normalizedString_maxLength002.xsd");
    }

    /**
     * Legacy test case: normalizedString_maxLength002_1395.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_maxLength002_1395_document() throws Exception {
        validDocument("normalizedString_maxLength002.xsd",
                "normalizedString_maxLength002.xml", "normalizedstring_maxlength002_1395-normalizedString_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_maxLength002_1395_validationCheck() throws Exception {
        validationCheck("normalizedString_maxLength002.xsd", "normalizedString_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_maxLength003_1396() throws Exception {
        checkSignature("normalizedString_maxLength003.xsd");
    }

    /**
     * Legacy test case: normalizedString_maxLength003_1396.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_maxLength003_1396_document() throws Exception {
        validDocument("normalizedString_maxLength003.xsd",
                "normalizedString_maxLength003.xml", "normalizedstring_maxlength003_1396-normalizedString_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_maxLength003_1396_validationCheck() throws Exception {
        validationCheck("normalizedString_maxLength003.xsd", "normalizedString_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength001_1390() throws Exception {
        checkSignature("normalizedString_minLength001.xsd");
    }

    /**
     * Legacy test case: normalizedString_minLength001_1390.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_minLength001_1390_document() throws Exception {
        validDocument("normalizedString_minLength001.xsd",
                "normalizedString_minLength001.xml", "normalizedstring_minlength001_1390-normalizedString_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_minLength001_1390_validationCheck() throws Exception {
        validationCheck("normalizedString_minLength001.xsd", "normalizedString_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength002_1391() throws Exception {
        checkSignature("normalizedString_minLength002.xsd");
    }

    /**
     * Legacy test case: normalizedString_minLength002_1391.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_minLength002_1391_document() throws Exception {
        validDocument("normalizedString_minLength002.xsd",
                "normalizedString_minLength002.xml", "normalizedstring_minlength002_1391-normalizedString_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_minLength002_1391_validationCheck() throws Exception {
        validationCheck("normalizedString_minLength002.xsd", "normalizedString_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength003_1392() throws Exception {
        checkSignature("normalizedString_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength004_1393() throws Exception {
        checkSignature("normalizedString_minLength004.xsd");
    }

    /**
     * Legacy test case: normalizedString_minLength004_1393.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_minLength004_1393_document() throws Exception {
        validDocument("normalizedString_minLength004.xsd",
                "normalizedString_minLength004.xml", "normalizedstring_minlength004_1393-normalizedString_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_minLength004_1393_validationCheck() throws Exception {
        validationCheck("normalizedString_minLength004.xsd", "normalizedString_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_pattern001_1397() throws Exception {
        checkSignature("normalizedString_pattern001.xsd");
    }

    /**
     * Legacy test case: normalizedString_pattern001_1397.v
     */
    @Test
    @Tag("positive")
    public void normalizedString_pattern001_1397_document() throws Exception {
        validDocument("normalizedString_pattern001.xsd",
                "normalizedString_pattern001.xml", "normalizedstring_pattern001_1397-normalizedString_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void normalizedString_pattern001_1397_validationCheck() throws Exception {
        validationCheck("normalizedString_pattern001.xsd", "normalizedString_pattern001.xml");
    }
}
