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
public class ParticlesJeTest extends MultiSchemaTestSupport {

    public ParticlesJeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJe001() throws Exception {
        checkSignature("particlesJe001.xsd");
    }

    /**
     * Legacy test case: particlesJe001.v
     */
    @Test
    @Tag("positive")
    public void particlesJe001_document() throws Exception {
        validDocument("particlesJe001.xsd", "particlesJe001.xml", "particlesje001-particlesJe001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe001.xsd"),
                "particlesJe001.xml", "particlesJe001.xsd", "particlesJe001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJe002() {
        assertCompiles("particlesJe002.xsd");
    }

    /**
     * Legacy test case: particlesJe002.v
     */
    @Test
    @Tag("positive")
    public void particlesJe002_document() throws Exception {
        validDocument("particlesJe002.xsd", "particlesJe002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe002_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe002.xsd"),
                "particlesJe002.xml", "particlesJe002.xsd", "particlesJe002.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJe003() {
        assertCompilationFails("particlesJe003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJe004() {
        assertCompiles("particlesJe004.xsd");
    }

    /**
     * Legacy test case: particlesJe004.v
     */
    @Test
    @Tag("positive")
    public void particlesJe004_document() throws Exception {
        validDocument("particlesJe004.xsd", "particlesJe004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe004_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe004.xsd"),
                "particlesJe004.xml", "particlesJe004.xsd", "particlesJe004.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    public void particlesJe005() {
        assertCompiles("particlesJe005.xsd");
    }

    /**
     * Legacy test case: particlesJe005.v
     */
    @Test
    @Tag("positive")
    public void particlesJe005_document() throws Exception {
        validDocument("particlesJe005.xsd", "particlesJe005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe005_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe005.xsd"),
                "particlesJe005.xml", "particlesJe005.xsd", "particlesJe005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJe006() {
        assertCompilationFails("particlesJe006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJe007() {
        assertCompiles("particlesJe007.xsd");
    }

    /**
     * Legacy test case: particlesJe007.v
     */
    @Test
    @Tag("positive")
    public void particlesJe007_document() throws Exception {
        validDocument("particlesJe007.xsd", "particlesJe007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe007_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe007.xsd"),
                "particlesJe007.xml", "particlesJe007.xsd", "particlesJe007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    public void particlesJe008() {
        assertCompiles("particlesJe008.xsd");
    }

    /**
     * Legacy test case: particlesJe008.v
     */
    @Test
    @Tag("positive")
    public void particlesJe008_document() throws Exception {
        validDocument("particlesJe008.xsd", "particlesJe008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe008_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe008.xsd"),
                "particlesJe008.xml", "particlesJe008.xsd", "particlesJe008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=absent, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJe009() {
        assertCompiles("particlesJe009.xsd");
    }

    /**
     * Legacy test case: particlesJe009.v
     */
    @Test
    @Tag("positive")
    public void particlesJe009_document() throws Exception {
        validDocument("particlesJe009.xsd", "particlesJe009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe009_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe009.xsd"),
                "particlesJe009.xml", "particlesJe009.xsd", "particlesJe009.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=0, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJe010() {
        assertCompiles("particlesJe010.xsd");
    }

    /**
     * Legacy test case: particlesJe010.v
     */
    @Test
    @Tag("positive")
    public void particlesJe010_document() throws Exception {
        validDocument("particlesJe010.xsd", "particlesJe010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe010_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe010.xsd"),
                "particlesJe010.xml", "particlesJe010.xsd", "particlesJe010.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=1, R's minOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJe011() {
        assertCompiles("particlesJe011.xsd");
    }

    /**
     * Legacy test case: particlesJe011.v
     */
    @Test
    @Tag("positive")
    public void particlesJe011_document() throws Exception {
        validDocument("particlesJe011.xsd", "particlesJe011.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJe011_validationCheck() throws Exception {
        validationCheck(List.of("particlesJe011.xsd"),
                "particlesJe011.xml", "particlesJe011.xsd", "particlesJe011.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's minOccurs=2, R's minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJe012() {
        assertCompilationFails("particlesJe012.xsd");
    }
}
