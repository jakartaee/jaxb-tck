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
public class ParticlesQTest extends MultiSchemaTestSupport {

    public ParticlesQTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=1, R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ001() throws Exception {
        checkSignature("particlesQ001.xsd");
    }

    /**
     * Legacy test case: particlesQ001.v
     */
    @Test
    @Tag("positive")
    public void particlesQ001_document() throws Exception {
        validDocument("particlesQ001.xsd", "particlesQ001.xml", "particlesq001-particlesQ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ001_validationCheck() throws Exception {
        validationCheck("particlesQ001.xsd", "particlesQ001.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=1, B's
     * maxOccurs=1, R's minOccurs=1, R's maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ002() throws Exception {
        checkSignature("particlesQ002.xsd");
    }

    /**
     * Legacy test case: particlesQ002.v
     */
    @Test
    @Tag("positive")
    public void particlesQ002_document() throws Exception {
        validDocument("particlesQ002.xsd", "particlesQ002.xml", "particlesq002-particlesQ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ002_validationCheck() throws Exception {
        validationCheck("particlesQ002.xsd", "particlesQ002.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=6, R's minOccurs=1, R's maxOccurs=6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ003() throws Exception {
        checkSignature("particlesQ003.xsd");
    }

    /**
     * Legacy test case: particlesQ003.v
     */
    @Test
    @Tag("positive")
    public void particlesQ003_document() throws Exception {
        validDocument("particlesQ003.xsd", "particlesQ003.xml", "particlesq003-particlesQ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ003_validationCheck() throws Exception {
        validationCheck("particlesQ003.xsd", "particlesQ003.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=6, R has an element with minOccurs=1, maxOccurs=6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ004() throws Exception {
        checkSignature("particlesQ004.xsd");
    }

    /**
     * Legacy test case: particlesQ004.v
     */
    @Test
    @Tag("positive")
    public void particlesQ004_document() throws Exception {
        validDocument("particlesQ004.xsd", "particlesQ004.xml", "particlesq004-particlesQ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ004_validationCheck() throws Exception {
        validationCheck("particlesQ004.xsd", "particlesQ004.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=unbounded, R's maxOccurs = 1000, R has element with maxOccurs unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ005() throws Exception {
        checkSignature("particlesQ005.xsd");
    }

    /**
     * Legacy test case: particlesQ005.v
     */
    @Test
    @Tag("positive")
    public void particlesQ005_document() throws Exception {
        validDocument("particlesQ005.xsd", "particlesQ005.xml", "particlesq005-particlesQ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ005_validationCheck() throws Exception {
        validationCheck("particlesQ005.xsd", "particlesQ005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=3, R has an element with minOccurs=1, maxOccurs=4
     */
    @Test
    @Tag("negative")
    public void particlesQ006() {
        assertCompilationFails("particlesQ006.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=4, R has 2 elements, each with maxOccurs as 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ007() throws Exception {
        checkSignature("particlesQ007.xsd");
    }

    /**
     * Legacy test case: particlesQ007.v
     */
    @Test
    @Tag("positive")
    public void particlesQ007_document() throws Exception {
        validDocument("particlesQ007.xsd", "particlesQ007.xml", "particlesq007-particlesQ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ007_validationCheck() throws Exception {
        validationCheck("particlesQ007.xsd", "particlesQ007.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=3, R has 2 elements, each with maxOccurs as 2
     */
    @Test
    @Tag("negative")
    public void particlesQ008() {
        assertCompilationFails("particlesQ008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=4, R has 2 groups, each has one child with maxOccurs as 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ011() throws Exception {
        checkSignature("particlesQ011.xsd");
    }

    /**
     * Legacy test case: particlesQ011.v
     */
    @Test
    @Tag("positive")
    public void particlesQ011_document() throws Exception {
        validDocument("particlesQ011.xsd", "particlesQ011.xml", "particlesq011-particlesQ011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ011_validationCheck() throws Exception {
        validationCheck("particlesQ011.xsd", "particlesQ011.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=0, B's
     * maxOccurs=3, R has 2 groups, each has one child with maxOccurs as 2
     */
    @Test
    @Tag("negative")
    public void particlesQ012() {
        assertCompilationFails("particlesQ012.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's minOccurs=4, B's
     * maxOccurs=4, R has 2 groups, each has one child with minOccurs as 2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ013() throws Exception {
        checkSignature("particlesQ013.xsd");
    }

    /**
     * Legacy test case: particlesQ013.v
     */
    @Test
    @Tag("positive")
    public void particlesQ013_document() throws Exception {
        validDocument("particlesQ013.xsd", "particlesQ013.xml", "particlesq013-particlesQ013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ013_validationCheck() throws Exception {
        validationCheck("particlesQ013.xsd", "particlesQ013.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##any, R
     * has an element from no namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ016() throws Exception {
        checkSignature("particlesQ016.xsd");
    }

    /**
     * Legacy test case: particlesQ016.v
     */
    @Test
    @Tag("positive")
    public void particlesQ016_document() throws Exception {
        validDocument("particlesQ016.xsd", "particlesQ016.xml", "particlesq016-particlesQ016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ016_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ016.xsd"), "particlesQ016.xml", "particlesQ016.xsd", "particlesQ016.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##any, R
     * has an element from namespace foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ017() throws Exception {
        checkSignature("particlesQ017.xsd");
    }

    /**
     * Legacy test case: particlesQ017.v
     */
    @Test
    @Tag("positive")
    public void particlesQ017_document() throws Exception {
        validDocument("particlesQ017.xsd", "particlesQ017.xml", "particlesq017-particlesQ017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ017_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ017.xsd"), "particlesQ017.xml", "particlesQ017.xsd", "particlesQ017.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##other,
     * R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesQ018() {
        assertCompilationFails("particlesQ018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##other,
     * R has an element from no namespace. This is invalid because ##other does not allow unqualified locan element.
     */
    @Test
    @Tag("negative")
    public void particlesQ019() {
        assertCompilationFails("particlesQ019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##other,
     * R has an element from foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ020() throws Exception {
        checkSignature("particlesQ020.xsd");
    }

    /**
     * Legacy test case: particlesQ020.v
     */
    @Test
    @Tag("positive")
    public void particlesQ020_document() throws Exception {
        validDocument("particlesQ020.xsd", "particlesQ020.xml", "particlesq020-particlesQ020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ020_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ020.xsd"), "particlesQ020.xml", "particlesQ020.xsd", "particlesQ020.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##local,
     * R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesQ021() {
        assertCompilationFails("particlesQ021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##local,
     * R has an element from no namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ022() throws Exception {
        checkSignature("particlesQ022.xsd");
    }

    /**
     * Legacy test case: particlesQ022.v
     */
    @Test
    @Tag("positive")
    public void particlesQ022_document() throws Exception {
        validDocument("particlesQ022.xsd", "particlesQ022.xml", "particlesq022-particlesQ022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ022_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ022.xsd"), "particlesQ022.xml", "particlesQ022.xsd", "particlesQ022.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=##local,
     * R has an element from foo
     */
    @Test
    @Tag("negative")
    public void particlesQ023() {
        assertCompilationFails("particlesQ023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's
     * namespace=##targetNamespace, R has an element targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ024() throws Exception {
        checkSignature("particlesQ024.xsd");
    }

    /**
     * Legacy test case: particlesQ024.v
     */
    @Test
    @Tag("positive")
    public void particlesQ024_document() throws Exception {
        validDocument("particlesQ024.xsd", "particlesQ024.xml", "particlesq024-particlesQ024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ024_validationCheck() throws Exception {
        validationCheck("particlesQ024.xsd", "particlesQ024.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's
     * namespace=##targetNamespace, R has an element from no namespace
     */
    @Test
    @Tag("negative")
    public void particlesQ025() {
        assertCompilationFails("particlesQ025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's
     * namespace=##targetNamespace, R has an element from foo
     */
    @Test
    @Tag("negative")
    public void particlesQ026() {
        assertCompilationFails("particlesQ026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=foo,
     * bar', R has an element targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesQ027() {
        assertCompilationFails("particlesQ027.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=foo,
     * bar', R has an element from no namespace
     */
    @Test
    @Tag("negative")
    public void particlesQ028() {
        assertCompilationFails("particlesQ028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=foo,
     * bar', R has an element from foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesQ029() throws Exception {
        checkSignature("particlesQ029.xsd");
    }

    /**
     * Legacy test case: particlesQ029.v
     */
    @Test
    @Tag("positive")
    public void particlesQ029_document() throws Exception {
        validDocument("particlesQ029.xsd", "particlesQ029.xml", "particlesq029-particlesQ029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ029_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ029.xsd"), "particlesQ029.xml", "particlesQ029.xsd", "particlesQ029.imp");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=foo,
     * bar', R has an element from foo and bar
     */
    @Test
    @Tag("positive")
    public void particlesQ030() {
        assertCompiles("particlesQ030.xsd");
    }

    /**
     * Legacy test case: particlesQ030.v
     */
    @Test
    @Tag("positive")
    public void particlesQ030_document() throws Exception {
        validDocument("particlesQ030.xsd", "particlesQ030.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ030_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ030.xsd"),
                "particlesQ030.xml", "particlesQ030.xsd", "particlesQ030.imp", "particlesQ030.imp2");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's namespace=foo,
     * bar', R has an element from abc
     */
    @Test
    @Tag("negative")
    public void particlesQ031() {
        assertCompilationFails("particlesQ031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Sequence:Any - NSRecurseCheckCardinality) (Sequence) R drived by restriction from (any) B : B's
     * namespace=##targetNamespace, foo, bar, R has an elements from targetNamespace, and foo
     */
    @Test
    @Tag("positive")
    public void particlesQ032() {
        assertCompiles("particlesQ032.xsd");
    }

    /**
     * Legacy test case: particlesQ032.v
     */
    @Test
    @Tag("positive")
    public void particlesQ032_document() throws Exception {
        validDocument("particlesQ032.xsd", "particlesQ032.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesQ032_validationCheck() throws Exception {
        validationCheck(List.of("particlesQ032.xsd"),
                "particlesQ032.xml", "particlesQ032.xsd", "particlesQ032.imp", "particlesQ032.imp2");
    }
}
