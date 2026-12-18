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
public class ParticlesEaTest extends MultiSchemaTestSupport {

    public ParticlesEaTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b) with minOccurs="0", and the instant XML has no
     * element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa001() throws Exception {
        checkSignature("particlesEa001.xsd");
    }

    /**
     * Legacy test case: particlesEa001.v
     */
    @Test
    @Tag("positive")
    public void particlesEa001_document() throws Exception {
        validDocument("particlesEa001.xsd", "particlesEa001.xml", "particlesea001-particlesEa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa001_validationCheck() throws Exception {
        validationCheck("particlesEa001.xsd", "particlesEa001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa002() throws Exception {
        checkSignature("particlesEa002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa003() throws Exception {
        checkSignature("particlesEa003.xsd");
    }

    /**
     * Legacy test case: particlesEa003.v
     */
    @Test
    @Tag("positive")
    public void particlesEa003_document() throws Exception {
        validDocument("particlesEa003.xsd", "particlesEa003.xml", "particlesea003-particlesEa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa003_validationCheck() throws Exception {
        validationCheck("particlesEa003.xsd", "particlesEa003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa004() throws Exception {
        checkSignature("particlesEa004.xsd");
    }

    /**
     * Legacy test case: particlesEa004.v
     */
    @Test
    @Tag("positive")
    public void particlesEa004_document() throws Exception {
        validDocument("particlesEa004.xsd", "particlesEa004.xml", "particlesea004-particlesEa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa004_validationCheck() throws Exception {
        validationCheck("particlesEa004.xsd", "particlesEa004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa005() throws Exception {
        checkSignature("particlesEa005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa006() throws Exception {
        checkSignature("particlesEa006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=absent, content=all (a,b), and the instant XML has ( x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa007() throws Exception {
        checkSignature("particlesEa007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa008() throws Exception {
        checkSignature("particlesEa008.xsd");
    }

    /**
     * Legacy test case: particlesEa008.v
     */
    @Test
    @Tag("positive")
    public void particlesEa008_document() throws Exception {
        validDocument("particlesEa008.xsd", "particlesEa008.xml", "particlesea008-particlesEa008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa008_validationCheck() throws Exception {
        validationCheck("particlesEa008.xsd", "particlesEa008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa009() throws Exception {
        checkSignature("particlesEa009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa010() throws Exception {
        checkSignature("particlesEa010.xsd");
    }

    /**
     * Legacy test case: particlesEa010.v
     */
    @Test
    @Tag("positive")
    public void particlesEa010_document() throws Exception {
        validDocument("particlesEa010.xsd", "particlesEa010.xml", "particlesea010-particlesEa010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa010_validationCheck() throws Exception {
        validationCheck("particlesEa010.xsd", "particlesEa010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa011() throws Exception {
        checkSignature("particlesEa011.xsd");
    }

    /**
     * Legacy test case: particlesEa011.v
     */
    @Test
    @Tag("positive")
    public void particlesEa011_document() throws Exception {
        validDocument("particlesEa011.xsd", "particlesEa011.xml", "particlesea011-particlesEa011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa011_validationCheck() throws Exception {
        validationCheck("particlesEa011.xsd", "particlesEa011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa012() throws Exception {
        checkSignature("particlesEa012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa013() throws Exception {
        checkSignature("particlesEa013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=all (a,b), and the instant XML has ( x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa014() throws Exception {
        checkSignature("particlesEa014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa015() throws Exception {
        checkSignature("particlesEa015.xsd");
    }

    /**
     * Legacy test case: particlesEa015.v
     */
    @Test
    @Tag("positive")
    public void particlesEa015_document() throws Exception {
        validDocument("particlesEa015.xsd", "particlesEa015.xml", "particlesea015-particlesEa015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa015_validationCheck() throws Exception {
        validationCheck("particlesEa015.xsd", "particlesEa015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa016() throws Exception {
        checkSignature("particlesEa016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa017() throws Exception {
        checkSignature("particlesEa017.xsd");
    }

    /**
     * Legacy test case: particlesEa017.v
     */
    @Test
    @Tag("positive")
    public void particlesEa017_document() throws Exception {
        validDocument("particlesEa017.xsd", "particlesEa017.xml", "particlesea017-particlesEa017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa017_validationCheck() throws Exception {
        validationCheck("particlesEa017.xsd", "particlesEa017.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa018() throws Exception {
        checkSignature("particlesEa018.xsd");
    }

    /**
     * Legacy test case: particlesEa018.v
     */
    @Test
    @Tag("positive")
    public void particlesEa018_document() throws Exception {
        validDocument("particlesEa018.xsd", "particlesEa018.xml", "particlesea018-particlesEa018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEa018_validationCheck() throws Exception {
        validationCheck("particlesEa018.xsd", "particlesEa018.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa019() throws Exception {
        checkSignature("particlesEa019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has (a,b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa020() throws Exception {
        checkSignature("particlesEa020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=all (a,b), and the instant XML has ( x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa021() throws Exception {
        checkSignature("particlesEa021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=all (a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEa022() throws Exception {
        checkSignature("particlesEa022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=absent, content=all (a,b)
     */
    @Test
    @Tag("negative")
    public void particlesEa023() {
        assertCompilationFails("particlesEa023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=0, content=all (a,b)
     */
    @Test
    @Tag("negative")
    public void particlesEa024() {
        assertCompilationFails("particlesEa024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=2, content=all (a,b)
     */
    @Test
    @Tag("negative")
    public void particlesEa025() {
        assertCompilationFails("particlesEa025.xsd");
    }
}
