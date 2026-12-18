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
public class ParticlesJdTest extends MultiSchemaTestSupport {

    public ParticlesJdTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=unbounded, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd001() throws Exception {
        checkSignature("particlesJd001.xsd");
    }

    /**
     * Legacy test case: particlesJd001.v
     */
    @Test
    @Tag("positive")
    public void particlesJd001_document() throws Exception {
        validDocument("particlesJd001.xsd", "particlesJd001.xml", "particlesjd001-particlesJd001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd001_validationCheck() throws Exception {
        validationCheck("particlesJd001.xsd", "particlesJd001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=unbounded, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd002() throws Exception {
        checkSignature("particlesJd002.xsd");
    }

    /**
     * Legacy test case: particlesJd002.v
     */
    @Test
    @Tag("positive")
    public void particlesJd002_document() throws Exception {
        validDocument("particlesJd002.xsd", "particlesJd002.xml", "particlesjd002-particlesJd002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd002_validationCheck() throws Exception {
        validationCheck("particlesJd002.xsd", "particlesJd002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=unbounded, R's maxOccurs=999999
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd003() throws Exception {
        checkSignature("particlesJd003.xsd");
    }

    /**
     * Legacy test case: particlesJd003.v
     */
    @Test
    @Tag("positive")
    public void particlesJd003_document() throws Exception {
        validDocument("particlesJd003.xsd", "particlesJd003.xml", "particlesjd003-particlesJd003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd003_validationCheck() throws Exception {
        validationCheck("particlesJd003.xsd", "particlesJd003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=unbounded, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd004() throws Exception {
        checkSignature("particlesJd004.xsd");
    }

    /**
     * Legacy test case: particlesJd004.v
     */
    @Test
    @Tag("positive")
    public void particlesJd004_document() throws Exception {
        validDocument("particlesJd004.xsd", "particlesJd004.xml", "particlesjd004-particlesJd004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd004_validationCheck() throws Exception {
        validationCheck("particlesJd004.xsd", "particlesJd004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=0, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd005() throws Exception {
        checkSignature("particlesJd005.xsd");
    }

    /**
     * Legacy test case: particlesJd005.v
     */
    @Test
    @Tag("positive")
    public void particlesJd005_document() throws Exception {
        validDocument("particlesJd005.xsd", "particlesJd005.xml", "particlesjd005-particlesJd005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd005_validationCheck() throws Exception {
        validationCheck("particlesJd005.xsd", "particlesJd005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=0, R's maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesJd006() {
        assertCompilationFails("particlesJd006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd007() throws Exception {
        checkSignature("particlesJd007.xsd");
    }

    /**
     * Legacy test case: particlesJd007.v
     */
    @Test
    @Tag("positive")
    public void particlesJd007_document() throws Exception {
        validDocument("particlesJd007.xsd", "particlesJd007.xml", "particlesjd007-particlesJd007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd007_validationCheck() throws Exception {
        validationCheck("particlesJd007.xsd", "particlesJd007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd008() throws Exception {
        checkSignature("particlesJd008.xsd");
    }

    /**
     * Legacy test case: particlesJd008.v
     */
    @Test
    @Tag("positive")
    public void particlesJd008_document() throws Exception {
        validDocument("particlesJd008.xsd", "particlesJd008.xml", "particlesjd008-particlesJd008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd008_validationCheck() throws Exception {
        validationCheck("particlesJd008.xsd", "particlesJd008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJd009() {
        assertCompilationFails("particlesJd009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd010() throws Exception {
        checkSignature("particlesJd010.xsd");
    }

    /**
     * Legacy test case: particlesJd010.v
     */
    @Test
    @Tag("positive")
    public void particlesJd010_document() throws Exception {
        validDocument("particlesJd010.xsd", "particlesJd010.xml", "particlesjd010-particlesJd010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd010_validationCheck() throws Exception {
        validationCheck("particlesJd010.xsd", "particlesJd010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd011() throws Exception {
        checkSignature("particlesJd011.xsd");
    }

    /**
     * Legacy test case: particlesJd011.v
     */
    @Test
    @Tag("positive")
    public void particlesJd011_document() throws Exception {
        validDocument("particlesJd011.xsd", "particlesJd011.xml", "particlesjd011-particlesJd011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd011_validationCheck() throws Exception {
        validationCheck("particlesJd011.xsd", "particlesJd011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJd012() {
        assertCompilationFails("particlesJd012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=absent, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd013() throws Exception {
        checkSignature("particlesJd013.xsd");
    }

    /**
     * Legacy test case: particlesJd013.v
     */
    @Test
    @Tag("positive")
    public void particlesJd013_document() throws Exception {
        validDocument("particlesJd013.xsd", "particlesJd013.xml", "particlesjd013-particlesJd013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd013_validationCheck() throws Exception {
        validationCheck("particlesJd013.xsd", "particlesJd013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=0, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJd014() {
        assertCompilationFails("particlesJd014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd015() throws Exception {
        checkSignature("particlesJd015.xsd");
    }

    /**
     * Legacy test case: particlesJd015.v
     */
    @Test
    @Tag("positive")
    public void particlesJd015_document() throws Exception {
        validDocument("particlesJd015.xsd", "particlesJd015.xml", "particlesjd015-particlesJd015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd015_validationCheck() throws Exception {
        validationCheck("particlesJd015.xsd", "particlesJd015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=absent,
     * B's maxOccurs=2, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJd016() throws Exception {
        checkSignature("particlesJd016.xsd");
    }

    /**
     * Legacy test case: particlesJd016.v
     */
    @Test
    @Tag("positive")
    public void particlesJd016_document() throws Exception {
        validDocument("particlesJd016.xsd", "particlesJd016.xml", "particlesjd016-particlesJd016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJd016_validationCheck() throws Exception {
        validationCheck("particlesJd016.xsd", "particlesJd016.xml");
    }
}
