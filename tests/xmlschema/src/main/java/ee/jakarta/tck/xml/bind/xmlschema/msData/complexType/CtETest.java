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
public class CtETest extends MultiSchemaTestSupport {

    public CtETest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension and
     * base='xsd:string'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE001() throws Exception {
        checkSignature("ctE001.xsd");
    }

    /**
     * Legacy test case: ctE001.v
     */
    @Test
    @Tag("positive")
    public void ctE001_document() throws Exception {
        validDocument("ctE001.xsd", "ctE001.xml", "cte001-ctE001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE001_validationCheck() throws Exception {
        validationCheck("ctE001.xsd", "ctE001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension and base =
     * defined complex type whose base is simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE002() throws Exception {
        checkSignature("ctE002.xsd");
    }

    /**
     * Legacy test case: ctE002.v
     */
    @Test
    @Tag("positive")
    public void ctE002_document() throws Exception {
        validDocument("ctE002.xsd", "ctE002.xml", "cte002-ctE002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE002_validationCheck() throws Exception {
        validationCheck("ctE002.xsd", "ctE002.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension and base =
     * defined complex type whose base is complexType
     */
    @Test
    @Tag("negative")
    public void ctE003() {
        assertCompilationFails("ctE003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension and base =
     * 'xsd:anyType'
     */
    @Test
    @Tag("negative")
    public void ctE004() {
        assertCompilationFails("ctE004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of length=5
     */
    @Test
    @Tag("negative")
    public void ctE005() {
        assertCompilationFails("ctE005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE006() throws Exception {
        checkSignature("ctE006.xsd");
    }

    /**
     * Legacy test case: ctE006.v
     */
    @Test
    @Tag("positive")
    public void ctE006_document() throws Exception {
        validDocument("ctE006.xsd", "ctE006.xml", "cte006-ctE006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE006_validationCheck() throws Exception {
        validationCheck("ctE006.xsd", "ctE006.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE007() throws Exception {
        checkSignature("ctE007.xsd");
    }

    /**
     * Legacy test case: ctE007.v
     */
    @Test
    @Tag("positive")
    public void ctE007_document() throws Exception {
        validDocument("ctE007.xsd", "ctE007.xml", "cte007-ctE007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE007_validationCheck() throws Exception {
        validationCheck("ctE007.xsd", "ctE007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE008() throws Exception {
        checkSignature("ctE008.xsd");
    }

    /**
     * Legacy test case: ctE008.v
     */
    @Test
    @Tag("positive")
    public void ctE008_document() throws Exception {
        validDocument("ctE008.xsd", "ctE008.xml", "cte008-ctE008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE008_validationCheck() throws Exception {
        validationCheck("ctE008.xsd", "ctE008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of two annotations
     */
    @Test
    @Tag("negative")
    public void ctE009() {
        assertCompilationFails("ctE009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE010() throws Exception {
        checkSignature("ctE010.xsd");
    }

    /**
     * Legacy test case: ctE010.v
     */
    @Test
    @Tag("positive")
    public void ctE010_document() throws Exception {
        validDocument("ctE010.xsd", "ctE010.xml", "cte010-ctE010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE010_validationCheck() throws Exception {
        validationCheck("ctE010.xsd", "ctE010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of group
     */
    @Test
    @Tag("negative")
    public void ctE011() {
        assertCompilationFails("ctE011.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of all
     */
    @Test
    @Tag("negative")
    public void ctE012() {
        assertCompilationFails("ctE012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of choice
     */
    @Test
    @Tag("negative")
    public void ctE013() {
        assertCompilationFails("ctE013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of sequence
     */
    @Test
    @Tag("negative")
    public void ctE014() {
        assertCompilationFails("ctE014.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of attribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctE015() {
        assertCompilationFails("ctE015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of anyAttribute then attribute
     */
    @Test
    @Tag("negative")
    public void ctE016() {
        assertCompilationFails("ctE016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent, content of extension with
     * base='xsd:string' and content of annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE017() throws Exception {
        checkSignature("ctE017.xsd");
    }

    /**
     * Legacy test case: ctE017.v
     */
    @Test
    @Tag("positive")
    public void ctE017_document() throws Exception {
        validDocument("ctE017.xsd", "ctE017.xml", "cte017-ctE017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE017_validationCheck() throws Exception {
        validationCheck("ctE017.xsd", "ctE017.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Chameleon case for simpleContent extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE018() throws Exception {
        checkSignature("ctE018_a.xsd");
    }

    /**
     * Legacy test case: ctE018.v
     */
    @Test
    @Tag("positive")
    public void ctE018_document() throws Exception {
        validDocument("ctE018_a.xsd", "ctE018.xml", "cte018-ctE018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE018_validationCheck() throws Exception {
        validationCheck(List.of("ctE018_a.xsd"), "ctE018.xml", "ctE018_a.xsd", "ctE018_b.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Chameleon case for simpleContent restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctE019() throws Exception {
        checkSignature("ctE019_a.xsd");
    }

    /**
     * Legacy test case: ctE019.v
     */
    @Test
    @Tag("positive")
    public void ctE019_document() throws Exception {
        validDocument("ctE019_a.xsd", "ctE019.xml", "cte019-ctE019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctE019_validationCheck() throws Exception {
        validationCheck(List.of("ctE019_a.xsd"), "ctE019.xml", "ctE019_a.xsd", "ctE019_b.xsd");
    }
}
