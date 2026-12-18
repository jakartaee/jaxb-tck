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

package ee.jakarta.tck.xml.bind.xmlschema.msData.complexType;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/complexType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class CtH_2Test extends MultiSchemaTestSupport {

    public CtH_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH044() throws Exception {
        checkSignature("ctH044.xsd");
    }

    /**
     * Legacy test case: ctH044.v
     */
    @Test
    @Tag("positive")
    public void ctH044_document() throws Exception {
        validDocument("ctH044.xsd", "ctH044.xml", "cth044-ctH044.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH044_validationCheck() throws Exception {
        validationCheck("ctH044.xsd", "ctH044.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH045() throws Exception {
        checkSignature("ctH045.xsd");
    }

    /**
     * Legacy test case: ctH045.v
     */
    @Test
    @Tag("positive")
    public void ctH045_document() throws Exception {
        validDocument("ctH045.xsd", "ctH045.xml", "cth045-ctH045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH045_validationCheck() throws Exception {
        validationCheck("ctH045.xsd", "ctH045.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH046() throws Exception {
        checkSignature("ctH046.xsd");
    }

    /**
     * Legacy test case: ctH046.v
     */
    @Test
    @Tag("positive")
    public void ctH046_document() throws Exception {
        validDocument("ctH046.xsd", "ctH046.xml", "cth046-ctH046.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH046_validationCheck() throws Exception {
        validationCheck("ctH046.xsd", "ctH046.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH047() throws Exception {
        checkSignature("ctH047.xsd");
    }

    /**
     * Legacy test case: ctH047.v
     */
    @Test
    @Tag("positive")
    public void ctH047_document() throws Exception {
        validDocument("ctH047.xsd", "ctH047.xml", "cth047-ctH047.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH047_validationCheck() throws Exception {
        validationCheck(List.of("ctH047.xsd"), "ctH047.xml", "ctH047.xsd", "ctH047.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH048() {
        assertCompilationFails("ctH048.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH049() throws Exception {
        checkSignature("ctH049.xsd");
    }

    /**
     * Legacy test case: ctH049.v
     */
    @Test
    @Tag("positive")
    public void ctH049_document() throws Exception {
        validDocument("ctH049.xsd", "ctH049.xml", "cth049-ctH049.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH049_validationCheck() throws Exception {
        validationCheck("ctH049.xsd", "ctH049.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctH050() {
        assertCompilationFails("ctH050.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then group
     */
    @Test
    @Tag("negative")
    public void ctH051() {
        assertCompilationFails("ctH051.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then all
     */
    @Test
    @Tag("negative")
    public void ctH052() {
        assertCompilationFails("ctH052.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then choice
     */
    @Test
    @Tag("negative")
    public void ctH053() {
        assertCompilationFails("ctH053.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctH054() {
        assertCompilationFails("ctH054.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH055() throws Exception {
        checkSignature("ctH055.xsd");
    }

    /**
     * Legacy test case: ctH055.v
     */
    @Test
    @Tag("positive")
    public void ctH055_document() throws Exception {
        validDocument("ctH055.xsd", "ctH055.xml", "cth055-ctH055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH055_validationCheck() throws Exception {
        validationCheck("ctH055.xsd", "ctH055.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH056() throws Exception {
        checkSignature("ctH056.xsd");
    }

    /**
     * Legacy test case: ctH056.v
     */
    @Test
    @Tag("positive")
    public void ctH056_document() throws Exception {
        validDocument("ctH056.xsd", "ctH056.xml", "cth056-ctH056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH056_validationCheck() throws Exception {
        validationCheck("ctH056.xsd", "ctH056.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH057() throws Exception {
        checkSignature("ctH057.xsd");
    }

    /**
     * Legacy test case: ctH057.v
     */
    @Test
    @Tag("positive")
    public void ctH057_document() throws Exception {
        validDocument("ctH057.xsd", "ctH057.xml", "cth057-ctH057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH057_validationCheck() throws Exception {
        validationCheck("ctH057.xsd", "ctH057.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH058() throws Exception {
        checkSignature("ctH058.xsd");
    }

    /**
     * Legacy test case: ctH058.v
     */
    @Test
    @Tag("positive")
    public void ctH058_document() throws Exception {
        validDocument("ctH058.xsd", "ctH058.xml", "cth058-ctH058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH058_validationCheck() throws Exception {
        validationCheck("ctH058.xsd", "ctH058.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attribute then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH059() {
        assertCompilationFails("ctH059.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH060() throws Exception {
        checkSignature("ctH060.xsd");
    }

    /**
     * Legacy test case: ctH060.v
     */
    @Test
    @Tag("positive")
    public void ctH060_document() throws Exception {
        validDocument("ctH060.xsd", "ctH060.xml", "cth060-ctH060.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH060_validationCheck() throws Exception {
        validationCheck("ctH060.xsd", "ctH060.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then annotation
     */
    @Test
    @Tag("negative")
    public void ctH061() {
        assertCompilationFails("ctH061.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then group
     */
    @Test
    @Tag("negative")
    public void ctH062() {
        assertCompilationFails("ctH062.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then all
     */
    @Test
    @Tag("negative")
    public void ctH063() {
        assertCompilationFails("ctH063.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then choice
     */
    @Test
    @Tag("negative")
    public void ctH064() {
        assertCompilationFails("ctH064.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then sequence
     */
    @Test
    @Tag("negative")
    public void ctH065() {
        assertCompilationFails("ctH065.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH066() throws Exception {
        checkSignature("ctH066.xsd");
    }

    /**
     * Legacy test case: ctH066.v
     */
    @Test
    @Tag("positive")
    public void ctH066_document() throws Exception {
        validDocument("ctH066.xsd", "ctH066.xml", "cth066-ctH066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH066_validationCheck() throws Exception {
        validationCheck("ctH066.xsd", "ctH066.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH067() throws Exception {
        checkSignature("ctH067.xsd");
    }

    /**
     * Legacy test case: ctH067.v
     */
    @Test
    @Tag("positive")
    public void ctH067_document() throws Exception {
        validDocument("ctH067.xsd", "ctH067.xml", "cth067-ctH067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH067_validationCheck() throws Exception {
        validationCheck("ctH067.xsd", "ctH067.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH068() throws Exception {
        checkSignature("ctH068.xsd");
    }

    /**
     * Legacy test case: ctH068.v
     */
    @Test
    @Tag("positive")
    public void ctH068_document() throws Exception {
        validDocument("ctH068.xsd", "ctH068.xml", "cth068-ctH068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH068_validationCheck() throws Exception {
        validationCheck("ctH068.xsd", "ctH068.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH069() throws Exception {
        checkSignature("ctH069.xsd");
    }

    /**
     * Legacy test case: ctH069.v
     */
    @Test
    @Tag("positive")
    public void ctH069_document() throws Exception {
        validDocument("ctH069.xsd", "ctH069.xml", "cth069-ctH069.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH069_validationCheck() throws Exception {
        validationCheck("ctH069.xsd", "ctH069.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * attributeGroup then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH070() {
        assertCompilationFails("ctH070.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH071() throws Exception {
        checkSignature("ctH071.xsd");
    }

    /**
     * Legacy test case: ctH071.v
     */
    @Test
    @Tag("positive")
    public void ctH071_document() throws Exception {
        validDocument("ctH071.xsd", "ctH071.xml", "cth071-ctH071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH071_validationCheck() throws Exception {
        validationCheck("ctH071.xsd", "ctH071.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctH072() {
        assertCompilationFails("ctH072.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then group
     */
    @Test
    @Tag("negative")
    public void ctH073() {
        assertCompilationFails("ctH073.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then all
     */
    @Test
    @Tag("negative")
    public void ctH074() {
        assertCompilationFails("ctH074.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then choice
     */
    @Test
    @Tag("negative")
    public void ctH075() {
        assertCompilationFails("ctH075.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctH076() {
        assertCompilationFails("ctH076.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then attribute
     */
    @Test
    @Tag("negative")
    public void ctH077() {
        assertCompilationFails("ctH077.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then two attributes
     */
    @Test
    @Tag("negative")
    public void ctH078() {
        assertCompilationFails("ctH078.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctH079() {
        assertCompilationFails("ctH079.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctH080() {
        assertCompilationFails("ctH080.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * anyAttribute then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctH081() {
        assertCompilationFails("ctH081.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then anyAttribute using a list
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH082() throws Exception {
        checkSignature("ctH082.xsd");
    }

    /**
     * Legacy test case: ctH082.v
     */
    @Test
    @Tag("positive")
    public void ctH082_document() throws Exception {
        validDocument("ctH082.xsd", "ctH082.xml", "cth082-ctH082.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH082_validationCheck() throws Exception {
        validationCheck("ctH082.xsd", "ctH082.xml");
    }
}
