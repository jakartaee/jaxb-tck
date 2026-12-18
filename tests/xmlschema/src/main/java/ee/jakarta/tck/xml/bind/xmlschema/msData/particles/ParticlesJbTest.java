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
public class ParticlesJbTest extends MultiSchemaTestSupport {

    public ParticlesJbTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=unbounded, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb001() throws Exception {
        checkSignature("particlesJb001.xsd");
    }

    /**
     * Legacy test case: particlesJb001.v
     */
    @Test
    @Tag("positive")
    public void particlesJb001_document() throws Exception {
        validDocument("particlesJb001.xsd", "particlesJb001.xml", "particlesjb001-particlesJb001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb001_validationCheck() throws Exception {
        validationCheck("particlesJb001.xsd", "particlesJb001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=unbounded, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb002() throws Exception {
        checkSignature("particlesJb002.xsd");
    }

    /**
     * Legacy test case: particlesJb002.v
     */
    @Test
    @Tag("positive")
    public void particlesJb002_document() throws Exception {
        validDocument("particlesJb002.xsd", "particlesJb002.xml", "particlesjb002-particlesJb002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb002_validationCheck() throws Exception {
        validationCheck("particlesJb002.xsd", "particlesJb002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=unbounded, R's maxOccurs=999999
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb003() throws Exception {
        checkSignature("particlesJb003.xsd");
    }

    /**
     * Legacy test case: particlesJb003.v
     */
    @Test
    @Tag("positive")
    public void particlesJb003_document() throws Exception {
        validDocument("particlesJb003.xsd", "particlesJb003.xml", "particlesjb003-particlesJb003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb003_validationCheck() throws Exception {
        validationCheck("particlesJb003.xsd", "particlesJb003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=unbounded, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb004() throws Exception {
        checkSignature("particlesJb004.xsd");
    }

    /**
     * Legacy test case: particlesJb004.v
     */
    @Test
    @Tag("positive")
    public void particlesJb004_document() throws Exception {
        validDocument("particlesJb004.xsd", "particlesJb004.xml", "particlesjb004-particlesJb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb004_validationCheck() throws Exception {
        validationCheck("particlesJb004.xsd", "particlesJb004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=0, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb005() throws Exception {
        checkSignature("particlesJb005.xsd");
    }

    /**
     * Legacy test case: particlesJb005.v
     */
    @Test
    @Tag("positive")
    public void particlesJb005_document() throws Exception {
        validDocument("particlesJb005.xsd", "particlesJb005.xml", "particlesjb005-particlesJb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb005_validationCheck() throws Exception {
        validationCheck("particlesJb005.xsd", "particlesJb005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=0, R's maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesJb006() {
        assertCompilationFails("particlesJb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb007() throws Exception {
        checkSignature("particlesJb007.xsd");
    }

    /**
     * Legacy test case: particlesJb007.v
     */
    @Test
    @Tag("positive")
    public void particlesJb007_document() throws Exception {
        validDocument("particlesJb007.xsd", "particlesJb007.xml", "particlesjb007-particlesJb007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb007_validationCheck() throws Exception {
        validationCheck("particlesJb007.xsd", "particlesJb007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb008() throws Exception {
        checkSignature("particlesJb008.xsd");
    }

    /**
     * Legacy test case: particlesJb008.v
     */
    @Test
    @Tag("positive")
    public void particlesJb008_document() throws Exception {
        validDocument("particlesJb008.xsd", "particlesJb008.xml", "particlesjb008-particlesJb008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb008_validationCheck() throws Exception {
        validationCheck("particlesJb008.xsd", "particlesJb008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJb009() {
        assertCompilationFails("particlesJb009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb010() throws Exception {
        checkSignature("particlesJb010.xsd");
    }

    /**
     * Legacy test case: particlesJb010.v
     */
    @Test
    @Tag("positive")
    public void particlesJb010_document() throws Exception {
        validDocument("particlesJb010.xsd", "particlesJb010.xml", "particlesjb010-particlesJb010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb010_validationCheck() throws Exception {
        validationCheck("particlesJb010.xsd", "particlesJb010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=absent, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb011() throws Exception {
        checkSignature("particlesJb011.xsd");
    }

    /**
     * Legacy test case: particlesJb011.v
     */
    @Test
    @Tag("positive")
    public void particlesJb011_document() throws Exception {
        validDocument("particlesJb011.xsd", "particlesJb011.xml", "particlesjb011-particlesJb011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb011_validationCheck() throws Exception {
        validationCheck("particlesJb011.xsd", "particlesJb011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=absent, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJb012() {
        assertCompilationFails("particlesJb012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=absent, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb013() throws Exception {
        checkSignature("particlesJb013.xsd");
    }

    /**
     * Legacy test case: particlesJb013.v
     */
    @Test
    @Tag("positive")
    public void particlesJb013_document() throws Exception {
        validDocument("particlesJb013.xsd", "particlesJb013.xml", "particlesjb013-particlesJb013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb013_validationCheck() throws Exception {
        validationCheck("particlesJb013.xsd", "particlesJb013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=0, R's maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesJb014() {
        assertCompilationFails("particlesJb014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=1, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb015() throws Exception {
        checkSignature("particlesJb015.xsd");
    }

    /**
     * Legacy test case: particlesJb015.v
     */
    @Test
    @Tag("positive")
    public void particlesJb015_document() throws Exception {
        validDocument("particlesJb015.xsd", "particlesJb015.xml", "particlesjb015-particlesJb015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb015_validationCheck() throws Exception {
        validationCheck("particlesJb015.xsd", "particlesJb015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##any, R's targetNamespace=foo, B's
     * maxOccurs=2, R's maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJb016() throws Exception {
        checkSignature("particlesJb016.xsd");
    }

    /**
     * Legacy test case: particlesJb016.v
     */
    @Test
    @Tag("positive")
    public void particlesJb016_document() throws Exception {
        validDocument("particlesJb016.xsd", "particlesJb016.xml", "particlesjb016-particlesJb016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJb016_validationCheck() throws Exception {
        validationCheck("particlesJb016.xsd", "particlesJb016.xml");
    }
}
