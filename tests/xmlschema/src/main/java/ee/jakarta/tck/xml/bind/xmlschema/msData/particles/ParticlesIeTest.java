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
public class ParticlesIeTest extends MultiSchemaTestSupport {

    public ParticlesIeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=unbounded, R maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe001() throws Exception {
        checkSignature("particlesIe001.xsd");
    }

    /**
     * Legacy test case: particlesIe001.v
     */
    @Test
    @Tag("positive")
    public void particlesIe001_document() throws Exception {
        validDocument("particlesIe001.xsd", "particlesIe001.xml", "particlesie001-particlesIe001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe001_validationCheck() throws Exception {
        validationCheck("particlesIe001.xsd", "particlesIe001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=unbounded, R maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe002() throws Exception {
        checkSignature("particlesIe002.xsd");
    }

    /**
     * Legacy test case: particlesIe002.v
     */
    @Test
    @Tag("positive")
    public void particlesIe002_document() throws Exception {
        validDocument("particlesIe002.xsd", "particlesIe002.xml", "particlesie002-particlesIe002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe002_validationCheck() throws Exception {
        validationCheck("particlesIe002.xsd", "particlesIe002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=unbounded, R maxOccurs=999999
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe003() throws Exception {
        checkSignature("particlesIe003.xsd");
    }

    /**
     * Legacy test case: particlesIe003.v
     */
    @Test
    @Tag("positive")
    public void particlesIe003_document() throws Exception {
        validDocument("particlesIe003.xsd", "particlesIe003.xml", "particlesie003-particlesIe003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe003_validationCheck() throws Exception {
        validationCheck("particlesIe003.xsd", "particlesIe003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=unbounded, R maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe004() throws Exception {
        checkSignature("particlesIe004.xsd");
    }

    /**
     * Legacy test case: particlesIe004.v
     */
    @Test
    @Tag("positive")
    public void particlesIe004_document() throws Exception {
        validDocument("particlesIe004.xsd", "particlesIe004.xml", "particlesie004-particlesIe004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe004_validationCheck() throws Exception {
        validationCheck("particlesIe004.xsd", "particlesIe004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=0, R maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe005() throws Exception {
        checkSignature("particlesIe005.xsd");
    }

    /**
     * Legacy test case: particlesIe005.v
     */
    @Test
    @Tag("positive")
    public void particlesIe005_document() throws Exception {
        validDocument("particlesIe005.xsd", "particlesIe005.xml", "particlesie005-particlesIe005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe005_validationCheck() throws Exception {
        validationCheck("particlesIe005.xsd", "particlesIe005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=0, R maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void particlesIe006() {
        assertCompilationFails("particlesIe006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=1, R maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe007() throws Exception {
        checkSignature("particlesIe007.xsd");
    }

    /**
     * Legacy test case: particlesIe007.v
     */
    @Test
    @Tag("positive")
    public void particlesIe007_document() throws Exception {
        validDocument("particlesIe007.xsd", "particlesIe007.xml", "particlesie007-particlesIe007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe007_validationCheck() throws Exception {
        validationCheck("particlesIe007.xsd", "particlesIe007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=1, R maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe008() throws Exception {
        checkSignature("particlesIe008.xsd");
    }

    /**
     * Legacy test case: particlesIe008.v
     */
    @Test
    @Tag("positive")
    public void particlesIe008_document() throws Exception {
        validDocument("particlesIe008.xsd", "particlesIe008.xml", "particlesie008-particlesIe008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe008_validationCheck() throws Exception {
        validationCheck("particlesIe008.xsd", "particlesIe008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=1, R maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesIe009() {
        assertCompilationFails("particlesIe009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=absent, R maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe010() throws Exception {
        checkSignature("particlesIe010.xsd");
    }

    /**
     * Legacy test case: particlesIe010.v
     */
    @Test
    @Tag("positive")
    public void particlesIe010_document() throws Exception {
        validDocument("particlesIe010.xsd", "particlesIe010.xml", "particlesie010-particlesIe010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe010_validationCheck() throws Exception {
        validationCheck("particlesIe010.xsd", "particlesIe010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=absent, R maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe011() throws Exception {
        checkSignature("particlesIe011.xsd");
    }

    /**
     * Legacy test case: particlesIe011.v
     */
    @Test
    @Tag("positive")
    public void particlesIe011_document() throws Exception {
        validDocument("particlesIe011.xsd", "particlesIe011.xml", "particlesie011-particlesIe011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe011_validationCheck() throws Exception {
        validationCheck("particlesIe011.xsd", "particlesIe011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=absent, R maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesIe012() {
        assertCompilationFails("particlesIe012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=absent, R maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe013() throws Exception {
        checkSignature("particlesIe013.xsd");
    }

    /**
     * Legacy test case: particlesIe013.v
     */
    @Test
    @Tag("positive")
    public void particlesIe013_document() throws Exception {
        validDocument("particlesIe013.xsd", "particlesIe013.xml", "particlesie013-particlesIe013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe013_validationCheck() throws Exception {
        validationCheck("particlesIe013.xsd", "particlesIe013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=0, R maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void particlesIe014() {
        assertCompilationFails("particlesIe014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=1, R maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe015() throws Exception {
        checkSignature("particlesIe015.xsd");
    }

    /**
     * Legacy test case: particlesIe015.v
     */
    @Test
    @Tag("positive")
    public void particlesIe015_document() throws Exception {
        validDocument("particlesIe015.xsd", "particlesIe015.xml", "particlesie015-particlesIe015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe015_validationCheck() throws Exception {
        validationCheck("particlesIe015.xsd", "particlesIe015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B maxOccurs=2, R maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIe016() throws Exception {
        checkSignature("particlesIe016.xsd");
    }

    /**
     * Legacy test case: particlesIe016.v
     */
    @Test
    @Tag("positive")
    public void particlesIe016_document() throws Exception {
        validDocument("particlesIe016.xsd", "particlesIe016.xml", "particlesie016-particlesIe016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIe016_validationCheck() throws Exception {
        validationCheck("particlesIe016.xsd", "particlesIe016.xml");
    }
}
