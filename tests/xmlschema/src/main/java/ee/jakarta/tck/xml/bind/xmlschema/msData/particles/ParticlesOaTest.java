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
public class ParticlesOaTest extends MultiSchemaTestSupport {

    public ParticlesOaTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=absent, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa001() throws Exception {
        checkSignature("particlesOa001.xsd");
    }

    /**
     * Legacy test case: particlesOa001.v
     */
    @Test
    @Tag("positive")
    public void particlesOa001_document() throws Exception {
        validDocument("particlesOa001.xsd", "particlesOa001.xml", "particlesoa001-particlesOa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa001_validationCheck() throws Exception {
        validationCheck("particlesOa001.xsd", "particlesOa001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=0, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesOa002() {
        assertCompilationFails("particlesOa002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa003() throws Exception {
        checkSignature("particlesOa003.xsd");
    }

    /**
     * Legacy test case: particlesOa003.v
     */
    @Test
    @Tag("positive")
    public void particlesOa003_document() throws Exception {
        validDocument("particlesOa003.xsd", "particlesOa003.xml", "particlesoa003-particlesOa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa003_validationCheck() throws Exception {
        validationCheck("particlesOa003.xsd", "particlesOa003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=2, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesOa004() {
        assertCompilationFails("particlesOa004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesOa005() {
        assertCompilationFails("particlesOa005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa006() throws Exception {
        checkSignature("particlesOa006.xsd");
    }

    /**
     * Legacy test case: particlesOa006.v
     */
    @Test
    @Tag("positive")
    public void particlesOa006_document() throws Exception {
        validDocument("particlesOa006.xsd", "particlesOa006.xml", "particlesoa006-particlesOa006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa006_validationCheck() throws Exception {
        validationCheck("particlesOa006.xsd", "particlesOa006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=absent, B's maxOccurs=absent, R's
     * minOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesOa007() {
        assertCompilationFails("particlesOa007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=2,
     * R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesOa008() {
        assertCompilationFails("particlesOa008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's
     * minOccurs=absent, R's maxOccurs=4
     */
    @Test
    @Tag("negative")
    public void particlesOa009() {
        assertCompilationFails("particlesOa009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=1,
     * R's maxOccurs=4
     */
    @Test
    @Tag("negative")
    public void particlesOa010() {
        assertCompilationFails("particlesOa010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=2,
     * R's maxOccurs=4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa011() throws Exception {
        checkSignature("particlesOa011.xsd");
    }

    /**
     * Legacy test case: particlesOa011.v
     */
    @Test
    @Tag("positive")
    public void particlesOa011_document() throws Exception {
        validDocument("particlesOa011.xsd", "particlesOa011.xml", "particlesoa011-particlesOa011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa011_validationCheck() throws Exception {
        validationCheck("particlesOa011.xsd", "particlesOa011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=3,
     * R's maxOccurs=4
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa012() throws Exception {
        checkSignature("particlesOa012.xsd");
    }

    /**
     * Legacy test case: particlesOa012.v
     */
    @Test
    @Tag("positive")
    public void particlesOa012_document() throws Exception {
        validDocument("particlesOa012.xsd", "particlesOa012.xml", "particlesoa012-particlesOa012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa012_validationCheck() throws Exception {
        validationCheck("particlesOa012.xsd", "particlesOa012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=2,
     * R's maxOccurs=3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa013() throws Exception {
        checkSignature("particlesOa013.xsd");
    }

    /**
     * Legacy test case: particlesOa013.v
     */
    @Test
    @Tag("positive")
    public void particlesOa013_document() throws Exception {
        validDocument("particlesOa013.xsd", "particlesOa013.xml", "particlesoa013-particlesOa013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa013_validationCheck() throws Exception {
        validationCheck("particlesOa013.xsd", "particlesOa013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=3,
     * R's maxOccurs=3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOa014() throws Exception {
        checkSignature("particlesOa014.xsd");
    }

    /**
     * Legacy test case: particlesOa014.v
     */
    @Test
    @Tag("positive")
    public void particlesOa014_document() throws Exception {
        validDocument("particlesOa014.xsd", "particlesOa014.xml", "particlesoa014-particlesOa014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOa014_validationCheck() throws Exception {
        validationCheck("particlesOa014.xsd", "particlesOa014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's minOccurs=2, B's maxOccurs=4, R's minOccurs=2,
     * R's maxOccurs=5
     */
    @Test
    @Tag("negative")
    public void particlesOa015() {
        assertCompilationFails("particlesOa015.xsd");
    }
}
