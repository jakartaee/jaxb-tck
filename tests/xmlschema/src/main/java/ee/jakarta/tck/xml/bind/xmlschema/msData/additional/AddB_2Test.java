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
public class AddB_2Test extends MultiSchemaTestSupport {

    public AddB_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : id="75028"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB077() throws Exception {
        checkSignature("addB077.xsd");
    }

    /**
     * TEST :Adhoc XSD: : when attribute has use='required' fixed='123', the attribute must be specified with the fixed
     * valued in the document. Instance has the attribute with correct fixed value.
     */
    @Test
    @Tag("positive")
    public void addB078() {
        assertCompiles("addB078.xsd");
    }

    /**
     * TEST :Adhoc XSD: : when attribute has use='required' fixed='123', the attribute must be specified with the fixed
     * valued in the document. Instance has the attribute with incorrect fixed value.
     */
    @Test
    @Tag("positive")
    public void addB078A() {
        assertCompiles("addB078.xsd");
    }

    /**
     * TEST :Adhoc XSD: : when attribute has use='required' fixed='123', the attribute must be specified with the fixed
     * valued in the document. Instance has the attribute with missing fixed value.
     */
    @Test
    @Tag("positive")
    public void addB078B() {
        assertCompiles("addB078.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="71892" description="XSD: on derived complexType with empty particle"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB079() throws Exception {
        checkSignature("addB079.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="72554" description="XSD: should disallow duplicate ID attributes like DTD and XDR"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB080() throws Exception {
        checkSignature("addB080.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="59812" description="xsd: both type and simpleType are present in an attribute decl."
     */
    @Test
    @Tag("negative")
    public void addB081() {
        assertCompilationFails("addB081.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="62925" description="xsd: xsd:type attribute on a complexType element should give error"
     */
    @Test
    @Tag("negative")
    public void addB082() {
        assertCompilationFails("addB082.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61316" description="test 'group' with more than one particle (choice | sequence| all) as
     * child"
     */
    @Test
    @Tag("negative")
    public void addB083() {
        assertCompilationFails("addB083.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61599" description="xsd:particle: all, test only one element declaration, and that element
     * is used in xml instant."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB084() throws Exception {
        checkSignature("addB084.xsd");
    }

    /**
     * Legacy test case: addB084.v
     */
    @Test
    @Tag("positive")
    public void addB084_document() throws Exception {
        validDocument("addB084.xsd", "addB084.xml", "addb084-addB084.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB084_validationCheck() throws Exception {
        validationCheck("addB084.xsd", "addB084.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="61608" description="xsd: sequence: when minOccurs=0, maxOccurs=1, test particles with
     * min=max=0 as children"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB085() throws Exception {
        checkSignature("addB085.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61692" description="xsd: elementFormDefault=qualified, test elements from imported xsd that
     * are not qualified in the instant XML."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB087() throws Exception {
        checkSignature("addB087.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61692" description="xsd: elementFormDefault=qualified, test elements from imported xsd that
     * are not qualified in the instant XML."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB088() throws Exception {
        checkSignature("addB088.xsd");
    }

    /**
     * Legacy test case: addB088.v
     */
    @Test
    @Tag("positive")
    public void addB088_document() throws Exception {
        validDocument("addB088.xsd", "addB088.xml", "addb088-addB088.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB088_validationCheck() throws Exception {
        validationCheck(List.of("addB088.xsd"), "addB088.xml", "addB088.xsd", "addB088.imp");
    }

    /**
     * TEST :Adhoc XSD: : id="61896" description="xsd: extension with 'all' as a base type"
     */
    @Test
    @Tag("negative")
    public void addB089() {
        assertCompilationFails("addB089.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61911" description="xsd: extension: when 'choice' is extented from 'any', the one of the
     * item in 'choice' should satisfy the content model."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB090() throws Exception {
        checkSignature("addB090.xsd");
    }

    /**
     * Legacy test case: addB090.v
     */
    @Test
    @Tag("positive")
    public void addB090_document() throws Exception {
        validDocument("addB090.xsd", "addB090.xml", "addb090-addB090.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB090_validationCheck() throws Exception {
        validationCheck("addB090.xsd", "addB090.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="61964" description="xsd: point less occurance should be ignored, the particle containing
     * sequence is min=max=1, and 'sequence' has only one child"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB091() throws Exception {
        checkSignature("addB091.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="62136" description="xsd: in an 'all' group, when element is declared as minOccurs=0,
     * maxOccurs=0, it should not be able to appear in instant XML."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB092() throws Exception {
        checkSignature("addB092.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="62160" description="xsd: derived by restriction: (Choice:Choice -- RecurseLax) all particles
     * in Base choice need not be appeared in the drived choice."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB093() throws Exception {
        checkSignature("addB093.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="62483" description="xsd: test redefine, a simply redefined of a complex type with no
     * targetNamespace"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB094() throws Exception {
        checkSignature("addB094.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="60947" description="xsd: particle(s) under model group 'all' cannot have maxOccurs &gt; 1,
     * this is not enforced when there are other sibling in the same group"
     */
    @Test
    @Tag("negative")
    public void addB095() {
        assertCompilationFails("addB095.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61053" description="xsd: test 'group' reference is used, and content model is explicitly
     * declared using 'sequence'."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB096() throws Exception {
        checkSignature("addB096.xsd");
    }

    /**
     * Legacy test case: addB096.v
     */
    @Test
    @Tag("positive")
    public void addB096_document() throws Exception {
        validDocument("addB096.xsd", "addB096.xml", "addb096-addB096.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB096_validationCheck() throws Exception {
        validationCheck("addB096.xsd", "addB096.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="61104" description="test minOccur=absent, maxOccur='0' on a 'group' decl is incorrect"
     */
    @Test
    @Tag("negative")
    public void addB097() {
        assertCompilationFails("addB097.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61115" description="test when the content is incomplete."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB098() throws Exception {
        checkSignature("addB098.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61126" description="xsd: value range of minOccurs and maxOccurs should allow big
     * NonNegativeInteger, such as 12678967543233"
     */
    @Test
    @Tag("positive")
    public void addB099() {
        assertCompiles("addB099.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="61604" description="xsd: test there are 2 elements with same name but different type."
     */
    @Test
    @Tag("negative")
    public void addB100() {
        assertCompilationFails("addB100.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="60467" description="XSD: extension whose base is the same ncName as its parent's ncName when
     * outside of redefine"
     */
    @Test
    @Tag("negative")
    public void addB101() {
        assertCompilationFails("addB101.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="60941" description="xsd: particle validation rules: test when group's minOccurs=2 and the
     * instant XML has only one sequence of group"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB102() throws Exception {
        checkSignature("addB102.xsd");
    }

    /**
     * TEST :Adhoc XSD: : test attribute normalization of fixed value of an attribute value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB104() throws Exception {
        checkSignature("addB104.xsd");
    }

    /**
     * Legacy test case: addB104.v
     */
    @Test
    @Tag("positive")
    public void addB104_document() throws Exception {
        validDocument("addB104.xsd", "addB104.xml", "addb104-addB104.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB104_validationCheck() throws Exception {
        validationCheck("addB104.xsd", "addB104.xml");
    }

    /**
     * TEST :Adhoc XSD: : test element's fixed value is not normalized
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB105() throws Exception {
        checkSignature("addB105.xsd");
    }

    /**
     * TEST :Adhoc XSD: : xsd: QName of types should be pass to appliaction after normalization, we should discard leading
     * and trailing spaces.
     */
    @Test
    @Tag("positive")
    public void addB106() {
        assertCompiles("addB106.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="76303" description="xsd: fixed value of an element should take default type as build-in
     * string, if type is not specified."
     */
    @Test
    @Tag("positive")
    public void addB107() {
        assertCompiles("addB107.xsd");
    }

    /**
     * TEST :Adhoc XSD: : check that the local fixed value must be the same as the global fixed value
     */
    @Test
    @Tag("negative")
    public void addB108() {
        assertCompilationFails("addB108.xsd");
    }

    /**
     * TEST :Adhoc XSD: : check that the local fixed value must be the same as the global fixed value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB109() throws Exception {
        checkSignature("addB109.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65911" description="xsd: anySimpleType as a build in base type"
     */
    @Test
    @Tag("negative")
    public void addB110() {
        assertCompilationFails("test65911_1.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65911" description="xsd: anySimpleType as a build in base type (2)"
     */
    @Test
    @Tag("negative")
    public void addB111() {
        assertCompilationFails("test65911_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="65911" description="xsd: anySimpleType as a build in base type (3)"
     */
    @Test
    @Tag("negative")
    public void addB112() {
        assertCompilationFails("test65911_3.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="76251" description="xsd: test non-deterministic content of a sequence with same elements
     * (a{2}, a)"
     */
    @Test
    @Tag("negative")
    public void addB113() {
        assertCompilationFails("addB113.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="75808" description="xsd testing"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB114() throws Exception {
        checkSignature("addB114.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="75564" description="xsd: absolute string in fixed attribute value, when there are invalid
     * char follow the valud value."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB115() throws Exception {
        checkSignature("addB115.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="75092" description="xsd: 'any' with processContents=strict: should allow valid content item
     * which has xsi:type."
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB116() throws Exception {
        checkSignature("test75092.xsd");
    }

    /**
     * Legacy test case: addB116.v
     */
    @Test
    @Tag("positive")
    public void addB116_document() throws Exception {
        validDocument("test75092.xsd", "test75092.xml", "addb116-test75092.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB116_validationCheck() throws Exception {
        validationCheck("test75092.xsd", "test75092.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="75083" description="xsd: self referencing of model group should be allowed in redefine"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB117() throws Exception {
        checkSignature("test75083.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="74966" description="xsd: particle derivation by restrrction of 'choice' {1,1} to {0,1}
     * should be invalid"
     */
    @Test
    @Tag("negative")
    public void addB118() {
        assertCompilationFails("test74966.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="76070" description="xsd: test non-deterministic xsd with sequence (A, ##other{2}, A)"
     */
    @Test
    @Tag("negative")
    public void addB121() {
        assertCompilationFails("addB121.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="78910" description="xsd: wildcard: content type with namespace=##any and
     * processContent=skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB122() throws Exception {
        checkSignature("addB122.xsd");
    }

    /**
     * Legacy test case: addB122.v
     */
    @Test
    @Tag("positive")
    public void addB122_document() throws Exception {
        validDocument("addB122.xsd", "addB122.xml", "addb122-addB122.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB122_validationCheck() throws Exception {
        validationCheck("addB122.xsd", "addB122.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="79416" description="xsd: test violation of uniqueness in xsd"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB123() throws Exception {
        checkSignature("test79416.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="78898" description="xsd: wildcard: content type with namespace=##any and
     * processContent=skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB125() throws Exception {
        checkSignature("test78898.xsd");
    }

    /**
     * Legacy test case: addB125.v
     */
    @Test
    @Tag("positive")
    public void addB125_document() throws Exception {
        validDocument("test78898.xsd", "test78898.xml", "addb125-test78898.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB125_validationCheck() throws Exception {
        validationCheck("test78898.xsd", "test78898.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="78456" description="XSD with pattern value=\p{IsLatin-1Supplement}, \p{IsLatinExtended-A},
     * or \p{IsLatinExtended-B}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB126() throws Exception {
        checkSignature("regexp_IsLatin-1S_44242.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="78456" description="XSD with pattern value=\p{IsLatin-1Supplement}, \p{IsLatinExtended-A},
     * or \p{IsLatinExtended-B}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB127() throws Exception {
        checkSignature("regexp_IsLatinExd-A_44243.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="78456" description="XSD with pattern value=\p{IsLatin-1Supplement}, \p{IsLatinExtended-A},
     * or \p{IsLatinExtended-B}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB128() throws Exception {
        checkSignature("regexp_IsLatinExd-B_44244.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="74834" description="validate xml data when it has a decimal digit of .0"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB129() throws Exception {
        checkSignature("test74834.xsd");
    }

    /**
     * Legacy test case: addB129.v
     */
    @Test
    @Tag("positive")
    public void addB129_document() throws Exception {
        validDocument("test74834.xsd", "test74834.xml", "addb129-test74834.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB129_validationCheck() throws Exception {
        validationCheck("test74834.xsd", "test74834.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="78162" description="attribute on xsd:any processContents=skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB130() throws Exception {
        checkSignature("test78126.xsd");
    }

    /**
     * Legacy test case: addB130.v
     */
    @Test
    @Tag("positive")
    public void addB130_document() throws Exception {
        validDocument("test78126.xsd", "test78126.xml", "addb130-test78126.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB130_validationCheck() throws Exception {
        validationCheck("test78126.xsd", "test78126.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="76423" description="test validation of keys when default namespace is '' and more than one
     * key is defined"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB131() throws Exception {
        checkSignature("test76423.xsd");
    }

    /**
     * Legacy test case: addB131.v
     */
    @Test
    @Tag("positive")
    public void addB131_document() throws Exception {
        validDocument("test76423.xsd", "test76423.xml", "addb131-test76423.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB131_validationCheck() throws Exception {
        validationCheck("test76423.xsd", "test76423.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="66745" description="xsd validation:xsd substitutionGroup "
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB132() throws Exception {
        checkSignature("test66745_a.xsd", "test66745_b.xsd");
    }

    /**
     * Legacy test case: addB132.v
     */
    @Test
    @Tag("positive")
    public void addB132_document() throws Exception {
        validDocument(List.of("test66745_a.xsd", "test66745_b.xsd"), "test66745.xml", "addb132-test66745.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB132_validationCheck() throws Exception {
        validationCheck(List.of("test66745_a.xsd",
                "test66745_b.xsd"), "test66745.xml", "test66745_a.xsd", "test66745_b.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="81662" description="xsd: test element matching global declaration via xsd:any."
     */
    @Test
    @Tag("positive")
    public void addB135() {
        assertCompiles("test81662.xsd");
    }

    /**
     * Legacy test case: addB135.v
     */
    @Test
    @Tag("positive")
    public void addB135_document() throws Exception {
        validDocument("test81662.xsd", "test81662.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB135_validationCheck() throws Exception {
        validationCheck("test81662.xsd", "test81662.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="84188" description="XSD: Attribute with use=prohibited and wildcard"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB136() throws Exception {
        checkSignature("test84188.xsd");
    }

    /**
     * Legacy test case: addB136.v
     */
    @Test
    @Tag("positive")
    public void addB136_document() throws Exception {
        validDocument("test84188.xsd", "test84188.xml", "addb136-test84188.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB136_validationCheck() throws Exception {
        validationCheck("test84188.xsd", "test84188.xml");
    }

    /**
     * TEST :Adhoc XSD: : id="84517" description="xsd: simpleType should not be able to restrict anyType *(or) attribute
     * should not allow type='xsd:anyType'"
     */
    @Test
    @Tag("negative")
    public void addB137() {
        assertCompilationFails("test84517.xsd");
    }

    /**
     * TEST :Adhoc XSD: : id="78000" description="any and processContents='skip'"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addB140() throws Exception {
        checkSignature("test78000a.xsd", "test78000b.xsd");
    }

    /**
     * Legacy test case: addB140.v
     */
    @Test
    @Tag("positive")
    public void addB140_document() throws Exception {
        validDocument(List.of("test78000a.xsd", "test78000b.xsd"), "test78000.xml", "addb140-test78000.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addB140_validationCheck() throws Exception {
        validationCheck(List.of("test78000a.xsd",
                "test78000b.xsd"), "test78000.xml", "test78000a.xsd", "test78000b.xsd");
    }
}
