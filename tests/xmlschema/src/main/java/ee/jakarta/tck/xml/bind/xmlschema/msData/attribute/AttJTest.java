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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attribute;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attribute/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AttJTest extends MultiSchemaTestSupport {

    public AttJTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, for att declared
     * under schema, complexType and attributeGroup, use = 'prohibited'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ001() throws Exception {
        checkSignature("attJ001.xsd");
    }

    /**
     * Legacy test case: attJ001.v
     */
    @Test
    @Tag("positive")
    public void attJ001_document() throws Exception {
        validDocument("attJ001.xsd", "attJ001.xml", "attj001-attJ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ001_validationCheck() throws Exception {
        validationCheck("attJ001.xsd", "attJ001.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc specify the attribute, attribute decl under
     * schema, use = 'prohibited'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ002() throws Exception {
        checkSignature("attJ002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc specify the attribute, attribute decl under
     * complex type, use = 'prohibited'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ003() throws Exception {
        checkSignature("attJ003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc does not specify the attribute, attribute decl
     * under attribute group, use = 'prohibited'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ004() throws Exception {
        checkSignature("attJ004.xsd");
    }

    /**
     * Legacy test case: attJ004.v
     */
    @Test
    @Tag("positive")
    public void attJ004_document() throws Exception {
        validDocument("attJ004.xsd", "attJ004.xml", "attj004-attJ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ004_validationCheck() throws Exception {
        validationCheck("attJ004.xsd", "attJ004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, use = 'optional'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ005() throws Exception {
        checkSignature("attJ005.xsd");
    }

    /**
     * Legacy test case: attJ005.v
     */
    @Test
    @Tag("positive")
    public void attJ005_document() throws Exception {
        validDocument("attJ005.xsd", "attJ005.xml", "attj005-attJ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ005_validationCheck() throws Exception {
        validationCheck("attJ005.xsd", "attJ005.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc specify the attribute, use = 'optional'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ006() throws Exception {
        checkSignature("attJ006.xsd");
    }

    /**
     * Legacy test case: attJ006.v
     */
    @Test
    @Tag("positive")
    public void attJ006_document() throws Exception {
        validDocument("attJ006.xsd", "attJ006.xml", "attj006-attJ006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ006_validationCheck() throws Exception {
        validationCheck("attJ006.xsd", "attJ006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc specify the attribute, for att declared under
     * complexType and attributeGroup, use = 'required'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ007() throws Exception {
        checkSignature("attJ007.xsd");
    }

    /**
     * Legacy test case: attJ007.v
     */
    @Test
    @Tag("positive")
    public void attJ007_document() throws Exception {
        validDocument("attJ007.xsd", "attJ007.xml", "attj007-attJ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ007_validationCheck() throws Exception {
        validationCheck("attJ007.xsd", "attJ007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, attribute decl under
     * schema use = 'required'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ008() throws Exception {
        checkSignature("attJ008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, attribute decl under
     * complexType, use = 'required'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ009() throws Exception {
        checkSignature("attJ009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, attribute decl under
     * attribute group use = 'required'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ010() throws Exception {
        checkSignature("attJ010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema, use = 'default'
     */
    @Test
    @Tag("negative")
    public void attJ011() {
        assertCompilationFails("attJ011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is schema, use = 'fixed'
     */
    @Test
    @Tag("negative")
    public void attJ012() {
        assertCompilationFails("attJ012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, use = 'default'
     */
    @Test
    @Tag("negative")
    public void attJ013() {
        assertCompilationFails("attJ013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, use = 'fixed'
     */
    @Test
    @Tag("negative")
    public void attJ014() {
        assertCompilationFails("attJ014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup, use = 'default'
     */
    @Test
    @Tag("negative")
    public void attJ015() {
        assertCompilationFails("attJ015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is attributeGroup, use = 'fixed'
     */
    @Test
    @Tag("negative")
    public void attJ016() {
        assertCompilationFails("attJ016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : xml doc do not specify the attribute, use = 'fixed,
     * value="123"'
     */
    @Test
    @Tag("negative")
    public void attJ017() {
        assertCompilationFails("attJ017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Basic attribute with parent schema, parent attributeGroup,
     * parent complexType (test most of the common type and ref)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attJ018() throws Exception {
        checkSignature("attJ018.xsd");
    }

    /**
     * Legacy test case: attJ018.v
     */
    @Test
    @Tag("positive")
    public void attJ018_document() throws Exception {
        validDocument("attJ018.xsd", "attJ018.xml", "attj018-attJ018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attJ018_validationCheck() throws Exception {
        validationCheck("attJ018.xsd", "attJ018.xml");
    }
}
