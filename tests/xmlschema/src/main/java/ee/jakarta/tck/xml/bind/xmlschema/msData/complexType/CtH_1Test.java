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
public class CtH_1Test extends MultiSchemaTestSupport {

    public CtH_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH001() throws Exception {
        checkSignature("ctH001.xsd");
    }

    /**
     * Legacy test case: ctH001.v
     */
    @Test
    @Tag("positive")
    public void ctH001_document() throws Exception {
        validDocument("ctH001.xsd", "ctH001.xml", "cth001-ctH001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH001_validationCheck() throws Exception {
        validationCheck("ctH001.xsd", "ctH001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then annotation
     */
    @Test
    @Tag("negative")
    public void ctH002() {
        assertCompilationFails("ctH002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then group
     */
    @Test
    @Tag("negative")
    public void ctH003() {
        assertCompilationFails("ctH003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then all
     */
    @Test
    @Tag("negative")
    public void ctH004() {
        assertCompilationFails("ctH004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then choice
     */
    @Test
    @Tag("negative")
    public void ctH005() {
        assertCompilationFails("ctH005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then sequence
     */
    @Test
    @Tag("negative")
    public void ctH006() {
        assertCompilationFails("ctH006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH007() throws Exception {
        checkSignature("ctH007.xsd");
    }

    /**
     * Legacy test case: ctH007.v
     */
    @Test
    @Tag("positive")
    public void ctH007_document() throws Exception {
        validDocument("ctH007.xsd", "ctH007.xml", "cth007-ctH007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH007_validationCheck() throws Exception {
        validationCheck("ctH007.xsd", "ctH007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH008() throws Exception {
        checkSignature("ctH008.xsd");
    }

    /**
     * Legacy test case: ctH008.v
     */
    @Test
    @Tag("positive")
    public void ctH008_document() throws Exception {
        validDocument("ctH008.xsd", "ctH008.xml", "cth008-ctH008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH008_validationCheck() throws Exception {
        validationCheck("ctH008.xsd", "ctH008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH009() throws Exception {
        checkSignature("ctH009.xsd");
    }

    /**
     * Legacy test case: ctH009.v
     */
    @Test
    @Tag("positive")
    public void ctH009_document() throws Exception {
        validDocument("ctH009.xsd", "ctH009.xml", "cth009-ctH009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH009_validationCheck() throws Exception {
        validationCheck("ctH009.xsd", "ctH009.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH010() throws Exception {
        checkSignature("ctH010.xsd");
    }

    /**
     * Legacy test case: ctH010.v
     */
    @Test
    @Tag("positive")
    public void ctH010_document() throws Exception {
        validDocument("ctH010.xsd", "ctH010.xml", "cth010-ctH010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH010_validationCheck() throws Exception {
        validationCheck("ctH010.xsd", "ctH010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH011() throws Exception {
        checkSignature("ctH011.xsd");
    }

    /**
     * Legacy test case: ctH011.v
     */
    @Test
    @Tag("positive")
    public void ctH011_document() throws Exception {
        validDocument("ctH011.xsd", "ctH011.xml", "cth011-ctH011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH011_validationCheck() throws Exception {
        validationCheck(List.of("ctH011.xsd"), "ctH011.xml", "ctH011.xsd", "ctH011.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * group then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH012() {
        assertCompilationFails("ctH012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all
     */
    @Test
    @Tag("negative")
    public void ctH013() {
        assertCompilationFails("ctH013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then annotation
     */
    @Test
    @Tag("negative")
    public void ctH014() {
        assertCompilationFails("ctH014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then group
     */
    @Test
    @Tag("negative")
    public void ctH015() {
        assertCompilationFails("ctH015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then all
     */
    @Test
    @Tag("negative")
    public void ctH016() {
        assertCompilationFails("ctH016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then choice
     */
    @Test
    @Tag("negative")
    public void ctH017() {
        assertCompilationFails("ctH017.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then sequence
     */
    @Test
    @Tag("negative")
    public void ctH018() {
        assertCompilationFails("ctH018.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then attribute
     */
    @Test
    @Tag("negative")
    public void ctH019() {
        assertCompilationFails("ctH019.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then two attributes
     */
    @Test
    @Tag("negative")
    public void ctH020() {
        assertCompilationFails("ctH020.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctH021() {
        assertCompilationFails("ctH021.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctH022() {
        assertCompilationFails("ctH022.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctH023() {
        assertCompilationFails("ctH023.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * all then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH024() {
        assertCompilationFails("ctH024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH025() throws Exception {
        checkSignature("ctH025.xsd");
    }

    /**
     * Legacy test case: ctH025.v
     */
    @Test
    @Tag("positive")
    public void ctH025_document() throws Exception {
        validDocument("ctH025.xsd", "ctH025.xml", "cth025-ctH025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH025_validationCheck() throws Exception {
        validationCheck("ctH025.xsd", "ctH025.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then annotation
     */
    @Test
    @Tag("negative")
    public void ctH026() {
        assertCompilationFails("ctH026.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then group
     */
    @Test
    @Tag("negative")
    public void ctH027() {
        assertCompilationFails("ctH027.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then all
     */
    @Test
    @Tag("negative")
    public void ctH028() {
        assertCompilationFails("ctH028.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then choice
     */
    @Test
    @Tag("negative")
    public void ctH029() {
        assertCompilationFails("ctH029.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then sequence
     */
    @Test
    @Tag("negative")
    public void ctH030() {
        assertCompilationFails("ctH030.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH031() throws Exception {
        checkSignature("ctH031.xsd");
    }

    /**
     * Legacy test case: ctH031.v
     */
    @Test
    @Tag("positive")
    public void ctH031_document() throws Exception {
        validDocument("ctH031.xsd", "ctH031.xml", "cth031-ctH031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH031_validationCheck() throws Exception {
        validationCheck("ctH031.xsd", "ctH031.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH032() throws Exception {
        checkSignature("ctH032.xsd");
    }

    /**
     * Legacy test case: ctH032.v
     */
    @Test
    @Tag("positive")
    public void ctH032_document() throws Exception {
        validDocument("ctH032.xsd", "ctH032.xml", "cth032-ctH032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH032_validationCheck() throws Exception {
        validationCheck("ctH032.xsd", "ctH032.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH033() throws Exception {
        checkSignature("ctH033.xsd");
    }

    /**
     * Legacy test case: ctH033.v
     */
    @Test
    @Tag("positive")
    public void ctH033_document() throws Exception {
        validDocument("ctH033.xsd", "ctH033.xml", "cth033-ctH033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH033_validationCheck() throws Exception {
        validationCheck("ctH033.xsd", "ctH033.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH034() throws Exception {
        checkSignature("ctH034.xsd");
    }

    /**
     * Legacy test case: ctH034.v
     */
    @Test
    @Tag("positive")
    public void ctH034_document() throws Exception {
        validDocument("ctH034.xsd", "ctH034.xml", "cth034-ctH034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH034_validationCheck() throws Exception {
        validationCheck("ctH034.xsd", "ctH034.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH035() throws Exception {
        checkSignature("ctH035.xsd");
    }

    /**
     * Legacy test case: ctH035.v
     */
    @Test
    @Tag("positive")
    public void ctH035_document() throws Exception {
        validDocument("ctH035.xsd", "ctH035.xml", "cth035-ctH035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH035_validationCheck() throws Exception {
        validationCheck(List.of("ctH035.xsd"), "ctH035.xml", "ctH035.xsd", "ctH035.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * choice then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctH036() {
        assertCompilationFails("ctH036.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH037() throws Exception {
        checkSignature("ctH037.xsd");
    }

    /**
     * Legacy test case: ctH037.v
     */
    @Test
    @Tag("positive")
    public void ctH037_document() throws Exception {
        validDocument("ctH037.xsd", "ctH037.xml", "cth037-ctH037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH037_validationCheck() throws Exception {
        validationCheck("ctH037.xsd", "ctH037.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then annotation
     */
    @Test
    @Tag("negative")
    public void ctH038() {
        assertCompilationFails("ctH038.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then group
     */
    @Test
    @Tag("negative")
    public void ctH039() {
        assertCompilationFails("ctH039.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then all
     */
    @Test
    @Tag("negative")
    public void ctH040() {
        assertCompilationFails("ctH040.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then choice
     */
    @Test
    @Tag("negative")
    public void ctH041() {
        assertCompilationFails("ctH041.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then sequence
     */
    @Test
    @Tag("negative")
    public void ctH042() {
        assertCompilationFails("ctH042.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of extension and content with
     * sequence then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctH043() throws Exception {
        checkSignature("ctH043.xsd");
    }

    /**
     * Legacy test case: ctH043.v
     */
    @Test
    @Tag("positive")
    public void ctH043_document() throws Exception {
        validDocument("ctH043.xsd", "ctH043.xml", "cth043-ctH043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctH043_validationCheck() throws Exception {
        validationCheck("ctH043.xsd", "ctH043.xml");
    }
}
