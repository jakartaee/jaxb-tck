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
public class IdBTest extends MultiSchemaTestSupport {

    public IdBTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyName'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB001() throws Exception {
        checkSignature("idB001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyName' , another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void idB002() {
        assertCompilationFails("idB002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyName' , an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB003() throws Exception {
        checkSignature("idB003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyName' , an imported object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB004() throws Exception {
        checkSignature("idB004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute = 'keyName' , a redefined object with and ID='foo123'
     */
    @Test
    @Tag("negative")
    public void idB005() {
        assertCompilationFails("idB005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = '' , name
     * attribute = 'keyName'
     */
    @Test
    @Tag("negative")
    public void idB006() {
        assertCompilationFails("idB006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = '123' , name
     * attribute = 'keyName'
     */
    @Test
    @Tag("negative")
    public void idB007() {
        assertCompilationFails("idB007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with optional attribute id = 'foo123' ,
     * name attribute='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB008() throws Exception {
        checkSignature("idB008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB009() throws Exception {
        checkSignature("idB009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * attribute object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB010() throws Exception {
        checkSignature("idB010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * element object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB011() throws Exception {
        checkSignature("idB011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * simpleType object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB012() throws Exception {
        checkSignature("idB012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * complexType object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB013() throws Exception {
        checkSignature("idB013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * group object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB014() throws Exception {
        checkSignature("idB014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * notation object with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB015() throws Exception {
        checkSignature("idB015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * another unique idConstraint object with a name="keyName"
     */
    @Test
    @Tag("negative")
    public void idB016() {
        assertCompilationFails("idB016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * another key idConstraint object with a name="keyName"
     */
    @Test
    @Tag("negative")
    public void idB017() {
        assertCompilationFails("idB017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * another key idConstraint object in a different targetNamespace with a name="keyName"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB018() throws Exception {
        checkSignature("idB018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * another keyref idConstraint object with a name="keyName"
     */
    @Test
    @Tag("negative")
    public void idB019() {
        assertCompilationFails("idB019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is defined globally
     */
    @Test
    @Tag("negative")
    public void idB020() {
        assertCompilationFails("idB020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of attribute
     */
    @Test
    @Tag("negative")
    public void idB021() {
        assertCompilationFails("idB021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB022() throws Exception {
        checkSignature("idB022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of complexType
     */
    @Test
    @Tag("negative")
    public void idB023() {
        assertCompilationFails("idB023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of attributeGroup
     */
    @Test
    @Tag("negative")
    public void idB024() {
        assertCompilationFails("idB024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of group
     */
    @Test
    @Tag("negative")
    public void idB025() {
        assertCompilationFails("idB025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of choice
     */
    @Test
    @Tag("negative")
    public void idB026() {
        assertCompilationFails("idB026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of all
     */
    @Test
    @Tag("negative")
    public void idB027() {
        assertCompilationFails("idB027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of sequence
     */
    @Test
    @Tag("negative")
    public void idB028() {
        assertCompilationFails("idB028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'keyName' ,
     * object is a child of simpleType
     */
    @Test
    @Tag("negative")
    public void idB029() {
        assertCompilationFails("idB029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = 'a:b'
     */
    @Test
    @Tag("negative")
    public void idB030() {
        assertCompilationFails("idB030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = ''
     */
    @Test
    @Tag("negative")
    public void idB031() {
        assertCompilationFails("idB031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = '1foo'
     */
    @Test
    @Tag("negative")
    public void idB032() {
        assertCompilationFails("idB032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = '_foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB033() throws Exception {
        checkSignature("idB033.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with mandatory attribute name = '_1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB034() throws Exception {
        checkSignature("idB034.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with id, name and refer attributes
     */
    @Test
    @Tag("negative")
    public void idB035() {
        assertCompilationFails("idB035.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key Declaration with attribute of non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB036() throws Exception {
        checkSignature("idB036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of single annotation
     */
    @Test
    @Tag("negative")
    public void idB037() {
        assertCompilationFails("idB037.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content with two annotations
     */
    @Test
    @Tag("negative")
    public void idB038() {
        assertCompilationFails("idB038.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of selector
     */
    @Test
    @Tag("negative")
    public void idB039() {
        assertCompilationFails("idB039.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of selector and field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB040() throws Exception {
        checkSignature("idB040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of annotation then selector and then
     * field
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB041() throws Exception {
        checkSignature("idB041.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of selector then annotation and then
     * field
     */
    @Test
    @Tag("negative")
    public void idB042() {
        assertCompilationFails("idB042.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of selector then field and then
     * annotation
     */
    @Test
    @Tag("negative")
    public void idB043() {
        assertCompilationFails("idB043.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of annotation then field and then
     * selector
     */
    @Test
    @Tag("negative")
    public void idB044() {
        assertCompilationFails("idB044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of selector and then two fields
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idB045() throws Exception {
        checkSignature("idB045.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of two selectors and then a field
     */
    @Test
    @Tag("negative")
    public void idB046() {
        assertCompilationFails("idB046.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of field
     */
    @Test
    @Tag("negative")
    public void idB047() {
        assertCompilationFails("idB047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of annotation then field
     */
    @Test
    @Tag("negative")
    public void idB048() {
        assertCompilationFails("idB048.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of two fields
     */
    @Test
    @Tag("negative")
    public void idB049() {
        assertCompilationFails("idB049.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of attribute
     */
    @Test
    @Tag("negative")
    public void idB050() {
        assertCompilationFails("idB050.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of element
     */
    @Test
    @Tag("negative")
    public void idB051() {
        assertCompilationFails("idB051.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of simpleType
     */
    @Test
    @Tag("negative")
    public void idB052() {
        assertCompilationFails("idB052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of complexType
     */
    @Test
    @Tag("negative")
    public void idB053() {
        assertCompilationFails("idB053.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of unique
     */
    @Test
    @Tag("negative")
    public void idB054() {
        assertCompilationFails("idB054.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of key
     */
    @Test
    @Tag("negative")
    public void idB055() {
        assertCompilationFails("idB055.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of keyref
     */
    @Test
    @Tag("negative")
    public void idB056() {
        assertCompilationFails("idB056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of all
     */
    @Test
    @Tag("negative")
    public void idB057() {
        assertCompilationFails("idB057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of choice
     */
    @Test
    @Tag("negative")
    public void idB058() {
        assertCompilationFails("idB058.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of sequence
     */
    @Test
    @Tag("negative")
    public void idB059() {
        assertCompilationFails("idB059.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key element, content of any
     */
    @Test
    @Tag("negative")
    public void idB060() {
        assertCompilationFails("idB060.xsd");
    }
}
