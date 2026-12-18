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
public class CtG_1Test extends MultiSchemaTestSupport {

    public CtG_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG001() throws Exception {
        checkSignature("ctG001.xsd");
    }

    /**
     * Legacy test case: ctG001.v
     */
    @Test
    @Tag("positive")
    public void ctG001_document() throws Exception {
        validDocument("ctG001.xsd", "ctG001.xml", "ctg001-ctG001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG001_validationCheck() throws Exception {
        validationCheck("ctG001.xsd", "ctG001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then annotation
     */
    @Test
    @Tag("negative")
    public void ctG002() {
        assertCompilationFails("ctG002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then group
     */
    @Test
    @Tag("negative")
    public void ctG003() {
        assertCompilationFails("ctG003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then all
     */
    @Test
    @Tag("negative")
    public void ctG004() {
        assertCompilationFails("ctG004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then choice
     */
    @Test
    @Tag("negative")
    public void ctG005() {
        assertCompilationFails("ctG005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then sequence
     */
    @Test
    @Tag("negative")
    public void ctG006() {
        assertCompilationFails("ctG006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG007() throws Exception {
        checkSignature("ctG007.xsd");
    }

    /**
     * Legacy test case: ctG007.v
     */
    @Test
    @Tag("positive")
    public void ctG007_document() throws Exception {
        validDocument("ctG007.xsd", "ctG007.xml", "ctg007-ctG007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG007_validationCheck() throws Exception {
        validationCheck("ctG007.xsd", "ctG007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG008() throws Exception {
        checkSignature("ctG008.xsd");
    }

    /**
     * Legacy test case: ctG008.v
     */
    @Test
    @Tag("positive")
    public void ctG008_document() throws Exception {
        validDocument("ctG008.xsd", "ctG008.xml", "ctg008-ctG008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG008_validationCheck() throws Exception {
        validationCheck("ctG008.xsd", "ctG008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG009() throws Exception {
        checkSignature("ctG009.xsd");
    }

    /**
     * Legacy test case: ctG009.v
     */
    @Test
    @Tag("positive")
    public void ctG009_document() throws Exception {
        validDocument("ctG009.xsd", "ctG009.xml", "ctg009-ctG009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG009_validationCheck() throws Exception {
        validationCheck("ctG009.xsd", "ctG009.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG010() throws Exception {
        checkSignature("ctG010.xsd");
    }

    /**
     * Legacy test case: ctG010.v
     */
    @Test
    @Tag("positive")
    public void ctG010_document() throws Exception {
        validDocument("ctG010.xsd", "ctG010.xml", "ctg010-ctG010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG010_validationCheck() throws Exception {
        validationCheck("ctG010.xsd", "ctG010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG011() throws Exception {
        checkSignature("ctG011.xsd");
    }

    /**
     * Legacy test case: ctG011.v
     */
    @Test
    @Tag("positive")
    public void ctG011_document() throws Exception {
        validDocument("ctG011.xsd", "ctG011.xml", "ctg011-ctG011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG011_validationCheck() throws Exception {
        validationCheck("ctG011.xsd", "ctG011.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with group then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG012() {
        assertCompilationFails("ctG012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG013() throws Exception {
        checkSignature("ctG013.xsd");
    }

    /**
     * Legacy test case: ctG013.v
     */
    @Test
    @Tag("positive")
    public void ctG013_document() throws Exception {
        validDocument("ctG013.xsd", "ctG013.xml", "ctg013-ctG013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG013_validationCheck() throws Exception {
        validationCheck("ctG013.xsd", "ctG013.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then annotation
     */
    @Test
    @Tag("negative")
    public void ctG014() {
        assertCompilationFails("ctG014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then group
     */
    @Test
    @Tag("negative")
    public void ctG015() {
        assertCompilationFails("ctG015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then all
     */
    @Test
    @Tag("negative")
    public void ctG016() {
        assertCompilationFails("ctG016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then choice
     */
    @Test
    @Tag("negative")
    public void ctG017() {
        assertCompilationFails("ctG017.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then sequence
     */
    @Test
    @Tag("negative")
    public void ctG018() {
        assertCompilationFails("ctG018.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG019() throws Exception {
        checkSignature("ctG019.xsd");
    }

    /**
     * Legacy test case: ctG019.v
     */
    @Test
    @Tag("positive")
    public void ctG019_document() throws Exception {
        validDocument("ctG019.xsd", "ctG019.xml", "ctg019-ctG019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG019_validationCheck() throws Exception {
        validationCheck("ctG019.xsd", "ctG019.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG020() throws Exception {
        checkSignature("ctG020.xsd");
    }

    /**
     * Legacy test case: ctG020.v
     */
    @Test
    @Tag("positive")
    public void ctG020_document() throws Exception {
        validDocument("ctG020.xsd", "ctG020.xml", "ctg020-ctG020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG020_validationCheck() throws Exception {
        validationCheck("ctG020.xsd", "ctG020.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG021() throws Exception {
        checkSignature("ctG021.xsd");
    }

    /**
     * Legacy test case: ctG021.v
     */
    @Test
    @Tag("positive")
    public void ctG021_document() throws Exception {
        validDocument("ctG021.xsd", "ctG021.xml", "ctg021-ctG021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG021_validationCheck() throws Exception {
        validationCheck("ctG021.xsd", "ctG021.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG022() throws Exception {
        checkSignature("ctG022.xsd");
    }

    /**
     * Legacy test case: ctG022.v
     */
    @Test
    @Tag("positive")
    public void ctG022_document() throws Exception {
        validDocument("ctG022.xsd", "ctG022.xml", "ctg022-ctG022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG022_validationCheck() throws Exception {
        validationCheck("ctG022.xsd", "ctG022.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG023() throws Exception {
        checkSignature("ctG023.xsd");
    }

    /**
     * Legacy test case: ctG023.v
     */
    @Test
    @Tag("positive")
    public void ctG023_document() throws Exception {
        validDocument("ctG023.xsd", "ctG023.xml", "ctg023-ctG023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG023_validationCheck() throws Exception {
        validationCheck("ctG023.xsd", "ctG023.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with all then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG024() {
        assertCompilationFails("ctG024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG025() throws Exception {
        checkSignature("ctG025.xsd");
    }

    /**
     * Legacy test case: ctG025.v
     */
    @Test
    @Tag("positive")
    public void ctG025_document() throws Exception {
        validDocument("ctG025.xsd", "ctG025.xml", "ctg025-ctG025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG025_validationCheck() throws Exception {
        validationCheck("ctG025.xsd", "ctG025.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then annotation
     */
    @Test
    @Tag("negative")
    public void ctG026() {
        assertCompilationFails("ctG026.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then group
     */
    @Test
    @Tag("negative")
    public void ctG027() {
        assertCompilationFails("ctG027.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then all
     */
    @Test
    @Tag("negative")
    public void ctG028() {
        assertCompilationFails("ctG028.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then choice
     */
    @Test
    @Tag("negative")
    public void ctG029() {
        assertCompilationFails("ctG029.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then sequence
     */
    @Test
    @Tag("negative")
    public void ctG030() {
        assertCompilationFails("ctG030.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG031() throws Exception {
        checkSignature("ctG031.xsd");
    }

    /**
     * Legacy test case: ctG031.v
     */
    @Test
    @Tag("positive")
    public void ctG031_document() throws Exception {
        validDocument("ctG031.xsd", "ctG031.xml", "ctg031-ctG031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG031_validationCheck() throws Exception {
        validationCheck("ctG031.xsd", "ctG031.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG032() throws Exception {
        checkSignature("ctG032.xsd");
    }

    /**
     * Legacy test case: ctG032.v
     */
    @Test
    @Tag("positive")
    public void ctG032_document() throws Exception {
        validDocument("ctG032.xsd", "ctG032.xml", "ctg032-ctG032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG032_validationCheck() throws Exception {
        validationCheck("ctG032.xsd", "ctG032.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG033() throws Exception {
        checkSignature("ctG033.xsd");
    }

    /**
     * Legacy test case: ctG033.v
     */
    @Test
    @Tag("positive")
    public void ctG033_document() throws Exception {
        validDocument("ctG033.xsd", "ctG033.xml", "ctg033-ctG033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG033_validationCheck() throws Exception {
        validationCheck("ctG033.xsd", "ctG033.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG034() throws Exception {
        checkSignature("ctG034.xsd");
    }

    /**
     * Legacy test case: ctG034.v
     */
    @Test
    @Tag("positive")
    public void ctG034_document() throws Exception {
        validDocument("ctG034.xsd", "ctG034.xml", "ctg034-ctG034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG034_validationCheck() throws Exception {
        validationCheck("ctG034.xsd", "ctG034.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG035() throws Exception {
        checkSignature("ctG035.xsd");
    }

    /**
     * Legacy test case: ctG035.v
     */
    @Test
    @Tag("positive")
    public void ctG035_document() throws Exception {
        validDocument("ctG035.xsd", "ctG035.xml", "ctg035-ctG035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG035_validationCheck() throws Exception {
        validationCheck(List.of("ctG035.xsd"), "ctG035.xml", "ctG035.xsd", "ctG035.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with choice then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctG036() {
        assertCompilationFails("ctG036.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctG037() throws Exception {
        checkSignature("ctG037.xsd");
    }

    /**
     * Legacy test case: ctG037.v
     */
    @Test
    @Tag("positive")
    public void ctG037_document() throws Exception {
        validDocument("ctG037.xsd", "ctG037.xml", "ctg037-ctG037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctG037_validationCheck() throws Exception {
        validationCheck("ctG037.xsd", "ctG037.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent, content of restriction and content
     * with sequence then annotation
     */
    @Test
    @Tag("negative")
    public void ctG038() {
        assertCompilationFails("ctG038.xsd");
    }
}
