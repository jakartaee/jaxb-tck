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

package ee.jakarta.tck.xml.bind.xmlschema.msData.element;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/element/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cElement_Declarations">cElement_Declarations</a>
 */
public class ElementOther_2Test extends MultiSchemaTestSupport {

    public ElementOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with its schema
     * elementFormDefault='qualified unqualified'
     */
    @Test
    @Tag("negative")
    public void elemH006() {
        assertCompilationFails("elemH006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with id='foo25'
     */
    @Test
    @Tag("positive")
    public void elemI001() {
        assertCompiles("elemI001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with id='_foo-2.5'
     */
    @Test
    @Tag("positive")
    public void elemI002() {
        assertCompiles("elemI002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with id='25'
     */
    @Test
    @Tag("negative")
    public void elemI003() {
        assertCompilationFails("elemI003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with id=''
     */
    @Test
    @Tag("negative")
    public void elemI004() {
        assertCompilationFails("elemI004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Duplicate ID="foo25" where foo25 is
     * already exists
     */
    @Test
    @Tag("negative")
    public void elemI005() {
        assertCompilationFails("elemI005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='10'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ002() throws Exception {
        checkSignature("elemJ002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='32767'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ003() throws Exception {
        checkSignature("elemJ003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='unbounded'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ004() throws Exception {
        checkSignature("elemJ004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='010'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ005() throws Exception {
        checkSignature("elemJ005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs=''
     */
    @Test
    @Tag("negative")
    public void elemJ006() {
        assertCompilationFails("elemJ006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='-1'
     */
    @Test
    @Tag("negative")
    public void elemJ007() {
        assertCompilationFails("elemJ007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with maxOccurs='Unbounded'
     */
    @Test
    @Tag("negative")
    public void elemJ008() {
        assertCompilationFails("elemJ008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='0'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ009() throws Exception {
        checkSignature("elemJ009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='10'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ010() throws Exception {
        checkSignature("elemJ010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='32767'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ011() throws Exception {
        checkSignature("elemJ011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='unbounded'
     */
    @Test
    @Tag("negative")
    public void elemJ012() {
        assertCompilationFails("elemJ012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='010'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ013() throws Exception {
        checkSignature("elemJ013.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs=''
     */
    @Test
    @Tag("negative")
    public void elemJ014() {
        assertCompilationFails("elemJ014.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='-1'
     */
    @Test
    @Tag("negative")
    public void elemJ015() {
        assertCompilationFails("elemJ015.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs='Unbounded'
     */
    @Test
    @Tag("negative")
    public void elemJ016() {
        assertCompilationFails("elemJ016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs="0" maxOccurs="0"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ017() throws Exception {
        checkSignature("elemJ017.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs="1" maxOccurs="2"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ018() throws Exception {
        checkSignature("elemJ018.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs="2" maxOccurs="1"
     */
    @Test
    @Tag("negative")
    public void elemJ019() {
        assertCompilationFails("elemJ019.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs="unbounded"
     * maxOccurs="unbounded"
     */
    @Test
    @Tag("negative")
    public void elemJ020() {
        assertCompilationFails("elemJ020.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with minOccurs="0" maxOccurs="9"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemJ021() throws Exception {
        checkSignature("elemJ021.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable='true'
     */
    @Test
    @Tag("positive")
    public void elemK001() {
        assertCompiles("elemK001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable='false'
     */
    @Test
    @Tag("positive")
    public void elemK002() {
        assertCompiles("elemK002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable=''
     */
    @Test
    @Tag("negative")
    public void elemK003() {
        assertCompilationFails("elemK003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable='True'
     */
    @Test
    @Tag("negative")
    public void elemK004() {
        assertCompilationFails("elemK004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable='False'
     */
    @Test
    @Tag("negative")
    public void elemK005() {
        assertCompilationFails("elemK005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with nillable='true false'
     */
    @Test
    @Tag("negative")
    public void elemK006() {
        assertCompilationFails("elemK006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element using nullable attribute, invalid
     * cas.
     */
    @Test
    @Tag("negative")
    public void elemK007() {
        assertCompilationFails("elemK007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with ref='foo' with foo is a
     * declared element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemL001() throws Exception {
        checkSignature("elemL001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with ref='foo' with foo is an
     * attribute
     */
    @Test
    @Tag("negative")
    public void elemL002() {
        assertCompilationFails("elemL002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with ref='foo' refering to itself
     */
    @Test
    @Tag("negative")
    public void elemL003() {
        assertCompilationFails("elemL003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with ref='foo' 'foo' is circular
     * referenced
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemL004() throws Exception {
        checkSignature("elemL004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with type="foo" with foo is a
     * declared type
     */
    @Test
    @Tag("positive")
    public void elemM001() {
        assertCompiles("elemM001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with type="foo" with foo is an
     * attribute
     */
    @Test
    @Tag("negative")
    public void elemM002() {
        assertCompilationFails("elemM002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with type="foo", foo is circular
     * referenced
     */
    @Test
    @Tag("negative")
    public void elemM003() {
        assertCompilationFails("elemM003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with type="foo", type and
     * attribute both are declared as foo
     */
    @Test
    @Tag("positive")
    public void elemM004() {
        assertCompiles("elemM004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Clash with ref="foo" and type="foo"
     */
    @Test
    @Tag("negative")
    public void elemM005() {
        assertCompilationFails("elemM005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with key element
     */
    @Test
    @Tag("positive")
    public void elemN001() {
        assertCompiles("elemN001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with keyref element
     */
    @Test
    @Tag("positive")
    public void elemN002() {
        assertCompiles("elemN002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with unique element
     */
    @Test
    @Tag("positive")
    public void elemN003() {
        assertCompiles("elemN003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with an attribute that has a
     * non-schema namespace, a:b="c" where xmlns:a="foo" in xsd:schema
     */
    @Test
    @Tag("positive")
    public void elemN004() {
        assertCompiles("elemN004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with a non-schema namespace a:b=c
     */
    @Test
    @Tag("positive")
    public void elemN005() {
        assertCompiles("elemN005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with an attribute foo="bar" where
     * foo is a random attribute
     */
    @Test
    @Tag("negative")
    public void elemN006() {
        assertCompilationFails("elemN006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with default and fixed present
     */
    @Test
    @Tag("negative")
    public void elemP001() {
        assertCompilationFails("elemP001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent with
     * default and fixed present
     */
    @Test
    @Tag("negative")
    public void elemP002() {
        assertCompilationFails("elemP002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent and name
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemP003() throws Exception {
        checkSignature("elemP003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent and ref
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemP004() throws Exception {
        checkSignature("elemP004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent and
     * nothing else
     */
    @Test
    @Tag("negative")
    public void elemP005() {
        assertCompilationFails("elemP005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent, and ref
     * and name
     */
    @Test
    @Tag("negative")
    public void elemP006() {
        assertCompilationFails("elemP006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent,
     * complexType child and ref
     */
    @Test
    @Tag("negative")
    public void elemP007() {
        assertCompilationFails("elemP007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent,
     * simpleType child and ref
     */
    @Test
    @Tag("negative")
    public void elemP008() {
        assertCompilationFails("elemP008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType parent, type and
     * ref
     */
    @Test
    @Tag("negative")
    public void elemP009() {
        assertCompilationFails("elemP009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with
     * form=qualified and explicitly qualified elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemR001() throws Exception {
        checkSignature("elemR001.xsd");
    }

    /**
     * Legacy test case: elemR001.v
     */
    @Test
    @Tag("positive")
    public void elemR001_document() throws Exception {
        validDocument("elemR001.xsd", "elemR001.xml", "elemr001-elemR001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemR001_validationCheck() throws Exception {
        validationCheck("elemR001.xsd", "elemR001.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with
     * form=qualified and default qualified elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemR002() throws Exception {
        checkSignature("elemR002.xsd");
    }

    /**
     * Legacy test case: elemR002.v
     */
    @Test
    @Tag("positive")
    public void elemR002_document() throws Exception {
        validDocument("elemR002.xsd", "elemR002.xml", "elemr002-elemR002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemR002_validationCheck() throws Exception {
        validationCheck("elemR002.xsd", "elemR002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with
     * form=qualified and unqualified elements
     */
    @Test
    @Tag("negative")
    public void elemR003() {
        assertCompilationFails("elemR003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with schema's
     * elementFormDefault=qualified and explicitly qualified elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemR004() throws Exception {
        checkSignature("elemR004.xsd");
    }

    /**
     * Legacy test case: elemR004.v
     */
    @Test
    @Tag("positive")
    public void elemR004_document() throws Exception {
        validDocument("elemR004.xsd", "elemR004.xml", "elemr004-elemR004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemR004_validationCheck() throws Exception {
        validationCheck("elemR004.xsd", "elemR004.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with schema's
     * elementFormDefault=qualified and default qualified elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemR005() throws Exception {
        checkSignature("elemR005.xsd");
    }

    /**
     * Legacy test case: elemR005.v
     */
    @Test
    @Tag("positive")
    public void elemR005_document() throws Exception {
        validDocument("elemR005.xsd", "elemR005.xml", "elemr005-elemR005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemR005_validationCheck() throws Exception {
        validationCheck("elemR005.xsd", "elemR005.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Valid Document for Element with schema's
     * elementFormDefault=qualified and unqualified elements
     */
    @Test
    @Tag("negative")
    public void elemR006() {
        assertCompilationFails("elemR006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=restriction and an
     * element affliation by restriction
     */
    @Test
    @Tag("negative")
    public void elemS001() {
        assertCompilationFails("elemS001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=restriction and an
     * element affliation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemS002() throws Exception {
        checkSignature("elemS002.xsd");
    }

    /**
     * Legacy test case: elemS002.v
     */
    @Test
    @Tag("positive")
    public void elemS002_document() throws Exception {
        validDocument("elemS002.xsd", "elemS002.xml", "elems002-elemS002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemS002_validationCheck() throws Exception {
        validationCheck("elemS002.xsd", "elemS002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=extension and an
     * element affliation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemS003() throws Exception {
        checkSignature("elemS003.xsd");
    }

    /**
     * Legacy test case: elemS003.v
     */
    @Test
    @Tag("positive")
    public void elemS003_document() throws Exception {
        validDocument("elemS003.xsd", "elemS003.xml", "elems003-elemS003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemS003_validationCheck() throws Exception {
        validationCheck("elemS003.xsd", "elemS003.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=extension and an
     * element affliation by extension
     */
    @Test
    @Tag("negative")
    public void elemS004() {
        assertCompilationFails("elemS004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=#all and an element
     * affliation by restriction
     */
    @Test
    @Tag("negative")
    public void elemS005() {
        assertCompilationFails("elemS005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final=#all and an element
     * affliation by extension
     */
    @Test
    @Tag("negative")
    public void elemS006() {
        assertCompilationFails("elemS006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='' and an element
     * affliation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemS007() throws Exception {
        checkSignature("elemS007.xsd");
    }

    /**
     * Legacy test case: elemS007.v
     */
    @Test
    @Tag("positive")
    public void elemS007_document() throws Exception {
        validDocument("elemS007.xsd", "elemS007.xml", "elems007-elemS007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemS007_validationCheck() throws Exception {
        validationCheck("elemS007.xsd", "elemS007.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with final='' and an element
     * affliation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemS008() throws Exception {
        checkSignature("elemS008.xsd");
    }

    /**
     * Legacy test case: elemS008.v
     */
    @Test
    @Tag("positive")
    public void elemS008_document() throws Exception {
        validDocument("elemS008.xsd", "elemS008.xml", "elems008-elemS008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemS008_validationCheck() throws Exception {
        validationCheck("elemS008.xsd", "elemS008.xml");
    }
}
