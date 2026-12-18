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
public class AttributeOther_2Test extends MultiSchemaTestSupport {

    public AttributeOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * use=prohibited, fixed=abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc009() throws Exception {
        checkSignature("attKc009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, ref
     * present, name present,
     */
    @Test
    @Tag("negative")
    public void attKc010() {
        assertCompilationFails("attKc010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, ref
     * present, simpleType childNode present,
     */
    @Test
    @Tag("negative")
    public void attKc011() {
        assertCompilationFails("attKc011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, ref
     * present, form attribute present,
     */
    @Test
    @Tag("negative")
    public void attKc012() {
        assertCompilationFails("attKc012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, ref
     * present, type attribute present,
     */
    @Test
    @Tag("negative")
    public void attKc013() {
        assertCompilationFails("attKc013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, type
     * present, simpleType childNode present,
     */
    @Test
    @Tag("negative")
    public void attKc014() {
        assertCompilationFails("attKc014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType, name=
     * xmlns, ,
     */
    @Test
    @Tag("negative")
    public void attKc015() {
        assertCompilationFails("attKc015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * name=xmlns:, ,
     */
    @Test
    @Tag("negative")
    public void attKc016() {
        assertCompilationFails("attKc016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * name=xmlns:a, ,
     */
    @Test
    @Tag("negative")
    public void attKc017() {
        assertCompilationFails("attKc017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * targetNamespace of the schema is http://www.w3.org/2001/XMLSchema-instance, but form is not qualified.expected
     * changed to valid by HST 2006-11-09
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attKc018() throws Exception {
        checkSignature("attKc018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Schema Rep Constraint: 1. Parent is complexType,
     * targetNamespace of the schema is http://www.w3.org/2001/XMLSchema-instance, and form is qualified.Added by HST
     * 2006-11-09
     */
    @Test
    @Tag("negative")
    public void attKc018a() {
        assertCompilationFails("attKc018a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , default='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa001() throws Exception {
        checkSignature("attLa001.xsd");
    }

    /**
     * Legacy test case: attLa001.v
     */
    @Test
    @Tag("positive")
    public void attLa001_document() throws Exception {
        validDocument("attLa001.xsd", "attLa001.xml", "attla001-attLa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLa001_validationCheck() throws Exception {
        validationCheck("attLa001.xsd", "attLa001.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , default='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa002() throws Exception {
        checkSignature("attLa002.xsd");
    }

    /**
     * Legacy test case: attLa002.v
     */
    @Test
    @Tag("positive")
    public void attLa002_document() throws Exception {
        validDocument("attLa002.xsd", "attLa002.xml", "attla002-attLa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLa002_validationCheck() throws Exception {
        validationCheck("attLa002.xsd", "attLa002.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , default='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa003() throws Exception {
        checkSignature("attLa003.xsd");
    }

    /**
     * Legacy test case: attLa003.v
     */
    @Test
    @Tag("positive")
    public void attLa003_document() throws Exception {
        validDocument("attLa003.xsd", "attLa003.xml", "attla003-attLa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLa003_validationCheck() throws Exception {
        validationCheck("attLa003.xsd", "attLa003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , fixed='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa004() throws Exception {
        checkSignature("attLa004.xsd");
    }

    /**
     * Legacy test case: attLa004.v
     */
    @Test
    @Tag("positive")
    public void attLa004_document() throws Exception {
        validDocument("attLa004.xsd", "attLa004.xml", "attla004-attLa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLa004_validationCheck() throws Exception {
        validationCheck("attLa004.xsd", "attLa004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , fixed='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa005() throws Exception {
        checkSignature("attLa005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is schema
     * , fixed='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLa006() throws Exception {
        checkSignature("attLa006.xsd");
    }

    /**
     * Legacy test case: attLa006.v
     */
    @Test
    @Tag("positive")
    public void attLa006_document() throws Exception {
        validDocument("attLa006.xsd", "attLa006.xml", "attla006-attLa006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLa006_validationCheck() throws Exception {
        validationCheck("attLa006.xsd", "attLa006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, default='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb001() throws Exception {
        checkSignature("attLb001.xsd");
    }

    /**
     * Legacy test case: attLb001.v
     */
    @Test
    @Tag("positive")
    public void attLb001_document() throws Exception {
        validDocument("attLb001.xsd", "attLb001.xml", "attlb001-attLb001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLb001_validationCheck() throws Exception {
        validationCheck("attLb001.xsd", "attLb001.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, default='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb002() throws Exception {
        checkSignature("attLb002.xsd");
    }

    /**
     * Legacy test case: attLb002.v
     */
    @Test
    @Tag("positive")
    public void attLb002_document() throws Exception {
        validDocument("attLb002.xsd", "attLb002.xml", "attlb002-attLb002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLb002_validationCheck() throws Exception {
        validationCheck("attLb002.xsd", "attLb002.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, default='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb003() throws Exception {
        checkSignature("attLb003.xsd");
    }

    /**
     * Legacy test case: attLb003.v
     */
    @Test
    @Tag("positive")
    public void attLb003_document() throws Exception {
        validDocument("attLb003.xsd", "attLb003.xml", "attlb003-attLb003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLb003_validationCheck() throws Exception {
        validationCheck("attLb003.xsd", "attLb003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, fixed='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb004() throws Exception {
        checkSignature("attLb004.xsd");
    }

    /**
     * Legacy test case: attLb004.v
     */
    @Test
    @Tag("positive")
    public void attLb004_document() throws Exception {
        validDocument("attLb004.xsd", "attLb004.xml", "attlb004-attLb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLb004_validationCheck() throws Exception {
        validationCheck("attLb004.xsd", "attLb004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, fixed='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb005() throws Exception {
        checkSignature("attLb005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * attributeGroup, fixed='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLb006() throws Exception {
        checkSignature("attLb006.xsd");
    }

    /**
     * Legacy test case: attLb006.v
     */
    @Test
    @Tag("positive")
    public void attLb006_document() throws Exception {
        validDocument("attLb006.xsd", "attLb006.xml", "attlb006-attLb006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLb006_validationCheck() throws Exception {
        validationCheck("attLb006.xsd", "attLb006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, default='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc001() throws Exception {
        checkSignature("attLc001.xsd");
    }

    /**
     * Legacy test case: attLc001.v
     */
    @Test
    @Tag("positive")
    public void attLc001_document() throws Exception {
        validDocument("attLc001.xsd", "attLc001.xml", "attlc001-attLc001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLc001_validationCheck() throws Exception {
        validationCheck("attLc001.xsd", "attLc001.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, default='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc002() throws Exception {
        checkSignature("attLc002.xsd");
    }

    /**
     * Legacy test case: attLc002.v
     */
    @Test
    @Tag("positive")
    public void attLc002_document() throws Exception {
        validDocument("attLc002.xsd", "attLc002.xml", "attlc002-attLc002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLc002_validationCheck() throws Exception {
        validationCheck("attLc002.xsd", "attLc002.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, default='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc003() throws Exception {
        checkSignature("attLc003.xsd");
    }

    /**
     * Legacy test case: attLc003.v
     */
    @Test
    @Tag("positive")
    public void attLc003_document() throws Exception {
        validDocument("attLc003.xsd", "attLc003.xml", "attlc003-attLc003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLc003_validationCheck() throws Exception {
        validationCheck("attLc003.xsd", "attLc003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, fixed='abc' , xml instant has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc004() throws Exception {
        checkSignature("attLc004.xsd");
    }

    /**
     * Legacy test case: attLc004.v
     */
    @Test
    @Tag("positive")
    public void attLc004_document() throws Exception {
        validDocument("attLc004.xsd", "attLc004.xml", "attlc004-attLc004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLc004_validationCheck() throws Exception {
        validationCheck("attLc004.xsd", "attLc004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, fixed='abc' , xml instant NOT has the attribute with value='abc',
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc005() throws Exception {
        checkSignature("attLc005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: Parent is
     * complexType, fixed='abc' , xml instant NOT has the attribute at all,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attLc006() throws Exception {
        checkSignature("attLc006.xsd");
    }

    /**
     * Legacy test case: attLc006.v
     */
    @Test
    @Tag("positive")
    public void attLc006_document() throws Exception {
        validDocument("attLc006.xsd", "attLc006.xml", "attlc006-attLc006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attLc006_validationCheck() throws Exception {
        validationCheck("attLc006.xsd", "attLc006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema (ref in complexType and attributeGroup),
     * form=qualified, attributeFormDefault=absentattribute in xml doc has no prefix, but the containing element has a
     * default namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMa001() throws Exception {
        checkSignature("attMa001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema (ref in complexType and attributeGroup),
     * form=unqualified, attributeFormDefault=qualified,attribute in xml doc has no prefix, but the containing element has
     * a default namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMa002() throws Exception {
        checkSignature("attMa002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema (ref in complexType and attributeGroup),
     * form=qualified, attributeFormDefault=absentattribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMa003() throws Exception {
        checkSignature("attMa003.xsd");
    }

    /**
     * Legacy test case: attMa003.v
     */
    @Test
    @Tag("positive")
    public void attMa003_document() throws Exception {
        validDocument("attMa003.xsd", "attMa003.xml", "attma003-attMa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMa003_validationCheck() throws Exception {
        validationCheck("attMa003.xsd", "attMa003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema (ref in complexType and attributeGroup),
     * form=unqualified, attributeFormDefault=qualified,attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMa004() throws Exception {
        checkSignature("attMa004.xsd");
    }

    /**
     * Legacy test case: attMa004.v
     */
    @Test
    @Tag("positive")
    public void attMa004_document() throws Exception {
        validDocument("attMa004.xsd", "attMa004.xml", "attma004-attMa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMa004_validationCheck() throws Exception {
        validationCheck("attMa004.xsd", "attMa004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=absent, attribute in xml doc has no prefix, but the containing element has a default namespace
     * declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb001() throws Exception {
        checkSignature("attMb001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=unqualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb002() throws Exception {
        checkSignature("attMb002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=qualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb003() throws Exception {
        checkSignature("attMb003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=absent, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb004() throws Exception {
        checkSignature("attMb004.xsd");
    }

    /**
     * Legacy test case: attMb004.v
     */
    @Test
    @Tag("positive")
    public void attMb004_document() throws Exception {
        validDocument("attMb004.xsd", "attMb004.xml", "attmb004-attMb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb004_validationCheck() throws Exception {
        validationCheck("attMb004.xsd", "attMb004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=unqualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb005() throws Exception {
        checkSignature("attMb005.xsd");
    }

    /**
     * Legacy test case: attMb005.v
     */
    @Test
    @Tag("positive")
    public void attMb005_document() throws Exception {
        validDocument("attMb005.xsd", "attMb005.xml", "attmb005-attMb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb005_validationCheck() throws Exception {
        validationCheck("attMb005.xsd", "attMb005.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=qualified,
     * attributeFormDefault=qualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb006() throws Exception {
        checkSignature("attMb006.xsd");
    }

    /**
     * Legacy test case: attMb006.v
     */
    @Test
    @Tag("positive")
    public void attMb006_document() throws Exception {
        validDocument("attMb006.xsd", "attMb006.xml", "attmb006-attMb006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb006_validationCheck() throws Exception {
        validationCheck("attMb006.xsd", "attMb006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=absent, attribute in xml doc has no prefix, but the containing element has a default namespace
     * declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb007() throws Exception {
        checkSignature("attMb007.xsd");
    }

    /**
     * Legacy test case: attMb007.v
     */
    @Test
    @Tag("positive")
    public void attMb007_document() throws Exception {
        validDocument("attMb007.xsd", "attMb007.xml", "attmb007-attMb007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb007_validationCheck() throws Exception {
        validationCheck("attMb007.xsd", "attMb007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=unqualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb008() throws Exception {
        checkSignature("attMb008.xsd");
    }

    /**
     * Legacy test case: attMb008.v
     */
    @Test
    @Tag("positive")
    public void attMb008_document() throws Exception {
        validDocument("attMb008.xsd", "attMb008.xml", "attmb008-attMb008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb008_validationCheck() throws Exception {
        validationCheck("attMb008.xsd", "attMb008.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=qualified, attribute in xml doc has no prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb009() throws Exception {
        checkSignature("attMb009.xsd");
    }

    /**
     * Legacy test case: attMb009.v
     */
    @Test
    @Tag("positive")
    public void attMb009_document() throws Exception {
        validDocument("attMb009.xsd", "attMb009.xml", "attmb009-attMb009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMb009_validationCheck() throws Exception {
        validationCheck("attMb009.xsd", "attMb009.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=absent, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb010() throws Exception {
        checkSignature("attMb010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=unqualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb011() throws Exception {
        checkSignature("attMb011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, form=unqualified,
     * attributeFormDefault=qualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMb012() throws Exception {
        checkSignature("attMb012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=absent, attribute in xml doc has no prefix, but the containing element has a default namespace
     * declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc001() throws Exception {
        checkSignature("attMc001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=unqualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc002() throws Exception {
        checkSignature("attMc002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=qualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc003() throws Exception {
        checkSignature("attMc003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=absent, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc004() throws Exception {
        checkSignature("attMc004.xsd");
    }

    /**
     * Legacy test case: attMc004.v
     */
    @Test
    @Tag("positive")
    public void attMc004_document() throws Exception {
        validDocument("attMc004.xsd", "attMc004.xml", "attmc004-attMc004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc004_validationCheck() throws Exception {
        validationCheck("attMc004.xsd", "attMc004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=unqualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc005() throws Exception {
        checkSignature("attMc005.xsd");
    }

    /**
     * Legacy test case: attMc005.v
     */
    @Test
    @Tag("positive")
    public void attMc005_document() throws Exception {
        validDocument("attMc005.xsd", "attMc005.xml", "attmc005-attMc005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc005_validationCheck() throws Exception {
        validationCheck("attMc005.xsd", "attMc005.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=qualified,
     * attributeFormDefault=qualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc006() throws Exception {
        checkSignature("attMc006.xsd");
    }

    /**
     * Legacy test case: attMc006.v
     */
    @Test
    @Tag("positive")
    public void attMc006_document() throws Exception {
        validDocument("attMc006.xsd", "attMc006.xml", "attmc006-attMc006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc006_validationCheck() throws Exception {
        validationCheck("attMc006.xsd", "attMc006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=absent, attribute in xml doc has no prefix, but the containing element has a default namespace
     * declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc007() throws Exception {
        checkSignature("attMc007.xsd");
    }

    /**
     * Legacy test case: attMc007.v
     */
    @Test
    @Tag("positive")
    public void attMc007_document() throws Exception {
        validDocument("attMc007.xsd", "attMc007.xml", "attmc007-attMc007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc007_validationCheck() throws Exception {
        validationCheck("attMc007.xsd", "attMc007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=unqualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc008() throws Exception {
        checkSignature("attMc008.xsd");
    }

    /**
     * Legacy test case: attMc008.v
     */
    @Test
    @Tag("positive")
    public void attMc008_document() throws Exception {
        validDocument("attMc008.xsd", "attMc008.xml", "attmc008-attMc008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc008_validationCheck() throws Exception {
        validationCheck("attMc008.xsd", "attMc008.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=qualified, attribute in xml doc has no prefix, but the containing element has a default
     * namespace declared
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc009() throws Exception {
        checkSignature("attMc009.xsd");
    }

    /**
     * Legacy test case: attMc009.v
     */
    @Test
    @Tag("positive")
    public void attMc009_document() throws Exception {
        validDocument("attMc009.xsd", "attMc009.xml", "attmc009-attMc009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attMc009_validationCheck() throws Exception {
        validationCheck("attMc009.xsd", "attMc009.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=absent, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc010() throws Exception {
        checkSignature("attMc010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=unqualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc011() throws Exception {
        checkSignature("attMc011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup,form=unqualified,
     * attributeFormDefault=qualified, attribute in xml doc is qualified with prefix
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attMc012() throws Exception {
        checkSignature("attMc012.xsd");
    }
}
