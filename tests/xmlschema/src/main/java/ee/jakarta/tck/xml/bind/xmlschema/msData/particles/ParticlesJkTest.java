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
public class ParticlesJkTest extends MultiSchemaTestSupport {

    public ParticlesJkTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJk001() {
        assertCompiles("particlesJk001.xsd");
    }

    /**
     * Legacy test case: particlesJk001.v
     */
    @Test
    @Tag("positive")
    public void particlesJk001_document() throws Exception {
        validDocument("particlesJk001.xsd", "particlesJk001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk001.xsd"),
                "particlesJk001.xml", "particlesJk001.xsd", "particlesJk001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJk002() {
        assertCompiles("particlesJk002.xsd");
    }

    /**
     * Legacy test case: particlesJk002.v
     */
    @Test
    @Tag("positive")
    public void particlesJk002_document() throws Exception {
        validDocument("particlesJk002.xsd", "particlesJk002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk002_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk002.xsd"),
                "particlesJk002.xml", "particlesJk002.xsd", "particlesJk002.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=999999
     */
    @Test
    @Tag("positive")
    public void particlesJk003() {
        assertCompiles("particlesJk003.xsd");
    }

    /**
     * Legacy test case: particlesJk003.v
     */
    @Test
    @Tag("positive")
    public void particlesJk003_document() throws Exception {
        validDocument("particlesJk003.xsd", "particlesJk003.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk003_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk003.xsd"),
                "particlesJk003.xml", "particlesJk003.xsd", "particlesJk003.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJk004() {
        assertCompiles("particlesJk004.xsd");
    }

    /**
     * Legacy test case: particlesJk004.v
     */
    @Test
    @Tag("positive")
    public void particlesJk004_document() throws Exception {
        validDocument("particlesJk004.xsd", "particlesJk004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk004_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk004.xsd"),
                "particlesJk004.xml", "particlesJk004.xsd", "particlesJk004.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJk005() {
        assertCompiles("particlesJk005.xsd");
    }

    /**
     * Legacy test case: particlesJk005.v
     */
    @Test
    @Tag("positive")
    public void particlesJk005_document() throws Exception {
        validDocument("particlesJk005.xsd", "particlesJk005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk005_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk005.xsd"),
                "particlesJk005.xml", "particlesJk005.xsd", "particlesJk005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesJk006() {
        assertCompilationFails("particlesJk006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJk007() {
        assertCompiles("particlesJk007.xsd");
    }

    /**
     * Legacy test case: particlesJk007.v
     */
    @Test
    @Tag("positive")
    public void particlesJk007_document() throws Exception {
        validDocument("particlesJk007.xsd", "particlesJk007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk007_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk007.xsd"),
                "particlesJk007.xml", "particlesJk007.xsd", "particlesJk007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJk008() {
        assertCompiles("particlesJk008.xsd");
    }

    /**
     * Legacy test case: particlesJk008.v
     */
    @Test
    @Tag("positive")
    public void particlesJk008_document() throws Exception {
        validDocument("particlesJk008.xsd", "particlesJk008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk008_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk008.xsd"),
                "particlesJk008.xml", "particlesJk008.xsd", "particlesJk008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJk009() {
        assertCompilationFails("particlesJk009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJk010() {
        assertCompiles("particlesJk010.xsd");
    }

    /**
     * Legacy test case: particlesJk010.v
     */
    @Test
    @Tag("positive")
    public void particlesJk010_document() throws Exception {
        validDocument("particlesJk010.xsd", "particlesJk010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk010_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk010.xsd"),
                "particlesJk010.xml", "particlesJk010.xsd", "particlesJk010.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJk011() {
        assertCompiles("particlesJk011.xsd");
    }

    /**
     * Legacy test case: particlesJk011.v
     */
    @Test
    @Tag("positive")
    public void particlesJk011_document() throws Exception {
        validDocument("particlesJk011.xsd", "particlesJk011.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk011_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk011.xsd"),
                "particlesJk011.xml", "particlesJk011.xsd", "particlesJk011.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJk012() {
        assertCompilationFails("particlesJk012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJk013() {
        assertCompiles("particlesJk013.xsd");
    }

    /**
     * Legacy test case: particlesJk013.v
     */
    @Test
    @Tag("positive")
    public void particlesJk013_document() throws Exception {
        validDocument("particlesJk013.xsd", "particlesJk013.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk013_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk013.xsd"),
                "particlesJk013.xml", "particlesJk013.xsd", "particlesJk013.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJk014() {
        assertCompilationFails("particlesJk014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJk015() {
        assertCompiles("particlesJk015.xsd");
    }

    /**
     * Legacy test case: particlesJk015.v
     */
    @Test
    @Tag("positive")
    public void particlesJk015_document() throws Exception {
        validDocument("particlesJk015.xsd", "particlesJk015.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk015_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk015.xsd"),
                "particlesJk015.xml", "particlesJk015.xsd", "particlesJk015.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's
     * targetNamespace=absent, B's maxOccurs=2, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJk016() {
        assertCompiles("particlesJk016.xsd");
    }

    /**
     * Legacy test case: particlesJk016.v
     */
    @Test
    @Tag("positive")
    public void particlesJk016_document() throws Exception {
        validDocument("particlesJk016.xsd", "particlesJk016.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJk016_validationCheck() throws Exception {
        validationCheck(List.of("particlesJk016.xsd"),
                "particlesJk016.xml", "particlesJk016.xsd", "particlesJk016.imp");
    }
}
