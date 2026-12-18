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
public class ParticlesEbTest extends MultiSchemaTestSupport {

    public ParticlesEbTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb001() throws Exception {
        checkSignature("particlesEb001.xsd");
    }

    /**
     * Legacy test case: particlesEb001.v
     */
    @Test
    @Tag("positive")
    public void particlesEb001_document() throws Exception {
        validDocument("particlesEb001.xsd", "particlesEb001.xml", "particleseb001-particlesEb001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb001_validationCheck() throws Exception {
        validationCheck("particlesEb001.xsd", "particlesEb001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb002() throws Exception {
        checkSignature("particlesEb002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb003() throws Exception {
        checkSignature("particlesEb003.xsd");
    }

    /**
     * Legacy test case: particlesEb003.v
     */
    @Test
    @Tag("positive")
    public void particlesEb003_document() throws Exception {
        validDocument("particlesEb003.xsd", "particlesEb003.xml", "particleseb003-particlesEb003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb003_validationCheck() throws Exception {
        validationCheck("particlesEb003.xsd", "particlesEb003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb004() throws Exception {
        checkSignature("particlesEb004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb005() throws Exception {
        checkSignature("particlesEb005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb006() throws Exception {
        checkSignature("particlesEb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=sequence (a,b), and the instant XML has ( x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb007() throws Exception {
        checkSignature("particlesEb007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb008() throws Exception {
        checkSignature("particlesEb008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb009() throws Exception {
        checkSignature("particlesEb009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb010() throws Exception {
        checkSignature("particlesEb010.xsd");
    }

    /**
     * Legacy test case: particlesEb010.v
     */
    @Test
    @Tag("positive")
    public void particlesEb010_document() throws Exception {
        validDocument("particlesEb010.xsd", "particlesEb010.xml", "particleseb010-particlesEb010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb010_validationCheck() throws Exception {
        validationCheck("particlesEb010.xsd", "particlesEb010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb011() throws Exception {
        checkSignature("particlesEb011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb012() throws Exception {
        checkSignature("particlesEb012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb013() throws Exception {
        checkSignature("particlesEb013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=sequence (a,b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb014() throws Exception {
        checkSignature("particlesEb014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=absent, content=sequence (a,b)
     */
    @Test
    @Tag("negative")
    public void particlesEb015() {
        assertCompilationFails("particlesEb015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb017() throws Exception {
        checkSignature("particlesEb017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb018() throws Exception {
        checkSignature("particlesEb018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb019() throws Exception {
        checkSignature("particlesEb019.xsd");
    }

    /**
     * Legacy test case: particlesEb019.v
     */
    @Test
    @Tag("positive")
    public void particlesEb019_document() throws Exception {
        validDocument("particlesEb019.xsd", "particlesEb019.xml", "particleseb019-particlesEb019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb019_validationCheck() throws Exception {
        validationCheck("particlesEb019.xsd", "particlesEb019.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb020() throws Exception {
        checkSignature("particlesEb020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb021() throws Exception {
        checkSignature("particlesEb021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb022() throws Exception {
        checkSignature("particlesEb022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=sequence (a,b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb023() throws Exception {
        checkSignature("particlesEb023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb024() throws Exception {
        checkSignature("particlesEb024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb025() throws Exception {
        checkSignature("particlesEb025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb026() throws Exception {
        checkSignature("particlesEb026.xsd");
    }

    /**
     * Legacy test case: particlesEb026.v
     */
    @Test
    @Tag("positive")
    public void particlesEb026_document() throws Exception {
        validDocument("particlesEb026.xsd", "particlesEb026.xml", "particleseb026-particlesEb026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb026_validationCheck() throws Exception {
        validationCheck("particlesEb026.xsd", "particlesEb026.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb027() throws Exception {
        checkSignature("particlesEb027.xsd");
    }

    /**
     * Legacy test case: particlesEb027.v
     */
    @Test
    @Tag("positive")
    public void particlesEb027_document() throws Exception {
        validDocument("particlesEb027.xsd", "particlesEb027.xml", "particleseb027-particlesEb027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb027_validationCheck() throws Exception {
        validationCheck("particlesEb027.xsd", "particlesEb027.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb028() throws Exception {
        checkSignature("particlesEb028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb029() throws Exception {
        checkSignature("particlesEb029.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has (a,b,a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb030() throws Exception {
        checkSignature("particlesEb030.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=sequence (a,b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb031() throws Exception {
        checkSignature("particlesEb031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb032() throws Exception {
        checkSignature("particlesEb032.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb033() throws Exception {
        checkSignature("particlesEb033.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (b,a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb034() throws Exception {
        checkSignature("particlesEb034.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb035() throws Exception {
        checkSignature("particlesEb035.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb036() throws Exception {
        checkSignature("particlesEb036.xsd");
    }

    /**
     * Legacy test case: particlesEb036.v
     */
    @Test
    @Tag("positive")
    public void particlesEb036_document() throws Exception {
        validDocument("particlesEb036.xsd", "particlesEb036.xml", "particleseb036-particlesEb036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb036_validationCheck() throws Exception {
        validationCheck("particlesEb036.xsd", "particlesEb036.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (a,b,a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb037() throws Exception {
        checkSignature("particlesEb037.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (a,b,a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb038() throws Exception {
        checkSignature("particlesEb038.xsd");
    }

    /**
     * Legacy test case: particlesEb038.v
     */
    @Test
    @Tag("positive")
    public void particlesEb038_document() throws Exception {
        validDocument("particlesEb038.xsd", "particlesEb038.xml", "particleseb038-particlesEb038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb038_validationCheck() throws Exception {
        validationCheck("particlesEb038.xsd", "particlesEb038.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=sequence (a,b), and the instant XML has (x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb039() throws Exception {
        checkSignature("particlesEb039.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : invalid restriction of a
     * content model from within the content model
     */
    @Test
    @Tag("negative")
    public void particlesEb040() {
        assertCompilationFails("particlesEb040.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Valid restriction of a
     * content model from within the content model
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEb041() throws Exception {
        checkSignature("particlesEb041.xsd");
    }

    /**
     * Legacy test case: particlesEb041.v
     */
    @Test
    @Tag("positive")
    public void particlesEb041_document() throws Exception {
        validDocument("particlesEb041.xsd", "particlesEb041.xml", "particleseb041-particlesEb041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEb041_validationCheck() throws Exception {
        validationCheck("particlesEb041.xsd", "particlesEb041.xml");
    }
}
