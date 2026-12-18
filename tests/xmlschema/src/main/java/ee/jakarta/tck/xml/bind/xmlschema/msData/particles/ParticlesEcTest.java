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
public class ParticlesEcTest extends MultiSchemaTestSupport {

    public ParticlesEcTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=choice (a|b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc001() throws Exception {
        checkSignature("particlesEc001.xsd");
    }

    /**
     * Legacy test case: particlesEc001.v
     */
    @Test
    @Tag("positive")
    public void particlesEc001_document() throws Exception {
        validDocument("particlesEc001.xsd", "particlesEc001.xml", "particlesec001-particlesEc001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc001_validationCheck() throws Exception {
        validationCheck("particlesEc001.xsd", "particlesEc001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=choice (a|b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc002() throws Exception {
        checkSignature("particlesEc002.xsd");
    }

    /**
     * Legacy test case: particlesEc002.v
     */
    @Test
    @Tag("positive")
    public void particlesEc002_document() throws Exception {
        validDocument("particlesEc002.xsd", "particlesEc002.xml", "particlesec002-particlesEc002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc002_validationCheck() throws Exception {
        validationCheck("particlesEc002.xsd", "particlesEc002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=choice (a|b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc003() throws Exception {
        checkSignature("particlesEc003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=0, maxOccurs=absent, content=choice (a|b), and the instant XML has ( x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc004() throws Exception {
        checkSignature("particlesEc004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=choice (a|b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc005() throws Exception {
        checkSignature("particlesEc005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=choice (a|b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc006() throws Exception {
        checkSignature("particlesEc006.xsd");
    }

    /**
     * Legacy test case: particlesEc006.v
     */
    @Test
    @Tag("positive")
    public void particlesEc006_document() throws Exception {
        validDocument("particlesEc006.xsd", "particlesEc006.xml", "particlesec006-particlesEc006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc006_validationCheck() throws Exception {
        validationCheck("particlesEc006.xsd", "particlesEc006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=choice (a|b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc007() throws Exception {
        checkSignature("particlesEc007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=1, maxOccurs=absent, content=choice (a|b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc008() throws Exception {
        checkSignature("particlesEc008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=absent, content=choice (a|b)
     */
    @Test
    @Tag("negative")
    public void particlesEc009() {
        assertCompilationFails("particlesEc009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=choice (a|b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc011() throws Exception {
        checkSignature("particlesEc011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=choice (a|b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc012() throws Exception {
        checkSignature("particlesEc012.xsd");
    }

    /**
     * Legacy test case: particlesEc012.v
     */
    @Test
    @Tag("positive")
    public void particlesEc012_document() throws Exception {
        validDocument("particlesEc012.xsd", "particlesEc012.xml", "particlesec012-particlesEc012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc012_validationCheck() throws Exception {
        validationCheck("particlesEc012.xsd", "particlesEc012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=choice (a|b), and the instant XML has (a, b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc013() throws Exception {
        checkSignature("particlesEc013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=1, content=choice (a|b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc014() throws Exception {
        checkSignature("particlesEc014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc015() throws Exception {
        checkSignature("particlesEc015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc016() throws Exception {
        checkSignature("particlesEc016.xsd");
    }

    /**
     * Legacy test case: particlesEc016.v
     */
    @Test
    @Tag("positive")
    public void particlesEc016_document() throws Exception {
        validDocument("particlesEc016.xsd", "particlesEc016.xml", "particlesec016-particlesEc016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc016_validationCheck() throws Exception {
        validationCheck("particlesEc016.xsd", "particlesEc016.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc017() throws Exception {
        checkSignature("particlesEc017.xsd");
    }

    /**
     * Legacy test case: particlesEc017.v
     */
    @Test
    @Tag("positive")
    public void particlesEc017_document() throws Exception {
        validDocument("particlesEc017.xsd", "particlesEc017.xml", "particlesec017-particlesEc017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc017_validationCheck() throws Exception {
        validationCheck("particlesEc017.xsd", "particlesEc017.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc018() throws Exception {
        checkSignature("particlesEc018.xsd");
    }

    /**
     * Legacy test case: particlesEc018.v
     */
    @Test
    @Tag("positive")
    public void particlesEc018_document() throws Exception {
        validDocument("particlesEc018.xsd", "particlesEc018.xml", "particlesec018-particlesEc018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc018_validationCheck() throws Exception {
        validationCheck("particlesEc018.xsd", "particlesEc018.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc019() throws Exception {
        checkSignature("particlesEc019.xsd");
    }

    /**
     * Legacy test case: particlesEc019.v
     */
    @Test
    @Tag("positive")
    public void particlesEc019_document() throws Exception {
        validDocument("particlesEc019.xsd", "particlesEc019.xml", "particlesec019-particlesEc019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc019_validationCheck() throws Exception {
        validationCheck("particlesEc019.xsd", "particlesEc019.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (b,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc020() throws Exception {
        checkSignature("particlesEc020.xsd");
    }

    /**
     * Legacy test case: particlesEc020.v
     */
    @Test
    @Tag("positive")
    public void particlesEc020_document() throws Exception {
        validDocument("particlesEc020.xsd", "particlesEc020.xml", "particlesec020-particlesEc020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc020_validationCheck() throws Exception {
        validationCheck("particlesEc020.xsd", "particlesEc020.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc021() throws Exception {
        checkSignature("particlesEc021.xsd");
    }

    /**
     * Legacy test case: particlesEc021.v
     */
    @Test
    @Tag("positive")
    public void particlesEc021_document() throws Exception {
        validDocument("particlesEc021.xsd", "particlesEc021.xml", "particlesec021-particlesEc021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc021_validationCheck() throws Exception {
        validationCheck("particlesEc021.xsd", "particlesEc021.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc022() throws Exception {
        checkSignature("particlesEc022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc023() throws Exception {
        checkSignature("particlesEc023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has (a, a, x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc024() throws Exception {
        checkSignature("particlesEc024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=absent, maxOccurs=2, content=choice (a|b), and the instant XML has ( x )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc025() throws Exception {
        checkSignature("particlesEc025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has no element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc026() throws Exception {
        checkSignature("particlesEc026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc027() throws Exception {
        checkSignature("particlesEc027.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc028() throws Exception {
        checkSignature("particlesEc028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc029() throws Exception {
        checkSignature("particlesEc029.xsd");
    }

    /**
     * Legacy test case: particlesEc029.v
     */
    @Test
    @Tag("positive")
    public void particlesEc029_document() throws Exception {
        validDocument("particlesEc029.xsd", "particlesEc029.xml", "particlesec029-particlesEc029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc029_validationCheck() throws Exception {
        validationCheck("particlesEc029.xsd", "particlesEc029.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc030() throws Exception {
        checkSignature("particlesEc030.xsd");
    }

    /**
     * Legacy test case: particlesEc030.v
     */
    @Test
    @Tag("positive")
    public void particlesEc030_document() throws Exception {
        validDocument("particlesEc030.xsd", "particlesEc030.xml", "particlesec030-particlesEc030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc030_validationCheck() throws Exception {
        validationCheck("particlesEc030.xsd", "particlesEc030.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc031() throws Exception {
        checkSignature("particlesEc031.xsd");
    }

    /**
     * Legacy test case: particlesEc031.v
     */
    @Test
    @Tag("positive")
    public void particlesEc031_document() throws Exception {
        validDocument("particlesEc031.xsd", "particlesEc031.xml", "particlesec031-particlesEc031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc031_validationCheck() throws Exception {
        validationCheck("particlesEc031.xsd", "particlesEc031.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc032() throws Exception {
        checkSignature("particlesEc032.xsd");
    }

    /**
     * Legacy test case: particlesEc032.v
     */
    @Test
    @Tag("positive")
    public void particlesEc032_document() throws Exception {
        validDocument("particlesEc032.xsd", "particlesEc032.xml", "particlesec032-particlesEc032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc032_validationCheck() throws Exception {
        validationCheck("particlesEc032.xsd", "particlesEc032.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc033() throws Exception {
        checkSignature("particlesEc033.xsd");
    }

    /**
     * Legacy test case: particlesEc033.v
     */
    @Test
    @Tag("positive")
    public void particlesEc033_document() throws Exception {
        validDocument("particlesEc033.xsd", "particlesEc033.xml", "particlesec033-particlesEc033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc033_validationCheck() throws Exception {
        validationCheck("particlesEc033.xsd", "particlesEc033.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,a,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc034() throws Exception {
        checkSignature("particlesEc034.xsd");
    }

    /**
     * Legacy test case: particlesEc034.v
     */
    @Test
    @Tag("positive")
    public void particlesEc034_document() throws Exception {
        validDocument("particlesEc034.xsd", "particlesEc034.xml", "particlesec034-particlesEc034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc034_validationCheck() throws Exception {
        validationCheck("particlesEc034.xsd", "particlesEc034.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a,a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc035() throws Exception {
        checkSignature("particlesEc035.xsd");
    }

    /**
     * Legacy test case: particlesEc035.v
     */
    @Test
    @Tag("positive")
    public void particlesEc035_document() throws Exception {
        validDocument("particlesEc035.xsd", "particlesEc035.xml", "particlesec035-particlesEc035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc035_validationCheck() throws Exception {
        validationCheck("particlesEc035.xsd", "particlesEc035.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,a,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc036() throws Exception {
        checkSignature("particlesEc036.xsd");
    }

    /**
     * Legacy test case: particlesEc036.v
     */
    @Test
    @Tag("positive")
    public void particlesEc036_document() throws Exception {
        validDocument("particlesEc036.xsd", "particlesEc036.xml", "particlesec036-particlesEc036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc036_validationCheck() throws Exception {
        validationCheck("particlesEc036.xsd", "particlesEc036.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,b,b,b)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc037() throws Exception {
        checkSignature("particlesEc037.xsd");
    }

    /**
     * Legacy test case: particlesEc037.v
     */
    @Test
    @Tag("positive")
    public void particlesEc037_document() throws Exception {
        validDocument("particlesEc037.xsd", "particlesEc037.xml", "particlesec037-particlesEc037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesEc037_validationCheck() throws Exception {
        validationCheck("particlesEc037.xsd", "particlesEc037.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (a,a,a,a,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc038() throws Exception {
        checkSignature("particlesEc038.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,b,b,b,a)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc039() throws Exception {
        checkSignature("particlesEc039.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (b,b,b,b,x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc040() throws Exception {
        checkSignature("particlesEc040.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with minOccurs=2, maxOccurs=4, content=choice (a|b), and the instant XML has (x)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesEc041() throws Exception {
        checkSignature("particlesEc041.xsd");
    }
}
