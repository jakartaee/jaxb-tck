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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/particles/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cParticles">cParticles</a>
 */
public class ParticlesLTest extends MultiSchemaTestSupport {

    public ParticlesLTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is choice, B's
     * minOccurs= 2, R's minOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesL001() {
        assertCompilationFails("particlesL001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs= 2, R's minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesL002() {
        assertCompilationFails("particlesL002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs= 2, R's maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL003() throws Exception {
        checkSignature("particlesL003.xsd");
    }

    /**
     * Legacy test case: particlesL003.v
     */
    @Test
    @Tag("positive")
    public void particlesL003_document() throws Exception {
        validDocument("particlesL003.xsd", "particlesL003.xml", "particlesl003-particlesL003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL003_validationCheck() throws Exception {
        validationCheck("particlesL003.xsd", "particlesL003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs= 2, R's maxOccurs=3
     */
    @Test
    @Tag("negative")
    public void particlesL004() {
        assertCompilationFails("particlesL004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=absent, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesL005() {
        assertCompilationFails("particlesL005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=absent, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL006() throws Exception {
        checkSignature("particlesL006.xsd");
    }

    /**
     * Legacy test case: particlesL006.v
     */
    @Test
    @Tag("positive")
    public void particlesL006_document() throws Exception {
        validDocument("particlesL006.xsd", "particlesL006.xml", "particlesl006-particlesL006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL006_validationCheck() throws Exception {
        validationCheck("particlesL006.xsd", "particlesL006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL007() throws Exception {
        checkSignature("particlesL007.xsd");
    }

    /**
     * Legacy test case: particlesL007.v
     */
    @Test
    @Tag("positive")
    public void particlesL007_document() throws Exception {
        validDocument("particlesL007.xsd", "particlesL007.xml", "particlesl007-particlesL007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL007_validationCheck() throws Exception {
        validationCheck("particlesL007.xsd", "particlesL007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesL008() {
        assertCompilationFails("particlesL008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=1, R is from a different namespace
     */
    @Test
    @Tag("negative")
    public void particlesL009() {
        assertCompilationFails("particlesL009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B's
     * minOccurs=B' maxOccurs=1, R is of different global element than in B
     */
    @Test
    @Tag("negative")
    public void particlesL010() {
        assertCompilationFails("particlesL010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with mixed=FALSE, R has element 'foo' with mixed=TRUE
     */
    @Test
    @Tag("negative")
    public void particlesL011() {
        assertCompilationFails("particlesL011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with mixed=TRUE, R has element 'foo' with mixed=FALSE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL012() throws Exception {
        checkSignature("particlesL012.xsd");
    }

    /**
     * Legacy test case: particlesL012.v
     */
    @Test
    @Tag("positive")
    public void particlesL012_document() throws Exception {
        validDocument("particlesL012.xsd", "particlesL012.xml", "particlesl012-particlesL012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL012_validationCheck() throws Exception {
        validationCheck("particlesL012.xsd", "particlesL012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=#all, R has element 'foo' with block=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL013() throws Exception {
        checkSignature("particlesL013.xsd");
    }

    /**
     * Legacy test case: particlesL013.v
     */
    @Test
    @Tag("positive")
    public void particlesL013_document() throws Exception {
        validDocument("particlesL013.xsd", "particlesL013.xml", "particlesl013-particlesL013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL013_validationCheck() throws Exception {
        validationCheck("particlesL013.xsd", "particlesL013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=#all, R has element 'foo' with block=extension
     */
    @Test
    @Tag("negative")
    public void particlesL014() {
        assertCompilationFails("particlesL014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=#all, R has element 'foo' with block=restriction
     */
    @Test
    @Tag("negative")
    public void particlesL015() {
        assertCompilationFails("particlesL015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=#all, R has element 'foo' with block=substitution
     */
    @Test
    @Tag("negative")
    public void particlesL016() {
        assertCompilationFails("particlesL016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=extension, R has element 'foo' with block=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL017() throws Exception {
        checkSignature("particlesL017.xsd");
    }

    /**
     * Legacy test case: particlesL017.v
     */
    @Test
    @Tag("positive")
    public void particlesL017_document() throws Exception {
        validDocument("particlesL017.xsd", "particlesL017.xml", "particlesl017-particlesL017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL017_validationCheck() throws Exception {
        validationCheck("particlesL017.xsd", "particlesL017.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=extension, R has element 'foo' with block=extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL018() throws Exception {
        checkSignature("particlesL018.xsd");
    }

    /**
     * Legacy test case: particlesL018.v
     */
    @Test
    @Tag("positive")
    public void particlesL018_document() throws Exception {
        validDocument("particlesL018.xsd", "particlesL018.xml", "particlesl018-particlesL018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL018_validationCheck() throws Exception {
        validationCheck("particlesL018.xsd", "particlesL018.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=extension, R has element 'foo' with block=restriction
     */
    @Test
    @Tag("negative")
    public void particlesL019() {
        assertCompilationFails("particlesL019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=extension, R has element 'foo' with block=substitution
     */
    @Test
    @Tag("negative")
    public void particlesL020() {
        assertCompilationFails("particlesL020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=restriction, R has element 'foo' with block=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL021() throws Exception {
        checkSignature("particlesL021.xsd");
    }

    /**
     * Legacy test case: particlesL021.v
     */
    @Test
    @Tag("positive")
    public void particlesL021_document() throws Exception {
        validDocument("particlesL021.xsd", "particlesL021.xml", "particlesl021-particlesL021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL021_validationCheck() throws Exception {
        validationCheck("particlesL021.xsd", "particlesL021.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=restriction, R has element 'foo' with block=extension
     */
    @Test
    @Tag("negative")
    public void particlesL022() {
        assertCompilationFails("particlesL022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=restriction, R has element 'foo' with block=restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL023() throws Exception {
        checkSignature("particlesL023.xsd");
    }

    /**
     * Legacy test case: particlesL023.v
     */
    @Test
    @Tag("positive")
    public void particlesL023_document() throws Exception {
        validDocument("particlesL023.xsd", "particlesL023.xml", "particlesl023-particlesL023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL023_validationCheck() throws Exception {
        validationCheck("particlesL023.xsd", "particlesL023.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=restriction, R has element 'foo' with block=substitution
     */
    @Test
    @Tag("negative")
    public void particlesL024() {
        assertCompilationFails("particlesL024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=substitution, R has element 'foo' with block=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL025() throws Exception {
        checkSignature("particlesL025.xsd");
    }

    /**
     * Legacy test case: particlesL025.v
     */
    @Test
    @Tag("positive")
    public void particlesL025_document() throws Exception {
        validDocument("particlesL025.xsd", "particlesL025.xml", "particlesl025-particlesL025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL025_validationCheck() throws Exception {
        validationCheck("particlesL025.xsd", "particlesL025.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=substitution, R has element 'foo' with block=extension
     */
    @Test
    @Tag("negative")
    public void particlesL026() {
        assertCompilationFails("particlesL026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=substitution, R has element 'foo' with block=restriction
     */
    @Test
    @Tag("negative")
    public void particlesL027() {
        assertCompilationFails("particlesL027.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with block=substitution, R has element 'foo' with block=substitution
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL028() throws Exception {
        checkSignature("particlesL028.xsd");
    }

    /**
     * Legacy test case: particlesL028.v
     */
    @Test
    @Tag("positive")
    public void particlesL028_document() throws Exception {
        validDocument("particlesL028.xsd", "particlesL028.xml", "particlesl028-particlesL028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL028_validationCheck() throws Exception {
        validationCheck("particlesL028.xsd", "particlesL028.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element 'foo' with final=#all, R has element 'foo' with final=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesL029() throws Exception {
        checkSignature("particlesL029.xsd");
    }

    /**
     * Legacy test case: particlesL029.v
     */
    @Test
    @Tag("positive")
    public void particlesL029_document() throws Exception {
        validDocument("particlesL029.xsd", "particlesL029.xml", "particlesl029-particlesL029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesL029_validationCheck() throws Exception {
        validationCheck("particlesL029.xsd", "particlesL029.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has ref
     * to element with datatype=string, R has element with datatype=int
     */
    @Test
    @Tag("negative")
    public void particlesL030() {
        assertCompilationFails("particlesL030.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has ref
     * to element with type=foo, R has a different element but with the same type=foo
     */
    @Test
    @Tag("negative")
    public void particlesL031() {
        assertCompilationFails("particlesL031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Choice - RecurseAsIfGroup) element R drived by restriction from (Choice) B : B's parent is sequence, B has
     * element with type=foo (content is foo), R has a same element but type=bar (content is foo)
     */
    @Test
    @Tag("negative")
    public void particlesL032() {
        assertCompilationFails("particlesL032.xsd");
    }
}
