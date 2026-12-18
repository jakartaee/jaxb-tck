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
public class ParticlesJaTest extends MultiSchemaTestSupport {

    public ParticlesJaTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=0, R's minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa001() throws Exception {
        checkSignature("particlesJa001.xsd");
    }

    /**
     * Legacy test case: particlesJa001.v
     */
    @Test
    @Tag("positive")
    public void particlesJa001_document() throws Exception {
        validDocument("particlesJa001.xsd", "particlesJa001.xml", "particlesja001-particlesJa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa001_validationCheck() throws Exception {
        validationCheck("particlesJa001.xsd", "particlesJa001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=0, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa002() throws Exception {
        checkSignature("particlesJa002.xsd");
    }

    /**
     * Legacy test case: particlesJa002.v
     */
    @Test
    @Tag("positive")
    public void particlesJa002_document() throws Exception {
        validDocument("particlesJa002.xsd", "particlesJa002.xml", "particlesja002-particlesJa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa002_validationCheck() throws Exception {
        validationCheck("particlesJa002.xsd", "particlesJa002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJa003() {
        assertCompilationFails("particlesJa003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa004() throws Exception {
        checkSignature("particlesJa004.xsd");
    }

    /**
     * Legacy test case: particlesJa004.v
     */
    @Test
    @Tag("positive")
    public void particlesJa004_document() throws Exception {
        validDocument("particlesJa004.xsd", "particlesJa004.xml", "particlesja004-particlesJa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa004_validationCheck() throws Exception {
        validationCheck("particlesJa004.xsd", "particlesJa004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa005() throws Exception {
        checkSignature("particlesJa005.xsd");
    }

    /**
     * Legacy test case: particlesJa005.v
     */
    @Test
    @Tag("positive")
    public void particlesJa005_document() throws Exception {
        validDocument("particlesJa005.xsd", "particlesJa005.xml", "particlesja005-particlesJa005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa005_validationCheck() throws Exception {
        validationCheck("particlesJa005.xsd", "particlesJa005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=absent, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJa006() {
        assertCompilationFails("particlesJa006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=absent, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa007() throws Exception {
        checkSignature("particlesJa007.xsd");
    }

    /**
     * Legacy test case: particlesJa007.v
     */
    @Test
    @Tag("positive")
    public void particlesJa007_document() throws Exception {
        validDocument("particlesJa007.xsd", "particlesJa007.xml", "particlesja007-particlesJa007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa007_validationCheck() throws Exception {
        validationCheck("particlesJa007.xsd", "particlesJa007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=absent, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa008() throws Exception {
        checkSignature("particlesJa008.xsd");
    }

    /**
     * Legacy test case: particlesJa008.v
     */
    @Test
    @Tag("positive")
    public void particlesJa008_document() throws Exception {
        validDocument("particlesJa008.xsd", "particlesJa008.xml", "particlesja008-particlesJa008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa008_validationCheck() throws Exception {
        validationCheck("particlesJa008.xsd", "particlesJa008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=absent, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa009() throws Exception {
        checkSignature("particlesJa009.xsd");
    }

    /**
     * Legacy test case: particlesJa009.v
     */
    @Test
    @Tag("positive")
    public void particlesJa009_document() throws Exception {
        validDocument("particlesJa009.xsd", "particlesJa009.xml", "particlesja009-particlesJa009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa009_validationCheck() throws Exception {
        validationCheck("particlesJa009.xsd", "particlesJa009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=0, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa010() throws Exception {
        checkSignature("particlesJa010.xsd");
    }

    /**
     * Legacy test case: particlesJa010.v
     */
    @Test
    @Tag("positive")
    public void particlesJa010_document() throws Exception {
        validDocument("particlesJa010.xsd", "particlesJa010.xml", "particlesja010-particlesJa010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa010_validationCheck() throws Exception {
        validationCheck("particlesJa010.xsd", "particlesJa010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=1, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJa011() throws Exception {
        checkSignature("particlesJa011.xsd");
    }

    /**
     * Legacy test case: particlesJa011.v
     */
    @Test
    @Tag("positive")
    public void particlesJa011_document() throws Exception {
        validDocument("particlesJa011.xsd", "particlesJa011.xml", "particlesja011-particlesJa011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJa011_validationCheck() throws Exception {
        validationCheck("particlesJa011.xsd", "particlesJa011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * minOccurs=2, R's minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJa012() {
        assertCompilationFails("particlesJa012.xsd");
    }
}
