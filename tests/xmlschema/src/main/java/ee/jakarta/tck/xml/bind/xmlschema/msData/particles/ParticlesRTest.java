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
public class ParticlesRTest extends MultiSchemaTestSupport {

    public ParticlesRTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=1, R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR001() throws Exception {
        checkSignature("particlesR001.xsd");
    }

    /**
     * Legacy test case: particlesR001.v
     */
    @Test
    @Tag("positive")
    public void particlesR001_document() throws Exception {
        validDocument("particlesR001.xsd", "particlesR001.xml", "particlesr001-particlesR001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR001_validationCheck() throws Exception {
        validationCheck("particlesR001.xsd", "particlesR001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=1, B's
     * maxOccurs=1, R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR002() throws Exception {
        checkSignature("particlesR002.xsd");
    }

    /**
     * Legacy test case: particlesR002.v
     */
    @Test
    @Tag("positive")
    public void particlesR002_document() throws Exception {
        validDocument("particlesR002.xsd", "particlesR002.xml", "particlesr002-particlesR002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR002_validationCheck() throws Exception {
        validationCheck("particlesR002.xsd", "particlesR002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=2, R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR003() throws Exception {
        checkSignature("particlesR003.xsd");
    }

    /**
     * Legacy test case: particlesR003.v
     */
    @Test
    @Tag("positive")
    public void particlesR003_document() throws Exception {
        validDocument("particlesR003.xsd", "particlesR003.xml", "particlesr003-particlesR003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR003_validationCheck() throws Exception {
        validationCheck("particlesR003.xsd", "particlesR003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=3, R has an element with minOccurs=1, maxOccurs=3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR004() throws Exception {
        checkSignature("particlesR004.xsd");
    }

    /**
     * Legacy test case: particlesR004.v
     */
    @Test
    @Tag("positive")
    public void particlesR004_document() throws Exception {
        validDocument("particlesR004.xsd", "particlesR004.xml", "particlesr004-particlesR004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR004_validationCheck() throws Exception {
        validationCheck("particlesR004.xsd", "particlesR004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=unbounded, R has an element with minOccurs=1, maxOccurs=3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR005() throws Exception {
        checkSignature("particlesR005.xsd");
    }

    /**
     * Legacy test case: particlesR005.v
     */
    @Test
    @Tag("positive")
    public void particlesR005_document() throws Exception {
        validDocument("particlesR005.xsd", "particlesR005.xml", "particlesr005-particlesR005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR005_validationCheck() throws Exception {
        validationCheck("particlesR005.xsd", "particlesR005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=3, R has an element with minOccurs=1, maxOccurs=4
     */
    @Test
    @Tag("negative")
    public void particlesR006() {
        assertCompilationFails("particlesR006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=4, R has 2 elements, each with maxOccurs as 2 and 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR007() throws Exception {
        checkSignature("particlesR007.xsd");
    }

    /**
     * Legacy test case: particlesR007.v
     */
    @Test
    @Tag("positive")
    public void particlesR007_document() throws Exception {
        validDocument("particlesR007.xsd", "particlesR007.xml", "particlesr007-particlesR007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR007_validationCheck() throws Exception {
        validationCheck("particlesR007.xsd", "particlesR007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=3, R has 2 elements, each with maxOccurs as 2 and 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR008() throws Exception {
        checkSignature("particlesR008.xsd");
    }

    /**
     * Legacy test case: particlesR008.v
     */
    @Test
    @Tag("positive")
    public void particlesR008_document() throws Exception {
        validDocument("particlesR008.xsd", "particlesR008.xml", "particlesr008-particlesR008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR008_validationCheck() throws Exception {
        validationCheck("particlesR008.xsd", "particlesR008.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=4, B's
     * maxOccurs=4, R has 2 elements, each with minOccurs as 2 and 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR009() throws Exception {
        checkSignature("particlesR009.xsd");
    }

    /**
     * Legacy test case: particlesR009.v
     */
    @Test
    @Tag("positive")
    public void particlesR009_document() throws Exception {
        validDocument("particlesR009.xsd", "particlesR009.xml", "particlesr009-particlesR009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR009_validationCheck() throws Exception {
        validationCheck("particlesR009.xsd", "particlesR009.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=4, B's
     * maxOccurs=5, R has 2 elements, each with minOccurs as 3 and 3
     */
    @Test
    @Tag("negative")
    public void particlesR010() {
        assertCompilationFails("particlesR010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=4, R has 2 groups, each with maxOccurs as 4 and 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR011() throws Exception {
        checkSignature("particlesR011.xsd");
    }

    /**
     * Legacy test case: particlesR011.v
     */
    @Test
    @Tag("positive")
    public void particlesR011_document() throws Exception {
        validDocument("particlesR011.xsd", "particlesR011.xml", "particlesr011-particlesR011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR011_validationCheck() throws Exception {
        validationCheck("particlesR011.xsd", "particlesR011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=0, B's
     * maxOccurs=3, R's minOccurs=0, B's maxOccurs=2, but have 2 children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR012() throws Exception {
        checkSignature("particlesR012.xsd");
    }

    /**
     * Legacy test case: particlesR012.v
     */
    @Test
    @Tag("positive")
    public void particlesR012_document() throws Exception {
        validDocument("particlesR012.xsd", "particlesR012.xml", "particlesr012-particlesR012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR012_validationCheck() throws Exception {
        validationCheck("particlesR012.xsd", "particlesR012.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=3, B's
     * maxOccurs=8, R's minOccurs=3, B's maxOccurs=4, have 2 children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR013() throws Exception {
        checkSignature("particlesR013.xsd");
    }

    /**
     * Legacy test case: particlesR013.v
     */
    @Test
    @Tag("positive")
    public void particlesR013_document() throws Exception {
        validDocument("particlesR013.xsd", "particlesR013.xml", "particlesr013-particlesR013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR013_validationCheck() throws Exception {
        validationCheck("particlesR013.xsd", "particlesR013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's minOccurs=4, B's
     * maxOccurs=8, R's minOccurs=2, B's maxOccurs=2, have 2 children
     */
    @Test
    @Tag("negative")
    public void particlesR014() {
        assertCompilationFails("particlesR014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##any, R
     * has an element targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR015() throws Exception {
        checkSignature("particlesR015.xsd");
    }

    /**
     * Legacy test case: particlesR015.v
     */
    @Test
    @Tag("positive")
    public void particlesR015_document() throws Exception {
        validDocument("particlesR015.xsd", "particlesR015.xml", "particlesr015-particlesR015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR015_validationCheck() throws Exception {
        validationCheck(List.of("particlesR015.xsd"), "particlesR015.xml", "particlesR015.xsd", "particlesR015.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##any, R
     * has an element from no namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR016() throws Exception {
        checkSignature("particlesR016.xsd");
    }

    /**
     * Legacy test case: particlesR016.v
     */
    @Test
    @Tag("positive")
    public void particlesR016_document() throws Exception {
        validDocument("particlesR016.xsd", "particlesR016.xml", "particlesr016-particlesR016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR016_validationCheck() throws Exception {
        validationCheck(List.of("particlesR016.xsd"), "particlesR016.xml", "particlesR016.xsd", "particlesR016.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##any, R
     * has an element from foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR017() throws Exception {
        checkSignature("particlesR017.xsd");
    }

    /**
     * Legacy test case: particlesR017.v
     */
    @Test
    @Tag("positive")
    public void particlesR017_document() throws Exception {
        validDocument("particlesR017.xsd", "particlesR017.xml", "particlesr017-particlesR017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR017_validationCheck() throws Exception {
        validationCheck(List.of("particlesR017.xsd"), "particlesR017.xml", "particlesR017.xsd", "particlesR017.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##other,
     * R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesR018() {
        assertCompilationFails("particlesR018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##other,
     * R has an element from no namespace. This xsd is invalid because ##other does not allow no-namespace elements (need
     * to use ##local).
     */
    @Test
    @Tag("negative")
    public void particlesR019() {
        assertCompilationFails("particlesR019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##other,
     * R has an element from foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR020() throws Exception {
        checkSignature("particlesR020.xsd");
    }

    /**
     * Legacy test case: particlesR020.v
     */
    @Test
    @Tag("positive")
    public void particlesR020_document() throws Exception {
        validDocument("particlesR020.xsd", "particlesR020.xml", "particlesr020-particlesR020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR020_validationCheck() throws Exception {
        validationCheck(List.of("particlesR020.xsd"), "particlesR020.xml", "particlesR020.xsd", "particlesR020.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##local,
     * R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesR021() {
        assertCompilationFails("particlesR021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##local,
     * R has an element from no namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR022() throws Exception {
        checkSignature("particlesR022.xsd");
    }

    /**
     * Legacy test case: particlesR022.v
     */
    @Test
    @Tag("positive")
    public void particlesR022_document() throws Exception {
        validDocument("particlesR022.xsd", "particlesR022.xml", "particlesr022-particlesR022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR022_validationCheck() throws Exception {
        validationCheck(List.of("particlesR022.xsd"), "particlesR022.xml", "particlesR022.xsd", "particlesR022.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=##local,
     * R has an element from foo
     */
    @Test
    @Tag("negative")
    public void particlesR023() {
        assertCompilationFails("particlesR023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's
     * namespace=##targetNamespace, R has an element targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR024() throws Exception {
        checkSignature("particlesR024.xsd");
    }

    /**
     * Legacy test case: particlesR024.v
     */
    @Test
    @Tag("positive")
    public void particlesR024_document() throws Exception {
        validDocument("particlesR024.xsd", "particlesR024.xml", "particlesr024-particlesR024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR024_validationCheck() throws Exception {
        validationCheck("particlesR024.xsd", "particlesR024.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's
     * namespace=##targetNamespace, R has an element from no namespace
     */
    @Test
    @Tag("negative")
    public void particlesR025() {
        assertCompilationFails("particlesR025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's
     * namespace=##targetNamespace, R has an element from foo
     */
    @Test
    @Tag("negative")
    public void particlesR026() {
        assertCompilationFails("particlesR026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=foo,
     * bar', R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesR027() {
        assertCompilationFails("particlesR027.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=foo,
     * bar', R has an element from no namespace
     */
    @Test
    @Tag("negative")
    public void particlesR028() {
        assertCompilationFails("particlesR028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=foo,
     * bar', R has an element from foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR029() throws Exception {
        checkSignature("particlesR029.xsd");
    }

    /**
     * Legacy test case: particlesR029.v
     */
    @Test
    @Tag("positive")
    public void particlesR029_document() throws Exception {
        validDocument("particlesR029.xsd", "particlesR029.xml", "particlesr029-particlesR029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR029_validationCheck() throws Exception {
        validationCheck(List.of("particlesR029.xsd"), "particlesR029.xml", "particlesR029.xsd", "particlesR029.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=foo,
     * bar', R has an element from bar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesR030() throws Exception {
        checkSignature("particlesR030.xsd");
    }

    /**
     * Legacy test case: particlesR030.v
     */
    @Test
    @Tag("positive")
    public void particlesR030_document() throws Exception {
        validDocument("particlesR030.xsd", "particlesR030.xml", "particlesr030-particlesR030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesR030_validationCheck() throws Exception {
        validationCheck(List.of("particlesR030.xsd"), "particlesR030.xml", "particlesR030.xsd", "particlesR030.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Choice:Any - NSRecurseCheckCardinality) (Choice) R drived by restriction from (Choice) B : B's namespace=foo,
     * bar', R has an element from abc
     */
    @Test
    @Tag("negative")
    public void particlesR031() {
        assertCompilationFails("particlesR031.xsd");
    }
}
