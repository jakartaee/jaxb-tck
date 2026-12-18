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
public class AttPTest extends MultiSchemaTestSupport {

    public AttPTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Attribute\attribute decl within attribute decl
     */
    @Test
    @Tag("negative")
    public void attP001() {
        assertCompilationFails("attP001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : element decl within attribute decl
     */
    @Test
    @Tag("negative")
    public void attP002() {
        assertCompilationFails("attP002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : global decl can't contain ref
     */
    @Test
    @Tag("negative")
    public void attP003() {
        assertCompilationFails("attP003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : type="my simple type", fixed=conform to the type, and xml
     * instant has the attribute with valid value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP004() throws Exception {
        checkSignature("attP004.xsd");
    }

    /**
     * Legacy test case: attP004.v
     */
    @Test
    @Tag("positive")
    public void attP004_document() throws Exception {
        validDocument("attP004.xsd", "attP004.xml", "attp004-attP004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP004_validationCheck() throws Exception {
        validationCheck("attP004.xsd", "attP004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : type="my simple type", fixed=conform to the type, and xml
     * instant has the attribute with invalid value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP005() throws Exception {
        checkSignature("attP005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : type="my simple type", fixed=NOT conform to the type
     */
    @Test
    @Tag("negative")
    public void attP006() {
        assertCompilationFails("attP006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed and default are absent (must appear,
     * value can be anything), instant xml value=36
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP007() throws Exception {
        checkSignature("attP007.xsd");
    }

    /**
     * Legacy test case: attP007.v
     */
    @Test
    @Tag("positive")
    public void attP007_document() throws Exception {
        validDocument("attP007.xsd", "attP007.xml", "attp007-attP007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP007_validationCheck() throws Exception {
        validationCheck("attP007.xsd", "attP007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed and default are absent (must appear,
     * value can be anything), instant xml attribute absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP008() throws Exception {
        checkSignature("attP008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed="37" (must appear once, value must be
     * "37"), instant xml value does not appear
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP009() throws Exception {
        checkSignature("attP009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed="37" (must appear once, value must be
     * "37"), instant xml value =36
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP010() throws Exception {
        checkSignature("attP010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed="37" (must appear once, value must be
     * "37"), instant xml value =37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP011() throws Exception {
        checkSignature("attP011.xsd");
    }

    /**
     * Legacy test case: attP011.v
     */
    @Test
    @Tag("positive")
    public void attP011_document() throws Exception {
        validDocument("attP011.xsd", "attP011.xml", "attp011-attP011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP011_validationCheck() throws Exception {
        validationCheck("attP011.xsd", "attP011.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=required, fixed="37" (must appear once, value must be
     * "37"), instant xml value =38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP012() throws Exception {
        checkSignature("attP012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, fixed="37" (may appear once, if appear, value
     * must be "37"), instant xml value does not appear (attribute not exist in instant doc)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP013() throws Exception {
        checkSignature("attP013.xsd");
    }

    /**
     * Legacy test case: attP013.v
     */
    @Test
    @Tag("positive")
    public void attP013_document() throws Exception {
        validDocument("attP013.xsd", "attP013.xml", "attp013-attP013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP013_validationCheck() throws Exception {
        validationCheck("attP013.xsd", "attP013.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, fixed="37" (may appear once, if appear, value
     * must be "37"), instant xml value =36
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP014() throws Exception {
        checkSignature("attP014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, fixed="37" (may appear once, if appear, value
     * must be "37"), instant xml value =37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP015() throws Exception {
        checkSignature("attP015.xsd");
    }

    /**
     * Legacy test case: attP015.v
     */
    @Test
    @Tag("positive")
    public void attP015_document() throws Exception {
        validDocument("attP015.xsd", "attP015.xml", "attp015-attP015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP015_validationCheck() throws Exception {
        validationCheck("attP015.xsd", "attP015.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, fixed="37" (may appear once, if appear, value
     * must be "37"), instant xml value =38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP016() throws Exception {
        checkSignature("attP016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, fixed="37" (may appear once, if appear,
     * value must be "37"), instant xml value does not appear (attribute not exist in instant doc)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP017() throws Exception {
        checkSignature("attP017.xsd");
    }

    /**
     * Legacy test case: attP017.v
     */
    @Test
    @Tag("positive")
    public void attP017_document() throws Exception {
        validDocument("attP017.xsd", "attP017.xml", "attp017-attP017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP017_validationCheck() throws Exception {
        validationCheck("attP017.xsd", "attP017.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, fixed="37" (may appear once, if appear,
     * value must be "37"), instant xml value =36
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP018() throws Exception {
        checkSignature("attP018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, fixed="37" (may appear once, if appear,
     * value must be "37"), instant xml value =37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP019() throws Exception {
        checkSignature("attP019.xsd");
    }

    /**
     * Legacy test case: attP019.v
     */
    @Test
    @Tag("positive")
    public void attP019_document() throws Exception {
        validDocument("attP019.xsd", "attP019.xml", "attp019-attP019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP019_validationCheck() throws Exception {
        validationCheck("attP019.xsd", "attP019.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, fixed="37" (may appear once, if appear,
     * value must be "37"), instant xml value =38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP020() throws Exception {
        checkSignature("attP020.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, default="37" (may appear once, may have any
     * value), instant xml value does not appear (this will have the default attribute and value)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP021() throws Exception {
        checkSignature("attP021.xsd");
    }

    /**
     * Legacy test case: attP021.v
     */
    @Test
    @Tag("positive")
    public void attP021_document() throws Exception {
        validDocument("attP021.xsd", "attP021.xml", "attp021-attP021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP021_validationCheck() throws Exception {
        validationCheck("attP021.xsd", "attP021.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, default="37" (may appear once, may have any
     * value), instant xml value=37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP022() throws Exception {
        checkSignature("attP022.xsd");
    }

    /**
     * Legacy test case: attP022.v
     */
    @Test
    @Tag("positive")
    public void attP022_document() throws Exception {
        validDocument("attP022.xsd", "attP022.xml", "attp022-attP022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP022_validationCheck() throws Exception {
        validationCheck("attP022.xsd", "attP022.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=absent, default="37" (may appear once, may have any
     * value), instant xml value=38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP023() throws Exception {
        checkSignature("attP023.xsd");
    }

    /**
     * Legacy test case: attP023.v
     */
    @Test
    @Tag("positive")
    public void attP023_document() throws Exception {
        validDocument("attP023.xsd", "attP023.xml", "attp023-attP023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP023_validationCheck() throws Exception {
        validationCheck("attP023.xsd", "attP023.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, default="37" (may appear once, may have any
     * value), instant xml value does not appear (this will have the default attribute and value)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP024() throws Exception {
        checkSignature("attP024.xsd");
    }

    /**
     * Legacy test case: attP024.v
     */
    @Test
    @Tag("positive")
    public void attP024_document() throws Exception {
        validDocument("attP024.xsd", "attP024.xml", "attp024-attP024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP024_validationCheck() throws Exception {
        validationCheck("attP024.xsd", "attP024.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, default="37" (may appear once, may have any
     * value), instant xml value=37
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP025() throws Exception {
        checkSignature("attP025.xsd");
    }

    /**
     * Legacy test case: attP025.v
     */
    @Test
    @Tag("positive")
    public void attP025_document() throws Exception {
        validDocument("attP025.xsd", "attP025.xml", "attp025-attP025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP025_validationCheck() throws Exception {
        validationCheck("attP025.xsd", "attP025.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=optional, default="37" (may appear once, may have any
     * value), instant xml value=38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP026() throws Exception {
        checkSignature("attP026.xsd");
    }

    /**
     * Legacy test case: attP026.v
     */
    @Test
    @Tag("positive")
    public void attP026_document() throws Exception {
        validDocument("attP026.xsd", "attP026.xml", "attp026-attP026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP026_validationCheck() throws Exception {
        validationCheck("attP026.xsd", "attP026.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : name='foo' use=optional, default="37" (may appear once,
     * may have any value) name='foo1', instant xml value=38
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP027() throws Exception {
        checkSignature("attP027.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=prohibited, default="37" (must not appear in xml
     * instant, attribute does not appear in the instant XML (attribute not exist in instant doc)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP028() throws Exception {
        checkSignature("attP028.xsd");
    }

    /**
     * Legacy test case: attP028.v
     */
    @Test
    @Tag("positive")
    public void attP028_document() throws Exception {
        validDocument("attP028.xsd", "attP028.xml", "attp028-attP028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP028_validationCheck() throws Exception {
        validationCheck("attP028.xsd", "attP028.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=prohibited, fixed="37" (must not appear in xml
     * instant, attribute does not appear in the instant XML (attribute not exist in instant doc)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP029() throws Exception {
        checkSignature("attP029.xsd");
    }

    /**
     * Legacy test case: attP029.v
     */
    @Test
    @Tag("positive")
    public void attP029_document() throws Exception {
        validDocument("attP029.xsd", "attP029.xml", "attp029-attP029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP029_validationCheck() throws Exception {
        validationCheck("attP029.xsd", "attP029.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=prohibited, default="37" (must not appear in xml
     * instant, attribute does appear in the instant XML (attribute not exist in instant doc)
     */
    @Test
    @Tag("negative")
    public void attP030() {
        assertCompilationFails("attP030.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : use=prohibited, fixed="37" (must not appear in xml
     * instant, attribute does appear in the instant XML (attribute not exist in instant doc)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP031() throws Exception {
        checkSignature("attP031.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Test that attributes from imported schema (global,
     * attribute Group, complexTyped and simpleTyped) are recognized
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attP032() throws Exception {
        checkSignature("attP032.xsd");
    }

    /**
     * Legacy test case: attP032.v
     */
    @Test
    @Tag("positive")
    public void attP032_document() throws Exception {
        validDocument("attP032.xsd", "attP032.xml", "attp032-attP032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attP032_validationCheck() throws Exception {
        validationCheck(List.of("attP032.xsd"),
                "attP032.xml", "attP032.xsd", "attP032.imp", "attP032.red", "attP032.inc");
    }
}
