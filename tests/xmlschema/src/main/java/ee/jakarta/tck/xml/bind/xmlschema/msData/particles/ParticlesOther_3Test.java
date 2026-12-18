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
public class ParticlesOther_3Test extends MultiSchemaTestSupport {

    public ParticlesOther_3Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local), R's namespace=foo
     */
    @Test
    @Tag("negative")
    public void particlesJs002() {
        assertCompilationFails("particlesJs002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local), R's namespace=ref
     * of an elt from valid targetNS
     */
    @Test
    @Tag("negative")
    public void particlesJs003() {
        assertCompilationFails("particlesJs003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local), R's
     * namespace=targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesJs004() {
        assertCompilationFails("particlesJs004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local, ##targetNamespace,
     * nsFoo, nsBar), R's targetNamespace=absent, B's minOccurs less than R's minOccurs , B's maxOccurs &gt; R's maxOccurs
     */
    @Test
    @Tag("positive")
    public void particlesJu001() {
        assertCompiles("particlesJu001.xsd");
    }

    /**
     * Legacy test case: particlesJu001.v
     */
    @Test
    @Tag("positive")
    public void particlesJu001_document() throws Exception {
        validDocument("particlesJu001.xsd", "particlesJu001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJu001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJu001.xsd"),
                "particlesJu001.xml", "particlesJu001.xsd", "particlesJu001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local, ##targetNamespace,
     * nsFoo, nsBar), R's targetNamespace=nsFoo, B's minOccurs less than R's minOccurs , B's maxOccurs &gt; R's maxOccurs
     */
    @Test
    @Tag("positive")
    public void particlesJu002() {
        assertCompiles("particlesJu002.xsd");
    }

    /**
     * Legacy test case: particlesJu002.v
     */
    @Test
    @Tag("positive")
    public void particlesJu002_document() throws Exception {
        validDocument("particlesJu002.xsd", "particlesJu002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJu002_validationCheck() throws Exception {
        validationCheck(List.of("particlesJu002.xsd"),
                "particlesJu002.xml", "particlesJu002.xsd", "particlesJu002.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local, ##targetNamespace,
     * nsFoo, nsBar), R's targetNamespace=targetNamespace, B's minOccurs less than R's minOccurs , B's maxOccurs &gt; R's
     * maxOccurs
     */
    @Test
    @Tag("positive")
    public void particlesJu003() {
        assertCompiles("particlesJu003.xsd");
    }

    /**
     * Legacy test case: particlesJu003.v
     */
    @Test
    @Tag("positive")
    public void particlesJu003_document() throws Exception {
        validDocument("particlesJu003.xsd", "particlesJu003.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJu003_validationCheck() throws Exception {
        validationCheck(List.of("particlesJu003.xsd"),
                "particlesJu003.xml", "particlesJu003.xsd", "particlesJu003.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=1, B' maxOccurs=1, R's
     * minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesK001() throws Exception {
        checkSignature("particlesK001.xsd");
    }

    /**
     * Legacy test case: particlesK001.v
     */
    @Test
    @Tag("positive")
    public void particlesK001_document() throws Exception {
        validDocument("particlesK001.xsd", "particlesK001.xml", "particlesk001-particlesK001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesK001_validationCheck() throws Exception {
        validationCheck("particlesK001.xsd", "particlesK001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=absent, B' maxOccurs=1,
     * R's minOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesK002() throws Exception {
        checkSignature("particlesK002.xsd");
    }

    /**
     * Legacy test case: particlesK002.v
     */
    @Test
    @Tag("positive")
    public void particlesK002_document() throws Exception {
        validDocument("particlesK002.xsd", "particlesK002.xml", "particlesk002-particlesK002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesK002_validationCheck() throws Exception {
        validationCheck("particlesK002.xsd", "particlesK002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=1, B' maxOccurs=absent,
     * R's minOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesK003() throws Exception {
        checkSignature("particlesK003.xsd");
    }

    /**
     * Legacy test case: particlesK003.v
     */
    @Test
    @Tag("positive")
    public void particlesK003_document() throws Exception {
        validDocument("particlesK003.xsd", "particlesK003.xml", "particlesk003-particlesK003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesK003_validationCheck() throws Exception {
        validationCheck("particlesK003.xsd", "particlesK003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=absent, B'
     * maxOccurs=absent, R's minOccurs=2, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesK004() {
        assertCompilationFails("particlesK004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=0, B' maxOccurs=absent,
     * R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesK005() throws Exception {
        checkSignature("particlesK005.xsd");
    }

    /**
     * Legacy test case: particlesK005.v
     */
    @Test
    @Tag("positive")
    public void particlesK005_document() throws Exception {
        validDocument("particlesK005.xsd", "particlesK005.xml", "particlesk005-particlesK005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesK005_validationCheck() throws Exception {
        validationCheck("particlesK005.xsd", "particlesK005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : B's minOccurs=0, B' maxOccurs=absent,
     * but the element has min=max=1, R's minOccurs=0, R's maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesK006() {
        assertCompilationFails("particlesK006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:All - RecurseAsIfGroup) element R drived by restriction from (all) B : R has an element (min=maxOccurs=1) from
     * a different namespace than the targetNS
     */
    @Test
    @Tag("positive")
    public void particlesK008() {
        assertCompiles("particlesK008.xsd");
    }

    /**
     * Legacy test case: particlesK008.v
     */
    @Test
    @Tag("positive")
    public void particlesK008_document() throws Exception {
        validDocument("particlesK008.xsd", "particlesK008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesK008_validationCheck() throws Exception {
        validationCheck(List.of("particlesK008.xsd"), "particlesK008.xml", "particlesK008.xsd", "particlesK008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B's
     * minOccurs=2, R's minOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesM001() {
        assertCompilationFails("particlesM001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B's
     * minOccurs=2, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesM002() throws Exception {
        checkSignature("particlesM002.xsd");
    }

    /**
     * Legacy test case: particlesM002.v
     */
    @Test
    @Tag("positive")
    public void particlesM002_document() throws Exception {
        validDocument("particlesM002.xsd", "particlesM002.xml", "particlesm002-particlesM002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesM002_validationCheck() throws Exception {
        validationCheck("particlesM002.xsd", "particlesM002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B's
     * minOccurs=2, R's minOccurs=3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesM003() throws Exception {
        checkSignature("particlesM003.xsd");
    }

    /**
     * Legacy test case: particlesM003.v
     */
    @Test
    @Tag("positive")
    public void particlesM003_document() throws Exception {
        validDocument("particlesM003.xsd", "particlesM003.xml", "particlesm003-particlesM003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesM003_validationCheck() throws Exception {
        validationCheck("particlesM003.xsd", "particlesM003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B=(a+,
     * b+), R=(b+)
     */
    @Test
    @Tag("negative")
    public void particlesM033() {
        assertCompilationFails("particlesM033.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B=(a*,
     * b+), R=(a+)
     */
    @Test
    @Tag("negative")
    public void particlesM034() {
        assertCompilationFails("particlesM034.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Elt:Sequence - RecurseAsIfGroup) element R drived by restriction from (Sequence) B : B's parent is choice, B=(a*,
     * b+), R=(b+)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesM035() throws Exception {
        checkSignature("particlesM035.xsd");
    }

    /**
     * Legacy test case: particlesM035.v
     */
    @Test
    @Tag("positive")
    public void particlesM035_document() throws Exception {
        validDocument("particlesM035.xsd", "particlesM035.xml", "particlesm035-particlesM035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesM035_validationCheck() throws Exception {
        validationCheck("particlesM035.xsd", "particlesM035.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:Any - NSRecurseCheckCardinality) (All) R drived by restriction from (any) B : B's minOccurs=1, B's
     * maxOccurs=1, R has one child
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesP002() throws Exception {
        checkSignature("particlesP002.xsd");
    }

    /**
     * Legacy test case: particlesP002.v
     */
    @Test
    @Tag("positive")
    public void particlesP002_document() throws Exception {
        validDocument("particlesP002.xsd", "particlesP002.xml", "particlesp002-particlesP002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesP002_validationCheck() throws Exception {
        validationCheck("particlesP002.xsd", "particlesP002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b), R has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesS001() throws Exception {
        checkSignature("particlesS001.xsd");
    }

    /**
     * Legacy test case: particlesS001.v
     */
    @Test
    @Tag("positive")
    public void particlesS001_document() throws Exception {
        validDocument("particlesS001.xsd", "particlesS001.xml", "particless001-particlesS001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesS001_validationCheck() throws Exception {
        validationCheck("particlesS001.xsd", "particlesS001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b), R has (b, a)
     */
    @Test
    @Tag("negative")
    public void particlesS002() {
        assertCompilationFails("particlesS002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), b and c are emptiable, R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesS003() throws Exception {
        checkSignature("particlesS003.xsd");
    }

    /**
     * Legacy test case: particlesS003.v
     */
    @Test
    @Tag("positive")
    public void particlesS003_document() throws Exception {
        validDocument("particlesS003.xsd", "particlesS003.xml", "particless003-particlesS003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesS003_validationCheck() throws Exception {
        validationCheck("particlesS003.xsd", "particlesS003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), c is emptiable, R has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesS004() throws Exception {
        checkSignature("particlesS004.xsd");
    }

    /**
     * Legacy test case: particlesS004.v
     */
    @Test
    @Tag("positive")
    public void particlesS004_document() throws Exception {
        validDocument("particlesS004.xsd", "particlesS004.xml", "particless004-particlesS004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesS004_validationCheck() throws Exception {
        validationCheck("particlesS004.xsd", "particlesS004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), c is NOT emptiable, R has (a)
     */
    @Test
    @Tag("negative")
    public void particlesS005() {
        assertCompilationFails("particlesS005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), c is NOT emptiable, R has (a, b)
     */
    @Test
    @Tag("negative")
    public void particlesS006() {
        assertCompilationFails("particlesS006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), R has (a, b, c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesS007() throws Exception {
        checkSignature("particlesS007.xsd");
    }

    /**
     * Legacy test case: particlesS007.v
     */
    @Test
    @Tag("positive")
    public void particlesS007_document() throws Exception {
        validDocument("particlesS007.xsd", "particlesS007.xml", "particless007-particlesS007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesS007_validationCheck() throws Exception {
        validationCheck("particlesS007.xsd", "particlesS007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b, c), R has (a, b, c, d)
     */
    @Test
    @Tag("negative")
    public void particlesS008() {
        assertCompilationFails("particlesS008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b), R has (a) is NOT from the same
     * namespace as B
     */
    @Test
    @Tag("negative")
    public void particlesS009() {
        assertCompilationFails("particlesS009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b), R has (a) is NOT a valid restriction
     * of the 'a' in B
     */
    @Test
    @Tag("negative")
    public void particlesS010() {
        assertCompilationFails("particlesS010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (All:All - Recurse) (All) R drived by restriction from (All) B : B has (a, b), R has (a) which has a type that is a
     * valid restriction from type of B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesS011() throws Exception {
        checkSignature("particlesS011.xsd");
    }

    /**
     * Legacy test case: particlesS011.v
     */
    @Test
    @Tag("positive")
    public void particlesS011_document() throws Exception {
        validDocument("particlesS011.xsd", "particlesS011.xml", "particless011-particlesS011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesS011_validationCheck() throws Exception {
        validationCheck("particlesS011.xsd", "particlesS011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b), as has
     * maxOccurs="1" , R has (a , b), a has maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesU001() {
        assertCompilationFails("particlesU001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b), a has
     * minOccurs="1", R has (a , b), a has minOccurs="1999"
     */
    @Test
    @Tag("negative")
    public void particlesU002() {
        assertCompilationFails("particlesU002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b), R has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesU003() throws Exception {
        checkSignature("particlesU003.xsd");
    }

    /**
     * Legacy test case: particlesU003.v
     */
    @Test
    @Tag("positive")
    public void particlesU003_document() throws Exception {
        validDocument("particlesU003.xsd", "particlesU003.xml", "particlesu003-particlesU003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesU003_validationCheck() throws Exception {
        validationCheck("particlesU003.xsd", "particlesU003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b, c), c is
     * emptiable, R has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesU004() throws Exception {
        checkSignature("particlesU004.xsd");
    }

    /**
     * Legacy test case: particlesU004.v
     */
    @Test
    @Tag("positive")
    public void particlesU004_document() throws Exception {
        validDocument("particlesU004.xsd", "particlesU004.xml", "particlesu004-particlesU004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesU004_validationCheck() throws Exception {
        validationCheck("particlesU004.xsd", "particlesU004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b, c), c is
     * emptiable, R has ( a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesU005() throws Exception {
        checkSignature("particlesU005.xsd");
    }

    /**
     * Legacy test case: particlesU005.v
     */
    @Test
    @Tag("positive")
    public void particlesU005_document() throws Exception {
        validDocument("particlesU005.xsd", "particlesU005.xml", "particlesu005-particlesU005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesU005_validationCheck() throws Exception {
        validationCheck("particlesU005.xsd", "particlesU005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b, c), c is NOT
     * emptiable, R has ( a, b)
     */
    @Test
    @Tag("negative")
    public void particlesU006() {
        assertCompilationFails("particlesU006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b, c, d), R has
     * (d,b,c,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesU007() throws Exception {
        checkSignature("particlesU007.xsd");
    }

    /**
     * Legacy test case: particlesU007.v
     */
    @Test
    @Tag("positive")
    public void particlesU007_document() throws Exception {
        validDocument("particlesU007.xsd", "particlesU007.xml", "particlesu007-particlesU007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesU007_validationCheck() throws Exception {
        validationCheck("particlesU007.xsd", "particlesU007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b, c), R has (a , b
     * ,c, d)
     */
    @Test
    @Tag("negative")
    public void particlesU008() {
        assertCompilationFails("particlesU008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:All - RecurseUnordered) (Sequence) R drived by restriction from (All) B : B has (a, b), R has (a) is NOT
     * a valid restriction of the 'a' in B
     */
    @Test
    @Tag("negative")
    public void particlesU009() {
        assertCompilationFails("particlesU009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B's minOccuranceRange=6, R's
     * minOccuranceRange=6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW001() throws Exception {
        checkSignature("particlesW001.xsd");
    }

    /**
     * Legacy test case: particlesW001.v
     */
    @Test
    @Tag("positive")
    public void particlesW001_document() throws Exception {
        validDocument("particlesW001.xsd", "particlesW001.xml", "particlesw001-particlesW001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesW001_validationCheck() throws Exception {
        validationCheck("particlesW001.xsd", "particlesW001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B's minOccuranceRange=6, R's
     * minOccuranceRange=4
     */
    @Test
    @Tag("negative")
    public void particlesW002() {
        assertCompilationFails("particlesW002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B's min,maxOccuranceRange=(3,
     * 9), R's min,maxOccuranceRange=(4, 8)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW003() throws Exception {
        checkSignature("particlesW003.xsd");
    }

    /**
     * Legacy test case: particlesW003.v
     */
    @Test
    @Tag("positive")
    public void particlesW003_document() throws Exception {
        validDocument("particlesW003.xsd", "particlesW003.xml", "particlesw003-particlesW003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesW003_validationCheck() throws Exception {
        validationCheck("particlesW003.xsd", "particlesW003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B's maxOccuranceRange=6, R's
     * maxOccuranceRange=8
     */
    @Test
    @Tag("negative")
    public void particlesW005() {
        assertCompilationFails("particlesW005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B's
     * min,maxOccuranceRange=(0,0), R's min,maxOccuranceRange=(0,0)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW006() throws Exception {
        checkSignature("particlesW006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b), R has (b, a)
     */
    @Test
    @Tag("negative")
    public void particlesW007() {
        assertCompilationFails("particlesW007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b, c), b and c are
     * emptiable, R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW008() throws Exception {
        checkSignature("particlesW008.xsd");
    }

    /**
     * Legacy test case: particlesW008.v
     */
    @Test
    @Tag("positive")
    public void particlesW008_document() throws Exception {
        validDocument("particlesW008.xsd", "particlesW008.xml", "particlesw008-particlesW008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesW008_validationCheck() throws Exception {
        validationCheck("particlesW008.xsd", "particlesW008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b, c), c is NOT
     * emptiable, R has (a, b)
     */
    @Test
    @Tag("negative")
    public void particlesW010() {
        assertCompilationFails("particlesW010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b, c), R has (a, b,
     * c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW011() throws Exception {
        checkSignature("particlesW011.xsd");
    }

    /**
     * Legacy test case: particlesW011.v
     */
    @Test
    @Tag("positive")
    public void particlesW011_document() throws Exception {
        validDocument("particlesW011.xsd", "particlesW011.xml", "particlesw011-particlesW011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesW011_validationCheck() throws Exception {
        validationCheck("particlesW011.xsd", "particlesW011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b, c), R has (a, b,
     * c, d)
     */
    @Test
    @Tag("negative")
    public void particlesW012() {
        assertCompilationFails("particlesW012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b, c), R has (c, a,
     * b)
     */
    @Test
    @Tag("negative")
    public void particlesW013() {
        assertCompilationFails("particlesW013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b), R has (a) is NOT
     * from the same namespace as B
     */
    @Test
    @Tag("negative")
    public void particlesW014() {
        assertCompilationFails("particlesW014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b), R has (a) is NOT
     * a valid restriction of the 'a' in B
     */
    @Test
    @Tag("negative")
    public void particlesW015() {
        assertCompilationFails("particlesW015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Sequence - Recurse) (Sequence) R drived by restriction from (Sequence) B : B has (a, b), R has (a) is a
     * valid restriction of the 'a' in B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesW016() throws Exception {
        checkSignature("particlesW016.xsd");
    }

    /**
     * Legacy test case: particlesW016.v
     */
    @Test
    @Tag("positive")
    public void particlesW016_document() throws Exception {
        validDocument("particlesW016.xsd", "particlesW016.xml", "particlesw016-particlesW016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesW016_validationCheck() throws Exception {
        validationCheck("particlesW016.xsd", "particlesW016.xml");
    }
}
