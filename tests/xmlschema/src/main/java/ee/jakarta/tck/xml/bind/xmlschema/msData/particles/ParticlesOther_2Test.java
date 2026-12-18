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
public class ParticlesOther_2Test extends MultiSchemaTestSupport {

    public ParticlesOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B targetNanespace=foo, R targetNanespace=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIc001() throws Exception {
        checkSignature("particlesIc001.xsd");
    }

    /**
     * Legacy test case: particlesIc001.v
     */
    @Test
    @Tag("positive")
    public void particlesIc001_document() throws Exception {
        validDocument("particlesIc001.xsd", "particlesIc001.xml", "particlesic001-particlesIc001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIc001_validationCheck() throws Exception {
        validationCheck("particlesIc001.xsd", "particlesIc001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B targetNanespace=foo, R targetNanespace=bar
     */
    @Test
    @Tag("negative")
    public void particlesIc002() {
        assertCompilationFails("particlesIc002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B targetNanespace=foo, R targetNanespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesIc003() {
        assertCompilationFails("particlesIc003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B targetNanespace=absent, R targetNanespace=foo
     */
    @Test
    @Tag("negative")
    public void particlesIc004() {
        assertCompilationFails("particlesIc004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B (B is from included XSD): B targetNanespace=foo, R
     * targetNanespace=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIc005() throws Exception {
        checkSignature("particlesIc005.xsd");
    }

    /**
     * Legacy test case: particlesIc005.v
     */
    @Test
    @Tag("positive")
    public void particlesIc005_document() throws Exception {
        validDocument("particlesIc005.xsd", "particlesIc005.xml", "particlesic005-particlesIc005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIc005_validationCheck() throws Exception {
        validationCheck(List.of("particlesIc005.xsd"),
                "particlesIc005.xml", "particlesIc005.xsd", "particlesIc005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B (B is from included XSD): B targetNanespace=absent, R
     * targetNanespace=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIc006() throws Exception {
        checkSignature("particlesIc006.xsd");
    }

    /**
     * Legacy test case: particlesIc006.v
     */
    @Test
    @Tag("positive")
    public void particlesIc006_document() throws Exception {
        validDocument("particlesIc006.xsd", "particlesIc006.xml", "particlesic006-particlesIc006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIc006_validationCheck() throws Exception {
        validationCheck(List.of("particlesIc006.xsd"),
                "particlesIc006.xml", "particlesIc006.xsd", "particlesIc006.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B (B is from included XSD): B targetNanespace=absent, R
     * targetNanespace=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIc007() throws Exception {
        checkSignature("particlesIc007.xsd");
    }

    /**
     * Legacy test case: particlesIc007.v
     */
    @Test
    @Tag("positive")
    public void particlesIc007_document() throws Exception {
        validDocument("particlesIc007.xsd", "particlesIc007.xml", "particlesic007-particlesIc007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIc007_validationCheck() throws Exception {
        validationCheck(List.of("particlesIc007.xsd"),
                "particlesIc007.xml", "particlesIc007.xsd", "particlesIc007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B default=absent, R default=empty
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf001() throws Exception {
        checkSignature("particlesIf001.xsd");
    }

    /**
     * Legacy test case: particlesIf001.v
     */
    @Test
    @Tag("positive")
    public void particlesIf001_document() throws Exception {
        validDocument("particlesIf001.xsd", "particlesIf001.xml", "particlesif001-particlesIf001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf001_validationCheck() throws Exception {
        validationCheck("particlesIf001.xsd", "particlesIf001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B default=absent, R default=foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf002() throws Exception {
        checkSignature("particlesIf002.xsd");
    }

    /**
     * Legacy test case: particlesIf002.v
     */
    @Test
    @Tag("positive")
    public void particlesIf002_document() throws Exception {
        validDocument("particlesIf002.xsd", "particlesIf002.xml", "particlesif002-particlesIf002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf002_validationCheck() throws Exception {
        validationCheck("particlesIf002.xsd", "particlesIf002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B default=bar, R default=foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf003() throws Exception {
        checkSignature("particlesIf003.xsd");
    }

    /**
     * Legacy test case: particlesIf003.v
     */
    @Test
    @Tag("positive")
    public void particlesIf003_document() throws Exception {
        validDocument("particlesIf003.xsd", "particlesIf003.xml", "particlesif003-particlesIf003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf003_validationCheck() throws Exception {
        validationCheck("particlesIf003.xsd", "particlesIf003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B default=empty, R default=foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf004() throws Exception {
        checkSignature("particlesIf004.xsd");
    }

    /**
     * Legacy test case: particlesIf004.v
     */
    @Test
    @Tag("positive")
    public void particlesIf004_document() throws Exception {
        validDocument("particlesIf004.xsd", "particlesIf004.xml", "particlesif004-particlesIf004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf004_validationCheck() throws Exception {
        validationCheck("particlesIf004.xsd", "particlesIf004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B fixed=foo', R fixed=foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf005() throws Exception {
        checkSignature("particlesIf005.xsd");
    }

    /**
     * Legacy test case: particlesIf005.v
     */
    @Test
    @Tag("positive")
    public void particlesIf005_document() throws Exception {
        validDocument("particlesIf005.xsd", "particlesIf005.xml", "particlesif005-particlesIf005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf005_validationCheck() throws Exception {
        validationCheck("particlesIf005.xsd", "particlesIf005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B fixed=empty, R fixed=empty
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIf006() throws Exception {
        checkSignature("particlesIf006.xsd");
    }

    /**
     * Legacy test case: particlesIf006.v
     */
    @Test
    @Tag("positive")
    public void particlesIf006_document() throws Exception {
        validDocument("particlesIf006.xsd", "particlesIf006.xml", "particlesif006-particlesIf006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIf006_validationCheck() throws Exception {
        validationCheck("particlesIf006.xsd", "particlesIf006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B fixed=foo', R fixed=bar'
     */
    @Test
    @Tag("negative")
    public void particlesIf007() {
        assertCompilationFails("particlesIf007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B fixed=empty', R fixed=bar'
     */
    @Test
    @Tag("negative")
    public void particlesIf008() {
        assertCompilationFails("particlesIf008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B fixed=foo', R fixed=empty
     */
    @Test
    @Tag("negative")
    public void particlesIf009() {
        assertCompilationFails("particlesIf009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=foo, B final=restriciton, R type=foo, R final=restriction
     */
    @Test
    @Tag("negative")
    public void particlesIh001() {
        assertCompilationFails("particlesIh001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=absent, R type=anyType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIj001() throws Exception {
        checkSignature("particlesIj001.xsd");
    }

    /**
     * Legacy test case: particlesIj001.v
     */
    @Test
    @Tag("positive")
    public void particlesIj001_document() throws Exception {
        validDocument("particlesIj001.xsd", "particlesIj001.xml", "particlesij001-particlesIj001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIj001_validationCheck() throws Exception {
        validationCheck("particlesIj001.xsd", "particlesIj001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=complexType 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIj002() throws Exception {
        checkSignature("particlesIj002.xsd");
    }

    /**
     * Legacy test case: particlesIj002.v
     */
    @Test
    @Tag("positive")
    public void particlesIj002_document() throws Exception {
        validDocument("particlesIj002.xsd", "particlesIj002.xml", "particlesij002-particlesIj002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIj002_validationCheck() throws Exception {
        validationCheck("particlesIj002.xsd", "particlesIj002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=complexType 'bar'
     */
    @Test
    @Tag("negative")
    public void particlesIj003() {
        assertCompilationFails("particlesIj003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'Z' which is a drived by restriction of 'foo', R
     * type=complexType 'foo'
     */
    @Test
    @Tag("negative")
    public void particlesIj004() {
        assertCompilationFails("particlesIj004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=complexType 'Z' which is a drived
     * by restriction of 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIj005() throws Exception {
        checkSignature("particlesIj005.xsd");
    }

    /**
     * Legacy test case: particlesIj005.v
     */
    @Test
    @Tag("positive")
    public void particlesIj005_document() throws Exception {
        validDocument("particlesIj005.xsd", "particlesIj005.xml", "particlesij005-particlesIj005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIj005_validationCheck() throws Exception {
        validationCheck("particlesIj005.xsd", "particlesIj005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'Z' which is a drived by restriction of 'foo', R
     * type=complexType 'Z' which is a drived by restriction of 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIj006() throws Exception {
        checkSignature("particlesIj006.xsd");
    }

    /**
     * Legacy test case: particlesIj006.v
     */
    @Test
    @Tag("positive")
    public void particlesIj006_document() throws Exception {
        validDocument("particlesIj006.xsd", "particlesIj006.xml", "particlesij006-particlesIj006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIj006_validationCheck() throws Exception {
        validationCheck("particlesIj006.xsd", "particlesIj006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'Z' which is a drived by extension of 'foo', R
     * type=complexType 'foo'
     */
    @Test
    @Tag("negative")
    public void particlesIj007() {
        assertCompilationFails("particlesIj007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=complexType 'Z' which is a drived
     * by extension of 'foo'
     */
    @Test
    @Tag("negative")
    public void particlesIj008() {
        assertCompilationFails("particlesIj008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'Z' which is a drived by extension of 'foo', R
     * type=complexType 'Y' which is a drived by extension of 'foo'
     */
    @Test
    @Tag("negative")
    public void particlesIj009() {
        assertCompilationFails("particlesIj009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo1' drived by restriction from 'bar', R
     * type=complexType 'foo2' drived by restriction from 'bar', which is more restricted than in B
     */
    @Test
    @Tag("negative")
    public void particlesIj010() {
        assertCompilationFails("particlesIj010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo1' drived by extension from 'bar', R
     * type=complexType 'foo2' drived by restriction from 'bar', which is less extented than in B
     */
    @Test
    @Tag("negative")
    public void particlesIj011() {
        assertCompilationFails("particlesIj011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo1' drived by restriction from 'bar', R
     * type=complexType 'foo2' drived by restriction from 'bar', which is less restricted than in B
     */
    @Test
    @Tag("negative")
    public void particlesIj012() {
        assertCompilationFails("particlesIj012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo1' drived by extension from 'bar', R
     * type=complexType 'foo' drived by restriction from 'bar', which is more extented than in B
     */
    @Test
    @Tag("negative")
    public void particlesIj013() {
        assertCompilationFails("particlesIj013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=anyType, R type=complexType 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIj014() throws Exception {
        checkSignature("particlesIj014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=anyType
     */
    @Test
    @Tag("negative")
    public void particlesIj015() {
        assertCompilationFails("particlesIj015.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B type=complexType 'foo', R type=absent
     */
    @Test
    @Tag("negative")
    public void particlesIj016() {
        assertCompilationFails("particlesIj016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's
     * namespace=targetNamespace, B's minOccurs=0, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJg001() {
        assertCompilationFails("particlesJg001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=##other, R's namespace=absent, The
     * xsd's targetNameespace is absent
     */
    @Test
    @Tag("negative")
    public void particlesJh001() {
        assertCompilationFails("particlesJh001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences [ foo, bar ]),
     * R's targetNamespace=foo
     */
    @Test
    @Tag("positive")
    public void particlesJl001() {
        assertCompiles("particlesJl001.xsd");
    }

    /**
     * Legacy test case: particlesJl001.v
     */
    @Test
    @Tag("positive")
    public void particlesJl001_document() throws Exception {
        validDocument("particlesJl001.xsd", "particlesJl001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJl001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJl001.xsd"),
                "particlesJl001.xml", "particlesJl001.xsd", "particlesJl001.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences [ foo, bar ]),
     * R's targetNamespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesJl002() {
        assertCompilationFails("particlesJl002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences [ foo, bar ]),
     * R's targetNamespace=ref to an elt from another namespace that is NOT in the restricted uriReferences
     */
    @Test
    @Tag("negative")
    public void particlesJl003() {
        assertCompilationFails("particlesJl003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJm003() {
        assertCompilationFails("particlesJm003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJm004() {
        assertCompiles("particlesJm004.xsd");
    }

    /**
     * Legacy test case: particlesJm004.v
     */
    @Test
    @Tag("positive")
    public void particlesJm004_document() throws Exception {
        validDocument("particlesJm004.xsd", "particlesJm004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJm004_validationCheck() throws Exception {
        validationCheck(List.of("particlesJm004.xsd"),
                "particlesJm004.xml", "particlesJm004.xsd", "particlesJm004.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    public void particlesJm005() {
        assertCompiles("particlesJm005.xsd");
    }

    /**
     * Legacy test case: particlesJm005.v
     */
    @Test
    @Tag("positive")
    public void particlesJm005_document() throws Exception {
        validDocument("particlesJm005.xsd", "particlesJm005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJm005_validationCheck() throws Exception {
        validationCheck(List.of("particlesJm005.xsd"),
                "particlesJm005.xml", "particlesJm005.xsd", "particlesJm005.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJn007() {
        assertCompiles("particlesJn007.xsd");
    }

    /**
     * Legacy test case: particlesJn007.v
     */
    @Test
    @Tag("positive")
    public void particlesJn007_document() throws Exception {
        validDocument("particlesJn007.xsd", "particlesJn007.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJn007_validationCheck() throws Exception {
        validationCheck(List.of("particlesJn007.xsd"),
                "particlesJn007.xml", "particlesJn007.xsd", "particlesJn007.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    public void particlesJn008() {
        assertCompiles("particlesJn008.xsd");
    }

    /**
     * Legacy test case: particlesJn008.v
     */
    @Test
    @Tag("positive")
    public void particlesJn008_document() throws Exception {
        validDocument("particlesJn008.xsd", "particlesJn008.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJn008_validationCheck() throws Exception {
        validationCheck(List.of("particlesJn008.xsd"),
                "particlesJn008.xml", "particlesJn008.xsd", "particlesJn008.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJn009() {
        assertCompilationFails("particlesJn009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (uriReferences), R's
     * targetNamespace=ref of an elt from valid targetNS, B's maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    public void particlesJn010() {
        assertCompiles("particlesJn010.xsd");
    }

    /**
     * Legacy test case: particlesJn010.v
     */
    @Test
    @Tag("positive")
    public void particlesJn010_document() throws Exception {
        validDocument("particlesJn010.xsd", "particlesJn010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJn010_validationCheck() throws Exception {
        validationCheck(List.of("particlesJn010.xsd"),
                "particlesJn010.xml", "particlesJn010.xsd", "particlesJn010.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's minOccurs=1, R's minOccurs=0
     */
    @Test
    @Tag("negative")
    public void particlesJp003() {
        assertCompilationFails("particlesJp003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's minOccurs=1, R's minOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJp004() throws Exception {
        checkSignature("particlesJp004.xsd");
    }

    /**
     * Legacy test case: particlesJp004.v
     */
    @Test
    @Tag("positive")
    public void particlesJp004_document() throws Exception {
        validDocument("particlesJp004.xsd", "particlesJp004.xml", "particlesjp004-particlesJp004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJp004_validationCheck() throws Exception {
        validationCheck("particlesJp004.xsd", "particlesJp004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's minOccurs=1, R's minOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJp005() throws Exception {
        checkSignature("particlesJp005.xsd");
    }

    /**
     * Legacy test case: particlesJp005.v
     */
    @Test
    @Tag("positive")
    public void particlesJp005_document() throws Exception {
        validDocument("particlesJp005.xsd", "particlesJp005.xml", "particlesjp005-particlesJp005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJp005_validationCheck() throws Exception {
        validationCheck("particlesJp005.xsd", "particlesJp005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's maxOccurs=1, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJq007() throws Exception {
        checkSignature("particlesJq007.xsd");
    }

    /**
     * Legacy test case: particlesJq007.v
     */
    @Test
    @Tag("positive")
    public void particlesJq007_document() throws Exception {
        validDocument("particlesJq007.xsd", "particlesJq007.xml", "particlesjq007-particlesJq007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJq007_validationCheck() throws Exception {
        validationCheck("particlesJq007.xsd", "particlesJq007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's maxOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJq008() throws Exception {
        checkSignature("particlesJq008.xsd");
    }

    /**
     * Legacy test case: particlesJq008.v
     */
    @Test
    @Tag("positive")
    public void particlesJq008_document() throws Exception {
        validDocument("particlesJq008.xsd", "particlesJq008.xml", "particlesjq008-particlesJq008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJq008_validationCheck() throws Exception {
        validationCheck("particlesJq008.xsd", "particlesJq008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's maxOccurs=1, R's maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void particlesJq009() {
        assertCompilationFails("particlesJq009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targetNamespace), R's
     * namespace=targetNamespace, B's maxOccurs=absent, R's maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesJq010() throws Exception {
        checkSignature("particlesJq010.xsd");
    }

    /**
     * Legacy test case: particlesJq010.v
     */
    @Test
    @Tag("positive")
    public void particlesJq010_document() throws Exception {
        validDocument("particlesJq010.xsd", "particlesJq010.xml", "particlesjq010-particlesJq010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJq010_validationCheck() throws Exception {
        validationCheck("particlesJq010.xsd", "particlesJq010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targerNamespace), R's
     * namespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesJr001() {
        assertCompilationFails("particlesJr001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##targerNamespace), R's
     * namespace=ref of an elt from different but valid targetNS
     */
    @Test
    @Tag("negative")
    public void particlesJr002() {
        assertCompilationFails("particlesJr002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (elt:Any) element R drived by restriction from wildcard (any) B : B's namespace=list (##local), R's
     * namespace=absent
     */
    @Test
    @Tag("positive")
    public void particlesJs001() {
        assertCompiles("particlesJs001.xsd");
    }

    /**
     * Legacy test case: particlesJs001.v
     */
    @Test
    @Tag("positive")
    public void particlesJs001_document() throws Exception {
        validDocument("particlesJs001.xsd", "particlesJs001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesJs001_validationCheck() throws Exception {
        validationCheck(List.of("particlesJs001.xsd"),
                "particlesJs001.xml", "particlesJs001.xsd", "particlesJs001.imp");
    }
}
