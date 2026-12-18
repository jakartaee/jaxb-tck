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
public class CtFTest extends MultiSchemaTestSupport {

    public CtFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : comlexContent with optional attribute id = 'foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF001() throws Exception {
        checkSignature("ctF001.xsd");
    }

    /**
     * Legacy test case: ctF001.v
     */
    @Test
    @Tag("positive")
    public void ctF001_document() throws Exception {
        validDocument("ctF001.xsd", "ctF001.xml", "ctf001-ctF001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF001_validationCheck() throws Exception {
        validationCheck("ctF001.xsd", "ctF001.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : comlexContent with optional attribute id = 'foo123' ,
     * another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void ctF002() {
        assertCompilationFails("ctF002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : comlexContent with optional attribute id = 'foo123' ,
     * an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF003() throws Exception {
        checkSignature("ctF003.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : comlexContent with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void ctF004() {
        assertCompilationFails("ctF004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : comlexContent with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void ctF005() {
        assertCompilationFails("ctF005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed = 'true'
     * and content of restriction then content of sequence with elements
     */
    @Test
    @Tag("negative")
    public void ctF006() {
        assertCompilationFails("ctF006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed =
     * 'false' and content of restriction then content of sequence with elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF007() throws Exception {
        checkSignature("ctF007.xsd");
    }

    /**
     * Legacy test case: ctF007.v
     */
    @Test
    @Tag("positive")
    public void ctF007_document() throws Exception {
        validDocument("ctF007.xsd", "ctF007.xml", "ctf007-ctF007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF007_validationCheck() throws Exception {
        validationCheck("ctF007.xsd", "ctF007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed = 'true'
     * and content of extension
     */
    @Test
    @Tag("negative")
    public void ctF008() {
        assertCompilationFails("ctF008.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed = 'true'
     * and content of extension then content of sequence with elements
     */
    @Test
    @Tag("negative")
    public void ctF009() {
        assertCompilationFails("ctF009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed =
     * 'false' and content of extension then empty content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF010() throws Exception {
        checkSignature("ctF010.xsd");
    }

    /**
     * Legacy test case: ctF010.v
     */
    @Test
    @Tag("positive")
    public void ctF010_document() throws Exception {
        validDocument("ctF010.xsd", "ctF010.xml", "ctf010-ctF010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF010_validationCheck() throws Exception {
        validationCheck("ctF010.xsd", "ctF010.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with optional attribute mixed =
     * 'false' and content of extension then content of sequence with elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF011() throws Exception {
        checkSignature("ctF011.xsd");
    }

    /**
     * Legacy test case: ctF011.v
     */
    @Test
    @Tag("positive")
    public void ctF011_document() throws Exception {
        validDocument("ctF011.xsd", "ctF011.xml", "ctf011-ctF011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF011_validationCheck() throws Exception {
        validationCheck("ctF011.xsd", "ctF011.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent with no content
     */
    @Test
    @Tag("negative")
    public void ctF012() {
        assertCompilationFails("ctF012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent and content of annotation and
     * restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF013() throws Exception {
        checkSignature("ctF013.xsd");
    }

    /**
     * Legacy test case: ctF013.v
     */
    @Test
    @Tag("positive")
    public void ctF013_document() throws Exception {
        validDocument("ctF013.xsd", "ctF013.xml", "ctf013-ctF013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF013_validationCheck() throws Exception {
        validationCheck("ctF013.xsd", "ctF013.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent and content of extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctF014() throws Exception {
        checkSignature("ctF014.xsd");
    }

    /**
     * Legacy test case: ctF014.v
     */
    @Test
    @Tag("positive")
    public void ctF014_document() throws Exception {
        validDocument("ctF014.xsd", "ctF014.xml", "ctf014-ctF014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctF014_validationCheck() throws Exception {
        validationCheck("ctF014.xsd", "ctF014.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent and content of annotation
     */
    @Test
    @Tag("negative")
    public void ctF015() {
        assertCompilationFails("ctF015.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent and content of extension and
     * annotation
     */
    @Test
    @Tag("negative")
    public void ctF016() {
        assertCompilationFails("ctF016.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : complexContent and content of restriction and
     * annotation
     */
    @Test
    @Tag("negative")
    public void ctF017() {
        assertCompilationFails("ctF017.xsd");
    }
}
