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
public class ParticlesATest extends MultiSchemaTestSupport {

    public ParticlesATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), minOccurs=1, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA001() throws Exception {
        checkSignature("particlesA001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), minOccurs=1, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA002() throws Exception {
        checkSignature("particlesA002.xsd");
    }

    /**
     * Legacy test case: particlesA002.v
     */
    @Test
    @Tag("positive")
    public void particlesA002_document() throws Exception {
        validDocument("particlesA002.xsd", "particlesA002.xml", "particlesa002-particlesA002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA002_validationCheck() throws Exception {
        validationCheck("particlesA002.xsd", "particlesA002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), minOccurs=1, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA003() throws Exception {
        checkSignature("particlesA003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), minOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA004() throws Exception {
        checkSignature("particlesA004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), minOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA005() throws Exception {
        checkSignature("particlesA005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), minOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA006() throws Exception {
        checkSignature("particlesA006.xsd");
    }

    /**
     * Legacy test case: particlesA006.v
     */
    @Test
    @Tag("positive")
    public void particlesA006_document() throws Exception {
        validDocument("particlesA006.xsd", "particlesA006.xml", "particlesa006-particlesA006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA006_validationCheck() throws Exception {
        validationCheck("particlesA006.xsd", "particlesA006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), minOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA007() throws Exception {
        checkSignature("particlesA007.xsd");
    }

    /**
     * Legacy test case: particlesA007.v
     */
    @Test
    @Tag("positive")
    public void particlesA007_document() throws Exception {
        validDocument("particlesA007.xsd", "particlesA007.xml", "particlesa007-particlesA007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA007_validationCheck() throws Exception {
        validationCheck("particlesA007.xsd", "particlesA007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), minOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA008() throws Exception {
        checkSignature("particlesA008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), minOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA009() throws Exception {
        checkSignature("particlesA009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), minOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA010() throws Exception {
        checkSignature("particlesA010.xsd");
    }

    /**
     * Legacy test case: particlesA010.v
     */
    @Test
    @Tag("positive")
    public void particlesA010_document() throws Exception {
        validDocument("particlesA010.xsd", "particlesA010.xml", "particlesa010-particlesA010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA010_validationCheck() throws Exception {
        validationCheck("particlesA010.xsd", "particlesA010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), minOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA011() throws Exception {
        checkSignature("particlesA011.xsd");
    }

    /**
     * Legacy test case: particlesA011.v
     */
    @Test
    @Tag("positive")
    public void particlesA011_document() throws Exception {
        validDocument("particlesA011.xsd", "particlesA011.xml", "particlesa011-particlesA011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA011_validationCheck() throws Exception {
        validationCheck("particlesA011.xsd", "particlesA011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), minOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA012() throws Exception {
        checkSignature("particlesA012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), minOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA013() throws Exception {
        checkSignature("particlesA013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), minOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA014() throws Exception {
        checkSignature("particlesA014.xsd");
    }

    /**
     * Legacy test case: particlesA014.v
     */
    @Test
    @Tag("positive")
    public void particlesA014_document() throws Exception {
        validDocument("particlesA014.xsd", "particlesA014.xml", "particlesa014-particlesA014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA014_validationCheck() throws Exception {
        validationCheck("particlesA014.xsd", "particlesA014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), minOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesA015() throws Exception {
        checkSignature("particlesA015.xsd");
    }

    /**
     * Legacy test case: particlesA015.v
     */
    @Test
    @Tag("positive")
    public void particlesA015_document() throws Exception {
        validDocument("particlesA015.xsd", "particlesA015.xml", "particlesa015-particlesA015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesA015_validationCheck() throws Exception {
        validationCheck("particlesA015.xsd", "particlesA015.xml");
    }
}
