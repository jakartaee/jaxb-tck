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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/simpleType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class StZTest extends MultiSchemaTestSupport {

    public StZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.simpletype");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : simpleType does not support final attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ001() throws Exception {
        checkSignature("stZ001.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: enumeration valid restriction
     */
    @Test
    @Tag("negative")
    public void stZ002() {
        assertCompilationFails("stZ002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : test simpleType final attribute and extension enumeration
     */
    @Test
    @Tag("negative")
    public void stZ003() {
        assertCompilationFails("stZ003.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd:can not specify HalfWidth-KANA to Instance documents when
     * schema has pattern facet including Japanese character.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ004() throws Exception {
        checkSignature("stZ004.xsd");
    }

    /**
     * Legacy test case: stZ004.v
     */
    @Test
    @Tag("positive")
    public void stZ004_document() throws Exception {
        validDocument("stZ004.xsd", "stZ004.xml", "stz004-stZ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ004_validationCheck() throws Exception {
        validationCheck("stZ004.xsd", "stZ004.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : rename a simpleType to anySimpleType using restriction, xml has
     * valid data
     */
    @Test
    @Tag("negative")
    public void stZ005() {
        assertCompilationFails("stZ005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : rename a SimpleTypeype to anySimpleType using restriction, xml
     * has an element (invalid because anySimpleType cannot be element)
     */
    @Test
    @Tag("negative")
    public void stZ006() {
        assertCompilationFails("stZ006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : rename a complexType to anySimpleType using extension, and
     * restrict it to another complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ007() throws Exception {
        checkSignature("stZ007.xsd");
    }

    /**
     * Legacy test case: stZ007.v
     */
    @Test
    @Tag("positive")
    public void stZ007_document() throws Exception {
        validDocument("stZ007.xsd", "stZ007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ007_validationCheck() throws Exception {
        validationCheck("stZ007.xsd", "stZ007.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : rename a complexType to anySimpleType using extension, and
     * extend it to another complexType with attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ008() throws Exception {
        checkSignature("stZ008.xsd");
    }

    /**
     * Legacy test case: stZ008.v
     */
    @Test
    @Tag("positive")
    public void stZ008_document() throws Exception {
        validDocument("stZ008.xsd", "stZ008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ008_validationCheck() throws Exception {
        validationCheck("stZ008.xsd", "stZ008.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : rename a complexType to anySimpleType using restriction
     */
    @Test
    @Tag("negative")
    public void stZ009() {
        assertCompilationFails("stZ009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : derive from a type renamed to anySimpleType, with minLength
     * Facet
     */
    @Test
    @Tag("negative")
    public void stZ010() {
        assertCompilationFails("stZ010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : use a typed renamed to anySimpleType in UNION and LIST with
     * valid XML
     */
    @Test
    @Tag("negative")
    public void stZ011() {
        assertCompilationFails("stZ011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : use substitutionGroup with a type renamed to anySimpleType
     */
    @Test
    @Tag("negative")
    public void stZ012() {
        assertCompilationFails("stZ012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xs:whitespace is preserve and the xs:whitespace of the parent is
     * replaced.
     */
    @Test
    @Tag("negative")
    public void stZ013() {
        assertCompilationFails("stZ013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : TotalDigits facet values on derived types should not be greater
     * than those on the base type
     */
    @Test
    @Tag("negative")
    public void stZ014() {
        assertCompilationFails("stZ014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : The value of totalDigits facet on a base simple type carrying
     * forward to the derivedType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ015() throws Exception {
        checkSignature("stZ015.xsd");
    }

    /**
     * Legacy test case: stZ015.v
     */
    @Test
    @Tag("positive")
    public void stZ015_document() throws Exception {
        validDocument("stZ015.xsd", "stZ015.xml", "stz015-stZ015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ015_validationCheck() throws Exception {
        validationCheck("stZ015.xsd", "stZ015.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : minExclusive and minInclusive facets when they are defined on
     * base and derived types resp.
     */
    @Test
    @Tag("positive")
    public void stZ016() {
        assertCompiles("stZ016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid restriction,
     * base=collapse, derived=replace
     */
    @Test
    @Tag("negative")
    public void stZ018() {
        assertCompilationFails("stZ018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid restriction,
     * base=collapse, derived=preserve
     */
    @Test
    @Tag("negative")
    public void stZ019() {
        assertCompilationFails("stZ019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid restriction,
     * base=replace, derived=preserve
     */
    @Test
    @Tag("negative")
    public void stZ022() {
        assertCompilationFails("stZ022.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid inline
     * restriction, base=collapse, derived=replace
     */
    @Test
    @Tag("negative")
    public void stZ026() {
        assertCompilationFails("stZ026.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid inline
     * restriction, base=collapse, derived=preserve
     */
    @Test
    @Tag("negative")
    public void stZ027() {
        assertCompilationFails("stZ027.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Schema Component Constraint: whiteSpace valid inline
     * restriction, base=replace, derived=preserve
     */
    @Test
    @Tag("negative")
    public void stZ028() {
        assertCompilationFails("stZ028.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: facet minExclusive in restricted type while minInclusive is
     * in base type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ030() throws Exception {
        checkSignature("stZ030.xsd");
    }

    /**
     * Legacy test case: stZ030.v
     */
    @Test
    @Tag("positive")
    public void stZ030_document() throws Exception {
        validDocument("stZ030.xsd", "stZ030.xml", "stz030-stZ030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ030_validationCheck() throws Exception {
        validationCheck("stZ030.xsd", "stZ030.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: we should not parser Name as QName.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ031() throws Exception {
        checkSignature("stZ031.xsd");
    }

    /**
     * Legacy test case: stZ031.v
     */
    @Test
    @Tag("positive")
    public void stZ031_document() throws Exception {
        validDocument("stZ031.xsd", "stZ031.xml", "stz031-stZ031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ031_validationCheck() throws Exception {
        validationCheck("stZ031.xsd", "stZ031.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: redefine should persist the last redefine in multiple
     * document or multiple redefine.
     */
    @Test
    @Tag("positive")
    public void stZ032() {
        assertCompiles("stZ032.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: redefine should persist the last redefine in multiple
     * document or multiple redefine.
     */
    @Test
    @Tag("positive")
    public void stZ033() {
        assertCompiles("stZ033.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: redefine should persist the last redefine in multiple
     * document or multiple redefine.
     */
    @Test
    @Tag("positive")
    public void stZ034() {
        assertCompiles("stZ033.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: simpleType restriction with pattern should be the
     * intersaction of the base type and the derived type.
     */
    @Test
    @Tag("positive")
    public void stZ035() {
        assertCompiles("stZ035.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: simpleType restriction with pattern should be the
     * intersaction of the base type and the derived type.
     */
    @Test
    @Tag("positive")
    public void stZ036() {
        assertCompiles("stZ035.xsd");
    }

    /**
     * Legacy test case: stZ036.v
     */
    @Test
    @Tag("positive")
    public void stZ036_document() throws Exception {
        validDocument("stZ035.xsd", "stZ036.xml", "stz036-stZ036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ036_validationCheck() throws Exception {
        validationCheck("stZ035.xsd", "stZ036.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : xsd: simpleType restriction with pattern should be the
     * intersaction of the base type and the derived type.
     */
    @Test
    @Tag("positive")
    public void stZ037() {
        assertCompiles("stZ035.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : id="86521" description="missing name on simpleType
     */
    @Test
    @Tag("negative")
    public void stZ038() {
        assertCompilationFails("stZ038.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Defining a simpleType by restricting another simpleType
     */
    @Test
    @Tag("positive")
    public void stZ039() {
        assertCompiles("stZ039.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Using an xsd union in the definition of another
     */
    @Test
    @Tag("positive")
    public void stZ040() {
        assertCompiles("stZ040.xsd");
    }

    /**
     * Legacy test case: stZ040.v
     */
    @Test
    @Tag("positive")
    public void stZ040_document() throws Exception {
        validDocument("stZ040.xsd", "stZ040.xml", "stz040-stZ040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ040_validationCheck() throws Exception {
        validationCheck("stZ040.xsd", "stZ040.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : test extension on final for simpletypes
     */
    @Test
    @Tag("positive")
    public void stZ041() {
        assertCompiles("stZ041.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: enumeration of list of QName(s)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ042() throws Exception {
        checkSignature("stZ042.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ043() throws Exception {
        checkSignature("test107331_a.xsd");
    }

    /**
     * Legacy test case: stZ043.v
     */
    @Test
    @Tag("positive")
    public void stZ043_document() throws Exception {
        validDocument("test107331_a.xsd", "test107331_1.xml", "stz043-test107331_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ043_validationCheck() throws Exception {
        validationCheck("test107331_a.xsd", "test107331_1.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, head has abstract=true.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ044() throws Exception {
        checkSignature("test107331_b.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, Lists and Unions
     */
    @Test
    @Tag("positive")
    public void stZ045() {
        assertCompiles("test107331_c.xsd");
    }

    /**
     * Legacy test case: stZ045.v
     */
    @Test
    @Tag("positive")
    public void stZ045_document() throws Exception {
        validDocument("test107331_c.xsd", "test107331_2.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ045_validationCheck() throws Exception {
        validationCheck("test107331_c.xsd", "test107331_2.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, substituting anyST with anyST
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ046() throws Exception {
        checkSignature("test107331_d.xsd");
    }

    /**
     * Legacy test case: stZ046.v
     */
    @Test
    @Tag("positive")
    public void stZ046_document() throws Exception {
        validDocument("test107331_d.xsd", "test107331_3.xml", "stz046-test107331_3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ046_validationCheck() throws Exception {
        validationCheck("test107331_d.xsd", "test107331_3.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, CT with simpleContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ047() throws Exception {
        checkSignature("test107331_e.xsd");
    }

    /**
     * Legacy test case: stZ047.v
     */
    @Test
    @Tag("positive")
    public void stZ047_document() throws Exception {
        validDocument("test107331_e.xsd", "test107331_4.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ047_validationCheck() throws Exception {
        validationCheck("test107331_e.xsd", "test107331_4.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, CT with complexContent
     */
    @Test
    @Tag("negative")
    public void stZ048() {
        assertCompilationFails("test107331_f.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, complexcontent restr anyType
     */
    @Test
    @Tag("negative")
    public void stZ049() {
        assertCompilationFails("test107331_g.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, anySimpleType substituting anyType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ050() throws Exception {
        checkSignature("test107331_h.xsd");
    }

    /**
     * Legacy test case: stZ050.v
     */
    @Test
    @Tag("positive")
    public void stZ050_document() throws Exception {
        validDocument("test107331_h.xsd", "test107331_5.xml", "stz050-test107331_5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ050_validationCheck() throws Exception {
        validationCheck("test107331_h.xsd", "test107331_5.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with block=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ051() throws Exception {
        checkSignature("test107331_i.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with xsi:type (basic types)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ052() throws Exception {
        checkSignature("test107331_a.xsd");
    }

    /**
     * Legacy test case: stZ052.v
     */
    @Test
    @Tag("positive")
    public void stZ052_document() throws Exception {
        validDocument("test107331_a.xsd", "test107331_6.xml", "stz052-test107331_6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ052_validationCheck() throws Exception {
        validationCheck("test107331_a.xsd", "test107331_6.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with xsi:type (anyType)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ053() throws Exception {
        checkSignature("test107331_h.xsd");
    }

    /**
     * Legacy test case: stZ053.v
     */
    @Test
    @Tag("positive")
    public void stZ053_document() throws Exception {
        validDocument("test107331_h.xsd", "test107331_7.xml", "stz053-test107331_7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ053_validationCheck() throws Exception {
        validationCheck("test107331_h.xsd", "test107331_7.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with xsi:type (List Unions)
     */
    @Test
    @Tag("positive")
    public void stZ054() {
        assertCompiles("test107331_c.xsd");
    }

    /**
     * Legacy test case: stZ054.v
     */
    @Test
    @Tag("positive")
    public void stZ054_document() throws Exception {
        validDocument("test107331_c.xsd", "test107331_8.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ054_validationCheck() throws Exception {
        validationCheck("test107331_c.xsd", "test107331_8.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with xsi:type (CT with simplecontent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ055() throws Exception {
        checkSignature("test107331_e.xsd");
    }

    /**
     * Legacy test case: stZ055.v
     */
    @Test
    @Tag("positive")
    public void stZ055_document() throws Exception {
        validDocument("test107331_e.xsd", "test107331_9.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ055_validationCheck() throws Exception {
        validationCheck("test107331_e.xsd", "test107331_9.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anySimpleType as a valid data type for the head
     * element of a substitution group, with xsi:type=anyType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ056() throws Exception {
        checkSignature("test107331_a.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Need to permit anyType as a valid data type for the head element
     * of a substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ057() throws Exception {
        checkSignature("test107331_j.xsd");
    }

    /**
     * Legacy test case: stZ057.v
     */
    @Test
    @Tag("positive")
    public void stZ057_document() throws Exception {
        validDocument("test107331_j.xsd", "test107331_10.xml", "stz057-test107331_10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ057_validationCheck() throws Exception {
        validationCheck("test107331_j.xsd", "test107331_10.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: Valid restriction of a particle anySimpleType-&gt;union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ067() throws Exception {
        checkSignature("test109339_1.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: Valid restriction of a particle anySimpleType-&gt;union(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ068() throws Exception {
        checkSignature("test109339_2.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: Valid restriction of a particle anySimpleType-&gt;union(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ069() throws Exception {
        checkSignature("test109339_3.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: test an invalid fixed value for a union
     */
    @Test
    @Tag("negative")
    public void stZ070() {
        assertCompilationFails("stZ070.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : adding chameleon schemas that have unions without memberTypes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stZ071() throws Exception {
        checkSignature("test298668_a.xsd");
    }

    /**
     * Legacy test case: stZ071.v
     */
    @Test
    @Tag("positive")
    public void stZ071_document() throws Exception {
        validDocument("test298668_a.xsd", "test298668.xml", "stz071-test298668.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ071_validationCheck() throws Exception {
        validationCheck(List.of("test298668_a.xsd"), "test298668.xml", "test298668_a.xsd", "test298668_b.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: valid default value of a list of union with enumeration
     * facet
     */
    @Test
    @Tag("positive")
    public void stZ072() {
        assertCompiles("stZ072.xsd");
    }

    /**
     * Legacy test case: stZ072.v
     */
    @Test
    @Tag("positive")
    public void stZ072_document() throws Exception {
        validDocument("stZ072.xsd", "stZ072.xml", "stz072-stZ072.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ072_validationCheck() throws Exception {
        validationCheck("stZ072.xsd", "stZ072.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: valid xsi:type on a union type(2)
     */
    @Test
    @Tag("positive")
    public void stZ073b() {
        assertCompiles("stZ073b.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : chameleon lists and union of lists
     */
    @Test
    @Tag("positive")
    public void stZ074() {
        assertCompiles("stZ074_a.xsd");
    }

    /**
     * Legacy test case: stZ074.v
     */
    @Test
    @Tag("positive")
    public void stZ074_document() throws Exception {
        validDocument("stZ074_a.xsd", "stZ074.xml", "stz074-stZ074.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ074_validationCheck() throws Exception {
        validationCheck(List.of("stZ074_a.xsd"), "stZ074.xml", "stZ074_a.xsd", "stZ074_b.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : XSD: xs:NOTATION type on elements
     */
    @Test
    @Tag("positive")
    public void stZ075() {
        assertCompiles("stZ075.xsd");
    }

    /**
     * Legacy test case: stZ075.v
     */
    @Test
    @Tag("positive")
    public void stZ075_document() throws Exception {
        validDocument("stZ075.xsd", "stZ075.xml", "stz075-stZ075.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stZ075_validationCheck() throws Exception {
        validationCheck("stZ075.xsd", "stZ075.xml");
    }
}
