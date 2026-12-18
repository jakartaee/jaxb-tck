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
public class AttributeOther_1Test extends MultiSchemaTestSupport {

    public AttributeOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'qualified' at top level
     */
    @Test
    @Tag("negative")
    public void attA001() {
        assertCompilationFails("attA001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'unqualified' at top level
     */
    @Test
    @Tag("negative")
    public void attA002() {
        assertCompilationFails("attA002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'foo'
     */
    @Test
    @Tag("negative")
    public void attA003() {
        assertCompilationFails("attA003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * ''
     */
    @Test
    @Tag("negative")
    public void attA004() {
        assertCompilationFails("attA004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'Qualified'
     */
    @Test
    @Tag("negative")
    public void attA005() {
        assertCompilationFails("attA005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'Unqualified'
     */
    @Test
    @Tag("negative")
    public void attA006() {
        assertCompilationFails("attA006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'qualified'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attA007() throws Exception {
        checkSignature("attA007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute form =
     * 'unqualified'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attA008() throws Exception {
        checkSignature("attA008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute id =
     * 'very long id &gt; 1000 chars'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attB002() throws Exception {
        checkSignature("attB002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute id =
     * 'all valid chars'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attB003() throws Exception {
        checkSignature("attB003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute id =
     * '_1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attB004() throws Exception {
        checkSignature("attB004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void attB005() {
        assertCompilationFails("attB005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute id =
     * '0'
     */
    @Test
    @Tag("negative")
    public void attB006() {
        assertCompilationFails("attB006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = 'a'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attC001() throws Exception {
        checkSignature("attC001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = 'very
     * long name &gt; 1000 chars'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attC002() throws Exception {
        checkSignature("attC002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = '_1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attC003() throws Exception {
        checkSignature("attC003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = ''
     */
    @Test
    @Tag("negative")
    public void attC004() {
        assertCompilationFails("attC004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = '0'
     */
    @Test
    @Tag("negative")
    public void attC005() {
        assertCompilationFails("attC005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = '''
     */
    @Test
    @Tag("negative")
    public void attC006() {
        assertCompilationFails("attC006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = 'a:b'
     * namespace for prefix 'a' is declared
     */
    @Test
    @Tag("negative")
    public void attC007() {
        assertCompilationFails("attC007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = 'a:b'
     * namespace for prefix 'a' is NOT declared
     */
    @Test
    @Tag("negative")
    public void attC008() {
        assertCompilationFails("attC008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = 'a:b:b'
     */
    @Test
    @Tag("negative")
    public void attC009() {
        assertCompilationFails("attC009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with attribute name = ':_'
     */
    @Test
    @Tag("negative")
    public void attC010() {
        assertCompilationFails("attC010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='global simple type'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attD001() throws Exception {
        checkSignature("attD001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='global complex type'
     */
    @Test
    @Tag("negative")
    public void attD002() {
        assertCompilationFails("attD002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='simpleType derived by
     * restrictrion from another simpleType'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attD003() throws Exception {
        checkSignature("attD003.xsd");
    }

    /**
     * Legacy test case: attD003.v
     */
    @Test
    @Tag("positive")
    public void attD003_document() throws Exception {
        validDocument("attD003.xsd", "attD003.xml", "attd003-attD003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attD003_validationCheck() throws Exception {
        validationCheck("attD003.xsd", "attD003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='simpleType with a list
     * of number'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attD004() throws Exception {
        checkSignature("attD004.xsd");
    }

    /**
     * Legacy test case: attD004.v
     */
    @Test
    @Tag("positive")
    public void attD004_document() throws Exception {
        validDocument("attD004.xsd", "attD004.xml", "attd004-attD004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attD004_validationCheck() throws Exception {
        validationCheck("attD004.xsd", "attD004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type=':_'
     */
    @Test
    @Tag("negative")
    public void attD005() {
        assertCompilationFails("attD005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='123'
     */
    @Test
    @Tag("negative")
    public void attD006() {
        assertCompilationFails("attD006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Global attribute declaration type='simpleType with a union
     * of two list and a atomic simpleType'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attD007() throws Exception {
        checkSignature("attD007.xsd");
    }

    /**
     * Legacy test case: attD007.v
     */
    @Test
    @Tag("positive")
    public void attD007_document() throws Exception {
        validDocument("attD007.xsd", "attD007.xml", "attd007-attD007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attD007_validationCheck() throws Exception {
        validationCheck("attD007.xsd", "attD007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Local attribute declaration ref='global attribute name'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attE001() throws Exception {
        checkSignature("attE001.xsd");
    }

    /**
     * Legacy test case: attE001.v
     */
    @Test
    @Tag("positive")
    public void attE001_document() throws Exception {
        validDocument("attE001.xsd", "attE001.xml", "atte001-attE001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attE001_validationCheck() throws Exception {
        validationCheck("attE001.xsd", "attE001.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute ref =
     * 'local attribute name'
     */
    @Test
    @Tag("negative")
    public void attE002() {
        assertCompilationFails("attE002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute ref =
     * 'global attributeGroup name'
     */
    @Test
    @Tag("negative")
    public void attE003() {
        assertCompilationFails("attE003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : reference to a global complex Type with
     * simpleContentref='foo'
     */
    @Test
    @Tag("negative")
    public void attE004() {
        assertCompilationFails("attE004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Local attribute declaration ref=':_'
     */
    @Test
    @Tag("negative")
    public void attE005() {
        assertCompilationFails("attE005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Local attribute declaration ref='123'
     */
    @Test
    @Tag("negative")
    public void attE006() {
        assertCompilationFails("attE006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Local attribute declaration ref=''
     */
    @Test
    @Tag("negative")
    public void attE007() {
        assertCompilationFails("attE007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : reference an attribute that is from imported
     * xsdref='global attribute which is declared in an imported XSD'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attE008() throws Exception {
        checkSignature("attE008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute use =
     * 'prohibited'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attF001() throws Exception {
        checkSignature("attF001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute use =
     * 'optional'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attF002() throws Exception {
        checkSignature("attF002.xsd");
    }

    /**
     * Legacy test case: attF002.v
     */
    @Test
    @Tag("positive")
    public void attF002_document() throws Exception {
        validDocument("attF002.xsd", "attF002.xml", "attf002-attF002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attF002_validationCheck() throws Exception {
        validationCheck("attF002.xsd", "attF002.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute use =
     * 'required'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attF003() throws Exception {
        checkSignature("attF003.xsd");
    }

    /**
     * Legacy test case: attF003.v
     */
    @Test
    @Tag("positive")
    public void attF003_document() throws Exception {
        validDocument("attF003.xsd", "attF003.xml", "attf003-attF003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attF003_validationCheck() throws Exception {
        validationCheck("attF003.xsd", "attF003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test local attribute declaration with optional attribute
     * use = 'default'
     */
    @Test
    @Tag("negative")
    public void attF004() {
        assertCompilationFails("attF004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test local attribute declaration with optional attribute
     * use = 'fixed'
     */
    @Test
    @Tag("negative")
    public void attF005() {
        assertCompilationFails("attF005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test local attribute declaration with optional attribute
     * use = ''
     */
    @Test
    @Tag("negative")
    public void attF006() {
        assertCompilationFails("attF006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test local attribute declaration with optional attribute
     * use = 'foo'
     */
    @Test
    @Tag("negative")
    public void attF007() {
        assertCompilationFails("attF007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test global attribute declaration with optional attribute
     * use = 'default'
     */
    @Test
    @Tag("negative")
    public void attF008() {
        assertCompilationFails("attF008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test global attribute declaration with optional attribute
     * use = 'fixed'
     */
    @Test
    @Tag("negative")
    public void attF009() {
        assertCompilationFails("attF009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test global attribute declaration with optional attribute
     * use = ''
     */
    @Test
    @Tag("negative")
    public void attF010() {
        assertCompilationFails("attF010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test global attribute declaration with optional attribute
     * use = 'foo'
     */
    @Test
    @Tag("negative")
    public void attF011() {
        assertCompilationFails("attF011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute with non schema
     * namespacetargetNamespace='foo:bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attG001() throws Exception {
        checkSignature("attG001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute with non schema
     * namespacetargetNamespace=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attG002() throws Exception {
        checkSignature("attG002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute with non schema
     * namespacetargetNamespace='http://foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attG003() throws Exception {
        checkSignature("attG003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test attribute declaration with optional attribute value =
     * 'string'
     */
    @Test
    @Tag("negative")
    public void attH001() {
        assertCompilationFails("attH001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with just annotation content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attI001() throws Exception {
        checkSignature("attI001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with just simpleType content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attI002() throws Exception {
        checkSignature("attI002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with annotation followed by simpleType
     * content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attI003() throws Exception {
        checkSignature("attI003.xsd");
    }

    /**
     * Legacy test case: attI003.v
     */
    @Test
    @Tag("positive")
    public void attI003_document() throws Exception {
        validDocument("attI003.xsd", "attI003.xml", "atti003-attI003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attI003_validationCheck() throws Exception {
        validationCheck("attI003.xsd", "attI003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with two annotation content
     */
    @Test
    @Tag("negative")
    public void attI004() {
        assertCompilationFails("attI004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with simpleType follow by annotation
     * content
     */
    @Test
    @Tag("negative")
    public void attI005() {
        assertCompilationFails("attI005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with two simpleType content
     */
    @Test
    @Tag("negative")
    public void attI006() {
        assertCompilationFails("attI006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, default and
     * fixed both present, ,
     */
    @Test
    @Tag("negative")
    public void attKa001() {
        assertCompilationFails("attKa001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=absent,
     * default=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKa002() throws Exception {
        checkSignature("attKa002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=optional,
     * default=abc',
     */
    @Test
    @Tag("negative")
    public void attKa003() {
        assertCompilationFails("attKa003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=required,
     * default=abc',
     */
    @Test
    @Tag("negative")
    public void attKa004() {
        assertCompilationFails("attKa004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema,
     * use=prohibited, default=abc',
     */
    @Test
    @Tag("negative")
    public void attKa005() {
        assertCompilationFails("attKa005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=absent,
     * fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKa006() throws Exception {
        checkSignature("attKa006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=optional,
     * fixed=abc',
     */
    @Test
    @Tag("negative")
    public void attKa007() {
        assertCompilationFails("attKa007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, use=required,
     * fixed=abc',
     */
    @Test
    @Tag("negative")
    public void attKa008() {
        assertCompilationFails("attKa008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema,
     * use=prohibited, fixed=abc',
     */
    @Test
    @Tag("negative")
    public void attKa009() {
        assertCompilationFails("attKa009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, ref present, ,
     */
    @Test
    @Tag("negative")
    public void attKa010() {
        assertCompilationFails("attKa010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, type present,
     * simpleType childNode present,
     */
    @Test
    @Tag("negative")
    public void attKa011() {
        assertCompilationFails("attKa011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, name= xmlns, ,
     */
    @Test
    @Tag("negative")
    public void attKa012() {
        assertCompilationFails("attKa012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, name=xmlns:, ,
     */
    @Test
    @Tag("negative")
    public void attKa013() {
        assertCompilationFails("attKa013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema, name=xmlns:a,
     * ,
     */
    @Test
    @Tag("negative")
    public void attKa014() {
        assertCompilationFails("attKa014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is schema,
     * targetNamespace of the attribute decl is http://www.w3.org/2001/XMLSchema-instance, ,
     */
    @Test
    @Tag("negative")
    public void attKa015() {
        assertCompilationFails("attKa015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * default and fixed both present, ,
     */
    @Test
    @Tag("negative")
    public void attKb001() {
        assertCompilationFails("attKb001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=absent, default=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb002() throws Exception {
        checkSignature("attKb002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=optional, default=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb003() throws Exception {
        checkSignature("attKb003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=required, default=abc',
     */
    @Test
    @Tag("negative")
    public void attKb004() {
        assertCompilationFails("attKb004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=prohibited, default=abc',
     */
    @Test
    @Tag("negative")
    public void attKb005() {
        assertCompilationFails("attKb005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=absent, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb006() throws Exception {
        checkSignature("attKb006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=optional, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb007() throws Exception {
        checkSignature("attKb007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=required, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb008() throws Exception {
        checkSignature("attKb008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * use=prohibited, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb009() throws Exception {
        checkSignature("attKb009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, ref
     * present, name present,
     */
    @Test
    @Tag("negative")
    public void attKb010() {
        assertCompilationFails("attKb010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, ref
     * present, simpleType childNode present,
     */
    @Test
    @Tag("negative")
    public void attKb011() {
        assertCompilationFails("attKb011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, ref
     * present, form attribute present,
     */
    @Test
    @Tag("negative")
    public void attKb012() {
        assertCompilationFails("attKb012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, ref
     * present, type attribute present,
     */
    @Test
    @Tag("negative")
    public void attKb013() {
        assertCompilationFails("attKb013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, type
     * present, simpleType childNode present,
     */
    @Test
    @Tag("negative")
    public void attKb014() {
        assertCompilationFails("attKb014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup, name=
     * xmlns, ,
     */
    @Test
    @Tag("negative")
    public void attKb015() {
        assertCompilationFails("attKb015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * name=xmlns:, ,
     */
    @Test
    @Tag("negative")
    public void attKb016() {
        assertCompilationFails("attKb016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * name=xmlns:a, ,
     */
    @Test
    @Tag("negative")
    public void attKb017() {
        assertCompilationFails("attKb017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * targetNamespace of the schema is http://www.w3.org/2001/XMLSchema-instance, but form is not qualified.expected
     * changed to valid by HST 2006-11-09
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKb018() throws Exception {
        checkSignature("attKb018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is attributeGroup,
     * targetNamespace of the schema is http://www.w3.org/2001/XMLSchema-instance, form is qualified.Added by HST
     * 2006-11-09
     */
    @Test
    @Tag("negative")
    public void attKb018a() {
        assertCompilationFails("attKb018a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, default
     * and fixed both present, ,
     */
    @Test
    @Tag("negative")
    public void attKc001() {
        assertCompilationFails("attKc001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=absent, default=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc002() throws Exception {
        checkSignature("attKc002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=optional, default=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc003() throws Exception {
        checkSignature("attKc003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=required, default=abc',
     */
    @Test
    @Tag("negative")
    public void attKc004() {
        assertCompilationFails("attKc004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=prohibited, default=abc',
     */
    @Test
    @Tag("negative")
    public void attKc005() {
        assertCompilationFails("attKc005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=absent, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc006() throws Exception {
        checkSignature("attKc006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=optional, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc007() throws Exception {
        checkSignature("attKc007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=required, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc008() throws Exception {
        checkSignature("attKc008.xsd");
    }
}
