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
public class ParticlesOther_1Test extends MultiSchemaTestSupport {

    public ParticlesOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=absent, instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    public void particlesDa001() {
        assertCompiles("particlesDa001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=absent, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDa002() throws Exception {
        checkSignature("particlesDa002.xsd");
    }

    /**
     * Legacy test case: particlesDa002.v
     */
    @Test
    @Tag("positive")
    public void particlesDa002_document() throws Exception {
        validDocument("particlesDa002.xsd", "particlesDa002.xml", "particlesda002-particlesDa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDa002_validationCheck() throws Exception {
        validationCheck("particlesDa002.xsd", "particlesDa002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=absent, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDa003() throws Exception {
        checkSignature("particlesDa003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=absent, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDa004() throws Exception {
        checkSignature("particlesDa004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=absent, instant element's namespace is 'targetNamespace', the local name is not the same
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDa005() throws Exception {
        checkSignature("particlesDa005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=FALSE, instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("negative")
    public void particlesDa006() {
        assertCompilationFails("particlesDa006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=local, abstract=TRUE, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("negative")
    public void particlesDa011() {
        assertCompilationFails("particlesDa011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=absent, instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    public void particlesDb001() {
        assertCompiles("particlesDb001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=absent, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb002() throws Exception {
        checkSignature("particlesDb002.xsd");
    }

    /**
     * Legacy test case: particlesDb002.v
     */
    @Test
    @Tag("positive")
    public void particlesDb002_document() throws Exception {
        validDocument("particlesDb002.xsd", "particlesDb002.xml", "particlesdb002-particlesDb002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDb002_validationCheck() throws Exception {
        validationCheck("particlesDb002.xsd", "particlesDb002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=absent, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb003() throws Exception {
        checkSignature("particlesDb003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=absent, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb004() throws Exception {
        checkSignature("particlesDb004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=absent, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb005() throws Exception {
        checkSignature("particlesDb005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, instant element's namespace is targetNamespace of an imported XSD which is
     * different from the main xsd's targetNS
     */
    @Test
    @Tag("positive")
    public void particlesDb006() {
        assertCompiles("particlesDb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb007() throws Exception {
        checkSignature("particlesDb007.xsd");
    }

    /**
     * Legacy test case: particlesDb007.v
     */
    @Test
    @Tag("positive")
    public void particlesDb007_document() throws Exception {
        validDocument("particlesDb007.xsd", "particlesDb007.xml", "particlesdb007-particlesDb007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDb007_validationCheck() throws Exception {
        validationCheck("particlesDb007.xsd", "particlesDb007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, instant element's namespace is unqualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb008() throws Exception {
        checkSignature("particlesDb008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, instant element's namespace is 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb009() throws Exception {
        checkSignature("particlesDb009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, instant element's namespace is 'targetNamespace', the local name is not the same
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb010() throws Exception {
        checkSignature("particlesDb010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, instant element's namespace is 'targetNamespace'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDb011() throws Exception {
        checkSignature("particlesDb011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=FALSE, block =absent, instant element name resolved to element declared as a valid
     * substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc001() throws Exception {
        checkSignature("particlesDc001.xsd");
    }

    /**
     * Legacy test case: particlesDc001.v
     */
    @Test
    @Tag("positive")
    public void particlesDc001_document() throws Exception {
        validDocument("particlesDc001.xsd", "particlesDc001.xml", "particlesdc001-particlesDc001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDc001_validationCheck() throws Exception {
        validationCheck("particlesDc001.xsd", "particlesDc001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =extension, instant element name resolved to element declared as a valid
     * substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc002() throws Exception {
        checkSignature("particlesDc002.xsd");
    }

    /**
     * Legacy test case: particlesDc002.v
     */
    @Test
    @Tag("positive")
    public void particlesDc002_document() throws Exception {
        validDocument("particlesDc002.xsd", "particlesDc002.xml", "particlesdc002-particlesDc002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDc002_validationCheck() throws Exception {
        validationCheck("particlesDc002.xsd", "particlesDc002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =restriction, instant element name resolved to element declared as a valid
     * substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc003() throws Exception {
        checkSignature("particlesDc003.xsd");
    }

    /**
     * Legacy test case: particlesDc003.v
     */
    @Test
    @Tag("positive")
    public void particlesDc003_document() throws Exception {
        validDocument("particlesDc003.xsd", "particlesDc003.xml", "particlesdc003-particlesDc003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDc003_validationCheck() throws Exception {
        validationCheck("particlesDc003.xsd", "particlesDc003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =substitution', instant element name resolved to element declared as a
     * valid substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc004() throws Exception {
        checkSignature("particlesDc004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =#all, instant element name resolved to element declared as a valid
     * substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc005() throws Exception {
        checkSignature("particlesDc005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =extension substitution, instant element name resolved to element declared
     * as a valid substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc006() throws Exception {
        checkSignature("particlesDc006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =extension restriction, instant element name resolved to element declared
     * as a valid substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc007() throws Exception {
        checkSignature("particlesDc007.xsd");
    }

    /**
     * Legacy test case: particlesDc007.v
     */
    @Test
    @Tag("positive")
    public void particlesDc007_document() throws Exception {
        validDocument("particlesDc007.xsd", "particlesDc007.xml", "particlesdc007-particlesDc007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesDc007_validationCheck() throws Exception {
        validationCheck("particlesDc007.xsd", "particlesDc007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =restriction substitution, instant element name resolved to element
     * declared as a valid substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc008() throws Exception {
        checkSignature("particlesDc008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is 'element'
     * with scope=global, abstract=TRUE, block =extension substitution restriction, instant element name resolved to
     * element declared as a valid substitution group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesDc009() throws Exception {
        checkSignature("particlesDc009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : The {term} is a model
     * group with content: sequence (a,b), all(x,y), choice (m|n), and the instant XML has (a,b,x,y,m)
     */
    @Test
    @Tag("negative")
    public void particlesEd001() {
        assertCompilationFails("particlesEd001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B= 'all', E=same as B. This test is invalid because 'all' cannot be in an extenstion, it has to be a root
     * or by itself.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFa001() throws Exception {
        checkSignature("particlesFa001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B= 'sequence', E=same as B, same annotation properties
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFa002() throws Exception {
        checkSignature("particlesFa002.xsd");
    }

    /**
     * Legacy test case: particlesFa002.v
     */
    @Test
    @Tag("positive")
    public void particlesFa002_document() throws Exception {
        validDocument("particlesFa002.xsd", "particlesFa002.xml", "particlesfa002-particlesFa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFa002_validationCheck() throws Exception {
        validationCheck("particlesFa002.xsd", "particlesFa002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B= 'choice', E=same as B, different annotation properties
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFa003() throws Exception {
        checkSignature("particlesFa003.xsd");
    }

    /**
     * Legacy test case: particlesFa003.v
     */
    @Test
    @Tag("positive")
    public void particlesFa003_document() throws Exception {
        validDocument("particlesFa003.xsd", "particlesFa003.xml", "particlesfa003-particlesFa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFa003_validationCheck() throws Exception {
        validationCheck("particlesFa003.xsd", "particlesFa003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B= group, E=same as B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFa004() throws Exception {
        checkSignature("particlesFa004.xsd");
    }

    /**
     * Legacy test case: particlesFa004.v
     */
    @Test
    @Tag("positive")
    public void particlesFa004_document() throws Exception {
        validDocument("particlesFa004.xsd", "particlesFa004.xml", "particlesfa004-particlesFa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFa004_validationCheck() throws Exception {
        validationCheck("particlesFa004.xsd", "particlesFa004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B= 'any', E=same as B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFa005() throws Exception {
        checkSignature("particlesFa005.xsd");
    }

    /**
     * Legacy test case: particlesFa005.v
     */
    @Test
    @Tag("positive")
    public void particlesFa005_document() throws Exception {
        validDocument("particlesFa005.xsd", "particlesFa005.xml", "particlesfa005-particlesFa005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFa005_validationCheck() throws Exception {
        validationCheck("particlesFa005.xsd", "particlesFa005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=choice, E=sequence with B as the first content particle (follow by group)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFb001() throws Exception {
        checkSignature("particlesFb001.xsd");
    }

    /**
     * Legacy test case: particlesFb001.v
     */
    @Test
    @Tag("positive")
    public void particlesFb001_document() throws Exception {
        validDocument("particlesFb001.xsd", "particlesFb001.xml", "particlesfb001-particlesFb001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFb001_validationCheck() throws Exception {
        validationCheck("particlesFb001.xsd", "particlesFb001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=sequence, E=sequence with B as the first content particle (follow by all)
     */
    @Test
    @Tag("negative")
    public void particlesFb002() {
        assertCompilationFails("particlesFb002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=any, E=sequence with B as the first content particle (follow by choice)
     */
    @Test
    @Tag("negative")
    public void particlesFb003() {
        assertCompilationFails("particlesFb003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=group, E=sequence with B as the first content particle (follow by sequence)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesFb004() throws Exception {
        checkSignature("particlesFb004.xsd");
    }

    /**
     * Legacy test case: particlesFb004.v
     */
    @Test
    @Tag("positive")
    public void particlesFb004_document() throws Exception {
        validDocument("particlesFb004.xsd", "particlesFb004.xml", "particlesfb004-particlesFb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesFb004_validationCheck() throws Exception {
        validationCheck("particlesFb004.xsd", "particlesFb004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=any, E=sequence with B as the first content particle (follow by choice, sequence)
     */
    @Test
    @Tag("negative")
    public void particlesFb005() {
        assertCompilationFails("particlesFb005.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : E drived by extension
     * from B, B=any, E=sequence with B as the first content particle (follow by choice, choice)
     */
    @Test
    @Tag("negative")
    public void particlesFb006() {
        assertCompilationFails("particlesFb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction any : elt
     */
    @Test
    @Tag("negative")
    public void particlesHb001() {
        assertCompilationFails("particlesHb001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction any : all
     */
    @Test
    @Tag("negative")
    public void particlesHb002() {
        assertCompilationFails("particlesHb002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction any : choice
     */
    @Test
    @Tag("negative")
    public void particlesHb003() {
        assertCompilationFails("particlesHb003.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction any : sequence
     */
    @Test
    @Tag("negative")
    public void particlesHb004() {
        assertCompilationFails("particlesHb004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction all : choice
     */
    @Test
    @Tag("negative")
    public void particlesHb006() {
        assertCompilationFails("particlesHb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction all : sequence
     */
    @Test
    @Tag("negative")
    public void particlesHb007() {
        assertCompilationFails("particlesHb007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction choice : elt
     */
    @Test
    @Tag("negative")
    public void particlesHb008() {
        assertCompilationFails("particlesHb008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction choice : all
     */
    @Test
    @Tag("negative")
    public void particlesHb009() {
        assertCompilationFails("particlesHb009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction choice : sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHb010() throws Exception {
        checkSignature("particlesHb010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Forbidden: drived by
     * restriction sequence : elt
     */
    @Test
    @Tag("negative")
    public void particlesHb011() {
        assertCompilationFails("particlesHb011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=FALSE, R nillable=FALSE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa001() throws Exception {
        checkSignature("particlesIa001.xsd");
    }

    /**
     * Legacy test case: particlesIa001.v
     */
    @Test
    @Tag("positive")
    public void particlesIa001_document() throws Exception {
        validDocument("particlesIa001.xsd", "particlesIa001.xml", "particlesia001-particlesIa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIa001_validationCheck() throws Exception {
        validationCheck("particlesIa001.xsd", "particlesIa001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=TRUE, R nillable=TRUE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa002() throws Exception {
        checkSignature("particlesIa002.xsd");
    }

    /**
     * Legacy test case: particlesIa002.v
     */
    @Test
    @Tag("positive")
    public void particlesIa002_document() throws Exception {
        validDocument("particlesIa002.xsd", "particlesIa002.xml", "particlesia002-particlesIa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIa002_validationCheck() throws Exception {
        validationCheck("particlesIa002.xsd", "particlesIa002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=absent, R nillable=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa003() throws Exception {
        checkSignature("particlesIa003.xsd");
    }

    /**
     * Legacy test case: particlesIa003.v
     */
    @Test
    @Tag("positive")
    public void particlesIa003_document() throws Exception {
        validDocument("particlesIa003.xsd", "particlesIa003.xml", "particlesia003-particlesIa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIa003_validationCheck() throws Exception {
        validationCheck("particlesIa003.xsd", "particlesIa003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=FALSE, R nillable=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa004() throws Exception {
        checkSignature("particlesIa004.xsd");
    }

    /**
     * Legacy test case: particlesIa004.v
     */
    @Test
    @Tag("positive")
    public void particlesIa004_document() throws Exception {
        validDocument("particlesIa004.xsd", "particlesIa004.xml", "particlesia004-particlesIa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIa004_validationCheck() throws Exception {
        validationCheck("particlesIa004.xsd", "particlesIa004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=absent, R nillable=FALSE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa005() throws Exception {
        checkSignature("particlesIa005.xsd");
    }

    /**
     * Legacy test case: particlesIa005.v
     */
    @Test
    @Tag("positive")
    public void particlesIa005_document() throws Exception {
        validDocument("particlesIa005.xsd", "particlesIa005.xml", "particlesia005-particlesIa005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIa005_validationCheck() throws Exception {
        validationCheck("particlesIa005.xsd", "particlesIa005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=FALSE, R nillable=TRUE
     */
    @Test
    @Tag("negative")
    public void particlesIa006() {
        assertCompilationFails("particlesIa006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=TRUE, R nillable=FALSE
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa007() throws Exception {
        checkSignature("particlesIa007.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=absent, R nillable=TRUE
     */
    @Test
    @Tag("negative")
    public void particlesIa008() {
        assertCompilationFails("particlesIa008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B nillable=TRUE, R nillable=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIa009() throws Exception {
        checkSignature("particlesIa009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIb001() throws Exception {
        checkSignature("particlesIb001.xsd");
    }

    /**
     * Legacy test case: particlesIb001.v
     */
    @Test
    @Tag("positive")
    public void particlesIb001_document() throws Exception {
        validDocument("particlesIb001.xsd", "particlesIb001.xml", "particlesib001-particlesIb001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIb001_validationCheck() throws Exception {
        validationCheck("particlesIb001.xsd", "particlesIb001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=bar
     */
    @Test
    @Tag("negative")
    public void particlesIb002() {
        assertCompilationFails("particlesIb002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=ref to foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIb003() throws Exception {
        checkSignature("particlesIb003.xsd");
    }

    /**
     * Legacy test case: particlesIb003.v
     */
    @Test
    @Tag("positive")
    public void particlesIb003_document() throws Exception {
        validDocument("particlesIb003.xsd", "particlesIb003.xml", "particlesib003-particlesIb003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIb003_validationCheck() throws Exception {
        validationCheck("particlesIb003.xsd", "particlesIb003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=ref to bar
     */
    @Test
    @Tag("negative")
    public void particlesIb004() {
        assertCompilationFails("particlesIb004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=ref to group which has foo only
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesIb005() throws Exception {
        checkSignature("particlesIb005.xsd");
    }

    /**
     * Legacy test case: particlesIb005.v
     */
    @Test
    @Tag("positive")
    public void particlesIb005_document() throws Exception {
        validDocument("particlesIb005.xsd", "particlesIb005.xml", "particlesib005-particlesIb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesIb005_validationCheck() throws Exception {
        validationCheck("particlesIb005.xsd", "particlesIb005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=ref to group which has foo and bar
     */
    @Test
    @Tag("negative")
    public void particlesIb006() {
        assertCompilationFails("particlesIb006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : NameAndTypedOK (elt:elt )
     * element R drived by restriction from element B: B name=foo, R name=ref to group which as bar only
     */
    @Test
    @Tag("negative")
    public void particlesIb007() {
        assertCompilationFails("particlesIb007.xsd");
    }
}
