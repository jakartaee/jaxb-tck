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
public class CtDTest extends MultiSchemaTestSupport {

    public CtDTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and base =
     * 'xsd:string'
     */
    @Test
    @Tag("negative")
    public void ctD001() {
        assertCompilationFails("ctD001.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and base =
     * defined complex type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD002() throws Exception {
        checkSignature("ctD002.xsd");
    }

    /**
     * Legacy test case: ctD002.v
     */
    @Test
    @Tag("positive")
    public void ctD002_document() throws Exception {
        validDocument("ctD002.xsd", "ctD002.xml", "ctd002-ctD002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD002_validationCheck() throws Exception {
        validationCheck("ctD002.xsd", "ctD002.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and base =
     * 'xsd:something'
     */
    @Test
    @Tag("negative")
    public void ctD003() {
        assertCompilationFails("ctD003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and base =
     * 'xsd:anyType'
     */
    @Test
    @Tag("negative")
    public void ctD004() {
        assertCompilationFails("ctD004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and empty
     * content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD005() throws Exception {
        checkSignature("ctD005.xsd");
    }

    /**
     * Legacy test case: ctD005.v
     */
    @Test
    @Tag("positive")
    public void ctD005_document() throws Exception {
        validDocument("ctD005.xsd", "ctD005.xml", "ctd005-ctD005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD005_validationCheck() throws Exception {
        validationCheck("ctD005.xsd", "ctD005.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD006() throws Exception {
        checkSignature("ctD006.xsd");
    }

    /**
     * Legacy test case: ctD006.v
     */
    @Test
    @Tag("positive")
    public void ctD006_document() throws Exception {
        validDocument("ctD006.xsd", "ctD006.xml", "ctd006-ctD006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD006_validationCheck() throws Exception {
        validationCheck("ctD006.xsd", "ctD006.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two annotations
     */
    @Test
    @Tag("negative")
    public void ctD007() {
        assertCompilationFails("ctD007.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD008() throws Exception {
        checkSignature("ctD008.xsd");
    }

    /**
     * Legacy test case: ctD008.v
     */
    @Test
    @Tag("positive")
    public void ctD008_document() throws Exception {
        validDocument("ctD008.xsd", "ctD008.xml", "ctd008-ctD008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD008_validationCheck() throws Exception {
        validationCheck("ctD008.xsd", "ctD008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two simpleTypes
     */
    @Test
    @Tag("negative")
    public void ctD009() {
        assertCompilationFails("ctD009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * annotation then simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD010() throws Exception {
        checkSignature("ctD010.xsd");
    }

    /**
     * Legacy test case: ctD010.v
     */
    @Test
    @Tag("positive")
    public void ctD010_document() throws Exception {
        validDocument("ctD010.xsd", "ctD010.xml", "ctd010-ctD010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD010_validationCheck() throws Exception {
        validationCheck("ctD010.xsd", "ctD010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * simpleType then annotation
     */
    @Test
    @Tag("negative")
    public void ctD011() {
        assertCompilationFails("ctD011.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * simpleType then facet
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD012() throws Exception {
        checkSignature("ctD012.xsd");
    }

    /**
     * Legacy test case: ctD012.v
     */
    @Test
    @Tag("positive")
    public void ctD012_document() throws Exception {
        validDocument("ctD012.xsd", "ctD012.xml", "ctd012-ctD012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD012_validationCheck() throws Exception {
        validationCheck("ctD012.xsd", "ctD012.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * duration
     */
    @Test
    @Tag("negative")
    public void ctD013() {
        assertCompilationFails("ctD013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * encoding
     */
    @Test
    @Tag("negative")
    public void ctD014() {
        assertCompilationFails("ctD014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * enumeration
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD015() throws Exception {
        checkSignature("ctD015.xsd");
    }

    /**
     * Legacy test case: ctD015.v
     */
    @Test
    @Tag("positive")
    public void ctD015_document() throws Exception {
        validDocument("ctD015.xsd", "ctD015.xml", "ctd015-ctD015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD015_validationCheck() throws Exception {
        validationCheck("ctD015.xsd", "ctD015.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * length
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD016() throws Exception {
        checkSignature("ctD016.xsd");
    }

    /**
     * Legacy test case: ctD016.v
     */
    @Test
    @Tag("positive")
    public void ctD016_document() throws Exception {
        validDocument("ctD016.xsd", "ctD016.xml", "ctd016-ctD016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD016_validationCheck() throws Exception {
        validationCheck("ctD016.xsd", "ctD016.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * maxExclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD017() throws Exception {
        checkSignature("ctD017.xsd");
    }

    /**
     * Legacy test case: ctD017.v
     */
    @Test
    @Tag("positive")
    public void ctD017_document() throws Exception {
        validDocument("ctD017.xsd", "ctD017.xml", "ctd017-ctD017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD017_validationCheck() throws Exception {
        validationCheck("ctD017.xsd", "ctD017.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * maxInclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD018() throws Exception {
        checkSignature("ctD018.xsd");
    }

    /**
     * Legacy test case: ctD018.v
     */
    @Test
    @Tag("positive")
    public void ctD018_document() throws Exception {
        validDocument("ctD018.xsd", "ctD018.xml", "ctd018-ctD018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD018_validationCheck() throws Exception {
        validationCheck("ctD018.xsd", "ctD018.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * maxLength
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD019() throws Exception {
        checkSignature("ctD019.xsd");
    }

    /**
     * Legacy test case: ctD019.v
     */
    @Test
    @Tag("positive")
    public void ctD019_document() throws Exception {
        validDocument("ctD019.xsd", "ctD019.xml", "ctd019-ctD019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD019_validationCheck() throws Exception {
        validationCheck("ctD019.xsd", "ctD019.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * minExclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD020() throws Exception {
        checkSignature("ctD020.xsd");
    }

    /**
     * Legacy test case: ctD020.v
     */
    @Test
    @Tag("positive")
    public void ctD020_document() throws Exception {
        validDocument("ctD020.xsd", "ctD020.xml", "ctd020-ctD020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD020_validationCheck() throws Exception {
        validationCheck("ctD020.xsd", "ctD020.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * minInclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD021() throws Exception {
        checkSignature("ctD021.xsd");
    }

    /**
     * Legacy test case: ctD021.v
     */
    @Test
    @Tag("positive")
    public void ctD021_document() throws Exception {
        validDocument("ctD021.xsd", "ctD021.xml", "ctd021-ctD021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD021_validationCheck() throws Exception {
        validationCheck("ctD021.xsd", "ctD021.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * minLength
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD022() throws Exception {
        checkSignature("ctD022.xsd");
    }

    /**
     * Legacy test case: ctD022.v
     */
    @Test
    @Tag("positive")
    public void ctD022_document() throws Exception {
        validDocument("ctD022.xsd", "ctD022.xml", "ctd022-ctD022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD022_validationCheck() throws Exception {
        validationCheck("ctD022.xsd", "ctD022.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * pattern
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD023() throws Exception {
        checkSignature("ctD023.xsd");
    }

    /**
     * Legacy test case: ctD023.v
     */
    @Test
    @Tag("positive")
    public void ctD023_document() throws Exception {
        validDocument("ctD023.xsd", "ctD023.xml", "ctd023-ctD023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD023_validationCheck() throws Exception {
        validationCheck("ctD023.xsd", "ctD023.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * period
     */
    @Test
    @Tag("negative")
    public void ctD024() {
        assertCompilationFails("ctD024.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * totalDigits
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD025() throws Exception {
        checkSignature("ctD025.xsd");
    }

    /**
     * Legacy test case: ctD025.v
     */
    @Test
    @Tag("positive")
    public void ctD025_document() throws Exception {
        validDocument("ctD025.xsd", "ctD025.xml", "ctd025-ctD025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD025_validationCheck() throws Exception {
        validationCheck("ctD025.xsd", "ctD025.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * fractionDigits
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD026() throws Exception {
        checkSignature("ctD026.xsd");
    }

    /**
     * Legacy test case: ctD026.v
     */
    @Test
    @Tag("positive")
    public void ctD026_document() throws Exception {
        validDocument("ctD026.xsd", "ctD026.xml", "ctd026-ctD026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD026_validationCheck() throws Exception {
        validationCheck("ctD026.xsd", "ctD026.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * whiteSpace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD027() throws Exception {
        checkSignature("ctD027.xsd");
    }

    /**
     * Legacy test case: ctD027.v
     */
    @Test
    @Tag("positive")
    public void ctD027_document() throws Exception {
        validDocument("ctD027.xsd", "ctD027.xml", "ctd027-ctD027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD027_validationCheck() throws Exception {
        validationCheck("ctD027.xsd", "ctD027.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two facets
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD028() throws Exception {
        checkSignature("ctD028.xsd");
    }

    /**
     * Legacy test case: ctD028.v
     */
    @Test
    @Tag("positive")
    public void ctD028_document() throws Exception {
        validDocument("ctD028.xsd", "ctD028.xml", "ctd028-ctD028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD028_validationCheck() throws Exception {
        validationCheck("ctD028.xsd", "ctD028.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD029() throws Exception {
        checkSignature("ctD029.xsd");
    }

    /**
     * Legacy test case: ctD029.v
     */
    @Test
    @Tag("positive")
    public void ctD029_document() throws Exception {
        validDocument("ctD029.xsd", "ctD029.xml", "ctd029-ctD029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD029_validationCheck() throws Exception {
        validationCheck("ctD029.xsd", "ctD029.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD030() throws Exception {
        checkSignature("ctD030.xsd");
    }

    /**
     * Legacy test case: ctD030.v
     */
    @Test
    @Tag("positive")
    public void ctD030_document() throws Exception {
        validDocument("ctD030.xsd", "ctD030.xml", "ctd030-ctD030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD030_validationCheck() throws Exception {
        validationCheck("ctD030.xsd", "ctD030.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD031() throws Exception {
        checkSignature("ctD031.xsd");
    }

    /**
     * Legacy test case: ctD031.v
     */
    @Test
    @Tag("positive")
    public void ctD031_document() throws Exception {
        validDocument("ctD031.xsd", "ctD031.xml", "ctd031-ctD031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD031_validationCheck() throws Exception {
        validationCheck("ctD031.xsd", "ctD031.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD032() throws Exception {
        checkSignature("ctD032.xsd");
    }

    /**
     * Legacy test case: ctD032.v
     */
    @Test
    @Tag("positive")
    public void ctD032_document() throws Exception {
        validDocument("ctD032.xsd", "ctD032.xml", "ctd032-ctD032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD032_validationCheck() throws Exception {
        validationCheck("ctD032.xsd", "ctD032.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD033() throws Exception {
        checkSignature("ctD033.xsd");
    }

    /**
     * Legacy test case: ctD033.v
     */
    @Test
    @Tag("positive")
    public void ctD033_document() throws Exception {
        validDocument("ctD033.xsd", "ctD033.xml", "ctd033-ctD033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD033_validationCheck() throws Exception {
        validationCheck("ctD033.xsd", "ctD033.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctD034() {
        assertCompilationFails("ctD034.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction with
     * base='xsd:string' and content of length=5 and attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctD035() throws Exception {
        checkSignature("ctD035.xsd");
    }

    /**
     * Legacy test case: ctD035.v
     */
    @Test
    @Tag("positive")
    public void ctD035_document() throws Exception {
        validDocument("ctD035.xsd", "ctD035.xml", "ctd035-ctD035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctD035_validationCheck() throws Exception {
        validationCheck("ctD035.xsd", "ctD035.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * group
     */
    @Test
    @Tag("negative")
    public void ctD036() {
        assertCompilationFails("ctD036.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * all
     */
    @Test
    @Tag("negative")
    public void ctD037() {
        assertCompilationFails("ctD037.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * choice
     */
    @Test
    @Tag("negative")
    public void ctD038() {
        assertCompilationFails("ctD038.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * sequence
     */
    @Test
    @Tag("negative")
    public void ctD039() {
        assertCompilationFails("ctD039.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * attribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctD040() {
        assertCompilationFails("ctD040.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * attribute then simpleType
     */
    @Test
    @Tag("negative")
    public void ctD041() {
        assertCompilationFails("ctD041.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * attribute then facet
     */
    @Test
    @Tag("negative")
    public void ctD042() {
        assertCompilationFails("ctD042.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of restriction and content of
     * anyAttribute then attribute
     */
    @Test
    @Tag("negative")
    public void ctD043() {
        assertCompilationFails("ctD043.xsd");
    }
}
