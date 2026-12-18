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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.NOTATION;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/NOTATION/jaxb}.
 */
public class NOTATIONTest extends MultiSchemaTestSupport {

    public NOTATIONTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.notation");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_enumeration001_1383() throws Exception {
        checkSignature("NOTATION_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_enumeration002_1384() throws Exception {
        checkSignature("NOTATION_enumeration002.xsd");
    }

    /**
     * Legacy test case: NOTATION_enumeration002_1384.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_enumeration002_1384_document() throws Exception {
        validDocument("NOTATION_enumeration002.xsd",
                "NOTATION_enumeration002.xml", "notation_enumeration002_1384-NOTATION_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_enumeration002_1384_validationCheck() throws Exception {
        validationCheck("NOTATION_enumeration002.xsd", "NOTATION_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_enumeration003_1385() throws Exception {
        checkSignature("NOTATION_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_enumeration004_1386() throws Exception {
        checkSignature("NOTATION_enumeration004.xsd");
    }

    /**
     * Legacy test case: NOTATION_enumeration004_1386.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_enumeration004_1386_document() throws Exception {
        validDocument("NOTATION_enumeration004.xsd",
                "NOTATION_enumeration004.xml", "notation_enumeration004_1386-NOTATION_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_enumeration004_1386_validationCheck() throws Exception {
        validationCheck("NOTATION_enumeration004.xsd", "NOTATION_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_length001_1372() throws Exception {
        checkSignature("NOTATION_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_length002_1373() throws Exception {
        checkSignature("NOTATION_length002.xsd");
    }

    /**
     * Legacy test case: NOTATION_length002_1373.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_length002_1373_document() throws Exception {
        validDocument("NOTATION_length002.xsd",
                "NOTATION_length002.xml", "notation_length002_1373-NOTATION_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_length002_1373_validationCheck() throws Exception {
        validationCheck("NOTATION_length002.xsd", "NOTATION_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_length003_1374() throws Exception {
        checkSignature("NOTATION_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_maxLength001_1379() throws Exception {
        checkSignature("NOTATION_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_maxLength002_1380() throws Exception {
        checkSignature("NOTATION_maxLength002.xsd");
    }

    /**
     * Legacy test case: NOTATION_maxLength002_1380.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_maxLength002_1380_document() throws Exception {
        validDocument("NOTATION_maxLength002.xsd",
                "NOTATION_maxLength002.xml", "notation_maxlength002_1380-NOTATION_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_maxLength002_1380_validationCheck() throws Exception {
        validationCheck("NOTATION_maxLength002.xsd", "NOTATION_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_maxLength003_1381() throws Exception {
        checkSignature("NOTATION_maxLength003.xsd");
    }

    /**
     * Legacy test case: NOTATION_maxLength003_1381.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_maxLength003_1381_document() throws Exception {
        validDocument("NOTATION_maxLength003.xsd",
                "NOTATION_maxLength003.xml", "notation_maxlength003_1381-NOTATION_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_maxLength003_1381_validationCheck() throws Exception {
        validationCheck("NOTATION_maxLength003.xsd", "NOTATION_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength001_1375() throws Exception {
        checkSignature("NOTATION_minLength001.xsd");
    }

    /**
     * Legacy test case: NOTATION_minLength001_1375.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_minLength001_1375_document() throws Exception {
        validDocument("NOTATION_minLength001.xsd",
                "NOTATION_minLength001.xml", "notation_minlength001_1375-NOTATION_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_minLength001_1375_validationCheck() throws Exception {
        validationCheck("NOTATION_minLength001.xsd", "NOTATION_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength002_1376() throws Exception {
        checkSignature("NOTATION_minLength002.xsd");
    }

    /**
     * Legacy test case: NOTATION_minLength002_1376.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_minLength002_1376_document() throws Exception {
        validDocument("NOTATION_minLength002.xsd",
                "NOTATION_minLength002.xml", "notation_minlength002_1376-NOTATION_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_minLength002_1376_validationCheck() throws Exception {
        validationCheck("NOTATION_minLength002.xsd", "NOTATION_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength003_1377() throws Exception {
        checkSignature("NOTATION_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength004_1378() throws Exception {
        checkSignature("NOTATION_minLength004.xsd");
    }

    /**
     * Legacy test case: NOTATION_minLength004_1378.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_minLength004_1378_document() throws Exception {
        validDocument("NOTATION_minLength004.xsd",
                "NOTATION_minLength004.xml", "notation_minlength004_1378-NOTATION_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_minLength004_1378_validationCheck() throws Exception {
        validationCheck("NOTATION_minLength004.xsd", "NOTATION_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_pattern001_1382() throws Exception {
        checkSignature("NOTATION_pattern001.xsd");
    }

    /**
     * Legacy test case: NOTATION_pattern001_1382.v
     */
    @Test
    @Tag("positive")
    public void NOTATION_pattern001_1382_document() throws Exception {
        validDocument("NOTATION_pattern001.xsd",
                "NOTATION_pattern001.xml", "notation_pattern001_1382-NOTATION_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NOTATION_pattern001_1382_validationCheck() throws Exception {
        validationCheck("NOTATION_pattern001.xsd", "NOTATION_pattern001.xml");
    }
}
