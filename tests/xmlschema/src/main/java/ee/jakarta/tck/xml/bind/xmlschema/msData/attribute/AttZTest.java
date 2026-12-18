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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attribute;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attribute/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AttZTest extends MultiSchemaTestSupport {

    public AttZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Redefine and restriction of attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ001() throws Exception {
        checkSignature("attZ001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : prohibited attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ002() throws Exception {
        checkSignature("attZ002.xsd");
    }

    /**
     * Legacy test case: attZ002.v
     */
    @Test
    @Tag("positive")
    public void attZ002_document() throws Exception {
        validDocument("attZ002.xsd", "attZ002.xml", "attz002-attZ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attZ002_validationCheck() throws Exception {
        validationCheck("attZ002.xsd", "attZ002.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: attribute with default value, that references a
     * global attribute with invalid default value
     */
    @Test
    @Tag("negative")
    public void attZ004() {
        assertCompilationFails("attZ004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: default value of attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ005() throws Exception {
        checkSignature("attZ005.xsd");
    }

    /**
     * Legacy test case: attZ005.v
     */
    @Test
    @Tag("positive")
    public void attZ005_document() throws Exception {
        validDocument("attZ005.xsd", "attZ005.xml", "attz005-attZ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attZ005_validationCheck() throws Exception {
        validationCheck("attZ005.xsd", "attZ005.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD:Base complex type with attribute use=required should
     * not have derived type with attribute use=optional
     */
    @Test
    @Tag("negative")
    public void attZ006() {
        assertCompilationFails("attZ006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: insertion of prohibited attribute in a derived type
     */
    @Test
    @Tag("positive")
    public void attZ007i() {
        assertCompiles("attZ007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: insertion of prohibited attribute in a derived type
     */
    @Test
    @Tag("positive")
    public void attZ007v() {
        assertCompiles("attZ007.xsd");
    }

    /**
     * Legacy test case: attZ007v.v
     */
    @Test
    @Tag("positive")
    public void attZ007v_document() throws Exception {
        validDocument("attZ007.xsd", "attZ007v.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attZ007v_validationCheck() throws Exception {
        validationCheck("attZ007.xsd", "attZ007v.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ008_a() throws Exception {
        checkSignature("attZ008_a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ008_b() throws Exception {
        checkSignature("attZ008_b.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ008_c() throws Exception {
        checkSignature("attZ008_c.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(4)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ008_d() throws Exception {
        checkSignature("attZ008_d.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(5)
     */
    @Test
    @Tag("negative")
    public void attZ008_e() {
        assertCompilationFails("attZ008_e.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(6)
     */
    @Test
    @Tag("negative")
    public void attZ008_f() {
        assertCompilationFails("attZ008_f.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(7)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ008_g() throws Exception {
        checkSignature("attZ008_g.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: fixed attribute value in derived type should be same
     * as base type(8)
     */
    @Test
    @Tag("negative")
    public void attZ008_h() {
        assertCompilationFails("attZ008_h.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : when more than one xsi attribute encountered in an invalid
     * file
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ009() throws Exception {
        checkSignature("attZ009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD targetNamespace attribute's type should be anyURI
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ010a() throws Exception {
        checkSignature("attZ010a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD targetNamespace attribute's type should be anyURI
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ010b() throws Exception {
        checkSignature("attZ010b.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD targetNamespace attribute's type should be anyURI
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ010c() throws Exception {
        checkSignature("attZ010c.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: if a base attribute is required, then the derived
     * attribute, if present, must have use required as well
     */
    @Test
    @Tag("negative")
    public void attZ011() {
        assertCompilationFails("attZ011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: a required base attributer can not be prohibited in
     * the derived type
     */
    @Test
    @Tag("negative")
    public void attZ012() {
        assertCompilationFails("attZ012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: attribute and element declarations can not have a
     * value constraint if it type is ID
     */
    @Test
    @Tag("negative")
    public void attZ013a() {
        assertCompilationFails("attZ013a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: attribute and element declarations can not have a
     * value constraint if it type is derived from ID
     */
    @Test
    @Tag("negative")
    public void attZ013b() {
        assertCompilationFails("attZ013b.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: No more than one attribute of type ID should be
     * validated per Element(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ014a() throws Exception {
        checkSignature("attZ014a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: No more than one attribute of type ID should be
     * validated per Element(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ014b() throws Exception {
        checkSignature("attZ014b.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : XSD: a prohibited attribute should not be in the attribute
     * uses of an attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attZ015() throws Exception {
        checkSignature("attZ015.xsd");
    }

    /**
     * Legacy test case: attZ015.v
     */
    @Test
    @Tag("positive")
    public void attZ015_document() throws Exception {
        validDocument("attZ015.xsd", "attZ015.xml", "attz015-attZ015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attZ015_validationCheck() throws Exception {
        validationCheck("attZ015.xsd", "attZ015.xml");
    }
}
