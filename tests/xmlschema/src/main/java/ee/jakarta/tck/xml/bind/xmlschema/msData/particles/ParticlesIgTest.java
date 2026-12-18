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
public class ParticlesIgTest extends MultiSchemaTestSupport {

    public ParticlesIgTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=substitution, R disallowed
     * substitutions=substitution
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg001() throws Exception {
        checkSignature("particlesIg001.xsd");
    }

    /**
     * Legacy test case: particlesIg001.v
     */
    @Test
    @Tag("positive")
    public void particlesIg001_document() throws Exception {
        validDocument("particlesIg001.xsd", "particlesIg001.xml", "particlesig001-particlesIg001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg001_validationCheck() throws Exception {
        validationCheck("particlesIg001.xsd", "particlesIg001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=extension, R disallowed
     * substitutions=extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg002() throws Exception {
        checkSignature("particlesIg002.xsd");
    }

    /**
     * Legacy test case: particlesIg002.v
     */
    @Test
    @Tag("positive")
    public void particlesIg002_document() throws Exception {
        validDocument("particlesIg002.xsd", "particlesIg002.xml", "particlesig002-particlesIg002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg002_validationCheck() throws Exception {
        validationCheck("particlesIg002.xsd", "particlesIg002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=restriction, R disallowed
     * substitutions=restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg003() throws Exception {
        checkSignature("particlesIg003.xsd");
    }

    /**
     * Legacy test case: particlesIg003.v
     */
    @Test
    @Tag("positive")
    public void particlesIg003_document() throws Exception {
        validDocument("particlesIg003.xsd", "particlesIg003.xml", "particlesig003-particlesIg003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg003_validationCheck() throws Exception {
        validationCheck("particlesIg003.xsd", "particlesIg003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=#all, R disallowed substitutions=sub,
     * ext, res
     */
    @Test
    @Tag("negative")
    public void particlesIg004() {
        assertCompilationFails("particlesIg004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, ext, res, R disallowed
     * substitutions=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg005() throws Exception {
        checkSignature("particlesIg005.xsd");
    }

    /**
     * Legacy test case: particlesIg005.v
     */
    @Test
    @Tag("positive")
    public void particlesIg005_document() throws Exception {
        validDocument("particlesIg005.xsd", "particlesIg005.xml", "particlesig005-particlesIg005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg005_validationCheck() throws Exception {
        validationCheck("particlesIg005.xsd", "particlesIg005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, ext, res, R disallowed
     * substitutions=sub
     */
    @Test
    @Tag("negative")
    public void particlesIg006() {
        assertCompilationFails("particlesIg006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=#all, R disallowed substitutions=sub,
     * ext
     */
    @Test
    @Tag("negative")
    public void particlesIg007() {
        assertCompilationFails("particlesIg007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, ext, res, R disallowed
     * substitutions=res
     */
    @Test
    @Tag("negative")
    public void particlesIg008() {
        assertCompilationFails("particlesIg008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=ext, res, R disallowed
     * substitutions=ext, sub
     */
    @Test
    @Tag("negative")
    public void particlesIg009() {
        assertCompilationFails("particlesIg009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub , R disallowed substitutions=res
     */
    @Test
    @Tag("negative")
    public void particlesIg010() {
        assertCompilationFails("particlesIg010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=res, sub, R disallowed
     * substitutions=res, sub, ext
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg011() throws Exception {
        checkSignature("particlesIg011.xsd");
    }

    /**
     * Legacy test case: particlesIg011.v
     */
    @Test
    @Tag("positive")
    public void particlesIg011_document() throws Exception {
        validDocument("particlesIg011.xsd", "particlesIg011.xml", "particlesig011-particlesIg011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg011_validationCheck() throws Exception {
        validationCheck("particlesIg011.xsd", "particlesIg011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, ext , R disallowed
     * substitutions=#all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg012() throws Exception {
        checkSignature("particlesIg012.xsd");
    }

    /**
     * Legacy test case: particlesIg012.v
     */
    @Test
    @Tag("positive")
    public void particlesIg012_document() throws Exception {
        validDocument("particlesIg012.xsd", "particlesIg012.xml", "particlesig012-particlesIg012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg012_validationCheck() throws Exception {
        validationCheck("particlesIg012.xsd", "particlesIg012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, R disallowed substitutions=absent
     */
    @Test
    @Tag("negative")
    public void particlesIg013() {
        assertCompilationFails("particlesIg013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=absent, R disallowed substitutions=sub
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg014() throws Exception {
        checkSignature("particlesIg014.xsd");
    }

    /**
     * Legacy test case: particlesIg014.v
     */
    @Test
    @Tag("positive")
    public void particlesIg014_document() throws Exception {
        validDocument("particlesIg014.xsd", "particlesIg014.xml", "particlesig014-particlesIg014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg014_validationCheck() throws Exception {
        validationCheck("particlesIg014.xsd", "particlesIg014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=empty, R disallowed substitutions=sub
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIg015() throws Exception {
        checkSignature("particlesIg015.xsd");
    }

    /**
     * Legacy test case: particlesIg015.v
     */
    @Test
    @Tag("positive")
    public void particlesIg015_document() throws Exception {
        validDocument("particlesIg015.xsd", "particlesIg015.xml", "particlesig015-particlesIg015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIg015_validationCheck() throws Exception {
        validationCheck("particlesIg015.xsd", "particlesIg015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B disallowed substitutions=sub, R disallowed substitutions=empty
     */
    @Test
    @Tag("negative")
    public void particlesIg016() {
        assertCompilationFails("particlesIg016.xsd");
    }
}
