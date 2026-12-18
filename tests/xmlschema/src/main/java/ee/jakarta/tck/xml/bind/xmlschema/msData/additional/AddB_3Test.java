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

package ee.jakarta.tck.xml.bind.xmlschema.msData.additional;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/additional/jaxb}.
 */
public class AddB_3Test extends MultiSchemaTestSupport {

    public AddB_3Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : Base types of list and union types should be anySimpleType
     */
    @Test
    @Tag("negative")
    public void addB141() {
        assertCompilationFails("test82919.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="83452" description="Invalid lexical hexBinary value of 'abcde' should be rejected, hexBinary
     * should be even in length."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB143() throws Exception {
        checkSignature("test83452.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="82731" description="Repeated valid values in block or final attribute in element
     * declarations cause error."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB144() throws Exception {
        checkSignature("test82731.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="87395" description="validateElement on XSD with ID enumeration .."
     */
    @Test
    @Tag("positive")
    public void addB145() {
        assertCompiles("test87395.xsd");
    }

    /**
     * Legacy test case: addB145.v
     */
    @Test
    @Tag("positive")
    public void addB145_document() throws Exception {
        validDocument("test87395.xsd", "test87395.xml", "addb145-test87395.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB145_validationCheck() throws Exception {
        validationCheck("test87395.xsd", "test87395.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="94188" description="test the w3c xml.xsd schema url"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB147() throws Exception {
        checkSignature("test94188.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="93276" description="XSD: should not overwrite the default namespace with the included
     * targetNamespace for xsd:include"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB148() throws Exception {
        checkSignature("test93276.xsd");
    }

    /**
     * Legacy test case: addB148.v
     */
    @Test
    @Tag("positive")
    public void addB148_document() throws Exception {
        validDocument("test93276.xsd", "test93276.xml", "addb148-test93276.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB148_validationCheck() throws Exception {
        validationCheck(List.of("test93276.xsd"), "test93276.xml", "test93276.xsd", "test93276_types.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="97822" description="complexContent element with fixed value that has the same name as base
     * element does not validate against invalid data"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB149() throws Exception {
        checkSignature("test97822.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="93568" description="XSD: Restriction should allow member types of a union as valid
     * restrictions of a union type"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB150() throws Exception {
        checkSignature("test93568.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="86490" description="test non-deterministic content of a sequence with same element included
     * via wildcard"
     */
    @Test
    @Tag("negative")
    public void addB153() {
        assertCompilationFails("test86490_a.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="243307" description="test valid document with inline schema"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB169_1() throws Exception {
        checkSignature("test93490_16.xsd");
    }

    /**
     * Legacy test case: addB169.1.v
     */
    @Test
    @Tag("positive")
    public void addB169_1_document() throws Exception {
        validDocument("test93490_16.xsd", "test93490_16.xml", "addb169.1-test93490_16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB169_1_validationCheck() throws Exception {
        validationCheck("test93490_16.xsd", "test93490_16.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB170() {
        assertCompiles("test102433.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB171() {
        assertCompiles("test102433.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB172() {
        assertCompiles("test102433.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB173() {
        assertCompiles("test102433.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB174() {
        assertCompiles("test102433.xsd");
    }

    /**
     * Legacy test case: addB174.v
     */
    @Test
    @Tag("positive")
    public void addB174_document() throws Exception {
        validDocument("test102433.xsd", "test102433_5.xml", "addb174-test102433_5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB174_validationCheck() throws Exception {
        validationCheck("test102433.xsd", "test102433_5.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="102433" description="Validation of xml instances should be namespace strict"
     */
    @Test
    @Tag("positive")
    public void addB175() {
        assertCompiles("test102433.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102850" description="valid but ambigous schema"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB176() throws Exception {
        checkSignature("test102850_1.xsd");
    }

    /**
     * Legacy test case: addB176.v
     */
    @Test
    @Tag("positive")
    public void addB176_document() throws Exception {
        validDocument("test102850_1.xsd", "test102850_1.xml", "addb176-test102850_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB176_validationCheck() throws Exception {
        validationCheck("test102850_1.xsd", "test102850_1.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="102850" description="non deterministic complex schema declaration."
     */
    @Test
    @Tag("negative")
    public void addB177() {
        assertCompilationFails("test102850_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="102850" description="test non deterministic complex schema declaration(2)"
     */
    @Test
    @Tag("negative")
    public void addB178() {
        assertCompilationFails("test102850_3.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Circualr substitutionGroup declarations
     */
    @Test
    @Tag("negative")
    public void addB180() {
        assertCompilationFails("test111869.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: fixed/default values should not be compared as strings to determine valid derivations
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB183() throws Exception {
        checkSignature("test113911.xsd");
    }

    /**
     * TEST :Adhoc XSD: : mixed addition of schemas into SchemaCache.
     */
    @Test
    @Tag("positive")
    public void addB184() {
        assertCompiles("test113285.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: Support user specified schema for http://www.w3.org/XML/1998/namespace namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB187() throws Exception {
        checkSignature("test264908_1.xsd");
    }

    /**
     * Legacy test case: addB187.v
     */
    @Test
    @Tag("positive")
    public void addB187_document() throws Exception {
        validDocument("test264908_1.xsd", "test264908_1.xml", "addb187-test264908_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB187_validationCheck() throws Exception {
        validationCheck(List.of("test264908_1.xsd"),
                "test264908_1.xml", "test264908_1.xsd", "test264908_1a.xsd", "test264908_1b.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: Support user specified schema for http://www.w3.org/XML/1998/namespace namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB188() throws Exception {
        checkSignature("test264908_1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: whitespace facet should be applied while parsing the name attribute in the schema
     */
    @Test
    @Tag("positive")
    public void addB193() {
        assertCompiles("addB193.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: test unique id in the document
     */
    @Test
    @Tag("positive")
    public void addB194() {
        assertCompiles("addB194.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196a() throws Exception {
        checkSignature("fixed1.xsd");
    }

    /**
     * Legacy test case: addB196a.v
     */
    @Test
    @Tag("positive")
    public void addB196a_document() throws Exception {
        validDocument("fixed1.xsd", "fixed1a.xml", "addb196a-fixed1a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB196a_validationCheck() throws Exception {
        validationCheck("fixed1.xsd", "fixed1a.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196b() throws Exception {
        checkSignature("fixed1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196c() throws Exception {
        checkSignature("fixed1.xsd");
    }

    /**
     * Legacy test case: addB196c.v
     */
    @Test
    @Tag("positive")
    public void addB196c_document() throws Exception {
        validDocument("fixed1.xsd", "fixed1c.xml", "addb196c-fixed1c.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB196c_validationCheck() throws Exception {
        validationCheck("fixed1.xsd", "fixed1c.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(4)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196d() throws Exception {
        checkSignature("fixed1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196e() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(6)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196f() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * Legacy test case: addB196f.v
     */
    @Test
    @Tag("positive")
    public void addB196f_document() throws Exception {
        validDocument("fixed2.xsd", "fixed1b.xml", "addb196f-fixed1b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB196f_validationCheck() throws Exception {
        validationCheck("fixed2.xsd", "fixed1b.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(7)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196g() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(8)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196h() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * Legacy test case: addB196h.v
     */
    @Test
    @Tag("positive")
    public void addB196h_document() throws Exception {
        validDocument("fixed2.xsd", "fixed1d.xml", "addb196h-fixed1d.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB196h_validationCheck() throws Exception {
        validationCheck("fixed2.xsd", "fixed1d.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(9)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196i() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(10)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196j() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(11)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196k() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with fixed value(12)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB196l() throws Exception {
        checkSignature("fixed2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197a() throws Exception {
        checkSignature("enum1.xsd");
    }

    /**
     * Legacy test case: addB197a.v
     */
    @Test
    @Tag("positive")
    public void addB197a_document() throws Exception {
        validDocument("enum1.xsd", "enum1a.xml", "addb197a-enum1a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB197a_validationCheck() throws Exception {
        validationCheck("enum1.xsd", "enum1a.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197b() throws Exception {
        checkSignature("enum1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197c() throws Exception {
        checkSignature("enum1.xsd");
    }

    /**
     * Legacy test case: addB197c.v
     */
    @Test
    @Tag("positive")
    public void addB197c_document() throws Exception {
        validDocument("enum1.xsd", "enum1c.xml", "addb197c-enum1c.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB197c_validationCheck() throws Exception {
        validationCheck("enum1.xsd", "enum1c.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(4)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197d() throws Exception {
        checkSignature("enum1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197e() throws Exception {
        checkSignature("enum2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with enumeration value(6)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB197f() throws Exception {
        checkSignature("enum2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with maxLength facet(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB198a() throws Exception {
        checkSignature("maxLength.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with maxLength facet(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB198b() throws Exception {
        checkSignature("maxLength.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with minLength facet(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB198c() throws Exception {
        checkSignature("minLength.xsd");
    }

    /**
     * Legacy test case: addB198c.v
     */
    @Test
    @Tag("positive")
    public void addB198c_document() throws Exception {
        validDocument("minLength.xsd", "minLength1.xml", "addb198c-minLength1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB198c_validationCheck() throws Exception {
        validationCheck("minLength.xsd", "minLength1.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test with minLength facet(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB198d() throws Exception {
        checkSignature("minLength.xsd");
    }

    /**
     * Legacy test case: addB198d.v
     */
    @Test
    @Tag("positive")
    public void addB198d_document() throws Exception {
        validDocument("minLength.xsd", "minLength2.xml", "addb198d-minLength2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB198d_validationCheck() throws Exception {
        validationCheck("minLength.xsd", "minLength2.xml");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test identity constraints(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB200a() throws Exception {
        checkSignature("idc.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test identity constraints(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB200b() throws Exception {
        checkSignature("idc.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test identity constraints(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB200c() throws Exception {
        checkSignature("idc.xsd");
    }

    /**
     * TEST :Adhoc XSD: : zero width unicode characeter test namespace decl
     */
    @Test
    @Tag("positive")
    public void addB201() {
        assertCompiles("ns.xsd");
    }

    /**
     * TEST :Adhoc XSD: : another test
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB31() throws Exception {
        checkSignature("test69277.xsd");
    }

    /**
     * Legacy test case: addB31.v
     */
    @Test
    @Tag("positive")
    public void addB31_document() throws Exception {
        validDocument("test69277.xsd", "test69277.xml", "addb31-test69277.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB31_validationCheck() throws Exception {
        validationCheck("test69277.xsd", "test69277.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="67764" description="xsd: we do not check for welformness of imported schema from
     * schemaLocation"
     */
    @Test
    @Tag("negative")
    public void addB32() {
        assertCompilationFails("test67764.xsd");
    }
}
