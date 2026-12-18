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
public class CtG_2Test extends MultiSchemaTestSupport {

    public CtG_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then group
     */
    @Test
    @Tag("negative")
    public void ctG039() {
        assertCompilationFails("ctG039.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then all
     */
    @Test
    @Tag("negative")
    public void ctG040() {
        assertCompilationFails("ctG040.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then choice
     */
    @Test
    @Tag("negative")
    public void ctG041() {
        assertCompilationFails("ctG041.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then sequence
     */
    @Test
    @Tag("negative")
    public void ctG042() {
        assertCompilationFails("ctG042.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG043() throws Exception {
        checkSignature("ctG043.xsd");
    }

    /**
     * Legacy test case: ctG043.v
     */
    @Test
    @Tag("positive")
    public void ctG043_document() throws Exception {
        validDocument("ctG043.xsd", "ctG043.xml", "ctg043-ctG043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG043_validationCheck() throws Exception {
        validationCheck("ctG043.xsd", "ctG043.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG044() throws Exception {
        checkSignature("ctG044.xsd");
    }

    /**
     * Legacy test case: ctG044.v
     */
    @Test
    @Tag("positive")
    public void ctG044_document() throws Exception {
        validDocument("ctG044.xsd", "ctG044.xml", "ctg044-ctG044.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG044_validationCheck() throws Exception {
        validationCheck("ctG044.xsd", "ctG044.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG045() throws Exception {
        checkSignature("ctG045.xsd");
    }

    /**
     * Legacy test case: ctG045.v
     */
    @Test
    @Tag("positive")
    public void ctG045_document() throws Exception {
        validDocument("ctG045.xsd", "ctG045.xml", "ctg045-ctG045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG045_validationCheck() throws Exception {
        validationCheck("ctG045.xsd", "ctG045.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG046() throws Exception {
        checkSignature("ctG046.xsd");
    }

    /**
     * Legacy test case: ctG046.v
     */
    @Test
    @Tag("positive")
    public void ctG046_document() throws Exception {
        validDocument("ctG046.xsd", "ctG046.xml", "ctg046-ctG046.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG046_validationCheck() throws Exception {
        validationCheck("ctG046.xsd", "ctG046.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG047() throws Exception {
        checkSignature("ctG047.xsd");
    }

    /**
     * Legacy test case: ctG047.v
     */
    @Test
    @Tag("positive")
    public void ctG047_document() throws Exception {
        validDocument("ctG047.xsd", "ctG047.xml", "ctg047-ctG047.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG047_validationCheck() throws Exception {
        validationCheck(List.of("ctG047.xsd"), "ctG047.xml", "ctG047.xsd", "ctG047.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG048() {
        assertCompilationFails("ctG048.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG049() throws Exception {
        checkSignature("ctG049.xsd");
    }

    /**
     * Legacy test case: ctG049.v
     */
    @Test
    @Tag("positive")
    public void ctG049_document() throws Exception {
        validDocument("ctG049.xsd", "ctG049.xml", "ctg049-ctG049.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG049_validationCheck() throws Exception {
        validationCheck("ctG049.xsd", "ctG049.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctG050() {
        assertCompilationFails("ctG050.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then group
     */
    @Test
    @Tag("negative")
    public void ctG051() {
        assertCompilationFails("ctG051.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then all
     */
    @Test
    @Tag("negative")
    public void ctG052() {
        assertCompilationFails("ctG052.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then choice
     */
    @Test
    @Tag("negative")
    public void ctG053() {
        assertCompilationFails("ctG053.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctG054() {
        assertCompilationFails("ctG054.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG055() throws Exception {
        checkSignature("ctG055.xsd");
    }

    /**
     * Legacy test case: ctG055.v
     */
    @Test
    @Tag("positive")
    public void ctG055_document() throws Exception {
        validDocument("ctG055.xsd", "ctG055.xml", "ctg055-ctG055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG055_validationCheck() throws Exception {
        validationCheck("ctG055.xsd", "ctG055.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG056() throws Exception {
        checkSignature("ctG056.xsd");
    }

    /**
     * Legacy test case: ctG056.v
     */
    @Test
    @Tag("positive")
    public void ctG056_document() throws Exception {
        validDocument("ctG056.xsd", "ctG056.xml", "ctg056-ctG056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG056_validationCheck() throws Exception {
        validationCheck("ctG056.xsd", "ctG056.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG057() throws Exception {
        checkSignature("ctG057.xsd");
    }

    /**
     * Legacy test case: ctG057.v
     */
    @Test
    @Tag("positive")
    public void ctG057_document() throws Exception {
        validDocument("ctG057.xsd", "ctG057.xml", "ctg057-ctG057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG057_validationCheck() throws Exception {
        validationCheck("ctG057.xsd", "ctG057.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG058() throws Exception {
        checkSignature("ctG058.xsd");
    }

    /**
     * Legacy test case: ctG058.v
     */
    @Test
    @Tag("positive")
    public void ctG058_document() throws Exception {
        validDocument("ctG058.xsd", "ctG058.xml", "ctg058-ctG058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG058_validationCheck() throws Exception {
        validationCheck("ctG058.xsd", "ctG058.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attribute then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG059() {
        assertCompilationFails("ctG059.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG060() throws Exception {
        checkSignature("ctG060.xsd");
    }

    /**
     * Legacy test case: ctG060.v
     */
    @Test
    @Tag("positive")
    public void ctG060_document() throws Exception {
        validDocument("ctG060.xsd", "ctG060.xml", "ctg060-ctG060.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG060_validationCheck() throws Exception {
        validationCheck("ctG060.xsd", "ctG060.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then annotation
     */
    @Test
    @Tag("negative")
    public void ctG061() {
        assertCompilationFails("ctG061.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then group
     */
    @Test
    @Tag("negative")
    public void ctG062() {
        assertCompilationFails("ctG062.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then all
     */
    @Test
    @Tag("negative")
    public void ctG063() {
        assertCompilationFails("ctG063.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then choice
     */
    @Test
    @Tag("negative")
    public void ctG064() {
        assertCompilationFails("ctG064.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then sequence
     */
    @Test
    @Tag("negative")
    public void ctG065() {
        assertCompilationFails("ctG065.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG066() throws Exception {
        checkSignature("ctG066.xsd");
    }

    /**
     * Legacy test case: ctG066.v
     */
    @Test
    @Tag("positive")
    public void ctG066_document() throws Exception {
        validDocument("ctG066.xsd", "ctG066.xml", "ctg066-ctG066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG066_validationCheck() throws Exception {
        validationCheck("ctG066.xsd", "ctG066.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG067() throws Exception {
        checkSignature("ctG067.xsd");
    }

    /**
     * Legacy test case: ctG067.v
     */
    @Test
    @Tag("positive")
    public void ctG067_document() throws Exception {
        validDocument("ctG067.xsd", "ctG067.xml", "ctg067-ctG067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG067_validationCheck() throws Exception {
        validationCheck("ctG067.xsd", "ctG067.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG068() throws Exception {
        checkSignature("ctG068.xsd");
    }

    /**
     * Legacy test case: ctG068.v
     */
    @Test
    @Tag("positive")
    public void ctG068_document() throws Exception {
        validDocument("ctG068.xsd", "ctG068.xml", "ctg068-ctG068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG068_validationCheck() throws Exception {
        validationCheck("ctG068.xsd", "ctG068.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG069() throws Exception {
        checkSignature("ctG069.xsd");
    }

    /**
     * Legacy test case: ctG069.v
     */
    @Test
    @Tag("positive")
    public void ctG069_document() throws Exception {
        validDocument("ctG069.xsd", "ctG069.xml", "ctg069-ctG069.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG069_validationCheck() throws Exception {
        validationCheck("ctG069.xsd", "ctG069.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with attributeGroup then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG070() {
        assertCompilationFails("ctG070.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG071() throws Exception {
        checkSignature("ctG071.xsd");
    }

    /**
     * Legacy test case: ctG071.v
     */
    @Test
    @Tag("positive")
    public void ctG071_document() throws Exception {
        validDocument("ctG071.xsd", "ctG071.xml", "ctg071-ctG071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG071_validationCheck() throws Exception {
        validationCheck("ctG071.xsd", "ctG071.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctG072() {
        assertCompilationFails("ctG072.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then group
     */
    @Test
    @Tag("negative")
    public void ctG073() {
        assertCompilationFails("ctG073.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then all
     */
    @Test
    @Tag("negative")
    public void ctG074() {
        assertCompilationFails("ctG074.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then choice
     */
    @Test
    @Tag("negative")
    public void ctG075() {
        assertCompilationFails("ctG075.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctG076() {
        assertCompilationFails("ctG076.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then attribute
     */
    @Test
    @Tag("negative")
    public void ctG077() {
        assertCompilationFails("ctG077.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then two attributes
     */
    @Test
    @Tag("negative")
    public void ctG078() {
        assertCompilationFails("ctG078.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctG079() {
        assertCompilationFails("ctG079.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctG080() {
        assertCompilationFails("ctG080.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with anyAttribute then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctG081() {
        assertCompilationFails("ctG081.xsd");
    }
}
