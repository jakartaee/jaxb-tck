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
public class ParticlesJfTest extends MultiSchemaTestSupport {

    public ParticlesJfTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJf001() {
        assertCompiles("particlesJf001.xsd");
    }

    /**
     * Legacy test case: particlesJf001.v
     */
    @Test
    @Tag("positive")
    public void particlesJf001_document() throws Exception {
        validDocument("particlesJf001.xsd", "particlesJf001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf001.xsd"),
                "particlesJf001.xml", "particlesJf001.xsd", "particlesJf001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJf002() {
        assertCompiles("particlesJf002.xsd");
    }

    /**
     * Legacy test case: particlesJf002.v
     */
    @Test
    @Tag("positive")
    public void particlesJf002_document() throws Exception {
        validDocument("particlesJf002.xsd", "particlesJf002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf002_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf002.xsd"),
                "particlesJf002.xml", "particlesJf002.xsd", "particlesJf002.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=999999
     */
    @Test
    @Tag("positive")
    public void particlesJf003() {
        assertCompiles("particlesJf003.xsd");
    }

    /**
     * Legacy test case: particlesJf003.v
     */
    @Test
    @Tag("positive")
    public void particlesJf003_document() throws Exception {
        validDocument("particlesJf003.xsd", "particlesJf003.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf003_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf003.xsd"),
                "particlesJf003.xml", "particlesJf003.xsd", "particlesJf003.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=unbounded, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJf004() {
        assertCompiles("particlesJf004.xsd");
    }

    /**
     * Legacy test case: particlesJf004.v
     */
    @Test
    @Tag("positive")
    public void particlesJf004_document() throws Exception {
        validDocument("particlesJf004.xsd", "particlesJf004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf004_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf004.xsd"),
                "particlesJf004.xml", "particlesJf004.xsd", "particlesJf004.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJf005() {
        assertCompiles("particlesJf005.xsd");
    }

    /**
     * Legacy test case: particlesJf005.v
     */
    @Test
    @Tag("positive")
    public void particlesJf005_document() throws Exception {
        validDocument("particlesJf005.xsd", "particlesJf005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf005_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf005.xsd"),
                "particlesJf005.xml", "particlesJf005.xsd", "particlesJf005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesJf006() {
        assertCompilationFails("particlesJf006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJf007() {
        assertCompiles("particlesJf007.xsd");
    }

    /**
     * Legacy test case: particlesJf007.v
     */
    @Test
    @Tag("positive")
    public void particlesJf007_document() throws Exception {
        validDocument("particlesJf007.xsd", "particlesJf007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf007_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf007.xsd"),
                "particlesJf007.xml", "particlesJf007.xsd", "particlesJf007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJf008() {
        assertCompiles("particlesJf008.xsd");
    }

    /**
     * Legacy test case: particlesJf008.v
     */
    @Test
    @Tag("positive")
    public void particlesJf008_document() throws Exception {
        validDocument("particlesJf008.xsd", "particlesJf008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf008_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf008.xsd"),
                "particlesJf008.xml", "particlesJf008.xsd", "particlesJf008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJf009() {
        assertCompilationFails("particlesJf009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJf010() {
        assertCompiles("particlesJf010.xsd");
    }

    /**
     * Legacy test case: particlesJf010.v
     */
    @Test
    @Tag("positive")
    public void particlesJf010_document() throws Exception {
        validDocument("particlesJf010.xsd", "particlesJf010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf010_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf010.xsd"),
                "particlesJf010.xml", "particlesJf010.xsd", "particlesJf010.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJf011() {
        assertCompiles("particlesJf011.xsd");
    }

    /**
     * Legacy test case: particlesJf011.v
     */
    @Test
    @Tag("positive")
    public void particlesJf011_document() throws Exception {
        validDocument("particlesJf011.xsd", "particlesJf011.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf011_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf011.xsd"),
                "particlesJf011.xml", "particlesJf011.xsd", "particlesJf011.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJf012() {
        assertCompilationFails("particlesJf012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=absent, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJf013() {
        assertCompiles("particlesJf013.xsd");
    }

    /**
     * Legacy test case: particlesJf013.v
     */
    @Test
    @Tag("positive")
    public void particlesJf013_document() throws Exception {
        validDocument("particlesJf013.xsd", "particlesJf013.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf013_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf013.xsd"),
                "particlesJf013.xml", "particlesJf013.xsd", "particlesJf013.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=0, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJf014() {
        assertCompilationFails("particlesJf014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJf015() {
        assertCompiles("particlesJf015.xsd");
    }

    /**
     * Legacy test case: particlesJf015.v
     */
    @Test
    @Tag("positive")
    public void particlesJf015_document() throws Exception {
        validDocument("particlesJf015.xsd", "particlesJf015.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf015_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf015.xsd"),
                "particlesJf015.xml", "particlesJf015.xsd", "particlesJf015.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=ref of
     * an elt from different targetNS, B's maxOccurs=2, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    public void particlesJf016() {
        assertCompiles("particlesJf016.xsd");
    }

    /**
     * Legacy test case: particlesJf016.v
     */
    @Test
    @Tag("positive")
    public void particlesJf016_document() throws Exception {
        validDocument("particlesJf016.xsd", "particlesJf016.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJf016_validationCheck() throws Exception {
        validationCheck(List.of("particlesJf016.xsd"),
                "particlesJf016.xml", "particlesJf016.xsd", "particlesJf016.imp");
    }
}
