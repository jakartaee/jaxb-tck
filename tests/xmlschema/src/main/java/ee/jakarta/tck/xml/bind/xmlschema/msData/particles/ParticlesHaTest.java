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
public class ParticlesHaTest extends MultiSchemaTestSupport {

    public ParticlesHaTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' :sequence is empty
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa001() throws Exception {
        checkSignature("particlesHa001.xsd");
    }

    /**
     * Legacy test case: particlesHa001.v
     */
    @Test
    @Tag("positive")
    public void particlesHa001_document() throws Exception {
        validDocument("particlesHa001.xsd", "particlesHa001.xml", "particlesha001-particlesHa001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa001_validationCheck() throws Exception {
        validationCheck("particlesHa001.xsd", "particlesHa001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a model group (P) with minOccurs=maxOccurs=1, and the (S) has
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa002() throws Exception {
        checkSignature("particlesHa002.xsd");
    }

    /**
     * Legacy test case: particlesHa002.v
     */
    @Test
    @Tag("positive")
    public void particlesHa002_document() throws Exception {
        validDocument("particlesHa002.xsd", "particlesHa002.xml", "particlesha002-particlesHa002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa002_validationCheck() throws Exception {
        validationCheck("particlesHa002.xsd", "particlesHa002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a 'choice' (P) with minOccurs=maxOccurs=1, and the (S) has
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa003() throws Exception {
        checkSignature("particlesHa003.xsd");
    }

    /**
     * Legacy test case: particlesHa003.v
     */
    @Test
    @Tag("positive")
    public void particlesHa003_document() throws Exception {
        validDocument("particlesHa003.xsd", "particlesHa003.xml", "particlesha003-particlesHa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa003_validationCheck() throws Exception {
        validationCheck("particlesHa003.xsd", "particlesHa003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a 'sequence' (P) with minOccurs=maxOccurs=1, and the (S) has
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa004() throws Exception {
        checkSignature("particlesHa004.xsd");
    }

    /**
     * Legacy test case: particlesHa004.v
     */
    @Test
    @Tag("positive")
    public void particlesHa004_document() throws Exception {
        validDocument("particlesHa004.xsd", "particlesHa004.xml", "particlesha004-particlesHa004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa004_validationCheck() throws Exception {
        validationCheck("particlesHa004.xsd", "particlesHa004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a model group (P) with minOccurs=maxOccurs=1, and the (P) is
     * itself among the particles of a 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa005() throws Exception {
        checkSignature("particlesHa005.xsd");
    }

    /**
     * Legacy test case: particlesHa005.v
     */
    @Test
    @Tag("positive")
    public void particlesHa005_document() throws Exception {
        validDocument("particlesHa005.xsd", "particlesHa005.xml", "particlesha005-particlesHa005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa005_validationCheck() throws Exception {
        validationCheck("particlesHa005.xsd", "particlesHa005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a 'choice' (P) with minOccurs=maxOccurs=1, and the (P) is
     * itself among the particles of a 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa006() throws Exception {
        checkSignature("particlesHa006.xsd");
    }

    /**
     * Legacy test case: particlesHa006.v
     */
    @Test
    @Tag("positive")
    public void particlesHa006_document() throws Exception {
        validDocument("particlesHa006.xsd", "particlesHa006.xml", "particlesha006-particlesHa006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa006_validationCheck() throws Exception {
        validationCheck("particlesHa006.xsd", "particlesHa006.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'sequence' : sequence (S) appears under a 'sequence' (P) with minOccurs=maxOccurs=1, and the (P) is
     * itself among the particles of a 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa007() throws Exception {
        checkSignature("particlesHa007.xsd");
    }

    /**
     * Legacy test case: particlesHa007.v
     */
    @Test
    @Tag("positive")
    public void particlesHa007_document() throws Exception {
        validDocument("particlesHa007.xsd", "particlesHa007.xml", "particlesha007-particlesHa007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa007_validationCheck() throws Exception {
        validationCheck("particlesHa007.xsd", "particlesHa007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) is empty and the group within which ( C) appears has minOccurs of 0
     */
    @Test
    @Tag("negative")
    public void particlesHa008() {
        assertCompilationFails("particlesHa008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) is empty and the 'choice' within which ( C) appears has minOccurs of 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa009() throws Exception {
        checkSignature("particlesHa009.xsd");
    }

    /**
     * Legacy test case: particlesHa009.v
     */
    @Test
    @Tag("positive")
    public void particlesHa009_document() throws Exception {
        validDocument("particlesHa009.xsd", "particlesHa009.xml", "particlesha009-particlesHa009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa009_validationCheck() throws Exception {
        validationCheck("particlesHa009.xsd", "particlesHa009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) is empty and the 'sequence' within which ( C) appears has minOccurs of 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa010() throws Exception {
        checkSignature("particlesHa010.xsd");
    }

    /**
     * Legacy test case: particlesHa010.v
     */
    @Test
    @Tag("positive")
    public void particlesHa010_document() throws Exception {
        validDocument("particlesHa010.xsd", "particlesHa010.xml", "particlesha010-particlesHa010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa010_validationCheck() throws Exception {
        validationCheck("particlesHa010.xsd", "particlesHa010.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under group (P) with minOccurs=maxOccurs=1, and the ( C) has only one
     * member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa011() throws Exception {
        checkSignature("particlesHa011.xsd");
    }

    /**
     * Legacy test case: particlesHa011.v
     */
    @Test
    @Tag("positive")
    public void particlesHa011_document() throws Exception {
        validDocument("particlesHa011.xsd", "particlesHa011.xml", "particlesha011-particlesHa011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa011_validationCheck() throws Exception {
        validationCheck("particlesHa011.xsd", "particlesHa011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under 'choice' (P) with minOccurs=maxOccurs=1, and the ( C) has only
     * one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa012() throws Exception {
        checkSignature("particlesHa012.xsd");
    }

    /**
     * Legacy test case: particlesHa012.v
     */
    @Test
    @Tag("positive")
    public void particlesHa012_document() throws Exception {
        validDocument("particlesHa012.xsd", "particlesHa012.xml", "particlesha012-particlesHa012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa012_validationCheck() throws Exception {
        validationCheck("particlesHa012.xsd", "particlesHa012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under 'sequence' (P) with minOccurs=maxOccurs=1, and the ( C) has only
     * one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa013() throws Exception {
        checkSignature("particlesHa013.xsd");
    }

    /**
     * Legacy test case: particlesHa013.v
     */
    @Test
    @Tag("positive")
    public void particlesHa013_document() throws Exception {
        validDocument("particlesHa013.xsd", "particlesHa013.xml", "particlesha013-particlesHa013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa013_validationCheck() throws Exception {
        validationCheck("particlesHa013.xsd", "particlesHa013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under group (P) with minOccurs=maxOccurs=1, and the (P) is itself
     * among the particles of a 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa014() throws Exception {
        checkSignature("particlesHa014.xsd");
    }

    /**
     * Legacy test case: particlesHa014.v
     */
    @Test
    @Tag("positive")
    public void particlesHa014_document() throws Exception {
        validDocument("particlesHa014.xsd", "particlesHa014.xml", "particlesha014-particlesHa014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa014_validationCheck() throws Exception {
        validationCheck("particlesHa014.xsd", "particlesHa014.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under 'choice' (P) with minOccurs=maxOccurs=1, and the (P) is itself
     * among the particles of a 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa015() throws Exception {
        checkSignature("particlesHa015.xsd");
    }

    /**
     * Legacy test case: particlesHa015.v
     */
    @Test
    @Tag("positive")
    public void particlesHa015_document() throws Exception {
        validDocument("particlesHa015.xsd", "particlesHa015.xml", "particlesha015-particlesHa015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa015_validationCheck() throws Exception {
        validationCheck("particlesHa015.xsd", "particlesHa015.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of 'choice' : choice ( C) appears under 'sequence' (P) with minOccurs=maxOccurs=1, and the (P) is itself
     * among the particles of a 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa016() throws Exception {
        checkSignature("particlesHa016.xsd");
    }

    /**
     * Legacy test case: particlesHa016.v
     */
    @Test
    @Tag("positive")
    public void particlesHa016_document() throws Exception {
        validDocument("particlesHa016.xsd", "particlesHa016.xml", "particlesha016-particlesHa016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa016_validationCheck() throws Exception {
        validationCheck("particlesHa016.xsd", "particlesHa016.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of particles: All is empty
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa017() throws Exception {
        checkSignature("particlesHa017.xsd");
    }

    /**
     * Legacy test case: particlesHa017.v
     */
    @Test
    @Tag("positive")
    public void particlesHa017_document() throws Exception {
        validDocument("particlesHa017.xsd", "particlesHa017.xml", "particlesha017-particlesHa017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa017_validationCheck() throws Exception {
        validationCheck("particlesHa017.xsd", "particlesHa017.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : ignore pointless
     * occurences of particles: All has only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa018() throws Exception {
        checkSignature("particlesHa018.xsd");
    }

    /**
     * Legacy test case: particlesHa018.v
     */
    @Test
    @Tag("positive")
    public void particlesHa018_document() throws Exception {
        validDocument("particlesHa018.xsd", "particlesHa018.xml", "particlesha018-particlesHa018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesHa018_validationCheck() throws Exception {
        validationCheck("particlesHa018.xsd", "particlesHa018.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: Element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa020() throws Exception {
        checkSignature("particlesHa020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: Element
     */
    @Test
    @Tag("negative")
    public void particlesHa021() {
        assertCompilationFails("particlesHa021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: Element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa022() throws Exception {
        checkSignature("particlesHa022.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa050() throws Exception {
        checkSignature("particlesHa050.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa051() throws Exception {
        checkSignature("particlesHa051.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: any
     */
    @Test
    @Tag("negative")
    public void particlesHa052() {
        assertCompilationFails("particlesHa052.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa053() throws Exception {
        checkSignature("particlesHa053.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa054() throws Exception {
        checkSignature("particlesHa054.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa070() throws Exception {
        checkSignature("particlesHa070.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: all
     */
    @Test
    @Tag("negative")
    public void particlesHa071() {
        assertCompilationFails("particlesHa071.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: sequence
     */
    @Test
    @Tag("positive")
    public void particlesHa080() {
        assertCompiles("particlesHa080.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa081() {
        assertCompilationFails("particlesHa081.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa082() {
        assertCompilationFails("particlesHa082.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa083() {
        assertCompilationFails("particlesHa083.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: sequence
     */
    @Test
    @Tag("positive")
    public void particlesHa084() {
        assertCompiles("particlesHa084.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa100() throws Exception {
        checkSignature("particlesHa100.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa101() {
        assertCompilationFails("particlesHa101.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa102() {
        assertCompilationFails("particlesHa102.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: any; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa103() {
        assertCompilationFails("particlesHa103.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: element; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa120() throws Exception {
        checkSignature("particlesHa120.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: element; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa121() {
        assertCompilationFails("particlesHa121.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: element; Derived: all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa122() throws Exception {
        checkSignature("particlesHa122.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: element; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa123() {
        assertCompilationFails("particlesHa123.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa140() {
        assertCompilationFails("particlesHa140.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa141() throws Exception {
        checkSignature("particlesHa141.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa142() throws Exception {
        checkSignature("particlesHa142.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: any
     */
    @Test
    @Tag("negative")
    public void particlesHa143() {
        assertCompilationFails("particlesHa143.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa144() {
        assertCompilationFails("particlesHa144.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: all
     */
    @Test
    @Tag("negative")
    public void particlesHa145() {
        assertCompilationFails("particlesHa145.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa146() throws Exception {
        checkSignature("particlesHa146.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: sequence; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa147() {
        assertCompilationFails("particlesHa147.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa160() throws Exception {
        checkSignature("particlesHa160.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa161() {
        assertCompilationFails("particlesHa161.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa162() {
        assertCompilationFails("particlesHa162.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: any
     */
    @Test
    @Tag("negative")
    public void particlesHa163() {
        assertCompilationFails("particlesHa163.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa164() {
        assertCompilationFails("particlesHa164.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa165() throws Exception {
        checkSignature("particlesHa165.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa166() {
        assertCompilationFails("particlesHa166.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa167() throws Exception {
        checkSignature("particlesHa167.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa168() {
        assertCompilationFails("particlesHa168.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: choice; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa169() {
        assertCompilationFails("particlesHa169.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa180() throws Exception {
        checkSignature("particlesHa180.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: element
     */
    @Test
    @Tag("negative")
    public void particlesHa181() {
        assertCompilationFails("particlesHa181.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: choice
     */
    @Test
    @Tag("negative")
    public void particlesHa182() {
        assertCompilationFails("particlesHa182.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: any
     */
    @Test
    @Tag("negative")
    public void particlesHa183() {
        assertCompilationFails("particlesHa183.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: any
     */
    @Test
    @Tag("negative")
    public void particlesHa184() {
        assertCompilationFails("particlesHa184.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa185() throws Exception {
        checkSignature("particlesHa185.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa186() throws Exception {
        checkSignature("particlesHa186.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: all
     */
    @Test
    @Tag("negative")
    public void particlesHa187() {
        assertCompilationFails("particlesHa187.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesHa188() throws Exception {
        checkSignature("particlesHa188.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Apply Pointless rules at
     * top level, Base: all; Derived: sequence
     */
    @Test
    @Tag("negative")
    public void particlesHa189() {
        assertCompilationFails("particlesHa189.xsd");
    }
}
