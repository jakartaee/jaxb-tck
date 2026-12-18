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
public class ParticlesIkTest extends MultiSchemaTestSupport {

    public ParticlesIkTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType 'foo', R type=simpleType 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk001() throws Exception {
        checkSignature("particlesIk001.xsd");
    }

    /**
     * Legacy test case: particlesIk001.v
     */
    @Test
    @Tag("positive")
    public void particlesIk001_document() throws Exception {
        validDocument("particlesIk001.xsd", "particlesIk001.xml", "particlesik001-particlesIk001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIk001_validationCheck() throws Exception {
        validationCheck("particlesIk001.xsd", "particlesIk001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType 'foo', R type=simpleType 'bar'
     */
    @Test
    @Tag("negative")
    public void particlesIk002() {
        assertCompilationFails("particlesIk002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType restriction of xsd:string, R type=simpleType
     * xsd:string
     */
    @Test
    @Tag("negative")
    public void particlesIk003() {
        assertCompilationFails("particlesIk003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType xsd:string, R type=simpleType restriction of
     * xsd:string
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk004() throws Exception {
        checkSignature("particlesIk004.xsd");
    }

    /**
     * Legacy test case: particlesIk004.v
     */
    @Test
    @Tag("positive")
    public void particlesIk004_document() throws Exception {
        validDocument("particlesIk004.xsd", "particlesIk004.xml", "particlesik004-particlesIk004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIk004_validationCheck() throws Exception {
        validationCheck("particlesIk004.xsd", "particlesIk004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with list (l1, l2), R type=simpleType with list
     * (l1, l2)
     */
    @Test
    @Tag("negative")
    public void particlesIk005() {
        assertCompilationFails("particlesIk005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with list (l1, l2, l3), R type=simpleType with
     * list (l1, l2)
     */
    @Test
    @Tag("negative")
    public void particlesIk006() {
        assertCompilationFails("particlesIk006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with list (l1, l2), R type=simpleType with list
     * (l1, l2, l3)
     */
    @Test
    @Tag("negative")
    public void particlesIk007() {
        assertCompilationFails("particlesIk007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with list
     * (l1, l2)
     */
    @Test
    @Tag("negative")
    public void particlesIk008() {
        assertCompilationFails("particlesIk008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with list
     * (S1)
     */
    @Test
    @Tag("negative")
    public void particlesIk009() {
        assertCompilationFails("particlesIk009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with list
     * (S2)
     */
    @Test
    @Tag("negative")
    public void particlesIk010() {
        assertCompilationFails("particlesIk010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with union
     * (S1)
     */
    @Test
    @Tag("negative")
    public void particlesIk011() {
        assertCompilationFails("particlesIk011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with union
     * (S1, S2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk012() throws Exception {
        checkSignature("particlesIk012.xsd");
    }

    /**
     * Legacy test case: particlesIk012.v
     */
    @Test
    @Tag("positive")
    public void particlesIk012_document() throws Exception {
        validDocument("particlesIk012.xsd", "particlesIk012.xml", "particlesik012-particlesIk012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIk012_validationCheck() throws Exception {
        validationCheck("particlesIk012.xsd", "particlesIk012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType with union (S1, S2), R type=simpleType with union
     * (S1, S2, S3)
     */
    @Test
    @Tag("negative")
    public void particlesIk013() {
        assertCompilationFails("particlesIk013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=anyType, R type=simpleType 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk014() throws Exception {
        checkSignature("particlesIk014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType 'foo', R type=anyType
     */
    @Test
    @Tag("negative")
    public void particlesIk015() {
        assertCompilationFails("particlesIk015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType 'foo', R type=absent
     */
    @Test
    @Tag("negative")
    public void particlesIk016() {
        assertCompilationFails("particlesIk016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=anyType, R type=list
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk017() throws Exception {
        checkSignature("particlesIk017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=anyType, R type=union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk018() throws Exception {
        checkSignature("particlesIk018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=list, R type=anyType
     */
    @Test
    @Tag("negative")
    public void particlesIk019() {
        assertCompilationFails("particlesIk019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=union , R type=anyType
     */
    @Test
    @Tag("negative")
    public void particlesIk020() {
        assertCompilationFails("particlesIk020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=list, R type=absent
     */
    @Test
    @Tag("negative")
    public void particlesIk021() {
        assertCompilationFails("particlesIk021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=union , R type=absent
     */
    @Test
    @Tag("negative")
    public void particlesIk022() {
        assertCompilationFails("particlesIk022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=anyType, R type=simpleType restriction of xsd:string
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk023() throws Exception {
        checkSignature("particlesIk023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=simpleType restriction of xsd:string, R type=simpleType
     * restriction of xsd:string
     */
    @Test
    @Tag("negative")
    public void particlesIk024() {
        assertCompilationFails("particlesIk024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=union of simpleType s1, s2, R type=s1
     */
    @Test
    @Tag("negative")
    public void particlesIk025() {
        assertCompilationFails("particlesIk025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=U1, union of simpleType s1, s2, R type=x1 which is drived by
     * restriction from the U1.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIk026() throws Exception {
        checkSignature("particlesIk026.xsd");
    }

    /**
     * Legacy test case: particlesIk026.v
     */
    @Test
    @Tag("positive")
    public void particlesIk026_document() throws Exception {
        validDocument("particlesIk026.xsd", "particlesIk026.xml", "particlesik026-particlesIk026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIk026_validationCheck() throws Exception {
        validationCheck("particlesIk026.xsd", "particlesIk026.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=union of simpleType s1, s2, R type=x1 which is drived by
     * restriction from s1
     */
    @Test
    @Tag("negative")
    public void particlesIk027() {
        assertCompilationFails("particlesIk027.xsd");
    }
}
