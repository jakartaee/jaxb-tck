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
public class ParticlesTTest extends MultiSchemaTestSupport {

    public ParticlesTTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b), R has (a | b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT001() throws Exception {
        checkSignature("particlesT001.xsd");
    }

    /**
     * Legacy test case: particlesT001.v
     */
    @Test
    @Tag("positive")
    public void particlesT001_document() throws Exception {
        validDocument("particlesT001.xsd", "particlesT001.xml", "particlest001-particlesT001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT001_validationCheck() throws Exception {
        validationCheck("particlesT001.xsd", "particlesT001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b), R has (b | a)
     */
    @Test
    @Tag("negative")
    public void particlesT002() {
        assertCompilationFails("particlesT002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), b and c are
     * emptiable, R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT003() throws Exception {
        checkSignature("particlesT003.xsd");
    }

    /**
     * Legacy test case: particlesT003.v
     */
    @Test
    @Tag("positive")
    public void particlesT003_document() throws Exception {
        validDocument("particlesT003.xsd", "particlesT003.xml", "particlest003-particlesT003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT003_validationCheck() throws Exception {
        validationCheck("particlesT003.xsd", "particlesT003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), c is emptiable, R
     * has (a | b) c is emptiable
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT004() throws Exception {
        checkSignature("particlesT004.xsd");
    }

    /**
     * Legacy test case: particlesT004.v
     */
    @Test
    @Tag("positive")
    public void particlesT004_document() throws Exception {
        validDocument("particlesT004.xsd", "particlesT004.xml", "particlest004-particlesT004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT004_validationCheck() throws Exception {
        validationCheck("particlesT004.xsd", "particlesT004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), b is but c is NOT
     * emptiable, R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT005() throws Exception {
        checkSignature("particlesT005.xsd");
    }

    /**
     * Legacy test case: particlesT005.v
     */
    @Test
    @Tag("positive")
    public void particlesT005_document() throws Exception {
        validDocument("particlesT005.xsd", "particlesT005.xml", "particlest005-particlesT005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT005_validationCheck() throws Exception {
        validationCheck("particlesT005.xsd", "particlesT005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), c is NOT emptiable,
     * R has (a | b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT006() throws Exception {
        checkSignature("particlesT006.xsd");
    }

    /**
     * Legacy test case: particlesT006.v
     */
    @Test
    @Tag("positive")
    public void particlesT006_document() throws Exception {
        validDocument("particlesT006.xsd", "particlesT006.xml", "particlest006-particlesT006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT006_validationCheck() throws Exception {
        validationCheck("particlesT006.xsd", "particlesT006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), R has (a | b | c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT007() throws Exception {
        checkSignature("particlesT007.xsd");
    }

    /**
     * Legacy test case: particlesT007.v
     */
    @Test
    @Tag("positive")
    public void particlesT007_document() throws Exception {
        validDocument("particlesT007.xsd", "particlesT007.xml", "particlest007-particlesT007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT007_validationCheck() throws Exception {
        validationCheck("particlesT007.xsd", "particlesT007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), R has (a | b | c |
     * d)
     */
    @Test
    @Tag("negative")
    public void particlesT008() {
        assertCompilationFails("particlesT008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b | c), R has ( c | a | b )
     */
    @Test
    @Tag("negative")
    public void particlesT009() {
        assertCompilationFails("particlesT009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b), R has (a) is NOT from
     * the same namespace as B
     */
    @Test
    @Tag("negative")
    public void particlesT010() {
        assertCompilationFails("particlesT010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B has (a | b), R has (a) is NOT a
     * valid restriction of the 'a' in B
     */
    @Test
    @Tag("negative")
    public void particlesT011() {
        assertCompilationFails("particlesT011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B's maxOccurs=unbounded, R's
     * maxOccurs=1, but has (a | b | c) all with maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT012() throws Exception {
        checkSignature("particlesT012.xsd");
    }

    /**
     * Legacy test case: particlesT012.v
     */
    @Test
    @Tag("positive")
    public void particlesT012_document() throws Exception {
        validDocument("particlesT012.xsd", "particlesT012.xml", "particlest012-particlesT012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT012_validationCheck() throws Exception {
        validationCheck("particlesT012.xsd", "particlesT012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B's maxOccurs=unbounded, R's
     * maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT013() throws Exception {
        checkSignature("particlesT013.xsd");
    }

    /**
     * Legacy test case: particlesT013.v
     */
    @Test
    @Tag("positive")
    public void particlesT013_document() throws Exception {
        validDocument("particlesT013.xsd", "particlesT013.xml", "particlest013-particlesT013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT013_validationCheck() throws Exception {
        validationCheck("particlesT013.xsd", "particlesT013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Choice - RecurseLax) (Choice) R drived by restriction from (All) B : B's maxOccurs=unbounded, R's maxOccurs
     * = 3 (a | b | c) all with maxOccurs ( 0 and 10 and 100 )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesT014() throws Exception {
        checkSignature("particlesT014.xsd");
    }

    /**
     * Legacy test case: particlesT014.v
     */
    @Test
    @Tag("positive")
    public void particlesT014_document() throws Exception {
        validDocument("particlesT014.xsd", "particlesT014.xml", "particlest014-particlesT014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesT014_validationCheck() throws Exception {
        validationCheck("particlesT014.xsd", "particlesT014.xml");
    }
}
