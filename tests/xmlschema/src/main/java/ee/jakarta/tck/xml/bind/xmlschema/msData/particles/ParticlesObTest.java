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
public class ParticlesObTest extends MultiSchemaTestSupport {

    public ParticlesObTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.particles");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=absent
     */
    @Test
    @Tag("positive")
    public void particlesOb001() {
        assertCompiles("particlesOb001.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=##any
     */
    @Test
    @Tag("positive")
    public void particlesOb002() {
        assertCompiles("particlesOb002.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=##other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb003() throws Exception {
        checkSignature("particlesOb003.xsd");
    }

    /**
     * Legacy test case: particlesOb003.v
     */
    @Test
    @Tag("positive")
    public void particlesOb003_document() throws Exception {
        validDocument("particlesOb003.xsd", "particlesOb003.xml", "particlesob003-particlesOb003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb003_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb003.xsd"),
                "particlesOb003.xml", "particlesOb003.xsd", "particlesOb003b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=##local
     */
    @Test
    @Tag("positive")
    public void particlesOb004() {
        assertCompiles("particlesOb004.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's
     * namespace=##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb005() throws Exception {
        checkSignature("particlesOb005.xsd");
    }

    /**
     * Legacy test case: particlesOb005.v
     */
    @Test
    @Tag("positive")
    public void particlesOb005_document() throws Exception {
        validDocument("particlesOb005.xsd", "particlesOb005.xml", "particlesob005-particlesOb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb005_validationCheck() throws Exception {
        validationCheck("particlesOb005.xsd", "particlesOb005.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=foo bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb006() throws Exception {
        checkSignature("particlesOb006.xsd");
    }

    /**
     * Legacy test case: particlesOb006.v
     */
    @Test
    @Tag("positive")
    public void particlesOb006_document() throws Exception {
        validDocument("particlesOb006.xsd", "particlesOb006.xml", "particlesob006-particlesOb006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb006_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb006.xsd"),
                "particlesOb006.xml", "particlesOb006.xsd", "particlesOb006b.xsd", "particlesOb006c.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=##local, foo,
     * bar, ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb007() throws Exception {
        checkSignature("particlesOb007.xsd");
    }

    /**
     * Legacy test case: particlesOb007.v
     */
    @Test
    @Tag("positive")
    public void particlesOb007_document() throws Exception {
        validDocument("particlesOb007.xsd", "particlesOb007.xml", "particlesob007-particlesOb007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb007_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb007.xsd"),
                "particlesOb007.xml", "particlesOb007.xsd", "particlesOb007b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's
     * namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("positive")
    public void particlesOb008() {
        assertCompiles("particlesOb008.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##any, R's namespace=foo, ##local,
     * bar
     */
    @Test
    @Tag("positive")
    public void particlesOb009() {
        assertCompiles("particlesOb009.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesOb010() {
        assertCompilationFails("particlesOb010.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=##any
     */
    @Test
    @Tag("negative")
    public void particlesOb011() {
        assertCompilationFails("particlesOb011.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=##other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb012() throws Exception {
        checkSignature("particlesOb012.xsd");
    }

    /**
     * Legacy test case: particlesOb012.v
     */
    @Test
    @Tag("positive")
    public void particlesOb012_document() throws Exception {
        validDocument("particlesOb012.xsd", "particlesOb012.xml", "particlesob012-particlesOb012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb012_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb012.xsd"),
                "particlesOb012.xml", "particlesOb012.xsd", "particlesOb012b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=##local
     */
    @Test
    @Tag("positive")
    public void particlesOb013() {
        assertCompiles("particlesOb013.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's
     * namespace=##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb014() {
        assertCompilationFails("particlesOb014.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=foo bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb015() throws Exception {
        checkSignature("particlesOb015.xsd");
    }

    /**
     * Legacy test case: particlesOb015.v
     */
    @Test
    @Tag("positive")
    public void particlesOb015_document() throws Exception {
        validDocument("particlesOb015.xsd", "particlesOb015.xml", "particlesob015-particlesOb015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb015_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb015.xsd"),
                "particlesOb015.xml", "particlesOb015.xsd", "particlesOb015b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=##local, foo,
     * bar, ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb016() {
        assertCompilationFails("particlesOb016.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's
     * namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("negative")
    public void particlesOb017() {
        assertCompilationFails("particlesOb017.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##other, R's namespace=foo, ##local,
     * bar
     */
    @Test
    @Tag("positive")
    public void particlesOb018() {
        assertCompiles("particlesOb018.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=bsent
     */
    @Test
    @Tag("negative")
    public void particlesOb019() {
        assertCompilationFails("particlesOb019.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=##any
     */
    @Test
    @Tag("negative")
    public void particlesOb020() {
        assertCompilationFails("particlesOb020.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=##other
     */
    @Test
    @Tag("negative")
    public void particlesOb021() {
        assertCompilationFails("particlesOb021.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=##local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb022() throws Exception {
        checkSignature("particlesOb022.xsd");
    }

    /**
     * Legacy test case: particlesOb022.v
     */
    @Test
    @Tag("positive")
    public void particlesOb022_document() throws Exception {
        validDocument("particlesOb022.xsd", "particlesOb022.xml", "particlesob022-particlesOb022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb022_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb022.xsd"),
                "particlesOb022.xml", "particlesOb022.xsd", "particlesOb022a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's
     * namespace=##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb023() {
        assertCompilationFails("particlesOb023.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=foo bar'
     */
    @Test
    @Tag("negative")
    public void particlesOb024() {
        assertCompilationFails("particlesOb024.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=##local, foo,
     * bar, ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb025() {
        assertCompilationFails("particlesOb025.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's
     * namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("negative")
    public void particlesOb026() {
        assertCompilationFails("particlesOb026.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, R's namespace=foo, ##local,
     * bar
     */
    @Test
    @Tag("negative")
    public void particlesOb027() {
        assertCompilationFails("particlesOb027.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesOb028() {
        assertCompilationFails("particlesOb028.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##any
     */
    @Test
    @Tag("negative")
    public void particlesOb029() {
        assertCompilationFails("particlesOb029.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##other
     */
    @Test
    @Tag("negative")
    public void particlesOb030() {
        assertCompilationFails("particlesOb030.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##local
     */
    @Test
    @Tag("negative")
    public void particlesOb031() {
        assertCompilationFails("particlesOb031.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb032() throws Exception {
        checkSignature("particlesOb032.xsd");
    }

    /**
     * Legacy test case: particlesOb032.v
     */
    @Test
    @Tag("positive")
    public void particlesOb032_document() throws Exception {
        validDocument("particlesOb032.xsd", "particlesOb032.xml", "particlesob032-particlesOb032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb032_validationCheck() throws Exception {
        validationCheck("particlesOb032.xsd", "particlesOb032.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's namespace=foo
     * bar'
     */
    @Test
    @Tag("negative")
    public void particlesOb033() {
        assertCompilationFails("particlesOb033.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##local, foo, bar, ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb034() {
        assertCompilationFails("particlesOb034.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("negative")
    public void particlesOb035() {
        assertCompilationFails("particlesOb035.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##targetNamespace, R's
     * namespace=foo, ##local, bar
     */
    @Test
    @Tag("negative")
    public void particlesOb036() {
        assertCompilationFails("particlesOb036.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesOb037() {
        assertCompilationFails("particlesOb037.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=##any
     */
    @Test
    @Tag("negative")
    public void particlesOb038() {
        assertCompilationFails("particlesOb038.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=##other
     */
    @Test
    @Tag("negative")
    public void particlesOb039() {
        assertCompilationFails("particlesOb039.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=##local
     */
    @Test
    @Tag("negative")
    public void particlesOb040() {
        assertCompilationFails("particlesOb040.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's
     * namespace=##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb041() {
        assertCompilationFails("particlesOb041.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=foo bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb042() throws Exception {
        checkSignature("particlesOb042.xsd");
    }

    /**
     * Legacy test case: particlesOb042.v
     */
    @Test
    @Tag("positive")
    public void particlesOb042_document() throws Exception {
        validDocument("particlesOb042.xsd", "particlesOb042.xml", "particlesob042-particlesOb042.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb042_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb042.xsd"),
                "particlesOb042.xml", "particlesOb042.xsd", "particlesOb042c.xsd", "particlesOb042b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=##local,
     * foo, bar, ##targetNamespace
     */
    @Test
    @Tag("negative")
    public void particlesOb043() {
        assertCompilationFails("particlesOb043.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's
     * namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("negative")
    public void particlesOb044() {
        assertCompilationFails("particlesOb044.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=foo,
     * ##local, bar
     */
    @Test
    @Tag("negative")
    public void particlesOb045() {
        assertCompilationFails("particlesOb045.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=abce
     */
    @Test
    @Tag("negative")
    public void particlesOb046() {
        assertCompilationFails("particlesOb046.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb047() throws Exception {
        checkSignature("particlesOb047.xsd");
    }

    /**
     * Legacy test case: particlesOb047.v
     */
    @Test
    @Tag("positive")
    public void particlesOb047_document() throws Exception {
        validDocument("particlesOb047.xsd", "particlesOb047.xml", "particlesob047-particlesOb047.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb047_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb047.xsd"),
                "particlesOb047.xml", "particlesOb047.xsd", "particlesOb047c.xsd", "particlesOb047b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=foo bar', R's namespace=bar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb048() throws Exception {
        checkSignature("particlesOb048.xsd");
    }

    /**
     * Legacy test case: particlesOb048.v
     */
    @Test
    @Tag("positive")
    public void particlesOb048_document() throws Exception {
        validDocument("particlesOb048.xsd", "particlesOb048.xml", "particlesob048-particlesOb048.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb048_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb048.xsd"),
                "particlesOb048.xml", "particlesOb048.xsd", "particlesOb048c.xsd", "particlesOb048b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=absent
     */
    @Test
    @Tag("negative")
    public void particlesOb049() {
        assertCompilationFails("particlesOb049.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##any
     */
    @Test
    @Tag("negative")
    public void particlesOb050() {
        assertCompilationFails("particlesOb050.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##other
     */
    @Test
    @Tag("negative")
    public void particlesOb051() {
        assertCompilationFails("particlesOb051.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb052() throws Exception {
        checkSignature("particlesOb052.xsd");
    }

    /**
     * Legacy test case: particlesOb052.v
     */
    @Test
    @Tag("positive")
    public void particlesOb052_document() throws Exception {
        validDocument("particlesOb052.xsd", "particlesOb052.xml", "particlesob052-particlesOb052.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb052_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb052.xsd"),
                "particlesOb052.xml", "particlesOb052.xsd", "particlesOb052a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb053() throws Exception {
        checkSignature("particlesOb053.xsd");
    }

    /**
     * Legacy test case: particlesOb053.v
     */
    @Test
    @Tag("positive")
    public void particlesOb053_document() throws Exception {
        validDocument("particlesOb053.xsd", "particlesOb053.xml", "particlesob053-particlesOb053.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb053_validationCheck() throws Exception {
        validationCheck("particlesOb053.xsd", "particlesOb053.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=foo bar'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb054() throws Exception {
        checkSignature("particlesOb054.xsd");
    }

    /**
     * Legacy test case: particlesOb054.v
     */
    @Test
    @Tag("positive")
    public void particlesOb054_document() throws Exception {
        validDocument("particlesOb054.xsd", "particlesOb054.xml", "particlesob054-particlesOb054.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb054_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb054.xsd"),
                "particlesOb054.xml", "particlesOb054.xsd", "particlesOb054b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##local, foo, bar, ##targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb055() throws Exception {
        checkSignature("particlesOb055.xsd");
    }

    /**
     * Legacy test case: particlesOb055.v
     */
    @Test
    @Tag("positive")
    public void particlesOb055_document() throws Exception {
        validDocument("particlesOb055.xsd", "particlesOb055.xml", "particlesob055-particlesOb055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb055_validationCheck() throws Exception {
        validationCheck("particlesOb055.xsd", "particlesOb055.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=##targetNamespace, ##local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb056() throws Exception {
        checkSignature("particlesOb056.xsd");
    }

    /**
     * Legacy test case: particlesOb056.v
     */
    @Test
    @Tag("positive")
    public void particlesOb056_document() throws Exception {
        validDocument("particlesOb056.xsd", "particlesOb056.xml", "particlesob056-particlesOb056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb056_validationCheck() throws Exception {
        validationCheck("particlesOb056.xsd", "particlesOb056.xml");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=foo, ##local, bar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb057() throws Exception {
        checkSignature("particlesOb057.xsd");
    }

    /**
     * Legacy test case: particlesOb057.v
     */
    @Test
    @Tag("positive")
    public void particlesOb057_document() throws Exception {
        validDocument("particlesOb057.xsd", "particlesOb057.xml", "particlesob057-particlesOb057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb057_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb057.xsd"),
                "particlesOb057.xml", "particlesOb057.xsd", "particlesOb057c.xsd", "particlesOb057a.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=abce
     */
    @Test
    @Tag("negative")
    public void particlesOb058() {
        assertCompilationFails("particlesOb058.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb059() throws Exception {
        checkSignature("particlesOb059.xsd");
    }

    /**
     * Legacy test case: particlesOb059.v
     */
    @Test
    @Tag("positive")
    public void particlesOb059_document() throws Exception {
        validDocument("particlesOb059.xsd", "particlesOb059.xml", "particlesob059-particlesOb059.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb059_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb059.xsd"),
                "particlesOb059.xml", "particlesOb059.xsd", "particlesOb059b.xsd");
    }

    /**
     * TEST :3.9.1 The Particle Schema Component [ check length of element information items ] : Particle Derivation OK
     * (Any:Any- NSSubset) (any) R drived by restriction from (any) B : B's namespace=##local, foo, bar,
     * ##targetNamespace, R's namespace=bar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particlesOb060() throws Exception {
        checkSignature("particlesOb060.xsd");
    }

    /**
     * Legacy test case: particlesOb060.v
     */
    @Test
    @Tag("positive")
    public void particlesOb060_document() throws Exception {
        validDocument("particlesOb060.xsd", "particlesOb060.xml", "particlesob060-particlesOb060.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particlesOb060_validationCheck() throws Exception {
        validationCheck(List.of("particlesOb060.xsd"),
                "particlesOb060.xml", "particlesOb060.xsd", "particlesOb060c.xsd");
    }
}
