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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attributeGroup;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attributeGroup/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Group_Definitions">cAttribute_Group_Definitions</a>
 */
public class AttgCTest extends MultiSchemaTestSupport {

    public AttgCTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attributegroup");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: cannot have ref attribute
     * on global, parent is schema, ref='name of a global attribute group '
     */
    @Test
    @Tag("negative")
    public void attgC001() {
        assertCompilationFails("attgC001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref='name of attribute group declared inside a redefine', and xml instant
     * has value different what is defined as fixed in the redefined attributeGroup.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC006() throws Exception {
        checkSignature("attgC006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref='name of attribute group declared inside a redefine', and xml instant
     * has value same as what is defined as fixed in the redefined attributeGroup.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC007() throws Exception {
        checkSignature("attgC007.xsd");
    }

    /**
     * Legacy test case: attgC007.v
     */
    @Test
    @Tag("positive")
    public void attgC007_document() throws Exception {
        validDocument("attgC007.xsd", "attgC007.xml", "attgc007-attgC007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC007_validationCheck() throws Exception {
        validationCheck(List.of("attgC007.xsd"), "attgC007.xml", "attgC007.xsd", "attgC007vRed.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref='foo (not a valid reference to an attributeGroup)'
     */
    @Test
    @Tag("negative")
    public void attgC008() {
        assertCompilationFails("attgC008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref=''
     */
    @Test
    @Tag("negative")
    public void attgC009() {
        assertCompilationFails("attgC009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: self referencing,
     * name="test", has child attributeGroup that also has, parent is attributeGroup, ref='test'
     */
    @Test
    @Tag("negative")
    public void attgC010() {
        assertCompilationFails("attgC010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref='foo (a name of a global attribute)'
     */
    @Test
    @Tag("negative")
    public void attgC011() {
        assertCompilationFails("attgC011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is attributeGroup, ref='very very log string ( more than 9999 chars)'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC012() throws Exception {
        checkSignature("attgC012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is complexType,
     * ref='name of a global attribute group declared at the beginning of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC013() throws Exception {
        checkSignature("attgC013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is complexType,
     * ref='name of a global attribute group from imported xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC014() throws Exception {
        checkSignature("attgC014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is complexType,
     * ref='name of a global attribute group from included xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC015() throws Exception {
        checkSignature("attgC015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref='name of global attribute group declared at the end of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC016() throws Exception {
        checkSignature("attgC016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref='name of attribute group declared inside a redefine'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC017() throws Exception {
        checkSignature("attgC017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref='foo (not a valid reference to an attributeGroup)'
     */
    @Test
    @Tag("negative")
    public void attgC018() {
        assertCompilationFails("attgC018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref=''
     */
    @Test
    @Tag("negative")
    public void attgC019() {
        assertCompilationFails("attgC019.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: self referencing,
     * name="test", has child attributeGroup that also has, parent is complexType, ref='test'
     */
    @Test
    @Tag("negative")
    public void attgC020() {
        assertCompilationFails("attgC020.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref='foo (a name of a global attribute)'
     */
    @Test
    @Tag("negative")
    public void attgC021() {
        assertCompilationFails("attgC021.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is complexType, ref='very very log string ( more than 9999 chars)'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC022() throws Exception {
        checkSignature("attgC022.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is extension,
     * ref='name of a global attribute group declared at the beginning of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC023() throws Exception {
        checkSignature("attgC023.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is extension,
     * ref='name of a global attribute group from imported xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC024() throws Exception {
        checkSignature("attgC024.xsd");
    }

    /**
     * Legacy test case: attgC024.v
     */
    @Test
    @Tag("positive")
    public void attgC024_document() throws Exception {
        validDocument("attgC024.xsd", "attgC024.xml", "attgc024-attgC024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC024_validationCheck() throws Exception {
        validationCheck(List.of("attgC024.xsd"), "attgC024.xml", "attgC024.xsd", "attgC024.imp");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is extension,
     * ref='name of a global attribute group from included xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC025() throws Exception {
        checkSignature("attgC025.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is extension,
     * ref='name of a global attribute group from included xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC026() throws Exception {
        checkSignature("attgC026.xsd");
    }

    /**
     * Legacy test case: attgC026.v
     */
    @Test
    @Tag("positive")
    public void attgC026_document() throws Exception {
        validDocument("attgC026.xsd", "attgC026.xml", "attgc026-attgC026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC026_validationCheck() throws Exception {
        validationCheck(List.of("attgC026.xsd"), "attgC026.xml", "attgC026.xsd", "attgC026vInc.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref='name of global attribute group declared at the end of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC027() throws Exception {
        checkSignature("attgC027.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref='name of attribute group declared inside a redefine'
     */
    @Test
    @Tag("negative")
    public void attgC028() {
        assertCompilationFails("attgC028.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref='foo (not a valid reference to an attributeGroup)'
     */
    @Test
    @Tag("negative")
    public void attgC029() {
        assertCompilationFails("attgC029.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref=''
     */
    @Test
    @Tag("negative")
    public void attgC030() {
        assertCompilationFails("attgC030.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: self referencing,
     * name="test", has child attributeGroup that also has, parent is extension, ref='test'
     */
    @Test
    @Tag("negative")
    public void attgC031() {
        assertCompilationFails("attgC031.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref='foo (a name of a global attribute)'
     */
    @Test
    @Tag("negative")
    public void attgC032() {
        assertCompilationFails("attgC032.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is extension, ref='very very log string ( more than 9999 chars)'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC033() throws Exception {
        checkSignature("attgC033.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is redefine,
     * ref='name of a global attribute group declared at the beginning of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC034() throws Exception {
        checkSignature("attgC034.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is redefine,
     * ref='name of a global attribute group from imported xsd'
     */
    @Test
    @Tag("positive")
    public void attgC035() {
        assertCompiles("attgC035.xsd");
    }

    /**
     * Legacy test case: attgC035.v
     */
    @Test
    @Tag("positive")
    public void attgC035_document() throws Exception {
        validDocument("attgC035.xsd", "attgC035.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC035_validationCheck() throws Exception {
        validationCheck(List.of("attgC035.xsd"), "attgC035.xml", "attgC035.xsd", "attgC035.imp", "attgC035.red");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: parent is redefine,
     * ref='name of a global attribute group from included xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC036() throws Exception {
        checkSignature("attgC036.xsd");
    }

    /**
     * Legacy test case: attgC036.v
     */
    @Test
    @Tag("positive")
    public void attgC036_document() throws Exception {
        validDocument("attgC036.xsd", "attgC036.xml", "attgc036-attgC036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC036_validationCheck() throws Exception {
        validationCheck(List.of("attgC036.xsd"), "attgC036.xml", "attgC036.xsd", "attgC036.inc", "attgC036.red");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref='name of global attribute group declared at the end of xsd'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC037() throws Exception {
        checkSignature("attgC037.xsd");
    }

    /**
     * Legacy test case: attgC037.v
     */
    @Test
    @Tag("positive")
    public void attgC037_document() throws Exception {
        validDocument("attgC037.xsd", "attgC037.xml", "attgc037-attgC037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC037_validationCheck() throws Exception {
        validationCheck(List.of("attgC037.xsd"), "attgC037.xml", "attgC037.xsd", "attgC035.red");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref='name of attribute group declared inside a redefine'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC038() throws Exception {
        checkSignature("attgC038.xsd");
    }

    /**
     * Legacy test case: attgC038.v
     */
    @Test
    @Tag("positive")
    public void attgC038_document() throws Exception {
        validDocument("attgC038.xsd", "attgC038.xml", "attgc038-attgC038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgC038_validationCheck() throws Exception {
        validationCheck(List.of("attgC038.xsd"), "attgC038.xml", "attgC038.xsd", "attgC038v1.red", "attgC038v2.red");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref='foo (not a valid reference to an attributeGroup)'
     */
    @Test
    @Tag("negative")
    public void attgC039() {
        assertCompilationFails("attgC039.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref=''
     */
    @Test
    @Tag("negative")
    public void attgC040() {
        assertCompilationFails("attgC040.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: circular Ref is allow if
     * parent is redefine, name="test", has child attributeGroup that also has, parent is redefine, ref='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC041() throws Exception {
        checkSignature("attgC041.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref='foo (a name of a global attribute)'
     */
    @Test
    @Tag("negative")
    public void attgC042() {
        assertCompilationFails("attgC042.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: can only reference global
     * attributeGroup parent is redefine, ref='very very log string ( more than 9999 chars)'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC043() throws Exception {
        checkSignature("attgC043.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with two attributeGroup as children, both has
     * ref="foo"
     */
    @Test
    @Tag("negative")
    public void attgC044() {
        assertCompilationFails("attgC044.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with name="foo", complexType with name='foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgC045() throws Exception {
        checkSignature("attgC045.xsd");
    }
}
