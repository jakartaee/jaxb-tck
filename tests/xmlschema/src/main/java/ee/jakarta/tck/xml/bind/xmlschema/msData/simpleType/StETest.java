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
public class StETest extends MultiSchemaTestSupport {

    public StETest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.simpletype");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with optional attribute id = 'foo123' , another object
     * with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void stE002() {
        assertCompilationFails("stE002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void stE004() {
        assertCompilationFails("stE004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void stE005() {
        assertCompilationFails("stE005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with optional attribute memberTypes = 'States listMyInt'
     * memberTypes is unique
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stE006() throws Exception {
        checkSignature("stE006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with optional attribute memberTypes = 'xsd:Integer
     * foo:listMyInt' foo namespace is not defined
     */
    @Test
    @Tag("negative")
    public void stE008() {
        assertCompilationFails("stE008.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union attribute with non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stE009() throws Exception {
        checkSignature("stE009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union memberTypes attribute and content of single annotation
     */
    @Test
    @Tag("positive")
    public void stE011() {
        assertCompiles("stE011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union no attributes and content of single annotation
     */
    @Test
    @Tag("negative")
    public void stE012() {
        assertCompilationFails("stE012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union content of single annotation then simpleType
     */
    @Test
    @Tag("positive")
    public void stE013() {
        assertCompiles("stE013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union content of two annotations then simpleType
     */
    @Test
    @Tag("negative")
    public void stE015() {
        assertCompilationFails("stE015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union content of simpleType then annotation
     */
    @Test
    @Tag("negative")
    public void stE016() {
        assertCompilationFails("stE016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union derived from complexType
     */
    @Test
    @Tag("negative")
    public void stE018() {
        assertCompilationFails("stE018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (1)
     */
    @Test
    @Tag("positive")
    public void stE050() {
        assertCompiles("stE050.xsd");
    }

    /**
     * Legacy test case: stE050.v
     */
    @Test
    @Tag("positive")
    public void stE050_document() throws Exception {
        validDocument("stE050.xsd", "stE050.xml", "ste050-stE050.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE050_validationCheck() throws Exception {
        validationCheck("stE050.xsd", "stE050.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (2)
     */
    @Test
    @Tag("positive")
    public void stE051() {
        assertCompiles("stE051.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (3)
     */
    @Test
    @Tag("positive")
    public void stE052() {
        assertCompiles("stE052.xsd");
    }

    /**
     * Legacy test case: stE052.v
     */
    @Test
    @Tag("positive")
    public void stE052_document() throws Exception {
        validDocument("stE052.xsd", "stE052.xml", "ste052-stE052.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE052_validationCheck() throws Exception {
        validationCheck("stE052.xsd", "stE052.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (4)
     */
    @Test
    @Tag("positive")
    public void stE053() {
        assertCompiles("stE053.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (5)
     */
    @Test
    @Tag("positive")
    public void stE054() {
        assertCompiles("stE054.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (6)
     */
    @Test
    @Tag("positive")
    public void stE055() {
        assertCompiles("stE055.xsd");
    }

    /**
     * Legacy test case: stE055.v
     */
    @Test
    @Tag("positive")
    public void stE055_document() throws Exception {
        validDocument("stE055.xsd", "stE055.xml", "ste055-stE055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE055_validationCheck() throws Exception {
        validationCheck("stE055.xsd", "stE055.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (7)
     */
    @Test
    @Tag("positive")
    public void stE056() {
        assertCompiles("stE056.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (8)
     */
    @Test
    @Tag("positive")
    public void stE057() {
        assertCompiles("stE057.xsd");
    }

    /**
     * Legacy test case: stE057.v
     */
    @Test
    @Tag("positive")
    public void stE057_document() throws Exception {
        validDocument("stE057.xsd", "stE057.xml", "ste057-stE057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE057_validationCheck() throws Exception {
        validationCheck("stE057.xsd", "stE057.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (9)
     */
    @Test
    @Tag("positive")
    public void stE058() {
        assertCompiles("stE058.xsd");
    }

    /**
     * Legacy test case: stE058.v
     */
    @Test
    @Tag("positive")
    public void stE058_document() throws Exception {
        validDocument("stE058.xsd", "stE058.xml", "ste058-stE058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE058_validationCheck() throws Exception {
        validationCheck("stE058.xsd", "stE058.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (10)
     */
    @Test
    @Tag("positive")
    public void stE059() {
        assertCompiles("stE059.xsd");
    }

    /**
     * Legacy test case: stE059.v
     */
    @Test
    @Tag("positive")
    public void stE059_document() throws Exception {
        validDocument("stE059.xsd", "stE059.xml", "ste059-stE059.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE059_validationCheck() throws Exception {
        validationCheck("stE059.xsd", "stE059.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (11)
     */
    @Test
    @Tag("positive")
    public void stE060() {
        assertCompiles("stE060.xsd");
    }

    /**
     * Legacy test case: stE060.v
     */
    @Test
    @Tag("positive")
    public void stE060_document() throws Exception {
        validDocument("stE060.xsd", "stE060.xml", "ste060-stE060.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE060_validationCheck() throws Exception {
        validationCheck("stE060.xsd", "stE060.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (12)
     */
    @Test
    @Tag("positive")
    public void stE061() {
        assertCompiles("stE061.xsd");
    }

    /**
     * Legacy test case: stE061.v
     */
    @Test
    @Tag("positive")
    public void stE061_document() throws Exception {
        validDocument("stE061.xsd", "stE061.xml", "ste061-stE061.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE061_validationCheck() throws Exception {
        validationCheck("stE061.xsd", "stE061.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (13)
     */
    @Test
    @Tag("positive")
    public void stE062() {
        assertCompiles("stE062.xsd");
    }

    /**
     * Legacy test case: stE062.v
     */
    @Test
    @Tag("positive")
    public void stE062_document() throws Exception {
        validDocument("stE062.xsd", "stE062.xml", "ste062-stE062.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE062_validationCheck() throws Exception {
        validationCheck("stE062.xsd", "stE062.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (14)
     */
    @Test
    @Tag("positive")
    public void stE063() {
        assertCompiles("stE063.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (15)
     */
    @Test
    @Tag("positive")
    public void stE064() {
        assertCompiles("stE064.xsd");
    }

    /**
     * Legacy test case: stE064.v
     */
    @Test
    @Tag("positive")
    public void stE064_document() throws Exception {
        validDocument("stE064.xsd", "stE064.xml", "ste064-stE064.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE064_validationCheck() throws Exception {
        validationCheck("stE064.xsd", "stE064.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (16)
     */
    @Test
    @Tag("positive")
    public void stE065() {
        assertCompiles("stE065.xsd");
    }

    /**
     * Legacy test case: stE065.v
     */
    @Test
    @Tag("positive")
    public void stE065_document() throws Exception {
        validDocument("stE065.xsd", "stE065.xml", "ste065-stE065.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE065_validationCheck() throws Exception {
        validationCheck("stE065.xsd", "stE065.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (17)
     */
    @Test
    @Tag("positive")
    public void stE066() {
        assertCompiles("stE066.xsd");
    }

    /**
     * Legacy test case: stE066.v
     */
    @Test
    @Tag("positive")
    public void stE066_document() throws Exception {
        validDocument("stE066.xsd", "stE066.xml", "ste066-stE066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE066_validationCheck() throws Exception {
        validationCheck("stE066.xsd", "stE066.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (18)
     */
    @Test
    @Tag("positive")
    public void stE067() {
        assertCompiles("stE067.xsd");
    }

    /**
     * Legacy test case: stE067.v
     */
    @Test
    @Tag("positive")
    public void stE067_document() throws Exception {
        validDocument("stE067.xsd", "stE067.xml", "ste067-stE067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE067_validationCheck() throws Exception {
        validationCheck("stE067.xsd", "stE067.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (19)
     */
    @Test
    @Tag("positive")
    public void stE068() {
        assertCompiles("stE068.xsd");
    }

    /**
     * Legacy test case: stE068.v
     */
    @Test
    @Tag("positive")
    public void stE068_document() throws Exception {
        validDocument("stE068.xsd", "stE068.xml", "ste068-stE068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE068_validationCheck() throws Exception {
        validationCheck("stE068.xsd", "stE068.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (20)
     */
    @Test
    @Tag("positive")
    public void stE069() {
        assertCompiles("stE069.xsd");
    }

    /**
     * Legacy test case: stE069.v
     */
    @Test
    @Tag("positive")
    public void stE069_document() throws Exception {
        validDocument("stE069.xsd", "stE069.xml", "ste069-stE069.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE069_validationCheck() throws Exception {
        validationCheck("stE069.xsd", "stE069.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (21)
     */
    @Test
    @Tag("positive")
    public void stE070() {
        assertCompiles("stE070.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (22)
     */
    @Test
    @Tag("positive")
    public void stE071() {
        assertCompiles("stE071.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (23)
     */
    @Test
    @Tag("positive")
    public void stE072() {
        assertCompiles("stE072.xsd");
    }

    /**
     * Legacy test case: stE072.v
     */
    @Test
    @Tag("positive")
    public void stE072_document() throws Exception {
        validDocument("stE072.xsd", "stE072.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE072_validationCheck() throws Exception {
        validationCheck("stE072.xsd", "stE072.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (24)
     */
    @Test
    @Tag("positive")
    public void stE073() {
        assertCompiles("stE073.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (25)
     */
    @Test
    @Tag("positive")
    public void stE073v() {
        assertCompiles("stE073v.xsd");
    }

    /**
     * Legacy test case: stE073v.v
     */
    @Test
    @Tag("positive")
    public void stE073v_document() throws Exception {
        validDocument("stE073v.xsd", "stE073v.xml", "ste073v-stE073v.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE073v_validationCheck() throws Exception {
        validationCheck("stE073v.xsd", "stE073v.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (26)
     */
    @Test
    @Tag("positive")
    public void stE074() {
        assertCompiles("stE074.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (28)
     */
    @Test
    @Tag("positive")
    public void stE075() {
        assertCompiles("stE075.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (29)
     */
    @Test
    @Tag("positive")
    public void stE076() {
        assertCompiles("stE076.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (30)
     */
    @Test
    @Tag("positive")
    public void stE077() {
        assertCompiles("stE077.xsd");
    }

    /**
     * Legacy test case: stE077.v
     */
    @Test
    @Tag("positive")
    public void stE077_document() throws Exception {
        validDocument("stE077.xsd", "stE077.xml", "ste077-stE077.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE077_validationCheck() throws Exception {
        validationCheck("stE077.xsd", "stE077.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (31)
     */
    @Test
    @Tag("positive")
    public void stE078() {
        assertCompiles("stE078.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (32)
     */
    @Test
    @Tag("positive")
    public void stE079() {
        assertCompiles("stE079.xsd");
    }

    /**
     * Legacy test case: stE079.v
     */
    @Test
    @Tag("positive")
    public void stE079_document() throws Exception {
        validDocument("stE079.xsd", "stE079.xml", "ste079-stE079.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE079_validationCheck() throws Exception {
        validationCheck("stE079.xsd", "stE079.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (33)
     */
    @Test
    @Tag("positive")
    public void stE080() {
        assertCompiles("stE080.xsd");
    }

    /**
     * Legacy test case: stE080.v
     */
    @Test
    @Tag("positive")
    public void stE080_document() throws Exception {
        validDocument("stE080.xsd", "stE080.xml", "ste080-stE080.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE080_validationCheck() throws Exception {
        validationCheck("stE080.xsd", "stE080.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (34)
     */
    @Test
    @Tag("positive")
    public void stE081() {
        assertCompiles("stE081.xsd");
    }

    /**
     * Legacy test case: stE081.v
     */
    @Test
    @Tag("positive")
    public void stE081_document() throws Exception {
        validDocument("stE081.xsd", "stE081.xml", "ste081-stE081.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE081_validationCheck() throws Exception {
        validationCheck("stE081.xsd", "stE081.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (35)
     */
    @Test
    @Tag("positive")
    public void stE082() {
        assertCompiles("stE082.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (36)
     */
    @Test
    @Tag("positive")
    public void stE090() {
        assertCompiles("stE090.xsd");
    }

    /**
     * Legacy test case: stE090.v
     */
    @Test
    @Tag("positive")
    public void stE090_document() throws Exception {
        validDocument("stE090.xsd", "stE090.xml", "ste090-stE090.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE090_validationCheck() throws Exception {
        validationCheck("stE090.xsd", "stE090.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (37)
     */
    @Test
    @Tag("positive")
    public void stE091() {
        assertCompiles("stE091.xsd");
    }

    /**
     * Legacy test case: stE091.v
     */
    @Test
    @Tag("positive")
    public void stE091_document() throws Exception {
        validDocument("stE091.xsd", "stE091.xml", "ste091-stE091.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE091_validationCheck() throws Exception {
        validationCheck("stE091.xsd", "stE091.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (38)
     */
    @Test
    @Tag("positive")
    public void stE092() {
        assertCompiles("stE092.xsd");
    }

    /**
     * Legacy test case: stE092.v
     */
    @Test
    @Tag("positive")
    public void stE092_document() throws Exception {
        validDocument("stE092.xsd", "stE092.xml", "ste092-stE092.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE092_validationCheck() throws Exception {
        validationCheck("stE092.xsd", "stE092.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (39)
     */
    @Test
    @Tag("positive")
    public void stE093() {
        assertCompiles("stE093.xsd");
    }

    /**
     * Legacy test case: stE093.v
     */
    @Test
    @Tag("positive")
    public void stE093_document() throws Exception {
        validDocument("stE093.xsd", "stE093.xml", "ste093-stE093.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE093_validationCheck() throws Exception {
        validationCheck("stE093.xsd", "stE093.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (40)
     */
    @Test
    @Tag("positive")
    public void stE094() {
        assertCompiles("stE094.xsd");
    }

    /**
     * Legacy test case: stE094.v
     */
    @Test
    @Tag("positive")
    public void stE094_document() throws Exception {
        validDocument("stE094.xsd", "stE094.xml", "ste094-stE094.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE094_validationCheck() throws Exception {
        validationCheck("stE094.xsd", "stE094.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (41)
     */
    @Test
    @Tag("positive")
    public void stE095() {
        assertCompiles("stE095.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (42)
     */
    @Test
    @Tag("positive")
    public void stE096() {
        assertCompiles("stE096.xsd");
    }

    /**
     * Legacy test case: stE096.v
     */
    @Test
    @Tag("positive")
    public void stE096_document() throws Exception {
        validDocument("stE096.xsd", "stE096.xml", "ste096-stE096.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stE096_validationCheck() throws Exception {
        validationCheck("stE096.xsd", "stE096.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (43)
     */
    @Test
    @Tag("positive")
    public void stE097() {
        assertCompiles("stE097.xsd");
    }
}
