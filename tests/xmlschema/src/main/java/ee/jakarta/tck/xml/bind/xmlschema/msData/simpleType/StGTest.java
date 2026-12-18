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

package ee.jakarta.tck.xml.bind.xmlschema.msData.simpleType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/simpleType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class StGTest extends MultiSchemaTestSupport {

    public StGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.simpletype");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type instance document contains items of the same
     * atomic type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG001() throws Exception {
        checkSignature("stG001.xsd");
    }

    /**
     * Legacy test case: stG001.v
     */
    @Test
    @Tag("positive")
    public void stG001_document() throws Exception {
        validDocument("stG001.xsd", "stG001.xml", "stg001-stG001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG001_validationCheck() throws Exception {
        validationCheck("stG001.xsd", "stG001.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'maxLength' value = '3'
     * instance document has 3 items
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG002() throws Exception {
        checkSignature("stG002.xsd");
    }

    /**
     * Legacy test case: stG002.v
     */
    @Test
    @Tag("positive")
    public void stG002_document() throws Exception {
        validDocument("stG002.xsd", "stG002.xml", "stg002-stG002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG002_validationCheck() throws Exception {
        validationCheck("stG002.xsd", "stG002.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'maxLength' value = '3'
     * instance document has 4 items
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG003() throws Exception {
        checkSignature("stG003.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema is a list derived from a union of integer and NMTOKEN
     * instance document contains valid items of integer and NMTOKEN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG004() throws Exception {
        checkSignature("stG004.xsd");
    }

    /**
     * Legacy test case: stG004.v
     */
    @Test
    @Tag("positive")
    public void stG004_document() throws Exception {
        validDocument("stG004.xsd", "stG004.xml", "stg004-stG004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG004_validationCheck() throws Exception {
        validationCheck("stG004.xsd", "stG004.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema is a list derived from a union of integer and NMTOKEN
     * instance document contains float
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG005() throws Exception {
        checkSignature("stG005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'length' value = '2' instance
     * document has 2 items
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG006() throws Exception {
        checkSignature("stG006.xsd");
    }

    /**
     * Legacy test case: stG006.v
     */
    @Test
    @Tag("positive")
    public void stG006_document() throws Exception {
        validDocument("stG006.xsd", "stG006.xml", "stg006-stG006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG006_validationCheck() throws Exception {
        validationCheck("stG006.xsd", "stG006.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'length' value = '2' instance
     * document has 1 item
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG007() throws Exception {
        checkSignature("stG007.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'minLength' value = '2'
     * instance document has 3 items
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG008() throws Exception {
        checkSignature("stG008.xsd");
    }

    /**
     * Legacy test case: stG008.v
     */
    @Test
    @Tag("positive")
    public void stG008_document() throws Exception {
        validDocument("stG008.xsd", "stG008.xml", "stg008-stG008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG008_validationCheck() throws Exception {
        validationCheck("stG008.xsd", "stG008.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of atomic type with facet of 'minLength' value = '2'
     * instance document has 1 item
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG009() throws Exception {
        checkSignature("stG009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of NMTOKEN type with facet of 'enumeration' value = 'CA'
     * instance document has 'CA' value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG010() throws Exception {
        checkSignature("stG010.xsd");
    }

    /**
     * Legacy test case: stG010.v
     */
    @Test
    @Tag("positive")
    public void stG010_document() throws Exception {
        validDocument("stG010.xsd", "stG010.xml", "stg010-stG010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG010_validationCheck() throws Exception {
        validationCheck("stG010.xsd", "stG010.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of NMTOKEN type with facet of 'enumeration' value = 'CA'
     * instance document has 'WA' value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG011() throws Exception {
        checkSignature("stG011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of string type with facet of 'pattern' value = '[A-C]{0,2}'
     * instance document has 'CA' value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG012() throws Exception {
        checkSignature("stG012.xsd");
    }

    /**
     * Legacy test case: stG012.v
     */
    @Test
    @Tag("positive")
    public void stG012_document() throws Exception {
        validDocument("stG012.xsd", "stG012.xml", "stg012-stG012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stG012_validationCheck() throws Exception {
        validationCheck("stG012.xsd", "stG012.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list of string type with facet of 'pattern' value = '[A-C]{0,2}'
     * instance document has 'WA' value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stG013() throws Exception {
        checkSignature("stG013.xsd");
    }
}
