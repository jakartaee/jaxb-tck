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
public class CtB_1Test extends MultiSchemaTestSupport {

    public CtB_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content of single annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB001() throws Exception {
        checkSignature("ctB001.xsd");
    }

    /**
     * Legacy test case: ctB001.v
     */
    @Test
    @Tag("positive")
    public void ctB001_document() throws Exception {
        validDocument("ctB001.xsd", "ctB001.xml", "ctb001-ctB001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB001_validationCheck() throws Exception {
        validationCheck("ctB001.xsd", "ctB001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with two annotations
     */
    @Test
    @Tag("negative")
    public void ctB002() {
        assertCompilationFails("ctB002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB003() throws Exception {
        checkSignature("ctB003.xsd");
    }

    /**
     * Legacy test case: ctB003.v
     */
    @Test
    @Tag("positive")
    public void ctB003_document() throws Exception {
        validDocument("ctB003.xsd", "ctB003.xml", "ctb003-ctB003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB003_validationCheck() throws Exception {
        validationCheck("ctB003.xsd", "ctB003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then annotation
     */
    @Test
    @Tag("negative")
    public void ctB004() {
        assertCompilationFails("ctB004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB005() {
        assertCompilationFails("ctB005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB006() {
        assertCompilationFails("ctB006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then group
     */
    @Test
    @Tag("negative")
    public void ctB007() {
        assertCompilationFails("ctB007.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then all
     */
    @Test
    @Tag("negative")
    public void ctB008() {
        assertCompilationFails("ctB008.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then choice
     */
    @Test
    @Tag("negative")
    public void ctB009() {
        assertCompilationFails("ctB009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then sequence
     */
    @Test
    @Tag("negative")
    public void ctB010() {
        assertCompilationFails("ctB010.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then attribute
     */
    @Test
    @Tag("negative")
    public void ctB011() {
        assertCompilationFails("ctB011.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then two attributes
     */
    @Test
    @Tag("negative")
    public void ctB012() {
        assertCompilationFails("ctB012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctB013() {
        assertCompilationFails("ctB013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctB014() {
        assertCompilationFails("ctB014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctB015() {
        assertCompilationFails("ctB015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with simpleContent then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB016() {
        assertCompilationFails("ctB016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB017() throws Exception {
        checkSignature("ctB017.xsd");
    }

    /**
     * Legacy test case: ctB017.v
     */
    @Test
    @Tag("positive")
    public void ctB017_document() throws Exception {
        validDocument("ctB017.xsd", "ctB017.xml", "ctb017-ctB017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB017_validationCheck() throws Exception {
        validationCheck("ctB017.xsd", "ctB017.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then annotation
     */
    @Test
    @Tag("negative")
    public void ctB018() {
        assertCompilationFails("ctB018.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB019() {
        assertCompilationFails("ctB019.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB020() {
        assertCompilationFails("ctB020.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then group
     */
    @Test
    @Tag("negative")
    public void ctB021() {
        assertCompilationFails("ctB021.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then all
     */
    @Test
    @Tag("negative")
    public void ctB022() {
        assertCompilationFails("ctB022.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then choice
     */
    @Test
    @Tag("negative")
    public void ctB023() {
        assertCompilationFails("ctB023.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then sequence
     */
    @Test
    @Tag("negative")
    public void ctB024() {
        assertCompilationFails("ctB024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then attribute
     */
    @Test
    @Tag("negative")
    public void ctB025() {
        assertCompilationFails("ctB025.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then two attributes
     */
    @Test
    @Tag("negative")
    public void ctB026() {
        assertCompilationFails("ctB026.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctB027() {
        assertCompilationFails("ctB027.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctB028() {
        assertCompilationFails("ctB028.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctB029() {
        assertCompilationFails("ctB029.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with complexContent then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB030() {
        assertCompilationFails("ctB030.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB031() throws Exception {
        checkSignature("ctB031.xsd");
    }

    /**
     * Legacy test case: ctB031.v
     */
    @Test
    @Tag("positive")
    public void ctB031_document() throws Exception {
        validDocument("ctB031.xsd", "ctB031.xml", "ctb031-ctB031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB031_validationCheck() throws Exception {
        validationCheck("ctB031.xsd", "ctB031.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then annotation
     */
    @Test
    @Tag("negative")
    public void ctB032() {
        assertCompilationFails("ctB032.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB033() {
        assertCompilationFails("ctB033.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB034() {
        assertCompilationFails("ctB034.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then group
     */
    @Test
    @Tag("negative")
    public void ctB035() {
        assertCompilationFails("ctB035.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then all
     */
    @Test
    @Tag("negative")
    public void ctB036() {
        assertCompilationFails("ctB036.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then choice
     */
    @Test
    @Tag("negative")
    public void ctB037() {
        assertCompilationFails("ctB037.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then sequence
     */
    @Test
    @Tag("negative")
    public void ctB038() {
        assertCompilationFails("ctB038.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB039() throws Exception {
        checkSignature("ctB039.xsd");
    }

    /**
     * Legacy test case: ctB039.v
     */
    @Test
    @Tag("positive")
    public void ctB039_document() throws Exception {
        validDocument("ctB039.xsd", "ctB039.xml", "ctb039-ctB039.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB039_validationCheck() throws Exception {
        validationCheck("ctB039.xsd", "ctB039.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB040() throws Exception {
        checkSignature("ctB040.xsd");
    }

    /**
     * Legacy test case: ctB040.v
     */
    @Test
    @Tag("positive")
    public void ctB040_document() throws Exception {
        validDocument("ctB040.xsd", "ctB040.xml", "ctb040-ctB040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB040_validationCheck() throws Exception {
        validationCheck("ctB040.xsd", "ctB040.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB041() throws Exception {
        checkSignature("ctB041.xsd");
    }

    /**
     * Legacy test case: ctB041.v
     */
    @Test
    @Tag("positive")
    public void ctB041_document() throws Exception {
        validDocument("ctB041.xsd", "ctB041.xml", "ctb041-ctB041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB041_validationCheck() throws Exception {
        validationCheck("ctB041.xsd", "ctB041.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB042() throws Exception {
        checkSignature("ctB042.xsd");
    }

    /**
     * Legacy test case: ctB042.v
     */
    @Test
    @Tag("positive")
    public void ctB042_document() throws Exception {
        validDocument("ctB042.xsd", "ctB042.xml", "ctb042-ctB042.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB042_validationCheck() throws Exception {
        validationCheck("ctB042.xsd", "ctB042.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB043() throws Exception {
        checkSignature("ctB043.xsd");
    }

    /**
     * Legacy test case: ctB043.v
     */
    @Test
    @Tag("positive")
    public void ctB043_document() throws Exception {
        validDocument("ctB043.xsd", "ctB043.xml", "ctb043-ctB043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB043_validationCheck() throws Exception {
        validationCheck("ctB043.xsd", "ctB043.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with group then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB044() {
        assertCompilationFails("ctB044.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB045() throws Exception {
        checkSignature("ctB045.xsd");
    }

    /**
     * Legacy test case: ctB045.v
     */
    @Test
    @Tag("positive")
    public void ctB045_document() throws Exception {
        validDocument("ctB045.xsd", "ctB045.xml", "ctb045-ctB045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB045_validationCheck() throws Exception {
        validationCheck("ctB045.xsd", "ctB045.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then annotation
     */
    @Test
    @Tag("negative")
    public void ctB046() {
        assertCompilationFails("ctB046.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB047() {
        assertCompilationFails("ctB047.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB048() {
        assertCompilationFails("ctB048.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then group
     */
    @Test
    @Tag("negative")
    public void ctB049() {
        assertCompilationFails("ctB049.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then all
     */
    @Test
    @Tag("negative")
    public void ctB050() {
        assertCompilationFails("ctB050.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then choice
     */
    @Test
    @Tag("negative")
    public void ctB051() {
        assertCompilationFails("ctB051.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then sequence
     */
    @Test
    @Tag("negative")
    public void ctB052() {
        assertCompilationFails("ctB052.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB053() throws Exception {
        checkSignature("ctB053.xsd");
    }

    /**
     * Legacy test case: ctB053.v
     */
    @Test
    @Tag("positive")
    public void ctB053_document() throws Exception {
        validDocument("ctB053.xsd", "ctB053.xml", "ctb053-ctB053.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB053_validationCheck() throws Exception {
        validationCheck("ctB053.xsd", "ctB053.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB054() throws Exception {
        checkSignature("ctB054.xsd");
    }

    /**
     * Legacy test case: ctB054.v
     */
    @Test
    @Tag("positive")
    public void ctB054_document() throws Exception {
        validDocument("ctB054.xsd", "ctB054.xml", "ctb054-ctB054.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB054_validationCheck() throws Exception {
        validationCheck("ctB054.xsd", "ctB054.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB055() throws Exception {
        checkSignature("ctB055.xsd");
    }

    /**
     * Legacy test case: ctB055.v
     */
    @Test
    @Tag("positive")
    public void ctB055_document() throws Exception {
        validDocument("ctB055.xsd", "ctB055.xml", "ctb055-ctB055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB055_validationCheck() throws Exception {
        validationCheck("ctB055.xsd", "ctB055.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB056() throws Exception {
        checkSignature("ctB056.xsd");
    }

    /**
     * Legacy test case: ctB056.v
     */
    @Test
    @Tag("positive")
    public void ctB056_document() throws Exception {
        validDocument("ctB056.xsd", "ctB056.xml", "ctb056-ctB056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB056_validationCheck() throws Exception {
        validationCheck("ctB056.xsd", "ctB056.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB057() throws Exception {
        checkSignature("ctB057.xsd");
    }

    /**
     * Legacy test case: ctB057.v
     */
    @Test
    @Tag("positive")
    public void ctB057_document() throws Exception {
        validDocument("ctB057.xsd", "ctB057.xml", "ctb057-ctB057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB057_validationCheck() throws Exception {
        validationCheck("ctB057.xsd", "ctB057.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with all then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB058() {
        assertCompilationFails("ctB058.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB059() throws Exception {
        checkSignature("ctB059.xsd");
    }

    /**
     * Legacy test case: ctB059.v
     */
    @Test
    @Tag("positive")
    public void ctB059_document() throws Exception {
        validDocument("ctB059.xsd", "ctB059.xml", "ctb059-ctB059.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB059_validationCheck() throws Exception {
        validationCheck("ctB059.xsd", "ctB059.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then annotation
     */
    @Test
    @Tag("negative")
    public void ctB060() {
        assertCompilationFails("ctB060.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB061() {
        assertCompilationFails("ctB061.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB062() {
        assertCompilationFails("ctB062.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then group
     */
    @Test
    @Tag("negative")
    public void ctB063() {
        assertCompilationFails("ctB063.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then all
     */
    @Test
    @Tag("negative")
    public void ctB064() {
        assertCompilationFails("ctB064.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then choice
     */
    @Test
    @Tag("negative")
    public void ctB065() {
        assertCompilationFails("ctB065.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then sequence
     */
    @Test
    @Tag("negative")
    public void ctB066() {
        assertCompilationFails("ctB066.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB067() throws Exception {
        checkSignature("ctB067.xsd");
    }

    /**
     * Legacy test case: ctB067.v
     */
    @Test
    @Tag("positive")
    public void ctB067_document() throws Exception {
        validDocument("ctB067.xsd", "ctB067.xml", "ctb067-ctB067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB067_validationCheck() throws Exception {
        validationCheck("ctB067.xsd", "ctB067.xml");
    }
}
