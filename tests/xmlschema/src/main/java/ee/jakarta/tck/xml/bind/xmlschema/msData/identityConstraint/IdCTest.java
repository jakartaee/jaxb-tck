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

package ee.jakarta.tck.xml.bind.xmlschema.msData.identityConstraint;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/identityConstraint/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class IdCTest extends MultiSchemaTestSupport {

    public IdCTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyrefName'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC001() throws Exception {
        checkSignature("idC001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyrefName' , another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void idC002() {
        assertCompilationFails("idC002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyrefName' , an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC003() throws Exception {
        checkSignature("idC003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyrefName' , an imported object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC004() throws Exception {
        checkSignature("idC004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyrefName' , a redefined object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC005() throws Exception {
        checkSignature("idC005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = '' , name
     * attribute = 'keyrefName'
     */
    @Test
    @Tag("negative")
    public void idC006() {
        assertCompilationFails("idC006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = '123' ,
     * name attribute = 'keyrefName'
     */
    @Test
    @Tag("negative")
    public void idC007() {
        assertCompilationFails("idC007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with optional attribute id = 'foo123' ,
     * name attribute='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC008() throws Exception {
        checkSignature("idC008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC009() throws Exception {
        checkSignature("idC009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , attribute object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC010() throws Exception {
        checkSignature("idC010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , element object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC011() throws Exception {
        checkSignature("idC011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , simpleType object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC012() throws Exception {
        checkSignature("idC012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , complexType object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC013() throws Exception {
        checkSignature("idC013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , group object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC014() throws Exception {
        checkSignature("idC014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , notation object with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC015() throws Exception {
        checkSignature("idC015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , another unique idConstraint object with a name="keyrefName"
     */
    @Test
    @Tag("negative")
    public void idC016() {
        assertCompilationFails("idC016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , another key idConstraint object with a name="keyrefName"
     */
    @Test
    @Tag("negative")
    public void idC017() {
        assertCompilationFails("idC017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , another keyref idConstraint object with a name="keyrefName"
     */
    @Test
    @Tag("negative")
    public void idC018() {
        assertCompilationFails("idC018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , another keyref idConstraint object in a different targetNamespace with a name="keyrefName"
     */
    @Test
    @Tag("positive")
    public void idC019() {
        assertCompiles("idC019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is defined globally
     */
    @Test
    @Tag("negative")
    public void idC020() {
        assertCompilationFails("idC020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of attribute
     */
    @Test
    @Tag("negative")
    public void idC021() {
        assertCompilationFails("idC021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC022() throws Exception {
        checkSignature("idC022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of complexType
     */
    @Test
    @Tag("negative")
    public void idC023() {
        assertCompilationFails("idC023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of attributeGroup
     */
    @Test
    @Tag("negative")
    public void idC024() {
        assertCompilationFails("idC024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of group
     */
    @Test
    @Tag("negative")
    public void idC025() {
        assertCompilationFails("idC025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of choice
     */
    @Test
    @Tag("negative")
    public void idC026() {
        assertCompilationFails("idC026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of all
     */
    @Test
    @Tag("negative")
    public void idC027() {
        assertCompilationFails("idC027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of sequence
     */
    @Test
    @Tag("negative")
    public void idC028() {
        assertCompilationFails("idC028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name =
     * 'keyrefName' , object is a child of simpleType
     */
    @Test
    @Tag("negative")
    public void idC029() {
        assertCompilationFails("idC029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name = 'a:b'
     */
    @Test
    @Tag("negative")
    public void idC030() {
        assertCompilationFails("idC030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name = ''
     */
    @Test
    @Tag("negative")
    public void idC031() {
        assertCompilationFails("idC031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name = '1foo'
     */
    @Test
    @Tag("negative")
    public void idC032() {
        assertCompilationFails("idC032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name = '_foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC033() throws Exception {
        checkSignature("idC033.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with mandatory attribute name = '_1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC034() throws Exception {
        checkSignature("idC034.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with id, name and refer (referenced key
     * element exists in local namespace) attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC035() throws Exception {
        checkSignature("idC035.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with id, name and refer (referenced key
     * element exists in target namespace) attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC036() throws Exception {
        checkSignature("idC036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with id, name and refer (referenced key
     * element does not exist) attributes
     */
    @Test
    @Tag("negative")
    public void idC038() {
        assertCompilationFails("idC038.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref Declaration with attribute of non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC039() throws Exception {
        checkSignature("idC039.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of single annotation
     */
    @Test
    @Tag("negative")
    public void idC040() {
        assertCompilationFails("idC040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content with two annotations
     */
    @Test
    @Tag("negative")
    public void idC041() {
        assertCompilationFails("idC041.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of selector
     */
    @Test
    @Tag("negative")
    public void idC042() {
        assertCompilationFails("idC042.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of selector and field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC043() throws Exception {
        checkSignature("idC043.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of annotation then selector and
     * then field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC044() throws Exception {
        checkSignature("idC044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of selector then annotation and
     * then field
     */
    @Test
    @Tag("negative")
    public void idC045() {
        assertCompilationFails("idC045.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of selector then field and then
     * annotation
     */
    @Test
    @Tag("negative")
    public void idC046() {
        assertCompilationFails("idC046.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of annotation then field and then
     * selector
     */
    @Test
    @Tag("negative")
    public void idC047() {
        assertCompilationFails("idC047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of selector and then two fields
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idC048() throws Exception {
        checkSignature("idC048.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of two selectors and then a field
     */
    @Test
    @Tag("negative")
    public void idC049() {
        assertCompilationFails("idC049.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of field
     */
    @Test
    @Tag("negative")
    public void idC050() {
        assertCompilationFails("idC050.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of annotation then field
     */
    @Test
    @Tag("negative")
    public void idC051() {
        assertCompilationFails("idC051.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of two fields
     */
    @Test
    @Tag("negative")
    public void idC052() {
        assertCompilationFails("idC052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of attribute
     */
    @Test
    @Tag("negative")
    public void idC053() {
        assertCompilationFails("idC053.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of element
     */
    @Test
    @Tag("negative")
    public void idC054() {
        assertCompilationFails("idC054.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of simpleType
     */
    @Test
    @Tag("negative")
    public void idC055() {
        assertCompilationFails("idC055.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of complexType
     */
    @Test
    @Tag("negative")
    public void idC056() {
        assertCompilationFails("idC056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of unique
     */
    @Test
    @Tag("negative")
    public void idC057() {
        assertCompilationFails("idC057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of key
     */
    @Test
    @Tag("negative")
    public void idC058() {
        assertCompilationFails("idC058.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of keyref
     */
    @Test
    @Tag("negative")
    public void idC059() {
        assertCompilationFails("idC059.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of all
     */
    @Test
    @Tag("negative")
    public void idC060() {
        assertCompilationFails("idC060.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of choice
     */
    @Test
    @Tag("negative")
    public void idC061() {
        assertCompilationFails("idC061.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of sequence
     */
    @Test
    @Tag("negative")
    public void idC062() {
        assertCompilationFails("idC062.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref element, content of any
     */
    @Test
    @Tag("negative")
    public void idC063() {
        assertCompilationFails("idC063.xsd");
    }
}
