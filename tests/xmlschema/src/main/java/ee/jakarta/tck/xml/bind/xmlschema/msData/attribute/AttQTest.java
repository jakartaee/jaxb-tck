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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attribute/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AttQTest extends MultiSchemaTestSupport {

    public AttQTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, Attr Decl before simpleContent
     */
    @Test
    @Tag("negative")
    public void attQ001() {
        assertCompilationFails("attQ001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, Attr Decl before complexContent
     */
    @Test
    @Tag("negative")
    public void attQ002() {
        assertCompilationFails("attQ002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : parent is complexType, Attr Decl, followed by Attr Group,
     * follow by Attr
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attQ003() throws Exception {
        checkSignature("attQ003.xsd");
    }

    /**
     * Legacy test case: attQ003.v
     */
    @Test
    @Tag("positive")
    public void attQ003_document() throws Exception {
        validDocument("attQ003.xsd", "attQ003.xml", "attq003-attQ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attQ003_validationCheck() throws Exception {
        validationCheck("attQ003.xsd", "attQ003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attr Decl before annotation
     */
    @Test
    @Tag("negative")
    public void attQ004() {
        assertCompilationFails("attQ004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Parent is schema, and name is absent
     */
    @Test
    @Tag("negative")
    public void attQ005() {
        assertCompilationFails("attQ005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute decl with child of node other than
     * notation and simpleType, child=complexType
     */
    @Test
    @Tag("negative")
    public void attQ006() {
        assertCompilationFails("attQ006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one follow the
     * other in global
     */
    @Test
    @Tag("negative")
    public void attQ007() {
        assertCompilationFails("attQ007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one inside
     * attribute Group and other is a reference to global attribute
     */
    @Test
    @Tag("negative")
    public void attQ008() {
        assertCompilationFails("attQ008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one from local one
     * from referenced attribute Group
     */
    @Test
    @Tag("negative")
    public void attQ009() {
        assertCompilationFails("attQ009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one from global,
     * one from from imported XSD with different namespace
     */
    @Test
    @Tag("positive")
    public void attQ010() {
        assertCompiles("attQ010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one from global,
     * one from from redefine XSD with same namespace
     */
    @Test
    @Tag("negative")
    public void attQ011() {
        assertCompilationFails("attQ011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, one from global,
     * one from included XSD
     */
    @Test
    @Tag("negative")
    public void attQ012() {
        assertCompilationFails("attQ012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with the same name, reference from
     * different attributeGroup
     */
    @Test
    @Tag("negative")
    public void attQ013() {
        assertCompilationFails("attQ013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute decl under extension element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attQ014() throws Exception {
        checkSignature("attQ014.xsd");
    }

    /**
     * Legacy test case: attQ014.v
     */
    @Test
    @Tag("positive")
    public void attQ014_document() throws Exception {
        validDocument("attQ014.xsd", "attQ014.xml", "attq014-attQ014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attQ014_validationCheck() throws Exception {
        validationCheck("attQ014.xsd", "attQ014.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with same id, one under attribute group
     * and, one in element.
     */
    @Test
    @Tag("negative")
    public void attQ015() {
        assertCompilationFails("attQ015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with same id, one under attribute group
     * and, one from imported xsd
     */
    @Test
    @Tag("negative")
    public void attQ016() {
        assertCompilationFails("attQ016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with same id, one in complex type and,
     * one redefine
     */
    @Test
    @Tag("negative")
    public void attQ017() {
        assertCompilationFails("attQ017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute decl with same id, one in element and one
     * from included
     */
    @Test
    @Tag("negative")
    public void attQ018() {
        assertCompilationFails("attQ018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : two attribute, same loca name, from different namespace on
     * same element
     */
    @Test
    @Tag("positive")
    public void attQ019() {
        assertCompiles("attQ019.xsd");
    }

    /**
     * Legacy test case: attQ019.v
     */
    @Test
    @Tag("positive")
    public void attQ019_document() throws Exception {
        validDocument("attQ019.xsd", "attQ019.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attQ019_validationCheck() throws Exception {
        validationCheck(List.of("attQ019.xsd"), "attQ019.xml", "attQ019.xsd", "attQ019.imp");
    }
}
