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
 */
public class CtZTest extends MultiSchemaTestSupport {

    public CtZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : extensions to xsd:anyType in substitution groups
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ001() throws Exception {
        checkSignature("75039.xsd");
    }

    /**
     * Legacy test case: ctZ001.v
     */
    @Test
    @Tag("positive")
    public void ctZ001_document() throws Exception {
        validDocument("75039.xsd", "75039.xml", "ctz001-75039.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ001_validationCheck() throws Exception {
        validationCheck("75039.xsd", "75039.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : xs:complexType contains references to multiple
     * invalid attributes
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("negative")
    public void ctZ002() {
        assertCompilationFails("84953.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : id="85834" description="xsd: circular reference of
     * complexType is allowed if the content model is not endless."
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ003() throws Exception {
        checkSignature("ctZ003.xsd");
    }

    /**
     * Legacy test case: ctZ003.v
     */
    @Test
    @Tag("positive")
    public void ctZ003_document() throws Exception {
        validDocument("ctZ003.xsd", "ctZ003.xml", "ctz003-ctZ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ003_validationCheck() throws Exception {
        validationCheck("ctZ003.xsd", "ctZ003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : id="85834" description="xsd: circular reference of
     * complexType is allowed if the content model is not endless."
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ004() throws Exception {
        checkSignature("ctZ004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : id="85834" description="xsd: circular reference of
     * complexType is allowed if the content model is not endless."
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ005() throws Exception {
        checkSignature("ctZ005.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Inderterminstic schemas
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ006() throws Exception {
        checkSignature("ctZ006.xsd");
    }

    /**
     * Legacy test case: ctZ006.v
     */
    @Test
    @Tag("positive")
    public void ctZ006_document() throws Exception {
        validDocument("ctZ006.xsd", "ctZ006.xml", "ctz006-ctZ006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ006_validationCheck() throws Exception {
        validationCheck("ctZ006.xsd", "ctZ006.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Derived types validated as base type when
     * substitution group used
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ007() throws Exception {
        checkSignature("ctZ007_b.xsd", "ctZ007_a.xsd");
    }

    /**
     * Legacy test case: ctZ007.v
     */
    @Test
    @Tag("positive")
    public void ctZ007_document() throws Exception {
        validDocument(List.of("ctZ007_b.xsd", "ctZ007_a.xsd"), "ctZ007.xml", "ctz007-ctZ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ007_validationCheck() throws Exception {
        validationCheck(List.of("ctZ007_b.xsd", "ctZ007_a.xsd"), "ctZ007.xml", "ctZ007_b.xsd", "ctZ007_a.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ008() throws Exception {
        checkSignature("ctZ008.xsd");
    }

    /**
     * Legacy test case: ctZ008.v
     */
    @Test
    @Tag("positive")
    public void ctZ008_document() throws Exception {
        validDocument("ctZ008.xsd", "ctZ008.xml", "ctz008-ctZ008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ008_validationCheck() throws Exception {
        validationCheck("ctZ008.xsd", "ctZ008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models (2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ009() throws Exception {
        checkSignature("ctZ009.xsd");
    }

    /**
     * Legacy test case: ctZ009.v
     */
    @Test
    @Tag("positive")
    public void ctZ009_document() throws Exception {
        validDocument("ctZ009.xsd", "ctZ009.xml", "ctz009-ctZ009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ009_validationCheck() throws Exception {
        validationCheck("ctZ009.xsd", "ctZ009.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models (3)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ009_a() throws Exception {
        checkSignature("ctZ009_a.xsd");
    }

    /**
     * Legacy test case: ctZ009_a.v
     */
    @Test
    @Tag("positive")
    public void ctZ009_a_document() throws Exception {
        validDocument("ctZ009_a.xsd", "ctZ009_a.xml", "ctz009_a-ctZ009_a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ009_a_validationCheck() throws Exception {
        validationCheck("ctZ009_a.xsd", "ctZ009_a.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models (4)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ009_b() throws Exception {
        checkSignature("ctZ009_a.xsd");
    }

    /**
     * Legacy test case: ctZ009_b.v
     */
    @Test
    @Tag("positive")
    public void ctZ009_b_document() throws Exception {
        validDocument("ctZ009_a.xsd", "ctZ009_b.xml", "ctz009_b-ctZ009_b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ009_b_validationCheck() throws Exception {
        validationCheck("ctZ009_a.xsd", "ctZ009_b.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models (5)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ009_c() throws Exception {
        checkSignature("ctZ009_c.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Ambiguous but valid content models (6)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ009_d() throws Exception {
        checkSignature("ctZ009_d.xsd");
    }

    /**
     * Legacy test case: ctZ009_d.v
     */
    @Test
    @Tag("positive")
    public void ctZ009_d_document() throws Exception {
        validDocument("ctZ009_d.xsd", "ctZ009_d.xml", "ctz009_d-ctZ009_d.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ009_d_validationCheck() throws Exception {
        validationCheck("ctZ009_d.xsd", "ctZ009_d.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : xsd: test extending anyType baseType mixed=true,
     * derivedType mixed=false
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010() throws Exception {
        checkSignature("ctZ010.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by extension(1)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("negative")
    public void ctZ010a() {
        assertCompilationFails("ctZ010a.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by extension(2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010b() throws Exception {
        checkSignature("ctZ010b.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by extension(3)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010c() throws Exception {
        checkSignature("ctZ010c.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by extension(4)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("negative")
    public void ctZ010d() {
        assertCompilationFails("ctZ010d.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by restriction (1)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("negative")
    public void ctZ010e() {
        assertCompilationFails("ctZ010e.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by restriction (2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010f() throws Exception {
        checkSignature("ctZ010f.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by restriction (3)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010g() throws Exception {
        checkSignature("ctZ010g.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : XSD: derivig complex types by restriction (4)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ010h() throws Exception {
        checkSignature("ctZ010h.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : "anyType" in instance document using xsi:type(2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ011_b() throws Exception {
        checkSignature("ctZ011.xsd");
    }

    /**
     * Legacy test case: ctZ011_b.v
     */
    @Test
    @Tag("positive")
    public void ctZ011_b_document() throws Exception {
        validDocument("ctZ011.xsd", "ctZ011.xml", "ctz011_b-ctZ011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ011_b_validationCheck() throws Exception {
        validationCheck("ctZ011.xsd", "ctZ011.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Copy base types content type if derived type is
     * empty, in derivation by extension(1)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ012a() throws Exception {
        checkSignature("ctZ012a.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : Copy base types content type if derived type is
     * empty, in derivation by extension(2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ012b() throws Exception {
        checkSignature("ctZ012b.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : fixed value on mixed type element (1)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ013a() throws Exception {
        checkSignature("ctZ013.xsd");
    }

    /**
     * Legacy test case: ctZ013a.v
     */
    @Test
    @Tag("positive")
    public void ctZ013a_document() throws Exception {
        validDocument("ctZ013.xsd", "ctZ013a.xml", "ctz013a-ctZ013a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ013a_validationCheck() throws Exception {
        validationCheck("ctZ013.xsd", "ctZ013a.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : fixed value on mixed type element (2)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ013b() throws Exception {
        checkSignature("ctZ013.xsd");
    }

    /**
     * Legacy test case: ctZ013b.v
     */
    @Test
    @Tag("positive")
    public void ctZ013b_document() throws Exception {
        validDocument("ctZ013.xsd", "ctZ013b.xml", "ctz013b-ctZ013b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctZ013b_validationCheck() throws Exception {
        validationCheck("ctZ013.xsd", "ctZ013b.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : fixed value on mixed type element (3)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_ Type_Definitions">Complex_ Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ013c() throws Exception {
        checkSignature("ctZ013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : fixed value on mixed type element (4)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_ Type_Definitions">Complex_ Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ013d() throws Exception {
        checkSignature("ctZ013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : fixed value on mixed type element (5)
     *
     *
     * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctZ013e() throws Exception {
        checkSignature("ctZ013.xsd");
    }
}
