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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/complexType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class CtATest extends MultiSchemaTestSupport {

    public CtATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract =
     * 'false'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA001() throws Exception {
        checkSignature("ctA001.xsd");
    }

    /**
     * Legacy test case: ctA001.v
     */
    @Test
    @Tag("positive")
    public void ctA001_document() throws Exception {
        validDocument("ctA001.xsd", "ctA001.xml", "cta001-ctA001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA001_validationCheck() throws Exception {
        validationCheck("ctA001.xsd", "ctA001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = 'true'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA002() throws Exception {
        checkSignature("ctA002.xsd");
    }

    /**
     * Legacy test case: ctA002.v
     */
    @Test
    @Tag("positive")
    public void ctA002_document() throws Exception {
        validDocument("ctA002.xsd", "ctA002.xml", "cta002-ctA002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA002_validationCheck() throws Exception {
        validationCheck("ctA002.xsd", "ctA002.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = '1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA003() throws Exception {
        checkSignature("ctA003.xsd");
    }

    /**
     * Legacy test case: ctA003.v
     */
    @Test
    @Tag("positive")
    public void ctA003_document() throws Exception {
        validDocument("ctA003.xsd", "ctA003.xml", "cta003-ctA003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA003_validationCheck() throws Exception {
        validationCheck("ctA003.xsd", "ctA003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = '-1'
     */
    @Test
    @Tag("negative")
    public void ctA004() {
        assertCompilationFails("ctA004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = '0'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA005() throws Exception {
        checkSignature("ctA005.xsd");
    }

    /**
     * Legacy test case: ctA005.v
     */
    @Test
    @Tag("positive")
    public void ctA005_document() throws Exception {
        validDocument("ctA005.xsd", "ctA005.xml", "cta005-ctA005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA005_validationCheck() throws Exception {
        validationCheck("ctA005.xsd", "ctA005.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = 'TRUE'
     */
    @Test
    @Tag("negative")
    public void ctA006() {
        assertCompilationFails("ctA006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract =
     * 'FALSE'
     */
    @Test
    @Tag("negative")
    public void ctA007() {
        assertCompilationFails("ctA007.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute abstract = ''
     */
    @Test
    @Tag("negative")
    public void ctA008() {
        assertCompilationFails("ctA008.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block = '#all'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA009() throws Exception {
        checkSignature("ctA009.xsd");
    }

    /**
     * Legacy test case: ctA009.v
     */
    @Test
    @Tag("positive")
    public void ctA009_document() throws Exception {
        validDocument("ctA009.xsd", "ctA009.xml", "cta009-ctA009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA009_validationCheck() throws Exception {
        validationCheck("ctA009.xsd", "ctA009.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA010() throws Exception {
        checkSignature("ctA010.xsd");
    }

    /**
     * Legacy test case: ctA010.v
     */
    @Test
    @Tag("positive")
    public void ctA010_document() throws Exception {
        validDocument("ctA010.xsd", "ctA010.xml", "cta010-ctA010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA010_validationCheck() throws Exception {
        validationCheck("ctA010.xsd", "ctA010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA011() throws Exception {
        checkSignature("ctA011.xsd");
    }

    /**
     * Legacy test case: ctA011.v
     */
    @Test
    @Tag("positive")
    public void ctA011_document() throws Exception {
        validDocument("ctA011.xsd", "ctA011.xml", "cta011-ctA011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA011_validationCheck() throws Exception {
        validationCheck("ctA011.xsd", "ctA011.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'restriction extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA012() throws Exception {
        checkSignature("ctA012.xsd");
    }

    /**
     * Legacy test case: ctA012.v
     */
    @Test
    @Tag("positive")
    public void ctA012_document() throws Exception {
        validDocument("ctA012.xsd", "ctA012.xml", "cta012-ctA012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA012_validationCheck() throws Exception {
        validationCheck("ctA012.xsd", "ctA012.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'extension restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA013() throws Exception {
        checkSignature("ctA013.xsd");
    }

    /**
     * Legacy test case: ctA013.v
     */
    @Test
    @Tag("positive")
    public void ctA013_document() throws Exception {
        validDocument("ctA013.xsd", "ctA013.xml", "cta013-ctA013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA013_validationCheck() throws Exception {
        validationCheck("ctA013.xsd", "ctA013.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'restriction restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA014() throws Exception {
        checkSignature("ctA014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'extension extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA015() throws Exception {
        checkSignature("ctA015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block =
     * 'substitution'
     */
    @Test
    @Tag("negative")
    public void ctA016() {
        assertCompilationFails("ctA016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute block = ''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA017() throws Exception {
        checkSignature("ctA017.xsd");
    }

    /**
     * Legacy test case: ctA017.v
     */
    @Test
    @Tag("positive")
    public void ctA017_document() throws Exception {
        validDocument("ctA017.xsd", "ctA017.xml", "cta017-ctA017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA017_validationCheck() throws Exception {
        validationCheck("ctA017.xsd", "ctA017.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final = '#all'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA018() throws Exception {
        checkSignature("ctA018.xsd");
    }

    /**
     * Legacy test case: ctA018.v
     */
    @Test
    @Tag("positive")
    public void ctA018_document() throws Exception {
        validDocument("ctA018.xsd", "ctA018.xml", "cta018-ctA018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA018_validationCheck() throws Exception {
        validationCheck("ctA018.xsd", "ctA018.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA019() throws Exception {
        checkSignature("ctA019.xsd");
    }

    /**
     * Legacy test case: ctA019.v
     */
    @Test
    @Tag("positive")
    public void ctA019_document() throws Exception {
        validDocument("ctA019.xsd", "ctA019.xml", "cta019-ctA019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA019_validationCheck() throws Exception {
        validationCheck("ctA019.xsd", "ctA019.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA020() throws Exception {
        checkSignature("ctA020.xsd");
    }

    /**
     * Legacy test case: ctA020.v
     */
    @Test
    @Tag("positive")
    public void ctA020_document() throws Exception {
        validDocument("ctA020.xsd", "ctA020.xml", "cta020-ctA020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA020_validationCheck() throws Exception {
        validationCheck("ctA020.xsd", "ctA020.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'restriction extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA021() throws Exception {
        checkSignature("ctA021.xsd");
    }

    /**
     * Legacy test case: ctA021.v
     */
    @Test
    @Tag("positive")
    public void ctA021_document() throws Exception {
        validDocument("ctA021.xsd", "ctA021.xml", "cta021-ctA021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA021_validationCheck() throws Exception {
        validationCheck("ctA021.xsd", "ctA021.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'extension restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA022() throws Exception {
        checkSignature("ctA022.xsd");
    }

    /**
     * Legacy test case: ctA022.v
     */
    @Test
    @Tag("positive")
    public void ctA022_document() throws Exception {
        validDocument("ctA022.xsd", "ctA022.xml", "cta022-ctA022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA022_validationCheck() throws Exception {
        validationCheck("ctA022.xsd", "ctA022.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'restriction restriction'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA023() throws Exception {
        checkSignature("ctA023.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'extension extension'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA024() throws Exception {
        checkSignature("ctA024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final =
     * 'substitution'
     */
    @Test
    @Tag("negative")
    public void ctA025() {
        assertCompilationFails("ctA025.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute final = ''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA026() throws Exception {
        checkSignature("ctA026.xsd");
    }

    /**
     * Legacy test case: ctA026.v
     */
    @Test
    @Tag("positive")
    public void ctA026_document() throws Exception {
        validDocument("ctA026.xsd", "ctA026.xml", "cta026-ctA026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA026_validationCheck() throws Exception {
        validationCheck("ctA026.xsd", "ctA026.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = 'foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA027() throws Exception {
        checkSignature("ctA027.xsd");
    }

    /**
     * Legacy test case: ctA027.v
     */
    @Test
    @Tag("positive")
    public void ctA027_document() throws Exception {
        validDocument("ctA027.xsd", "ctA027.xml", "cta027-ctA027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA027_validationCheck() throws Exception {
        validationCheck("ctA027.xsd", "ctA027.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = 'foo123' ,
     * another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void ctA028() {
        assertCompilationFails("ctA028.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = 'foo123' ,
     * an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA029() throws Exception {
        checkSignature("ctA029.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void ctA030() {
        assertCompilationFails("ctA030.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void ctA031() {
        assertCompilationFails("ctA031.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute id = 'foo123' ,
     * name attribute='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA032() throws Exception {
        checkSignature("ctA032.xsd");
    }

    /**
     * Legacy test case: ctA032.v
     */
    @Test
    @Tag("positive")
    public void ctA032_document() throws Exception {
        validDocument("ctA032.xsd", "ctA032.xml", "cta032-ctA032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA032_validationCheck() throws Exception {
        validationCheck("ctA032.xsd", "ctA032.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = 'true'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA033() throws Exception {
        checkSignature("ctA033.xsd");
    }

    /**
     * Legacy test case: ctA033.v
     */
    @Test
    @Tag("positive")
    public void ctA033_document() throws Exception {
        validDocument("ctA033.xsd", "ctA033.xml", "cta033-ctA033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA033_validationCheck() throws Exception {
        validationCheck("ctA033.xsd", "ctA033.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = 'false'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA034() throws Exception {
        checkSignature("ctA034.xsd");
    }

    /**
     * Legacy test case: ctA034.v
     */
    @Test
    @Tag("positive")
    public void ctA034_document() throws Exception {
        validDocument("ctA034.xsd", "ctA034.xml", "cta034-ctA034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA034_validationCheck() throws Exception {
        validationCheck("ctA034.xsd", "ctA034.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = '1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA035() throws Exception {
        checkSignature("ctA035.xsd");
    }

    /**
     * Legacy test case: ctA035.v
     */
    @Test
    @Tag("positive")
    public void ctA035_document() throws Exception {
        validDocument("ctA035.xsd", "ctA035.xml", "cta035-ctA035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA035_validationCheck() throws Exception {
        validationCheck("ctA035.xsd", "ctA035.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = '-1'
     */
    @Test
    @Tag("negative")
    public void ctA036() {
        assertCompilationFails("ctA036.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = '0'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA037() throws Exception {
        checkSignature("ctA037.xsd");
    }

    /**
     * Legacy test case: ctA037.v
     */
    @Test
    @Tag("positive")
    public void ctA037_document() throws Exception {
        validDocument("ctA037.xsd", "ctA037.xml", "cta037-ctA037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA037_validationCheck() throws Exception {
        validationCheck("ctA037.xsd", "ctA037.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = 'TRUE'
     */
    @Test
    @Tag("negative")
    public void ctA038() {
        assertCompilationFails("ctA038.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = 'FALSE'
     */
    @Test
    @Tag("negative")
    public void ctA039() {
        assertCompilationFails("ctA039.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute mixed = ''
     */
    @Test
    @Tag("negative")
    public void ctA040() {
        assertCompilationFails("ctA040.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = 'fooType'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA041() throws Exception {
        checkSignature("ctA041.xsd");
    }

    /**
     * Legacy test case: ctA041.v
     */
    @Test
    @Tag("positive")
    public void ctA041_document() throws Exception {
        validDocument("ctA041.xsd", "ctA041.xml", "cta041-ctA041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA041_validationCheck() throws Exception {
        validationCheck("ctA041.xsd", "ctA041.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = 'fooType'
     * , complexType not global, parent is an element
     */
    @Test
    @Tag("negative")
    public void ctA042() {
        assertCompilationFails("ctA042.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = 'a:b'
     */
    @Test
    @Tag("negative")
    public void ctA043() {
        assertCompilationFails("ctA043.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = ''
     */
    @Test
    @Tag("negative")
    public void ctA044() {
        assertCompilationFails("ctA044.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = 'xmlns'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA045() throws Exception {
        checkSignature("ctA045.xsd");
    }

    /**
     * Legacy test case: ctA045.v
     */
    @Test
    @Tag("positive")
    public void ctA045_document() throws Exception {
        validDocument("ctA045.xsd", "ctA045.xml", "cta045-ctA045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA045_validationCheck() throws Exception {
        validationCheck("ctA045.xsd", "ctA045.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = '1foo'
     */
    @Test
    @Tag("negative")
    public void ctA046() {
        assertCompilationFails("ctA046.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = '_foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA047() throws Exception {
        checkSignature("ctA047.xsd");
    }

    /**
     * Legacy test case: ctA047.v
     */
    @Test
    @Tag("positive")
    public void ctA047_document() throws Exception {
        validDocument("ctA047.xsd", "ctA047.xml", "cta047-ctA047.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA047_validationCheck() throws Exception {
        validationCheck("ctA047.xsd", "ctA047.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Declaration with optional attribute name = '_1'
     */
    @Test
    @Tag("positive")
    public void ctA048() {
        assertCompiles("ctA048.xsd");
    }

    /**
     * Legacy test case: ctA048.v
     */
    @Test
    @Tag("positive")
    public void ctA048_document() throws Exception {
        validDocument("ctA048.xsd", "ctA048.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA048_validationCheck() throws Exception {
        validationCheck("ctA048.xsd", "ctA048.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : attribute with non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctA049() throws Exception {
        checkSignature("ctA049.xsd");
    }

    /**
     * Legacy test case: ctA049.v
     */
    @Test
    @Tag("positive")
    public void ctA049_document() throws Exception {
        validDocument("ctA049.xsd", "ctA049.xml", "cta049-ctA049.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctA049_validationCheck() throws Exception {
        validationCheck("ctA049.xsd", "ctA049.xml");
    }
}
