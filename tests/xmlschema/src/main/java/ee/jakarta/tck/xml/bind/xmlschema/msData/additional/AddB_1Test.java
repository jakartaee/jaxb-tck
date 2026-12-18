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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/additional/jaxb}.
 */
public class AddB_1Test extends MultiSchemaTestSupport {

    public AddB_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : id="63972" title="XSD: element decls of simple types"
     */
    @Test
    @Tag("positive")
    public void addB001() {
        assertCompiles("test63972.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="63569" title="test restrictions of simple types"
     */
    @Test
    @Tag("positive")
    public void addB002() {
        assertCompiles("test63569.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="63389" title="loading invalid XML with empty content"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB003() throws Exception {
        checkSignature("test63389.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="64817" title="xsd: notation with no attribute should give error."
     */
    @Test
    @Tag("negative")
    public void addB004() {
        assertCompilationFails("test64817a.xsd", "test64817b.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="60998" title="xsd: E is drived by extention from B, and E should not allow 'all' as part of
     * the extension"
     */
    @Test
    @Tag("negative")
    public void addB005() {
        assertCompilationFails("test60998.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65809" title="xsd: simpleType should also be allowed for xsi:type"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB006() throws Exception {
        checkSignature("test65809.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="67023" title="xsd: Should allow to redefine a redefined complexType"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB007() throws Exception {
        checkSignature("test67023.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65472" title="xsd: when namespace is absent on an import, the enclosing xsd document must
     * have a targetNamespace"
     */
    @Test
    @Tag("negative")
    public void addB008() {
        assertCompilationFails("test65472.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="66059" title="xsd: test when referencing without namespace to a global type declaration with
     * targeNamespace"
     */
    @Test
    @Tag("negative")
    public void addB009() {
        assertCompilationFails("test66059.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="66531" title="xsd: notation without a name attribute should give error"
     */
    @Test
    @Tag("negative")
    public void addB010() {
        assertCompilationFails("test66531.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="66541" title="xsd: Regular Expression"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB011() throws Exception {
        checkSignature("test66541.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="67500" title="xsd: checking QName datatype correctly for the namespace declared on the same
     * element"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB012() throws Exception {
        checkSignature("test67500.xsd");
    }

    /**
     * Legacy test case: addB012.v
     */
    @Test
    @Tag("positive")
    public void addB012_document() throws Exception {
        validDocument("test67500.xsd", "test67500.xml", "addb012-test67500.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB012_validationCheck() throws Exception {
        validationCheck("test67500.xsd", "test67500.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="67514" title="xsd: when processContents is strict, test for element that are not defined in
     * a specified schema."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB013() throws Exception {
        checkSignature("test67514.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65699" description="xsd: test not having blockDefault attribute set in the included xsd,
     * with invalid partical derivation by restriction."
     */
    @Test
    @Tag("negative")
    public void addB014() {
        assertCompilationFails("test65699.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="67279" description="xsd: Cannot import the same xsd file from different imported XSDs. Test
     * for importing an element twice from different imported xsd."
     */
    @Test
    @Tag("positive")
    public void addB016() {
        assertCompiles("test67279.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="67339" description="xsd:xsd:can not specify abstract complexType to type attribute of
     * element declaration."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB017() throws Exception {
        checkSignature("test67339.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="68871" description="xsd: test xsd type references with default namespace"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB018() throws Exception {
        checkSignature("test68871.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="68938" description="xsd: fractional digit and total digit are not checking correcting in XSD
     * datatypes"
     */
    @Test
    @Tag("positive")
    public void addB019() {
        assertCompiles("test68938.xsd");
    }

    /**
     * Legacy test case: addB019.v
     */
    @Test
    @Tag("positive")
    public void addB019_document() throws Exception {
        validDocument("test68938.xsd", "test68938.xml", "addb019-test68938.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB019_validationCheck() throws Exception {
        validationCheck("test68938.xsd", "test68938.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="68502" description="XSD: on the most basic complexType"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB021() throws Exception {
        checkSignature("test68502.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="68019" description="XSD: Test if minInclusive &gt;= maxExclusive"
     */
    @Test
    @Tag("negative")
    public void addB021a() {
        assertCompilationFails("test68019_1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="68019" description="XSD: Test if minInclusive &gt;= maxExclusive"
     */
    @Test
    @Tag("negative")
    public void addB022() {
        assertCompilationFails("test68019_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="69283" description="XSD: Test using xsd:element including default attribute."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB023() throws Exception {
        checkSignature("test69283.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="69275" Test when pattern facet has value='\p{IsCJKRadicalsSupplement}' or
     * '\p{IsCJKUnifiedIdeographsExtensionA}'.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB024() throws Exception {
        checkSignature("test69275.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD: xsi:type when derived from xsi:type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB028() throws Exception {
        checkSignature("test69846.xsd");
    }

    /**
     * Legacy test case: addB028.v
     */
    @Test
    @Tag("positive")
    public void addB028_document() throws Exception {
        validDocument("test69846.xsd", "test69846.xml", "addb028-test69846.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB028_validationCheck() throws Exception {
        validationCheck("test69846.xsd", "test69846.xml");
    }

    /**
     * TEST :Adhoc XSD: : XSD: order of redefine in schema
     */
    @Test
    @Tag("negative")
    public void addB030() {
        assertCompilationFails("test69855.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="71774" description="xsd: a complexType should not be able to drive by extension from a
     * complexType with simpleContent or simpleType"
     */
    @Test
    @Tag("negative")
    public void addB033() {
        assertCompilationFails("test71774.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="71818" description="xsd: when an attribute is prohibited, it should not be allowed in
     * instant XML even if there is anyAttriubte declaration."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB034() throws Exception {
        checkSignature("test71818.xsd");
    }

    /**
     * Legacy test case: addB034.v
     */
    @Test
    @Tag("positive")
    public void addB034_document() throws Exception {
        validDocument("test71818.xsd", "test71818.xml", "addb034-test71818.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB034_validationCheck() throws Exception {
        validationCheck("test71818.xsd", "test71818.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="71395" description="Test import with empty namespace."
     */
    @Test
    @Tag("negative")
    public void addB035() {
        assertCompilationFails("test71395.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="71847" description="xsd: a complexType should not be able to drive by extension from a
     * complexType with simpleContent or simpleType"
     */
    @Test
    @Tag("negative")
    public void addB036() {
        assertCompilationFails("test71847.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="70130" description="XSD:text is not allowed when using xsd:any elements."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB037() throws Exception {
        checkSignature("test70130.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72405" description="Test invalid default value against a pattern"
     */
    @Test
    @Tag("negative")
    public void addB041() {
        assertCompilationFails("test72405.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72481" description="'choice/' is unsatisfiable"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB042() throws Exception {
        checkSignature("test72481.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72530" description="'XSD - Duplicate IDs with one of them is in simpleContent extension"
     */
    @Test
    @Tag("negative")
    public void addB043() {
        assertCompilationFails("test72530.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72793" description="xsd: top level attribute should prohibig 'form' attribute"
     */
    @Test
    @Tag("negative")
    public void addB044() {
        assertCompilationFails("test72793.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72794" description="XSD - ref and form attributes appear in xs:element"
     */
    @Test
    @Tag("negative")
    public void addB045() {
        assertCompilationFails("test72794.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72097" description="xsd: when there is no targetNamespace, the XSD file should be allowed to
     * add to any namespace"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB046() throws Exception {
        checkSignature("test72097.xsd");
    }

    /**
     * Legacy test case: addB046.v
     */
    @Test
    @Tag("positive")
    public void addB046_document() throws Exception {
        validDocument("test72097.xsd", "test72097.xml", "addb046-test72097.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB046_validationCheck() throws Exception {
        validationCheck("test72097.xsd", "test72097.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="72597" description="xsd: valid xml and xsd"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB047() throws Exception {
        checkSignature("test72597.xsd");
    }

    /**
     * Legacy test case: addB047.v
     */
    @Test
    @Tag("positive")
    public void addB047_document() throws Exception {
        validDocument("test72597.xsd", "test72597.xml", "addb047-test72597.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB047_validationCheck() throws Exception {
        validationCheck("test72597.xsd", "test72597.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="72232" description="xsd: keyref should be able to refer to a key defined on the parent
     * element."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB049() throws Exception {
        checkSignature("test72232_1.xsd");
    }

    /**
     * Legacy test case: addB049.v
     */
    @Test
    @Tag("positive")
    public void addB049_document() throws Exception {
        validDocument("test72232_1.xsd", "test72232_1.xml", "addb049-test72232_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB049_validationCheck() throws Exception {
        validationCheck("test72232_1.xsd", "test72232_1.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="72232" description="xsd: keyref should be able to refer to a key defined on the parent
     * element."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB050() throws Exception {
        checkSignature("test72232_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72070" description="xsd: test setting finalDefault to 'list'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB051() throws Exception {
        checkSignature("test72070.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72070" description="test setting finalDefault to 'list'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB051b() throws Exception {
        checkSignature("test72070_b.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72233" description="test invalid idendity constraint?"
     */
    @Test
    @Tag("negative")
    public void addB052() {
        assertCompilationFails("test72233.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73457" description="xsd: should not allow minOccurs and maxOccurs in particle under top
     * level group"
     */
    @Test
    @Tag("negative")
    public void addB053() {
        assertCompilationFails("test73457.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="70948" description="xsd:invalid facets on simpleContent restriction with simpleType child
     * should work"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB054() throws Exception {
        checkSignature("test70948.xsd");
    }

    /**
     * Legacy test case: addB054.v
     */
    @Test
    @Tag("positive")
    public void addB054_document() throws Exception {
        validDocument("test70948.xsd", "test70948.xml", "addb054-test70948.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB054_validationCheck() throws Exception {
        validationCheck("test70948.xsd", "test70948.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="734028" description="xsd: test empty choice "
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB055() throws Exception {
        checkSignature("test73402.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73715" description="xsd: Regular Expression: preprocess pattern '\\c' should match '\c'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB056() throws Exception {
        checkSignature("test73715.xsd");
    }

    /**
     * Legacy test case: addB056.v
     */
    @Test
    @Tag("positive")
    public void addB056_document() throws Exception {
        validDocument("test73715.xsd", "test73715v.xml", "addb056-test73715v.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB056_validationCheck() throws Exception {
        validationCheck("test73715.xsd", "test73715v.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="73715" description="xsd: Regular Expression: preprocess pattern '\\c' should match '\c'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB057() throws Exception {
        checkSignature("test73715.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73665" description="xsd: Regular Expression: test checking for '\C' non-character correctly,
     * test with value='?'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB058() throws Exception {
        checkSignature("test73665.xsd");
    }

    /**
     * Legacy test case: addB058.v
     */
    @Test
    @Tag("positive")
    public void addB058_document() throws Exception {
        validDocument("test73665.xsd", "test73665.xml", "addb058-test73665.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB058_validationCheck() throws Exception {
        validationCheck("test73665.xsd", "test73665.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="73666" description="xsd: Regular Expression: test pattern '(\n|\s)+b' and value ' b'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB059() throws Exception {
        checkSignature("test73666.xsd");
    }

    /**
     * Legacy test case: addB059.v
     */
    @Test
    @Tag("positive")
    public void addB059_document() throws Exception {
        validDocument("test73666.xsd", "test73666.xml", "addb059-test73666.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB059_validationCheck() throws Exception {
        validationCheck("test73666.xsd", "test73666.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="73722" description="xsd: cannot fild attribute from attribute group in particle derivation.
     * (xsd.xsd)"
     */
    @Test
    @Tag("positive")
    public void addB064() {
        assertCompiles("test73722.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73826" description="xsd: element, when nillable is true, there must be no fixed value"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB065() throws Exception {
        checkSignature("test73826.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73850" description="xsd: test duplicated ID (one is attribute one is element) in instance
     * xml"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB066() throws Exception {
        checkSignature("test73850.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="73986" description="xsd: length of QName"
     */
    @Test
    @Tag("positive")
    public void addB067() {
        assertCompiles("test73986.xsd");
    }

    /**
     * Legacy test case: addB067.v
     */
    @Test
    @Tag("positive")
    public void addB067_document() throws Exception {
        validDocument("test73986.xsd", "test73986.xml", "addb067-test73986.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB067_validationCheck() throws Exception {
        validationCheck("test73986.xsd", "test73986.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="73986" description="xsd: length of QName"
     */
    @Test
    @Tag("positive")
    public void addB068() {
        assertCompiles("test73986.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="63950" description="Validating instance document against schema with an integer restriction"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB069() throws Exception {
        checkSignature("test63950.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="64982" description="xsd: when there is invalid fomr=qualified declared on a top level
     * element."
     */
    @Test
    @Tag("negative")
    public void addB070() {
        assertCompilationFails("test64982.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="64756" description="xsd: attribute from Schema (xsd:) namespace on schema"
     */
    @Test
    @Tag("negative")
    public void addB070a() {
        assertCompilationFails("test64756.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65026" description="xsd: test to import the xml namespace from
     * http://www.w3.org/2001/xml.xsd (xsd for xsd)"
     */
    @Test
    @Tag("positive")
    public void addB071() {
        assertCompiles("test65026.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="74789" description="xsd: type referenced from included xsd file that use namespace from
     * targetNamespace."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB072() throws Exception {
        checkSignature("test74789_a.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="74789" description="xsd: type referenced from included xsd file that use namespace from
     * targetNamespace."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB073() throws Exception {
        checkSignature("test74789_a1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="75564" description="xsd: we do not check for absolute string in fixed attribute value, when
     * there are invalid char follow the valud value."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB075() throws Exception {
        checkSignature("test75564.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="75028"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB076() throws Exception {
        checkSignature("addB076.xsd");
    }

    /**
     * Legacy test case: addB076.v
     */
    @Test
    @Tag("positive")
    public void addB076_document() throws Exception {
        validDocument("addB076.xsd", "addB076.xml", "addb076-addB076.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB076_validationCheck() throws Exception {
        validationCheck("addB076.xsd", "addB076.xml");
    }
}
