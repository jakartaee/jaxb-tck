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
public class ParticlesBTest extends MultiSchemaTestSupport {

    public ParticlesBTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), maxOccurs=1, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB001() throws Exception {
        checkSignature("particlesB001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), maxOccurs=1, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB002() throws Exception {
        checkSignature("particlesB002.xsd");
    }

    /**
     * Legacy test case: particlesB002.v
     */
    @Test
    @Tag("positive")
    public void particlesB002_document() throws Exception {
        validDocument("particlesB002.xsd", "particlesB002.xml", "particlesb002-particlesB002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB002_validationCheck() throws Exception {
        validationCheck("particlesB002.xsd", "particlesB002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'all' with child content=(a), maxOccurs=1, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB003() throws Exception {
        checkSignature("particlesB003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), maxOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB004() throws Exception {
        checkSignature("particlesB004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), maxOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB005() throws Exception {
        checkSignature("particlesB005.xsd");
    }

    /**
     * Legacy test case: particlesB005.v
     */
    @Test
    @Tag("positive")
    public void particlesB005_document() throws Exception {
        validDocument("particlesB005.xsd", "particlesB005.xml", "particlesb005-particlesB005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB005_validationCheck() throws Exception {
        validationCheck("particlesB005.xsd", "particlesB005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), maxOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB006() throws Exception {
        checkSignature("particlesB006.xsd");
    }

    /**
     * Legacy test case: particlesB006.v
     */
    @Test
    @Tag("positive")
    public void particlesB006_document() throws Exception {
        validDocument("particlesB006.xsd", "particlesB006.xml", "particlesb006-particlesB006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB006_validationCheck() throws Exception {
        validationCheck("particlesB006.xsd", "particlesB006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'sequence' with child content=(a), maxOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB007() throws Exception {
        checkSignature("particlesB007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), maxOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB008() throws Exception {
        checkSignature("particlesB008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), maxOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB009() throws Exception {
        checkSignature("particlesB009.xsd");
    }

    /**
     * Legacy test case: particlesB009.v
     */
    @Test
    @Tag("positive")
    public void particlesB009_document() throws Exception {
        validDocument("particlesB009.xsd", "particlesB009.xml", "particlesb009-particlesB009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB009_validationCheck() throws Exception {
        validationCheck("particlesB009.xsd", "particlesB009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), maxOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB010() throws Exception {
        checkSignature("particlesB010.xsd");
    }

    /**
     * Legacy test case: particlesB010.v
     */
    @Test
    @Tag("positive")
    public void particlesB010_document() throws Exception {
        validDocument("particlesB010.xsd", "particlesB010.xml", "particlesb010-particlesB010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB010_validationCheck() throws Exception {
        validationCheck("particlesB010.xsd", "particlesB010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * 'choice' with child content=(a), maxOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB011() throws Exception {
        checkSignature("particlesB011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), maxOccurs=2, instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB012() throws Exception {
        checkSignature("particlesB012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), maxOccurs=2, instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB013() throws Exception {
        checkSignature("particlesB013.xsd");
    }

    /**
     * Legacy test case: particlesB013.v
     */
    @Test
    @Tag("positive")
    public void particlesB013_document() throws Exception {
        validDocument("particlesB013.xsd", "particlesB013.xml", "particlesb013-particlesB013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB013_validationCheck() throws Exception {
        validationCheck(List.of("particlesB013.xsd"), "particlesB013.xml", "particlesB013.xsd", "particlesB013_1.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), maxOccurs=2, instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB014() throws Exception {
        checkSignature("particlesB014.xsd");
    }

    /**
     * Legacy test case: particlesB014.v
     */
    @Test
    @Tag("positive")
    public void particlesB014_document() throws Exception {
        validDocument("particlesB014.xsd", "particlesB014.xml", "particlesb014-particlesB014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesB014_validationCheck() throws Exception {
        validationCheck("particlesB014.xsd", "particlesB014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * child content=(a), maxOccurs=2, instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesB015() throws Exception {
        checkSignature("particlesB015.xsd");
    }
}
