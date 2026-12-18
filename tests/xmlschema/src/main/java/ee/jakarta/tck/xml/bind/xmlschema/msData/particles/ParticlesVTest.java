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
public class ParticlesVTest extends MultiSchemaTestSupport {

    public ParticlesVTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's minOccuranceRange=6, R's
     * minOccuranceRange=6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV001() throws Exception {
        checkSignature("particlesV001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's minOccuranceRange=6, R's
     * minOccuranceRange=5
     */
    @Test
    @Tag("negative")
    public void particlesV002() {
        assertCompilationFails("particlesV002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's min,maxOccuranceRange=(3,
     * 9), R's min,maxOccuranceRange=(4, 8)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV003() throws Exception {
        checkSignature("particlesV003.xsd");
    }

    /**
     * Legacy test case: particlesV003.v
     */
    @Test
    @Tag("positive")
    public void particlesV003_document() throws Exception {
        validDocument("particlesV003.xsd", "particlesV003.xml", "particlesv003-particlesV003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV003_validationCheck() throws Exception {
        validationCheck("particlesV003.xsd", "particlesV003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's maxOccuranceRange=6, R's
     * maxOccuranceRange=6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV004() throws Exception {
        checkSignature("particlesV004.xsd");
    }

    /**
     * Legacy test case: particlesV004.v
     */
    @Test
    @Tag("positive")
    public void particlesV004_document() throws Exception {
        validDocument("particlesV004.xsd", "particlesV004.xml", "particlesv004-particlesV004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV004_validationCheck() throws Exception {
        validationCheck("particlesV004.xsd", "particlesV004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's maxOccuranceRange=6, R's
     * maxOccuranceRange=8
     */
    @Test
    @Tag("negative")
    public void particlesV005() {
        assertCompilationFails("particlesV005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B's min,maxOccuranceRange=(0,0),
     * R's min,maxOccuranceRange=(0,0)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV006() throws Exception {
        checkSignature("particlesV006.xsd");
    }

    /**
     * Legacy test case: particlesV006.v
     */
    @Test
    @Tag("positive")
    public void particlesV006_document() throws Exception {
        validDocument("particlesV006.xsd", "particlesV006.xml", "particlesv006-particlesV006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV006_validationCheck() throws Exception {
        validationCheck("particlesV006.xsd", "particlesV006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b), R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV007() throws Exception {
        checkSignature("particlesV007.xsd");
    }

    /**
     * Legacy test case: particlesV007.v
     */
    @Test
    @Tag("positive")
    public void particlesV007_document() throws Exception {
        validDocument("particlesV007.xsd", "particlesV007.xml", "particlesv007-particlesV007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV007_validationCheck() throws Exception {
        validationCheck("particlesV007.xsd", "particlesV007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b), R has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV008() throws Exception {
        checkSignature("particlesV008.xsd");
    }

    /**
     * Legacy test case: particlesV008.v
     */
    @Test
    @Tag("positive")
    public void particlesV008_document() throws Exception {
        validDocument("particlesV008.xsd", "particlesV008.xml", "particlesv008-particlesV008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV008_validationCheck() throws Exception {
        validationCheck("particlesV008.xsd", "particlesV008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV009() throws Exception {
        checkSignature("particlesV009.xsd");
    }

    /**
     * Legacy test case: particlesV009.v
     */
    @Test
    @Tag("positive")
    public void particlesV009_document() throws Exception {
        validDocument("particlesV009.xsd", "particlesV009.xml", "particlesv009-particlesV009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV009_validationCheck() throws Exception {
        validationCheck("particlesV009.xsd", "particlesV009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV010() throws Exception {
        checkSignature("particlesV010.xsd");
    }

    /**
     * Legacy test case: particlesV010.v
     */
    @Test
    @Tag("positive")
    public void particlesV010_document() throws Exception {
        validDocument("particlesV010.xsd", "particlesV010.xml", "particlesv010-particlesV010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV010_validationCheck() throws Exception {
        validationCheck("particlesV010.xsd", "particlesV010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has ( c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV011() throws Exception {
        checkSignature("particlesV011.xsd");
    }

    /**
     * Legacy test case: particlesV011.v
     */
    @Test
    @Tag("positive")
    public void particlesV011_document() throws Exception {
        validDocument("particlesV011.xsd", "particlesV011.xml", "particlesv011-particlesV011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV011_validationCheck() throws Exception {
        validationCheck("particlesV011.xsd", "particlesV011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV012() throws Exception {
        checkSignature("particlesV012.xsd");
    }

    /**
     * Legacy test case: particlesV012.v
     */
    @Test
    @Tag("positive")
    public void particlesV012_document() throws Exception {
        validDocument("particlesV012.xsd", "particlesV012.xml", "particlesv012-particlesV012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV012_validationCheck() throws Exception {
        validationCheck("particlesV012.xsd", "particlesV012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (b, c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV013() throws Exception {
        checkSignature("particlesV013.xsd");
    }

    /**
     * Legacy test case: particlesV013.v
     */
    @Test
    @Tag("positive")
    public void particlesV013_document() throws Exception {
        validDocument("particlesV013.xsd", "particlesV013.xml", "particlesv013-particlesV013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV013_validationCheck() throws Exception {
        validationCheck("particlesV013.xsd", "particlesV013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (a, c)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV014() throws Exception {
        checkSignature("particlesV014.xsd");
    }

    /**
     * Legacy test case: particlesV014.v
     */
    @Test
    @Tag("positive")
    public void particlesV014_document() throws Exception {
        validDocument("particlesV014.xsd", "particlesV014.xml", "particlesv014-particlesV014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV014_validationCheck() throws Exception {
        validationCheck("particlesV014.xsd", "particlesV014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (c, b,
     * a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesV015() throws Exception {
        checkSignature("particlesV015.xsd");
    }

    /**
     * Legacy test case: particlesV015.v
     */
    @Test
    @Tag("positive")
    public void particlesV015_document() throws Exception {
        validDocument("particlesV015.xsd", "particlesV015.xml", "particlesv015-particlesV015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesV015_validationCheck() throws Exception {
        validationCheck("particlesV015.xsd", "particlesV015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (a, b,
     * c, d)
     */
    @Test
    @Tag("negative")
    public void particlesV016() {
        assertCompilationFails("particlesV016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b | c), R has (a)
     * from a different namespace than B
     */
    @Test
    @Tag("negative")
    public void particlesV017() {
        assertCompilationFails("particlesV017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (a | b), R has (a) which
     * is NOT a valid restriction of the 'a' in B
     */
    @Test
    @Tag("negative")
    public void particlesV018() {
        assertCompilationFails("particlesV018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Choice - MapAndSum) (Sequence) R drived by restriction from (Choice) B : B has (ref=A | b), R has (i)
     * where i is a substitution group to A
     */
    @Test
    @Tag("negative")
    public void particlesV020() {
        assertCompilationFails("particlesV020.xsd");
    }
}
