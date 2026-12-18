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
public class ParticlesJcTest extends MultiSchemaTestSupport {

    public ParticlesJcTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=0, R's minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc001() throws Exception {
        checkSignature("particlesJc001.xsd");
    }

    /**
     * Legacy test case: particlesJc001.v
     */
    @Test
    @Tag("positive")
    public void particlesJc001_document() throws Exception {
        validDocument("particlesJc001.xsd", "particlesJc001.xml", "particlesjc001-particlesJc001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc001_validationCheck() throws Exception {
        validationCheck("particlesJc001.xsd", "particlesJc001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=0, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc002() throws Exception {
        checkSignature("particlesJc002.xsd");
    }

    /**
     * Legacy test case: particlesJc002.v
     */
    @Test
    @Tag("positive")
    public void particlesJc002_document() throws Exception {
        validDocument("particlesJc002.xsd", "particlesJc002.xml", "particlesjc002-particlesJc002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc002_validationCheck() throws Exception {
        validationCheck("particlesJc002.xsd", "particlesJc002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJc003() {
        assertCompilationFails("particlesJc003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc004() throws Exception {
        checkSignature("particlesJc004.xsd");
    }

    /**
     * Legacy test case: particlesJc004.v
     */
    @Test
    @Tag("positive")
    public void particlesJc004_document() throws Exception {
        validDocument("particlesJc004.xsd", "particlesJc004.xml", "particlesjc004-particlesJc004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc004_validationCheck() throws Exception {
        validationCheck("particlesJc004.xsd", "particlesJc004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc005() throws Exception {
        checkSignature("particlesJc005.xsd");
    }

    /**
     * Legacy test case: particlesJc005.v
     */
    @Test
    @Tag("positive")
    public void particlesJc005_document() throws Exception {
        validDocument("particlesJc005.xsd", "particlesJc005.xml", "particlesjc005-particlesJc005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc005_validationCheck() throws Exception {
        validationCheck("particlesJc005.xsd", "particlesJc005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=absent, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJc006() {
        assertCompilationFails("particlesJc006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=absent, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc007() throws Exception {
        checkSignature("particlesJc007.xsd");
    }

    /**
     * Legacy test case: particlesJc007.v
     */
    @Test
    @Tag("positive")
    public void particlesJc007_document() throws Exception {
        validDocument("particlesJc007.xsd", "particlesJc007.xml", "particlesjc007-particlesJc007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc007_validationCheck() throws Exception {
        validationCheck("particlesJc007.xsd", "particlesJc007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=absent, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc008() throws Exception {
        checkSignature("particlesJc008.xsd");
    }

    /**
     * Legacy test case: particlesJc008.v
     */
    @Test
    @Tag("positive")
    public void particlesJc008_document() throws Exception {
        validDocument("particlesJc008.xsd", "particlesJc008.xml", "particlesjc008-particlesJc008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc008_validationCheck() throws Exception {
        validationCheck("particlesJc008.xsd", "particlesJc008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=absent, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc009() throws Exception {
        checkSignature("particlesJc009.xsd");
    }

    /**
     * Legacy test case: particlesJc009.v
     */
    @Test
    @Tag("positive")
    public void particlesJc009_document() throws Exception {
        validDocument("particlesJc009.xsd", "particlesJc009.xml", "particlesjc009-particlesJc009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc009_validationCheck() throws Exception {
        validationCheck("particlesJc009.xsd", "particlesJc009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=0, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc010() throws Exception {
        checkSignature("particlesJc010.xsd");
    }

    /**
     * Legacy test case: particlesJc010.v
     */
    @Test
    @Tag("positive")
    public void particlesJc010_document() throws Exception {
        validDocument("particlesJc010.xsd", "particlesJc010.xml", "particlesjc010-particlesJc010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc010_validationCheck() throws Exception {
        validationCheck("particlesJc010.xsd", "particlesJc010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=1, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJc011() throws Exception {
        checkSignature("particlesJc011.xsd");
    }

    /**
     * Legacy test case: particlesJc011.v
     */
    @Test
    @Tag("positive")
    public void particlesJc011_document() throws Exception {
        validDocument("particlesJc011.xsd", "particlesJc011.xml", "particlesjc011-particlesJc011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJc011_validationCheck() throws Exception {
        validationCheck("particlesJc011.xsd", "particlesJc011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's minOccurs=2, R's minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJc012() {
        assertCompilationFails("particlesJc012.xsd");
    }
}
