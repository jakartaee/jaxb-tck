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
public class CtITest extends MultiSchemaTestSupport {

    public CtITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Two complex types with name = 'fooType'
     */
    @Test
    @Tag("negative")
    public void ctI001() {
        assertCompilationFails("ctI001.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType and simpleType with name = 'fooType'
     */
    @Test
    @Tag("negative")
    public void ctI002() {
        assertCompilationFails("ctI002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with name = 'fooType' , global attribute
     * with name='fooType'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI003() throws Exception {
        checkSignature("ctI003.xsd");
    }

    /**
     * Legacy test case: ctI003.v
     */
    @Test
    @Tag("positive")
    public void ctI003_document() throws Exception {
        validDocument("ctI003.xsd", "ctI003.xml", "cti003-ctI003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI003_validationCheck() throws Exception {
        validationCheck("ctI003.xsd", "ctI003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = '' , derived
     * complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI004() throws Exception {
        checkSignature("ctI004.xsd");
    }

    /**
     * Legacy test case: ctI004.v
     */
    @Test
    @Tag("positive")
    public void ctI004_document() throws Exception {
        validDocument("ctI004.xsd", "ctI004.xml", "cti004-ctI004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI004_validationCheck() throws Exception {
        validationCheck("ctI004.xsd", "ctI004.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = '' , derived
     * complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI005() throws Exception {
        checkSignature("ctI005.xsd");
    }

    /**
     * Legacy test case: ctI005.v
     */
    @Test
    @Tag("positive")
    public void ctI005_document() throws Exception {
        validDocument("ctI005.xsd", "ctI005.xml", "cti005-ctI005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI005_validationCheck() throws Exception {
        validationCheck("ctI005.xsd", "ctI005.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = '#all' , derived
     * complexType by restriction
     */
    @Test
    @Tag("negative")
    public void ctI006() {
        assertCompilationFails("ctI006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = '#all' , derived
     * complexType by extension
     */
    @Test
    @Tag("negative")
    public void ctI007() {
        assertCompilationFails("ctI007.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'restriction' ,
     * derived complexType by restriction
     */
    @Test
    @Tag("negative")
    public void ctI008() {
        assertCompilationFails("ctI008.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'restriction' ,
     * derived complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI009() throws Exception {
        checkSignature("ctI009.xsd");
    }

    /**
     * Legacy test case: ctI009.v
     */
    @Test
    @Tag("positive")
    public void ctI009_document() throws Exception {
        validDocument("ctI009.xsd", "ctI009.xml", "cti009-ctI009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI009_validationCheck() throws Exception {
        validationCheck("ctI009.xsd", "ctI009.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'extension' ,
     * derived complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI010() throws Exception {
        checkSignature("ctI010.xsd");
    }

    /**
     * Legacy test case: ctI010.v
     */
    @Test
    @Tag("positive")
    public void ctI010_document() throws Exception {
        validDocument("ctI010.xsd", "ctI010.xml", "cti010-ctI010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI010_validationCheck() throws Exception {
        validationCheck("ctI010.xsd", "ctI010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'extension' ,
     * derived complexType by extension
     */
    @Test
    @Tag("negative")
    public void ctI011() {
        assertCompilationFails("ctI011.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'restriction
     * extension' , derived complexType by extension
     */
    @Test
    @Tag("negative")
    public void ctI012() {
        assertCompilationFails("ctI012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute final = 'restriction
     * extension' , derived complexType by restriction
     */
    @Test
    @Tag("negative")
    public void ctI013() {
        assertCompilationFails("ctI013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '' , derived complexType
     * by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI014() throws Exception {
        checkSignature("ctI014.xsd");
    }

    /**
     * Legacy test case: ctI014.v
     */
    @Test
    @Tag("positive")
    public void ctI014_document() throws Exception {
        validDocument("ctI014.xsd", "ctI014.xml", "cti014-ctI014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI014_validationCheck() throws Exception {
        validationCheck("ctI014.xsd", "ctI014.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '' , derived complexType
     * by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI015() throws Exception {
        checkSignature("ctI015.xsd");
    }

    /**
     * Legacy test case: ctI015.v
     */
    @Test
    @Tag("positive")
    public void ctI015_document() throws Exception {
        validDocument("ctI015.xsd", "ctI015.xml", "cti015-ctI015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI015_validationCheck() throws Exception {
        validationCheck("ctI015.xsd", "ctI015.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '#all' , derived
     * complexType by restriction
     */
    @Test
    @Tag("negative")
    public void ctI016() {
        assertCompilationFails("ctI016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '#all' , derived
     * complexType by extension
     */
    @Test
    @Tag("negative")
    public void ctI017() {
        assertCompilationFails("ctI017.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '#all' and final='' ,
     * derived complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI018() throws Exception {
        checkSignature("ctI018.xsd");
    }

    /**
     * Legacy test case: ctI018.v
     */
    @Test
    @Tag("positive")
    public void ctI018_document() throws Exception {
        validDocument("ctI018.xsd", "ctI018.xml", "cti018-ctI018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI018_validationCheck() throws Exception {
        validationCheck("ctI018.xsd", "ctI018.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = '#all' and final='' ,
     * derived complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI019() throws Exception {
        checkSignature("ctI019.xsd");
    }

    /**
     * Legacy test case: ctI019.v
     */
    @Test
    @Tag("positive")
    public void ctI019_document() throws Exception {
        validDocument("ctI019.xsd", "ctI019.xml", "cti019-ctI019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI019_validationCheck() throws Exception {
        validationCheck("ctI019.xsd", "ctI019.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'restriction' , derived
     * complexType by restriction
     */
    @Test
    @Tag("negative")
    public void ctI020() {
        assertCompilationFails("ctI020.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'restriction' , derived
     * complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI021() throws Exception {
        checkSignature("ctI021.xsd");
    }

    /**
     * Legacy test case: ctI021.v
     */
    @Test
    @Tag("positive")
    public void ctI021_document() throws Exception {
        validDocument("ctI021.xsd", "ctI021.xml", "cti021-ctI021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI021_validationCheck() throws Exception {
        validationCheck("ctI021.xsd", "ctI021.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'restriction' and
     * final='extension' , derived complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI022() throws Exception {
        checkSignature("ctI022.xsd");
    }

    /**
     * Legacy test case: ctI022.v
     */
    @Test
    @Tag("positive")
    public void ctI022_document() throws Exception {
        validDocument("ctI022.xsd", "ctI022.xml", "cti022-ctI022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI022_validationCheck() throws Exception {
        validationCheck("ctI022.xsd", "ctI022.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'extension' , derived
     * complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI023() throws Exception {
        checkSignature("ctI023.xsd");
    }

    /**
     * Legacy test case: ctI023.v
     */
    @Test
    @Tag("positive")
    public void ctI023_document() throws Exception {
        validDocument("ctI023.xsd", "ctI023.xml", "cti023-ctI023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI023_validationCheck() throws Exception {
        validationCheck("ctI023.xsd", "ctI023.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'extension' , derived
     * complexType by extension
     */
    @Test
    @Tag("negative")
    public void ctI024() {
        assertCompilationFails("ctI024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'extension' and
     * final='restriction' , derived complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI025() throws Exception {
        checkSignature("ctI025.xsd");
    }

    /**
     * Legacy test case: ctI025.v
     */
    @Test
    @Tag("positive")
    public void ctI025_document() throws Exception {
        validDocument("ctI025.xsd", "ctI025.xml", "cti025-ctI025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI025_validationCheck() throws Exception {
        validationCheck("ctI025.xsd", "ctI025.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'restriction extension'
     * and final='restriction' , derived complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI026() throws Exception {
        checkSignature("ctI026.xsd");
    }

    /**
     * Legacy test case: ctI026.v
     */
    @Test
    @Tag("positive")
    public void ctI026_document() throws Exception {
        validDocument("ctI026.xsd", "ctI026.xml", "cti026-ctI026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI026_validationCheck() throws Exception {
        validationCheck("ctI026.xsd", "ctI026.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with finalDefault = 'restriction extension'
     * and final='extension' , derived complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI027() throws Exception {
        checkSignature("ctI027.xsd");
    }

    /**
     * Legacy test case: ctI027.v
     */
    @Test
    @Tag("positive")
    public void ctI027_document() throws Exception {
        validDocument("ctI027.xsd", "ctI027.xml", "cti027-ctI027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI027_validationCheck() throws Exception {
        validationCheck("ctI027.xsd", "ctI027.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = '' , use xsi:type
     * of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI028() throws Exception {
        checkSignature("ctI028.xsd");
    }

    /**
     * Legacy test case: ctI028.v
     */
    @Test
    @Tag("positive")
    public void ctI028_document() throws Exception {
        validDocument("ctI028.xsd", "ctI028.xml", "cti028-ctI028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI028_validationCheck() throws Exception {
        validationCheck("ctI028.xsd", "ctI028.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = '' , use xsi:type
     * of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI029() throws Exception {
        checkSignature("ctI029.xsd");
    }

    /**
     * Legacy test case: ctI029.v
     */
    @Test
    @Tag("positive")
    public void ctI029_document() throws Exception {
        validDocument("ctI029.xsd", "ctI029.xml", "cti029-ctI029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI029_validationCheck() throws Exception {
        validationCheck("ctI029.xsd", "ctI029.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = '#all' , use
     * xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI030() throws Exception {
        checkSignature("ctI030.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = '#all' , use
     * xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI031() throws Exception {
        checkSignature("ctI031.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = 'restriction' ,
     * use xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI032() throws Exception {
        checkSignature("ctI032.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = 'restriction' ,
     * use xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI033() throws Exception {
        checkSignature("ctI033.xsd");
    }

    /**
     * Legacy test case: ctI033.v
     */
    @Test
    @Tag("positive")
    public void ctI033_document() throws Exception {
        validDocument("ctI033.xsd", "ctI033.xml", "cti033-ctI033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI033_validationCheck() throws Exception {
        validationCheck("ctI033.xsd", "ctI033.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = 'extension' , use
     * xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI034() throws Exception {
        checkSignature("ctI034.xsd");
    }

    /**
     * Legacy test case: ctI034.v
     */
    @Test
    @Tag("positive")
    public void ctI034_document() throws Exception {
        validDocument("ctI034.xsd", "ctI034.xml", "cti034-ctI034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI034_validationCheck() throws Exception {
        validationCheck("ctI034.xsd", "ctI034.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute block = 'extension' , use
     * xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI035() throws Exception {
        checkSignature("ctI035.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '' , use xsi:type of
     * substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI036() throws Exception {
        checkSignature("ctI036.xsd");
    }

    /**
     * Legacy test case: ctI036.v
     */
    @Test
    @Tag("positive")
    public void ctI036_document() throws Exception {
        validDocument("ctI036.xsd", "ctI036.xml", "cti036-ctI036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI036_validationCheck() throws Exception {
        validationCheck("ctI036.xsd", "ctI036.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '' , use xsi:type of
     * substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI037() throws Exception {
        checkSignature("ctI037.xsd");
    }

    /**
     * Legacy test case: ctI037.v
     */
    @Test
    @Tag("positive")
    public void ctI037_document() throws Exception {
        validDocument("ctI037.xsd", "ctI037.xml", "cti037-ctI037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI037_validationCheck() throws Exception {
        validationCheck("ctI037.xsd", "ctI037.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '#all' , use xsi:type of
     * substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI038() throws Exception {
        checkSignature("ctI038.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '#all' , use xsi:type of
     * substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI039() throws Exception {
        checkSignature("ctI039.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '#all' and block='' , use
     * xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI040() throws Exception {
        checkSignature("ctI040.xsd");
    }

    /**
     * Legacy test case: ctI040.v
     */
    @Test
    @Tag("positive")
    public void ctI040_document() throws Exception {
        validDocument("ctI040.xsd", "ctI040.xml", "cti040-ctI040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI040_validationCheck() throws Exception {
        validationCheck("ctI040.xsd", "ctI040.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = '#all' and block='' , use
     * xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI041() throws Exception {
        checkSignature("ctI041.xsd");
    }

    /**
     * Legacy test case: ctI041.v
     */
    @Test
    @Tag("positive")
    public void ctI041_document() throws Exception {
        validDocument("ctI041.xsd", "ctI041.xml", "cti041-ctI041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI041_validationCheck() throws Exception {
        validationCheck("ctI041.xsd", "ctI041.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'restriction' , use
     * xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI042() throws Exception {
        checkSignature("ctI042.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'restriction' , use
     * xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI043() throws Exception {
        checkSignature("ctI043.xsd");
    }

    /**
     * Legacy test case: ctI043.v
     */
    @Test
    @Tag("positive")
    public void ctI043_document() throws Exception {
        validDocument("ctI043.xsd", "ctI043.xml", "cti043-ctI043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI043_validationCheck() throws Exception {
        validationCheck("ctI043.xsd", "ctI043.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'restriction' and
     * block='extension' , use xsi:type of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI044() throws Exception {
        checkSignature("ctI044.xsd");
    }

    /**
     * Legacy test case: ctI044.v
     */
    @Test
    @Tag("positive")
    public void ctI044_document() throws Exception {
        validDocument("ctI044.xsd", "ctI044.xml", "cti044-ctI044.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI044_validationCheck() throws Exception {
        validationCheck("ctI044.xsd", "ctI044.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'extension' , use xsi:type
     * of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI045() throws Exception {
        checkSignature("ctI045.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'extension' , use xsi:type
     * of substituted complexType by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI046() throws Exception {
        checkSignature("ctI046.xsd");
    }

    /**
     * Legacy test case: ctI046.v
     */
    @Test
    @Tag("positive")
    public void ctI046_document() throws Exception {
        validDocument("ctI046.xsd", "ctI046.xml", "cti046-ctI046.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI046_validationCheck() throws Exception {
        validationCheck("ctI046.xsd", "ctI046.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : schema with blockDefault = 'extension' and
     * block='restriction' , use xsi:type of substituted complexType by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI047() throws Exception {
        checkSignature("ctI047.xsd");
    }

    /**
     * Legacy test case: ctI047.v
     */
    @Test
    @Tag("positive")
    public void ctI047_document() throws Exception {
        validDocument("ctI047.xsd", "ctI047.xml", "cti047-ctI047.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI047_validationCheck() throws Exception {
        validationCheck("ctI047.xsd", "ctI047.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute abstract = 'true' ,
     * instance document element has type as complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI048() throws Exception {
        checkSignature("ctI048.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute abstract = 'true' ,
     * instance document element has xsi:type as complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI049() throws Exception {
        checkSignature("ctI049.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with attribute abstract = 'true' ,
     * derived complexType from abstract used by instance document element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctI050() throws Exception {
        checkSignature("ctI050.xsd");
    }

    /**
     * Legacy test case: ctI050.v
     */
    @Test
    @Tag("positive")
    public void ctI050_document() throws Exception {
        validDocument("ctI050.xsd", "ctI050.xml", "cti050-ctI050.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctI050_validationCheck() throws Exception {
        validationCheck("ctI050.xsd", "ctI050.xml");
    }
}
