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
public class ComplexTypeOtherTest extends MultiSchemaTestSupport {

    public ComplexTypeOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with optional attribute id = 'foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC001() throws Exception {
        checkSignature("ctC001.xsd");
    }

    /**
     * Legacy test case: ctC001.v
     */
    @Test
    @Tag("positive")
    public void ctC001_document() throws Exception {
        validDocument("ctC001.xsd", "ctC001.xml", "ctc001-ctC001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctC001_validationCheck() throws Exception {
        validationCheck("ctC001.xsd", "ctC001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with optional attribute id = 'foo123' ,
     * another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void ctC002() {
        assertCompilationFails("ctC002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with optional attribute id = 'foo123' ,
     * an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC003() throws Exception {
        checkSignature("ctC003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void ctC004() {
        assertCompilationFails("ctC004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void ctC005() {
        assertCompilationFails("ctC005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : attribute with non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC006() throws Exception {
        checkSignature("ctC006.xsd");
    }

    /**
     * Legacy test case: ctC006.v
     */
    @Test
    @Tag("positive")
    public void ctC006_document() throws Exception {
        validDocument("ctC006.xsd", "ctC006.xml", "ctc006-ctC006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctC006_validationCheck() throws Exception {
        validationCheck("ctC006.xsd", "ctC006.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of annotation and
     * restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC007() throws Exception {
        checkSignature("ctC007.xsd");
    }

    /**
     * Legacy test case: ctC007.v
     */
    @Test
    @Tag("positive")
    public void ctC007_document() throws Exception {
        validDocument("ctC007.xsd", "ctC007.xml", "ctc007-ctC007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctC007_validationCheck() throws Exception {
        validationCheck("ctC007.xsd", "ctC007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC008() throws Exception {
        checkSignature("ctC008.xsd");
    }

    /**
     * Legacy test case: ctC008.v
     */
    @Test
    @Tag("positive")
    public void ctC008_document() throws Exception {
        validDocument("ctC008.xsd", "ctC008.xml", "ctc008-ctC008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctC008_validationCheck() throws Exception {
        validationCheck("ctC008.xsd", "ctC008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of annotation
     */
    @Test
    @Tag("negative")
    public void ctC009() {
        assertCompilationFails("ctC009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of extension and annotation
     */
    @Test
    @Tag("negative")
    public void ctC010() {
        assertCompilationFails("ctC010.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of restriction and
     * annotation
     */
    @Test
    @Tag("negative")
    public void ctC011() {
        assertCompilationFails("ctC011.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent and content of annotation and extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctC012() throws Exception {
        checkSignature("ctC012.xsd");
    }

    /**
     * Legacy test case: ctC012.v
     */
    @Test
    @Tag("positive")
    public void ctC012_document() throws Exception {
        validDocument("ctC012.xsd", "ctC012.xml", "ctc012-ctC012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctC012_validationCheck() throws Exception {
        validationCheck("ctC012.xsd", "ctC012.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with base = a complexType definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctJ001() throws Exception {
        checkSignature("ctJ001.xsd");
    }

    /**
     * Legacy test case: ctJ001.v
     */
    @Test
    @Tag("positive")
    public void ctJ001_document() throws Exception {
        validDocument("ctJ001.xsd", "ctJ001.xml", "ctj001-ctJ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctJ001_validationCheck() throws Exception {
        validationCheck("ctJ001.xsd", "ctJ001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with base = a simpleType definition
     */
    @Test
    @Tag("negative")
    public void ctJ002() {
        assertCompilationFails("ctJ002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with base = internal type
     */
    @Test
    @Tag("negative")
    public void ctJ003() {
        assertCompilationFails("ctJ003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with base = a complexType definition
     * whose parent base is a simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctK001() throws Exception {
        checkSignature("ctK001.xsd");
    }

    /**
     * Legacy test case: ctK001.v
     */
    @Test
    @Tag("positive")
    public void ctK001_document() throws Exception {
        validDocument("ctK001.xsd", "ctK001.xml", "ctk001-ctK001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctK001_validationCheck() throws Exception {
        validationCheck("ctK001.xsd", "ctK001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent with base = a complexType definition
     * whose parent base is a complexType
     */
    @Test
    @Tag("negative")
    public void ctK002() {
        assertCompilationFails("ctK002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with base type a simpleType. derivation =
     * restriction
     */
    @Test
    @Tag("negative")
    public void ctM001() {
        assertCompilationFails("ctM001.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexType with base type a simpleType. derivation =
     * extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctM002() throws Exception {
        checkSignature("ctM002.xsd");
    }

    /**
     * Legacy test case: ctM002.v
     */
    @Test
    @Tag("positive")
    public void ctM002_document() throws Exception {
        validDocument("ctM002.xsd", "ctM002.xml", "ctm002-ctM002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctM002_validationCheck() throws Exception {
        validationCheck("ctM002.xsd", "ctM002.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : two attribute use pairs have same name and target
     * namespace
     */
    @Test
    @Tag("negative")
    public void ctM003() {
        assertCompilationFails("ctM003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : two attributes with different names both have types
     * derived from ID
     */
    @Test
    @Tag("negative")
    public void ctM004() {
        assertCompilationFails("ctM004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=extension. final of base type not
     * extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctN001() throws Exception {
        checkSignature("ctN001.xsd");
    }

    /**
     * Legacy test case: ctN001.v
     */
    @Test
    @Tag("positive")
    public void ctN001_document() throws Exception {
        validDocument("ctN001.xsd", "ctN001.xml", "ctn001-ctN001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctN001_validationCheck() throws Exception {
        validationCheck("ctN001.xsd", "ctN001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=extension. final of base type is extension
     */
    @Test
    @Tag("negative")
    public void ctN002() {
        assertCompilationFails("ctN002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=extension. Attribute wildcard ##local in
     * base type. Derived type has wildcard with ##any namespace constraint.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctN003() throws Exception {
        checkSignature("ctN003.xsd");
    }

    /**
     * Legacy test case: ctN003.v
     */
    @Test
    @Tag("positive")
    public void ctN003_document() throws Exception {
        validDocument("ctN003.xsd", "ctN003.xml", "ctn003-ctN003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctN003_validationCheck() throws Exception {
        validationCheck("ctN003.xsd", "ctN003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=extension. Attribute wildcard ##any in
     * base type. Derived type has wildcard with ##local namespace constraint.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctN004() throws Exception {
        checkSignature("ctN004.xsd");
    }

    /**
     * Legacy test case: ctN004.v
     */
    @Test
    @Tag("positive")
    public void ctN004_document() throws Exception {
        validDocument("ctN004.xsd", "ctN004.xml", "ctn004-ctN004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctN004_validationCheck() throws Exception {
        validationCheck("ctN004.xsd", "ctN004.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. final base type not
     * restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctO001() throws Exception {
        checkSignature("ctO001.xsd");
    }

    /**
     * Legacy test case: ctO001.v
     */
    @Test
    @Tag("positive")
    public void ctO001_document() throws Exception {
        validDocument("ctO001.xsd", "ctO001.xml", "cto001-ctO001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctO001_validationCheck() throws Exception {
        validationCheck("ctO001.xsd", "ctO001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. final base type is
     * restriction
     */
    @Test
    @Tag("negative")
    public void ctO002() {
        assertCompilationFails("ctO002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. Attribute wildcard in base
     * type. Derived type has attribute that is valid with respect to wildcard
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctO003() throws Exception {
        checkSignature("ctO003.xsd");
    }

    /**
     * Legacy test case: ctO003.v
     */
    @Test
    @Tag("positive")
    public void ctO003_document() throws Exception {
        validDocument("ctO003.xsd", "ctO003.xml", "cto003-ctO003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctO003_validationCheck() throws Exception {
        validationCheck("ctO003.xsd", "ctO003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. Attribute wildcard in base
     * type. Derived type has attribute that is not valid with respect to wildcard
     */
    @Test
    @Tag("negative")
    public void ctO004() {
        assertCompilationFails("ctO004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. Derived type has Attribute
     * Wildcard. Base type does not have attribute wildcard
     */
    @Test
    @Tag("negative")
    public void ctO005() {
        assertCompilationFails("ctO005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. Derived type has Attribute
     * Wildcard. Derived wildcard namespace constraint is a subset of base
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctO006() throws Exception {
        checkSignature("ctO006.xsd");
    }

    /**
     * Legacy test case: ctO006.v
     */
    @Test
    @Tag("positive")
    public void ctO006_document() throws Exception {
        validDocument("ctO006.xsd", "ctO006.xml", "cto006-ctO006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctO006_validationCheck() throws Exception {
        validationCheck(List.of("ctO006.xsd"), "ctO006.xml", "ctO006.xsd", "ctO006.imp");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : derivation=restriction. Derived type has Attribute
     * Wildcard. Derived wildcard namespace constraint is not a subset of base
     */
    @Test
    @Tag("negative")
    public void ctO007() {
        assertCompilationFails("ctO007.xsd");
    }
}
