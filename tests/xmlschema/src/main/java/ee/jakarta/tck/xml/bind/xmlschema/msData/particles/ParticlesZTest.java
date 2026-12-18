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

package ee.jakarta.tck.xml.bind.xmlschema.msData.particles;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/particles/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cParticles">cParticles</a>
 */
public class ParticlesZTest extends MultiSchemaTestSupport {

    public ParticlesZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema Component
     * Constraint: Particle Derivation OK (Elt:All/Choice/Sequence -- RecurseAsIfGroup) rule is ambiguous
     */
    @Test
    @Tag("positive")
    public void particlesZ001() {
        assertCompiles("particlesZ001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema Component
     * Constraint: Derivation Valid (Restriction, Complex) rules in regard to attribute uses
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ002() throws Exception {
        checkSignature("particlesZ002.xsd");
    }

    /**
     * Legacy test case: particlesZ002.v
     */
    @Test
    @Tag("positive")
    public void particlesZ002_document() throws Exception {
        validDocument("particlesZ002.xsd", "particlesZ002.xml", "particlesz002-particlesZ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ002_validationCheck() throws Exception {
        validationCheck("particlesZ002.xsd", "particlesZ002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : xsd: should allow and
     * recognize declaration of namespace URI in local level as well as root level.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ003() throws Exception {
        checkSignature("particlesZ003.xsd");
    }

    /**
     * Legacy test case: particlesZ003.v
     */
    @Test
    @Tag("positive")
    public void particlesZ003_document() throws Exception {
        validDocument("particlesZ003.xsd", "particlesZ003.xml", "particlesz003-particlesZ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ003_validationCheck() throws Exception {
        validationCheck(List.of("particlesZ003.xsd"), "particlesZ003.xml", "particlesZ003.xsd", "particlesZ003.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : xsd: test valid value in
     * instance XML, whose xsd type derived by restriction from union.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ005() throws Exception {
        checkSignature("particlesZ005.xsd");
    }

    /**
     * Legacy test case: particlesZ005.v
     */
    @Test
    @Tag("positive")
    public void particlesZ005_document() throws Exception {
        validDocument("particlesZ005.xsd", "particlesZ005.xml", "particlesz005-particlesZ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ005_validationCheck() throws Exception {
        validationCheck("particlesZ005.xsd", "particlesZ005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : xsd: test valid value in
     * instance XML, whose xsd type derived by restriction from union.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ007() throws Exception {
        checkSignature("particlesZ007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Restriction of abstract
     * classes with abstract particles via substitution group should be valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ008() throws Exception {
        checkSignature("particlesZ008.xsd");
    }

    /**
     * Legacy test case: particlesZ008.v
     */
    @Test
    @Tag("positive")
    public void particlesZ008_document() throws Exception {
        validDocument("particlesZ008.xsd", "particlesZ008.xml", "particlesz008-particlesZ008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ008_validationCheck() throws Exception {
        validationCheck("particlesZ008.xsd", "particlesZ008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : xsd: should not allow
     * 'group' with 'all' as part of 'sequence', because 'all' can only be either rool particle or used as extension
     */
    @Test
    @Tag("negative")
    public void particlesZ009() {
        assertCompilationFails("particlesZ009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: Schemas with
     * recursive groups should fail to load.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ010() throws Exception {
        checkSignature("particlesZ010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: should fail to
     * restrict simpleType in a complexType local to an element
     */
    @Test
    @Tag("negative")
    public void particlesZ011() {
        assertCompilationFails("particlesZ011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : id="86379"
     * description="xsd: derived attribute's type should validly derived from base attribute's type."
     */
    @Test
    @Tag("positive")
    public void particlesZ012() {
        assertCompiles("particlesZ012.xsd");
    }

    /**
     * Legacy test case: particlesZ012.v
     */
    @Test
    @Tag("positive")
    public void particlesZ012_document() throws Exception {
        validDocument("particlesZ012.xsd", "particlesZ012.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ012_validationCheck() throws Exception {
        validationCheck("particlesZ012.xsd", "particlesZ012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : id="86379"
     * description="xsd: derived attribute's type should validly derived from base attribute's type. attribute's type
     * derivation ok"
     */
    @Test
    @Tag("negative")
    public void particlesZ013() {
        assertCompilationFails("particlesZ013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : id="86379"
     * description="xsd: derived attribute's type should validly derived from base attribute's type. substitution derived
     * type ok"
     */
    @Test
    @Tag("negative")
    public void particlesZ014() {
        assertCompilationFails("particlesZ014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : id="86379"
     * description="xsd: derived attribute's type should validly derived from base attribute's type."
     */
    @Test
    @Tag("positive")
    public void particlesZ015() {
        assertCompiles("particlesZ015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : id="86932"
     * description="We should proceed to validate XML instance even if the schema compilation throws a warning"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ016() throws Exception {
        checkSignature("particlesZ016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Base complex type with
     * attribute use="required" should not have derived type with attribute use="optional"
     */
    @Test
    @Tag("negative")
    public void particlesZ017() {
        assertCompilationFails("particlesZ017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : List of xsd:int should
     * not be a derived type of decimal
     */
    @Test
    @Tag("negative")
    public void particlesZ018() {
        assertCompilationFails("particlesZ018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : derivation restrictions
     * from a base type to a union type should not be allowed
     */
    @Test
    @Tag("positive")
    public void particlesZ020() {
        assertCompiles("particlesZ020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : derivation restrictions
     * from a base type to a union type should not be allowed
     */
    @Test
    @Tag("negative")
    public void particlesZ021() {
        assertCompilationFails("particlesZ021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: test
     * non-deterministic content models involving wildcards
     */
    @Test
    @Tag("negative")
    public void particlesZ022() {
        assertCompilationFails("particlesZ022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : restriction of a choice
     * after applying pointless rules
     */
    @Test
    @Tag("negative")
    public void particlesZ023() {
        assertCompilationFails("particlesZ023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : restriction of a choice
     * after applying pointless rulesr(2)
     */
    @Test
    @Tag("negative")
    public void particlesZ024() {
        assertCompilationFails("particlesZ024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Substitution across
     * namespaces(2)
     */
    @Test
    @Tag("positive")
    public void particlesZ026() {
        assertCompiles("particlesZ026a.xsd", "particlesZ026b.xsd");
    }

    /**
     * Legacy test case: particlesZ026.v
     */
    @Test
    @Tag("positive")
    public void particlesZ026_document() throws Exception {
        validDocument(List.of("particlesZ026a.xsd", "particlesZ026b.xsd"), "particlesZ026.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ026_validationCheck() throws Exception {
        validationCheck(List.of("particlesZ026a.xsd",
                "particlesZ026b.xsd"), "particlesZ026.xml", "particlesZ026a.xsd", "particlesZ026b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : inValid restriction of
     * seq containing a group after applying pointless rules
     */
    @Test
    @Tag("negative")
    public void particlesZ028() {
        assertCompilationFails("particlesZ028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : 108882 - xsd: complexType
     * simpleContent restriction with simpleType derived from another complexType with simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ030_a() throws Exception {
        checkSignature("particlesZ030_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : 108882 - xsd: complexType
     * simpleContent restriction with simpleType derived from another complexType with simpleType(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ030_b() throws Exception {
        checkSignature("particlesZ030_b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : 108882 - xsd: complexType
     * simpleContent restriction with simpleType derived from another complexType with simpleType(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ030_c() throws Exception {
        checkSignature("particlesZ030_c.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : 108882 - xsd: complexType
     * simpleContent restriction with simpleType derived from another complexType with simpleType(4)
     */
    @Test
    @Tag("negative")
    public void particlesZ030_d() {
        assertCompilationFails("particlesZ030_d.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : 284976 - XSD: complexType
     * with complexContent should be able to be derived from complexType with simpleContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ031() throws Exception {
        checkSignature("particlesZ031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(1)
     */
    @Test
    @Tag("positive")
    public void particlesZ033_a() {
        assertCompiles("particlesZ033_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(3)
     */
    @Test
    @Tag("negative")
    public void particlesZ033_c() {
        assertCompilationFails("particlesZ033_c.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(4)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ033_d() throws Exception {
        checkSignature("particlesZ033_d.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(5)
     */
    @Test
    @Tag("negative")
    public void particlesZ033_e() {
        assertCompilationFails("particlesZ033_e.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(6)
     */
    @Test
    @Tag("negative")
    public void particlesZ033_f() {
        assertCompilationFails("particlesZ033_f.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(7)
     */
    @Test
    @Tag("negative")
    public void particlesZ033_g() {
        assertCompilationFails("particlesZ033_g.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(8)
     */
    @Test
    @Tag("positive")
    public void particlesZ034_a1() {
        assertCompiles("particlesZ034_a.xsd");
    }

    /**
     * Legacy test case: particlesZ034_a1.v
     */
    @Test
    @Tag("positive")
    public void particlesZ034_a1_document() throws Exception {
        validDocument("particlesZ034_a.xsd", "particlesZ034_a1.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ034_a1_validationCheck() throws Exception {
        validationCheck("particlesZ034_a.xsd", "particlesZ034_a1.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(9)
     */
    @Test
    @Tag("positive")
    public void particlesZ034_a2() {
        assertCompiles("particlesZ034_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(10)
     */
    @Test
    @Tag("positive")
    public void particlesZ034_a3() {
        assertCompiles("particlesZ034_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(11)
     */
    @Test
    @Tag("positive")
    public void particlesZ034_b() {
        assertCompiles("particlesZ034_b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(12)
     */
    @Test
    @Tag("positive")
    public void particlesZ035_a() {
        assertCompiles("particlesZ035_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(13)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ036_a() throws Exception {
        checkSignature("particlesZ036_a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(14)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ036_b1() throws Exception {
        checkSignature("particlesZ036_b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(15)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ036_b2() throws Exception {
        checkSignature("particlesZ036_b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Schema validation engine
     * validates as xs:any if maxOccurs greater than 4096(15)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ036_c() throws Exception {
        checkSignature("particlesZ036_c.xsd");
    }

    /**
     * Legacy test case: particlesZ036_c.v
     */
    @Test
    @Tag("positive")
    public void particlesZ036_c_document() throws Exception {
        validDocument("particlesZ036_c.xsd", "particlesZ036_c.xml", "particlesz036_c-particlesZ036_c.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ036_c_validationCheck() throws Exception {
        validationCheck("particlesZ036_c.xsd", "particlesZ036_c.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: UPA violation in the
     * schema
     */
    @Test
    @Tag("negative")
    public void particlesZ037() {
        assertCompilationFails("particlesZ037.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: extending an xs:all
     * with empty content when the base has just one particle
     */
    @Test
    @Tag("positive")
    public void particlesZ038() {
        assertCompiles("particlesZ038.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: invalid content type
     * restriction
     */
    @Test
    @Tag("negative")
    public void particlesZ039() {
        assertCompilationFails("particlesZ039.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : XSD: validation on a
     * sequence involving an optional wildcard
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesZ040() throws Exception {
        checkSignature("particlesZ040.xsd");
    }

    /**
     * Legacy test case: particlesZ040.i
     */
    @Test
    @Tag("positive")
    public void particlesZ040_document() throws Exception {
        validDocument("particlesZ040.xsd", "particlesZ040.xml", "particlesz040-particlesZ040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesZ040_validationCheck() throws Exception {
        validationCheck(List.of("particlesZ040.xsd"),
                "particlesZ040.xml", "particlesZ040.xsd", "particlesZ040a.xsd", "particlesZ040b.xsd");
    }
}
