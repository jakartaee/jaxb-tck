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
public class ParticlesJjTest extends MultiSchemaTestSupport {

    public ParticlesJjTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJj001() throws Exception {
        checkSignature("particlesJj001.xsd");
    }

    /**
     * Legacy test case: particlesJj001.v
     */
    @Test
    @Tag("positive")
    public void particlesJj001_document() throws Exception {
        validDocument("particlesJj001.xsd", "particlesJj001.xml", "particlesjj001-particlesJj001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj001.xsd"),
                "particlesJj001.xml", "particlesJj001.xsd", "particlesJj001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJj002() {
        assertCompiles("particlesJj002.xsd");
    }

    /**
     * Legacy test case: particlesJj002.v
     */
    @Test
    @Tag("positive")
    public void particlesJj002_document() throws Exception {
        validDocument("particlesJj002.xsd", "particlesJj002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj002_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj002.xsd"),
                "particlesJj002.xml", "particlesJj002.xsd", "particlesJj002.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJj003() {
        assertCompilationFails("particlesJj003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJj004() {
        assertCompiles("particlesJj004.xsd");
    }

    /**
     * Legacy test case: particlesJj004.v
     */
    @Test
    @Tag("positive")
    public void particlesJj004_document() throws Exception {
        validDocument("particlesJj004.xsd", "particlesJj004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj004_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj004.xsd"),
                "particlesJj004.xml", "particlesJj004.xsd", "particlesJj004.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    public void particlesJj005() {
        assertCompiles("particlesJj005.xsd");
    }

    /**
     * Legacy test case: particlesJj005.v
     */
    @Test
    @Tag("positive")
    public void particlesJj005_document() throws Exception {
        validDocument("particlesJj005.xsd", "particlesJj005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj005_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj005.xsd"),
                "particlesJj005.xml", "particlesJj005.xsd", "particlesJj005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJj006() {
        assertCompilationFails("particlesJj006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJj007() {
        assertCompiles("particlesJj007.xsd");
    }

    /**
     * Legacy test case: particlesJj007.v
     */
    @Test
    @Tag("positive")
    public void particlesJj007_document() throws Exception {
        validDocument("particlesJj007.xsd", "particlesJj007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj007_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj007.xsd"),
                "particlesJj007.xml", "particlesJj007.xsd", "particlesJj007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    public void particlesJj008() {
        assertCompiles("particlesJj008.xsd");
    }

    /**
     * Legacy test case: particlesJj008.v
     */
    @Test
    @Tag("positive")
    public void particlesJj008_document() throws Exception {
        validDocument("particlesJj008.xsd", "particlesJj008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj008_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj008.xsd"),
                "particlesJj008.xml", "particlesJj008.xsd", "particlesJj008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJj009() {
        assertCompiles("particlesJj009.xsd");
    }

    /**
     * Legacy test case: particlesJj009.v
     */
    @Test
    @Tag("positive")
    public void particlesJj009_document() throws Exception {
        validDocument("particlesJj009.xsd", "particlesJj009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj009_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj009.xsd"),
                "particlesJj009.xml", "particlesJj009.xsd", "particlesJj009.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJj010() {
        assertCompiles("particlesJj010.xsd");
    }

    /**
     * Legacy test case: particlesJj010.v
     */
    @Test
    @Tag("positive")
    public void particlesJj010_document() throws Exception {
        validDocument("particlesJj010.xsd", "particlesJj010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj010_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj010.xsd"),
                "particlesJj010.xml", "particlesJj010.xsd", "particlesJj010.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJj011() {
        assertCompiles("particlesJj011.xsd");
    }

    /**
     * Legacy test case: particlesJj011.v
     */
    @Test
    @Tag("positive")
    public void particlesJj011_document() throws Exception {
        validDocument("particlesJj011.xsd", "particlesJj011.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJj011_validationCheck() throws Exception {
        validationCheck(List.of("particlesJj011.xsd"),
                "particlesJj011.xml", "particlesJj011.xsd", "particlesJj011.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=2, R's minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJj012() {
        assertCompilationFails("particlesJj012.xsd");
    }
}
