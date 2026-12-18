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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attributeGroup;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attributeGroup/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Group_Definitions">cAttribute_Group_Definitions</a>
 */
public class AttributeGroupOtherTest extends MultiSchemaTestSupport {

    public AttributeGroupOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attributegroup");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration with optional attribute
     * id='0'
     */
    @Test
    @Tag("negative")
    public void attgA002() {
        assertCompilationFails("attgA002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration with optional attribute
     * id=''
     */
    @Test
    @Tag("negative")
    public void attgA003() {
        assertCompilationFails("attgA003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration with attribute id=':a'
     */
    @Test
    @Tag("negative")
    public void attgA004() {
        assertCompilationFails("attgA004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroups: 2 global attributeGroups with same ID
     */
    @Test
    @Tag("negative")
    public void attgA005() {
        assertCompilationFails("attgA005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroups: 2 attributeGroups, one is global and
     * one is from 'redefine', with same ID
     */
    @Test
    @Tag("negative")
    public void attgA006() {
        assertCompilationFails("attgA006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroups: 2 attributeGroup, one is from
     * complexType and one is inside another attributeGroup of some extension, with same ID
     */
    @Test
    @Tag("negative")
    public void attgA007() {
        assertCompilationFails("attgA007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroups: redefine an attributeGroup and give it
     * an existing ID
     */
    @Test
    @Tag("negative")
    public void attgA009() {
        assertCompilationFails("attgA009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: cannot have name attribute
     * if not global, parent is attributeGroup, name='a'
     */
    @Test
    @Tag("negative")
    public void attgB002() {
        assertCompilationFails("attgB002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: cannot have name attribute
     * if not global, parent is complexType, name='a'
     */
    @Test
    @Tag("negative")
    public void attgB003() {
        assertCompilationFails("attgB003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: cannot have name attribute
     * if not global, parent is extension, name='a'
     */
    @Test
    @Tag("negative")
    public void attgB004() {
        assertCompilationFails("attgB004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration with attribute name='0'
     */
    @Test
    @Tag("negative")
    public void attgB006() {
        assertCompilationFails("attgB006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration with attribute name=''
     */
    @Test
    @Tag("negative")
    public void attgB007() {
        assertCompilationFails("attgB007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: 2 global attributeGroups
     * with same name
     */
    @Test
    @Tag("negative")
    public void attgB010() {
        assertCompilationFails("attgB010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: 2 attributeGroups with same
     * name both of them from different redefine, with same namespac.
     */
    @Test
    @Tag("negative")
    public void attgB011() {
        assertCompilationFails("attgB011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: 2 imported attributeGroups
     * with same name and same targetNamespace
     */
    @Test
    @Tag("negative")
    public void attgB013() {
        assertCompilationFails("attgB013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: 2 imported attributeGroups
     * with same name but different targetNamespace
     */
    @Test
    @Tag("positive")
    public void attgB014() {
        assertCompiles("attgB014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Test attributeGroup declaration: 2 attributeGroups, one
     * imported, one included with same name and same targetNamespace
     */
    @Test
    @Tag("negative")
    public void attgB015() {
        assertCompilationFails("attgB015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : xsd: global attribute reference in attributeGroup should be
     * invalid if not qualified in the instance. (attributeFormDefault is qualified).
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgZ001() throws Exception {
        checkSignature("attgZ001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : XSD: test an attribute is eliminated from a redefined
     * attribute group with no self reference,required
     */
    @Test
    @Tag("negative")
    public void attgZ002() {
        assertCompilationFails("attgZ002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : XSD: test an attribute is eliminated from a redefined
     * attribute group with no self reference,prohibited
     */
    @Test
    @Tag("negative")
    public void attgZ003() {
        assertCompilationFails("attgZ003.xsd");
    }
}
