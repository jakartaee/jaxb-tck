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
public class IdATest extends MultiSchemaTestSupport {

    public IdATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'idName'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA001() throws Exception {
        checkSignature("idA001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'idName' , another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void idA002() {
        assertCompilationFails("idA002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'idName' , an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA003() throws Exception {
        checkSignature("idA003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'idName' , an imported object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA004() throws Exception {
        checkSignature("idA004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'idName' , a redefined object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA005() throws Exception {
        checkSignature("idA005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = '' , name
     * attribute = 'idName'
     */
    @Test
    @Tag("negative")
    public void idA006() {
        assertCompilationFails("idA006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = '123' ,
     * name attribute = 'idName'
     */
    @Test
    @Tag("negative")
    public void idA007() {
        assertCompilationFails("idA007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with optional attribute id = 'foo123' ,
     * name attribute='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA008() throws Exception {
        checkSignature("idA008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA009() throws Exception {
        checkSignature("idA009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , attribute object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA010() throws Exception {
        checkSignature("idA010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , element object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA011() throws Exception {
        checkSignature("idA011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , simpleType object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA012() throws Exception {
        checkSignature("idA012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , complexType object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA013() throws Exception {
        checkSignature("idA013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , group object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA014() throws Exception {
        checkSignature("idA014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , notation object with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA015() throws Exception {
        checkSignature("idA015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , another unique idConstraint object with a name="fooID"
     */
    @Test
    @Tag("negative")
    public void idA016() {
        assertCompilationFails("idA016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , another unique idConstraint object in a different targetNamespace with a name="fooID"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA017() throws Exception {
        checkSignature("idA017.xsd", "idA017a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , another key idConstraint object with a name="fooID"
     */
    @Test
    @Tag("negative")
    public void idA018() {
        assertCompilationFails("idA018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , another keyref idConstraint object with a name="fooID"
     */
    @Test
    @Tag("negative")
    public void idA019() {
        assertCompilationFails("idA019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is defined globally
     */
    @Test
    @Tag("negative")
    public void idA020() {
        assertCompilationFails("idA020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of attribute
     */
    @Test
    @Tag("negative")
    public void idA021() {
        assertCompilationFails("idA021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA022() throws Exception {
        checkSignature("idA022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of complexType
     */
    @Test
    @Tag("negative")
    public void idA023() {
        assertCompilationFails("idA023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of attributeGroup
     */
    @Test
    @Tag("negative")
    public void idA024() {
        assertCompilationFails("idA024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of group
     */
    @Test
    @Tag("negative")
    public void idA025() {
        assertCompilationFails("idA025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of choice
     */
    @Test
    @Tag("negative")
    public void idA026() {
        assertCompilationFails("idA026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of all
     */
    @Test
    @Tag("negative")
    public void idA027() {
        assertCompilationFails("idA027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of sequence
     */
    @Test
    @Tag("negative")
    public void idA028() {
        assertCompilationFails("idA028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'fooID'
     * , object is a child of simpleType
     */
    @Test
    @Tag("negative")
    public void idA029() {
        assertCompilationFails("idA029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = 'a:b'
     */
    @Test
    @Tag("negative")
    public void idA030() {
        assertCompilationFails("idA030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = ''
     */
    @Test
    @Tag("negative")
    public void idA031() {
        assertCompilationFails("idA031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = '1foo'
     */
    @Test
    @Tag("negative")
    public void idA032() {
        assertCompilationFails("idA032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = '_foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA033() throws Exception {
        checkSignature("idA033.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with mandatory attribute name = '_1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA034() throws Exception {
        checkSignature("idA034.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with id, name and refer attributes
     */
    @Test
    @Tag("negative")
    public void idA035() {
        assertCompilationFails("idA035.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique Declaration with attribute of non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA036() throws Exception {
        checkSignature("idA036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of single annotation
     */
    @Test
    @Tag("negative")
    public void idA037() {
        assertCompilationFails("idA037.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content with two annotations
     */
    @Test
    @Tag("negative")
    public void idA038() {
        assertCompilationFails("idA038.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of selector
     */
    @Test
    @Tag("negative")
    public void idA039() {
        assertCompilationFails("idA039.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of selector and field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA040() throws Exception {
        checkSignature("idA040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of annotation then selector and
     * then field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA041() throws Exception {
        checkSignature("idA041.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of selector then annotation and
     * then field
     */
    @Test
    @Tag("negative")
    public void idA042() {
        assertCompilationFails("idA042.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of selector then field and then
     * annotation
     */
    @Test
    @Tag("negative")
    public void idA043() {
        assertCompilationFails("idA043.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of annotation then field and then
     * selector
     */
    @Test
    @Tag("negative")
    public void idA044() {
        assertCompilationFails("idA044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of selector and then two fields
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idA045() throws Exception {
        checkSignature("idA045.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of two selectors and then a field
     */
    @Test
    @Tag("negative")
    public void idA046() {
        assertCompilationFails("idA046.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of field
     */
    @Test
    @Tag("negative")
    public void idA047() {
        assertCompilationFails("idA047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of annotation then field
     */
    @Test
    @Tag("negative")
    public void idA048() {
        assertCompilationFails("idA048.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of two fields
     */
    @Test
    @Tag("negative")
    public void idA049() {
        assertCompilationFails("idA049.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of attribute
     */
    @Test
    @Tag("negative")
    public void idA050() {
        assertCompilationFails("idA050.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of element
     */
    @Test
    @Tag("negative")
    public void idA051() {
        assertCompilationFails("idA051.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of simpleType
     */
    @Test
    @Tag("negative")
    public void idA052() {
        assertCompilationFails("idA052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of complexType
     */
    @Test
    @Tag("negative")
    public void idA053() {
        assertCompilationFails("idA053.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of unique
     */
    @Test
    @Tag("negative")
    public void idA054() {
        assertCompilationFails("idA054.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of key
     */
    @Test
    @Tag("negative")
    public void idA055() {
        assertCompilationFails("idA055.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of keyref
     */
    @Test
    @Tag("negative")
    public void idA056() {
        assertCompilationFails("idA056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of all
     */
    @Test
    @Tag("negative")
    public void idA057() {
        assertCompilationFails("idA057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of choice
     */
    @Test
    @Tag("negative")
    public void idA058() {
        assertCompilationFails("idA058.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of sequence
     */
    @Test
    @Tag("negative")
    public void idA059() {
        assertCompilationFails("idA059.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique element, content of any
     */
    @Test
    @Tag("negative")
    public void idA060() {
        assertCompilationFails("idA060.xsd");
    }
}
