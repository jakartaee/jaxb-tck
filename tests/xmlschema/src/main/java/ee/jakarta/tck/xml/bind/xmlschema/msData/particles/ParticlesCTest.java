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
public class ParticlesCTest extends MultiSchemaTestSupport {

    public ParticlesCTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=absent (default to ##any), instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC001() throws Exception {
        checkSignature("particlesC001.xsd");
    }

    /**
     * Legacy test case: particlesC001.v
     */
    @Test
    @Tag("positive")
    public void particlesC001_document() throws Exception {
        validDocument("particlesC001.xsd", "particlesC001.xml", "particlesc001-particlesC001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC001_validationCheck() throws Exception {
        validationCheck("particlesC001.xsd", "particlesC001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=absent (default to ##any), instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC002() throws Exception {
        checkSignature("particlesC002.xsd");
    }

    /**
     * Legacy test case: particlesC002.v
     */
    @Test
    @Tag("positive")
    public void particlesC002_document() throws Exception {
        validDocument("particlesC002.xsd", "particlesC002.xml", "particlesc002-particlesC002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC002_validationCheck() throws Exception {
        validationCheck("particlesC002.xsd", "particlesC002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=absent (default to ##any), instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC003() throws Exception {
        checkSignature("particlesC003.xsd");
    }

    /**
     * Legacy test case: particlesC003.v
     */
    @Test
    @Tag("positive")
    public void particlesC003_document() throws Exception {
        validDocument("particlesC003.xsd", "particlesC003.xml", "particlesc003-particlesC003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC003_validationCheck() throws Exception {
        validationCheck("particlesC003.xsd", "particlesC003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##any, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC004() throws Exception {
        checkSignature("particlesC004.xsd");
    }

    /**
     * Legacy test case: particlesC004.v
     */
    @Test
    @Tag("positive")
    public void particlesC004_document() throws Exception {
        validDocument("particlesC004.xsd", "particlesC004.xml", "particlesc004-particlesC004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC004_validationCheck() throws Exception {
        validationCheck("particlesC004.xsd", "particlesC004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##any, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC005() throws Exception {
        checkSignature("particlesC005.xsd");
    }

    /**
     * Legacy test case: particlesC005.v
     */
    @Test
    @Tag("positive")
    public void particlesC005_document() throws Exception {
        validDocument("particlesC005.xsd", "particlesC005.xml", "particlesc005-particlesC005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC005_validationCheck() throws Exception {
        validationCheck("particlesC005.xsd", "particlesC005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##any, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC006() throws Exception {
        checkSignature("particlesC006.xsd");
    }

    /**
     * Legacy test case: particlesC006.v
     */
    @Test
    @Tag("positive")
    public void particlesC006_document() throws Exception {
        validDocument("particlesC006.xsd", "particlesC006.xml", "particlesc006-particlesC006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC006_validationCheck() throws Exception {
        validationCheck("particlesC006.xsd", "particlesC006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##other, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC007() throws Exception {
        checkSignature("particlesC007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##other, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC008() throws Exception {
        checkSignature("particlesC008.xsd");
    }

    /**
     * Legacy test case: particlesC008.v
     */
    @Test
    @Tag("positive")
    public void particlesC008_document() throws Exception {
        validDocument("particlesC008.xsd", "particlesC008.xml", "particlesc008-particlesC008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC008_validationCheck() throws Exception {
        validationCheck("particlesC008.xsd", "particlesC008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##other, instant element's namespace is unqualified. Note: ##other mean NOT ##targetNamespace or ##local,
     * therefore unqualified names which fall under ##local will be a violation of the namespace=##other.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC009() throws Exception {
        checkSignature("particlesC009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace=##other, instant element's namespace is targetNamespace of an imported XSD which is different from the
     * main xsd's targetNS, it is invalid because local instance violate ##other.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC010() throws Exception {
        checkSignature("particlesC010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'http://xslt', instant element's namespace is 'http://xslt'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC011() throws Exception {
        checkSignature("particlesC011.xsd");
    }

    /**
     * Legacy test case: particlesC011.v
     */
    @Test
    @Tag("positive")
    public void particlesC011_document() throws Exception {
        validDocument("particlesC011.xsd", "particlesC011.xml", "particlesc011-particlesC011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC011_validationCheck() throws Exception {
        validationCheck("particlesC011.xsd", "particlesC011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'http://xslt', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC012() throws Exception {
        checkSignature("particlesC012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'http://xslt', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC013() throws Exception {
        checkSignature("particlesC013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'http://xslt', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC014() throws Exception {
        checkSignature("particlesC014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC015() throws Exception {
        checkSignature("particlesC015.xsd");
    }

    /**
     * Legacy test case: particlesC015.v
     */
    @Test
    @Tag("positive")
    public void particlesC015_document() throws Exception {
        validDocument("particlesC015.xsd", "particlesC015.xml", "particlesc015-particlesC015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC015_validationCheck() throws Exception {
        validationCheck("particlesC015.xsd", "particlesC015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar', instant element's namespace is 'bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC016() throws Exception {
        checkSignature("particlesC016.xsd");
    }

    /**
     * Legacy test case: particlesC016.v
     */
    @Test
    @Tag("positive")
    public void particlesC016_document() throws Exception {
        validDocument("particlesC016.xsd", "particlesC016.xml", "particlesc016-particlesC016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC016_validationCheck() throws Exception {
        validationCheck("particlesC016.xsd", "particlesC016.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC017() throws Exception {
        checkSignature("particlesC017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC018() throws Exception {
        checkSignature("particlesC018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar', instant element's namespace is 'xyz'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC019() throws Exception {
        checkSignature("particlesC019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##targetNamespace, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC020() throws Exception {
        checkSignature("particlesC020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##targetNamespace, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC021() throws Exception {
        checkSignature("particlesC021.xsd");
    }

    /**
     * Legacy test case: particlesC021.v
     */
    @Test
    @Tag("positive")
    public void particlesC021_document() throws Exception {
        validDocument("particlesC021.xsd", "particlesC021.xml", "particlesc021-particlesC021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC021_validationCheck() throws Exception {
        validationCheck("particlesC021.xsd", "particlesC021.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##targetNamespace, instant element's namespace is targetNamespace of an imported XSD which is different
     * from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC022() throws Exception {
        checkSignature("particlesC022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##targetNamespace, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC023() throws Exception {
        checkSignature("particlesC023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##local, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC024() throws Exception {
        checkSignature("particlesC024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##local, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC025() throws Exception {
        checkSignature("particlesC025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##local, instant element's namespace is targetNamespace of an imported XSD which is different from the
     * main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC026() throws Exception {
        checkSignature("particlesC026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= ##local, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC027() throws Exception {
        checkSignature("particlesC027.xsd");
    }

    /**
     * Legacy test case: particlesC027.v
     */
    @Test
    @Tag("positive")
    public void particlesC027_document() throws Exception {
        validDocument("particlesC027.xsd", "particlesC027.xml", "particlesc027-particlesC027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC027_validationCheck() throws Exception {
        validationCheck("particlesC027.xsd", "particlesC027.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC028() throws Exception {
        checkSignature("particlesC028.xsd");
    }

    /**
     * Legacy test case: particlesC028.v
     */
    @Test
    @Tag("positive")
    public void particlesC028_document() throws Exception {
        validDocument("particlesC028.xsd", "particlesC028.xml", "particlesc028-particlesC028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC028_validationCheck() throws Exception {
        validationCheck("particlesC028.xsd", "particlesC028.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is 'bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC029() throws Exception {
        checkSignature("particlesC029.xsd");
    }

    /**
     * Legacy test case: particlesC029.v
     */
    @Test
    @Tag("positive")
    public void particlesC029_document() throws Exception {
        validDocument("particlesC029.xsd", "particlesC029.xml", "particlesc029-particlesC029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC029_validationCheck() throws Exception {
        validationCheck("particlesC029.xsd", "particlesC029.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC030() throws Exception {
        checkSignature("particlesC030.xsd");
    }

    /**
     * Legacy test case: particlesC030.v
     */
    @Test
    @Tag("positive")
    public void particlesC030_document() throws Exception {
        validDocument("particlesC030.xsd", "particlesC030.xml", "particlesc030-particlesC030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC030_validationCheck() throws Exception {
        validationCheck("particlesC030.xsd", "particlesC030.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is 'xyz'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC031() throws Exception {
        checkSignature("particlesC031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC032() throws Exception {
        checkSignature("particlesC032.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo bar ##targetNamespace', instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC033() throws Exception {
        checkSignature("particlesC033.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##local', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC034() throws Exception {
        checkSignature("particlesC034.xsd");
    }

    /**
     * Legacy test case: particlesC034.v
     */
    @Test
    @Tag("positive")
    public void particlesC034_document() throws Exception {
        validDocument("particlesC034.xsd", "particlesC034.xml", "particlesc034-particlesC034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC034_validationCheck() throws Exception {
        validationCheck("particlesC034.xsd", "particlesC034.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##local', instant element's namespace is 'bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC035() throws Exception {
        checkSignature("particlesC035.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##local', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC036() throws Exception {
        checkSignature("particlesC036.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##local', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC037() throws Exception {
        checkSignature("particlesC037.xsd");
    }

    /**
     * Legacy test case: particlesC037.v
     */
    @Test
    @Tag("positive")
    public void particlesC037_document() throws Exception {
        validDocument("particlesC037.xsd", "particlesC037.xml", "particlesc037-particlesC037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC037_validationCheck() throws Exception {
        validationCheck("particlesC037.xsd", "particlesC037.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##local', instant element's namespace is targetNamespace of an imported XSD which is different from
     * the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC038() throws Exception {
        checkSignature("particlesC038.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= '##targetNamespace ##local', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC039() throws Exception {
        checkSignature("particlesC039.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= '##targetNamespace ##local', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC040() throws Exception {
        checkSignature("particlesC040.xsd");
    }

    /**
     * Legacy test case: particlesC040.v
     */
    @Test
    @Tag("positive")
    public void particlesC040_document() throws Exception {
        validDocument("particlesC040.xsd", "particlesC040.xml", "particlesc040-particlesC040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC040_validationCheck() throws Exception {
        validationCheck("particlesC040.xsd", "particlesC040.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= '##targetNamespace ##local', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC041() throws Exception {
        checkSignature("particlesC041.xsd");
    }

    /**
     * Legacy test case: particlesC041.v
     */
    @Test
    @Tag("positive")
    public void particlesC041_document() throws Exception {
        validDocument("particlesC041.xsd", "particlesC041.xml", "particlesc041-particlesC041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC041_validationCheck() throws Exception {
        validationCheck("particlesC041.xsd", "particlesC041.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= '##targetNamespace ##local', instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC042() throws Exception {
        checkSignature("particlesC042.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC043() throws Exception {
        checkSignature("particlesC043.xsd");
    }

    /**
     * Legacy test case: particlesC043.v
     */
    @Test
    @Tag("positive")
    public void particlesC043_document() throws Exception {
        validDocument("particlesC043.xsd", "particlesC043.xml", "particlesc043-particlesC043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC043_validationCheck() throws Exception {
        validationCheck("particlesC043.xsd", "particlesC043.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is 'bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC044() throws Exception {
        checkSignature("particlesC044.xsd");
    }

    /**
     * Legacy test case: particlesC044.v
     */
    @Test
    @Tag("positive")
    public void particlesC044_document() throws Exception {
        validDocument("particlesC044.xsd", "particlesC044.xml", "particlesc044-particlesC044.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC044_validationCheck() throws Exception {
        validationCheck("particlesC044.xsd", "particlesC044.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC045() throws Exception {
        checkSignature("particlesC045.xsd");
    }

    /**
     * Legacy test case: particlesC045.v
     */
    @Test
    @Tag("positive")
    public void particlesC045_document() throws Exception {
        validDocument("particlesC045.xsd", "particlesC045.xml", "particlesc045-particlesC045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC045_validationCheck() throws Exception {
        validationCheck("particlesC045.xsd", "particlesC045.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC046() throws Exception {
        checkSignature("particlesC046.xsd");
    }

    /**
     * Legacy test case: particlesC046.v
     */
    @Test
    @Tag("positive")
    public void particlesC046_document() throws Exception {
        validDocument("particlesC046.xsd", "particlesC046.xml", "particlesc046-particlesC046.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesC046_validationCheck() throws Exception {
        validationCheck("particlesC046.xsd", "particlesC046.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is targetNamespace of an imported XSD
     * which is different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC047() throws Exception {
        checkSignature("particlesC047.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'any' with
     * namespace= 'foo ##targetNamespace bar ##local', instant element's namespace is 'xyz'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesC048() throws Exception {
        checkSignature("particlesC048.xsd");
    }
}
