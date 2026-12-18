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
public class ParticlesIdTest extends MultiSchemaTestSupport {

    public ParticlesIdTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=0, R minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId001() throws Exception {
        checkSignature("particlesId001.xsd");
    }

    /**
     * Legacy test case: particlesId001.v
     */
    @Test
    @Tag("positive")
    public void particlesId001_document() throws Exception {
        validDocument("particlesId001.xsd", "particlesId001.xml", "particlesid001-particlesId001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId001_validationCheck() throws Exception {
        validationCheck("particlesId001.xsd", "particlesId001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=0, R minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId002() throws Exception {
        checkSignature("particlesId002.xsd");
    }

    /**
     * Legacy test case: particlesId002.v
     */
    @Test
    @Tag("positive")
    public void particlesId002_document() throws Exception {
        validDocument("particlesId002.xsd", "particlesId002.xml", "particlesid002-particlesId002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId002_validationCheck() throws Exception {
        validationCheck("particlesId002.xsd", "particlesId002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=1, R minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesId003() {
        assertCompilationFails("particlesId003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=1, R minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId004() throws Exception {
        checkSignature("particlesId004.xsd");
    }

    /**
     * Legacy test case: particlesId004.v
     */
    @Test
    @Tag("positive")
    public void particlesId004_document() throws Exception {
        validDocument("particlesId004.xsd", "particlesId004.xml", "particlesid004-particlesId004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId004_validationCheck() throws Exception {
        validationCheck("particlesId004.xsd", "particlesId004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=1, R minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId005() throws Exception {
        checkSignature("particlesId005.xsd");
    }

    /**
     * Legacy test case: particlesId005.v
     */
    @Test
    @Tag("positive")
    public void particlesId005_document() throws Exception {
        validDocument("particlesId005.xsd", "particlesId005.xml", "particlesid005-particlesId005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId005_validationCheck() throws Exception {
        validationCheck("particlesId005.xsd", "particlesId005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=absent, R minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesId006() {
        assertCompilationFails("particlesId006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=absent, R minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId007() throws Exception {
        checkSignature("particlesId007.xsd");
    }

    /**
     * Legacy test case: particlesId007.v
     */
    @Test
    @Tag("positive")
    public void particlesId007_document() throws Exception {
        validDocument("particlesId007.xsd", "particlesId007.xml", "particlesid007-particlesId007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId007_validationCheck() throws Exception {
        validationCheck("particlesId007.xsd", "particlesId007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=absent, R minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId008() throws Exception {
        checkSignature("particlesId008.xsd");
    }

    /**
     * Legacy test case: particlesId008.v
     */
    @Test
    @Tag("positive")
    public void particlesId008_document() throws Exception {
        validDocument("particlesId008.xsd", "particlesId008.xml", "particlesid008-particlesId008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId008_validationCheck() throws Exception {
        validationCheck("particlesId008.xsd", "particlesId008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=absent, R minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId009() throws Exception {
        checkSignature("particlesId009.xsd");
    }

    /**
     * Legacy test case: particlesId009.v
     */
    @Test
    @Tag("positive")
    public void particlesId009_document() throws Exception {
        validDocument("particlesId009.xsd", "particlesId009.xml", "particlesid009-particlesId009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId009_validationCheck() throws Exception {
        validationCheck("particlesId009.xsd", "particlesId009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=0, R minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId010() throws Exception {
        checkSignature("particlesId010.xsd");
    }

    /**
     * Legacy test case: particlesId010.v
     */
    @Test
    @Tag("positive")
    public void particlesId010_document() throws Exception {
        validDocument("particlesId010.xsd", "particlesId010.xml", "particlesid010-particlesId010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId010_validationCheck() throws Exception {
        validationCheck("particlesId010.xsd", "particlesId010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=1, R minOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesId011() throws Exception {
        checkSignature("particlesId011.xsd");
    }

    /**
     * Legacy test case: particlesId011.v
     */
    @Test
    @Tag("positive")
    public void particlesId011_document() throws Exception {
        validDocument("particlesId011.xsd", "particlesId011.xml", "particlesid011-particlesId011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesId011_validationCheck() throws Exception {
        validationCheck("particlesId011.xsd", "particlesId011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B minOccurs=2, R minOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesId012() {
        assertCompilationFails("particlesId012.xsd");
    }
}
