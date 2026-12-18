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

package ee.jakarta.tck.xml.bind.xmlschema.msData.wildcards;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/wildcards/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Wildcards">Wildcards</a>
 */
public class WildITest extends MultiSchemaTestSupport {

    public WildITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANY with an attribute that has a non-schema namespace, a:b="c" where xmlns:a="foo"
     * in xsd:schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI001() throws Exception {
        checkSignature("wildI001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with an attribute a:b="c" where a doesn't have a non-schema namespace
     */
    @Test
    @Tag("negative")
    public void wildI002() {
        assertCompilationFails("wildI002.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY with an attribute foo="bar" where foo is a random attribute
     */
    @Test
    @Tag("negative")
    public void wildI003() {
        assertCompilationFails("wildI003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 67191 - ensuring that processContents of lax will validate
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI004() throws Exception {
        checkSignature("wildI004.xsd");
    }

    /**
     * Legacy test case: wildI004.v
     */
    @Test
    @Tag("positive")
    public void wildI004_document() throws Exception {
        validDocument("wildI004.xsd", "wildI004.xml", "wildi004-wildI004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI004_validationCheck() throws Exception {
        validationCheck("wildI004.xsd", "wildI004.xml");
    }

    /**
     * TEST :Syntax Validation - any : 67191 - ensuring that processContents of lax will validate
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI004i() throws Exception {
        checkSignature("wildI004i.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in sequence with different namespaces and valid instance xml
     */
    @Test
    @Tag("positive")
    public void wildI005() {
        assertCompiles("wildI005.xsd", "wildI005a.xsd");
    }

    /**
     * Legacy test case: wildI005.v
     */
    @Test
    @Tag("positive")
    public void wildI005_document() throws Exception {
        validDocument(List.of("wildI005.xsd", "wildI005a.xsd"), "wildI005.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI005_validationCheck() throws Exception {
        validationCheck(List.of("wildI005.xsd", "wildI005a.xsd"), "wildI005.xml", "wildI005.xsd", "wildI005a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in choice with different namespaces (a, b, ##targetNamespace,
     * ##local), and valid instance xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI006() throws Exception {
        checkSignature("wildI006.xsd", "wildI006a.xsd");
    }

    /**
     * Legacy test case: wildI006.v
     */
    @Test
    @Tag("positive")
    public void wildI006_document() throws Exception {
        validDocument(List.of("wildI006.xsd", "wildI006a.xsd"), "wildI006.xml", "wildi006-wildI006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI006_validationCheck() throws Exception {
        validationCheck(List.of("wildI006.xsd", "wildI006a.xsd"), "wildI006.xml", "wildI006.xsd", "wildI006a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in choice with namespaces (##other, ##targetNamespace), and valid
     * instance xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI007() throws Exception {
        checkSignature("wildI007.xsd");
    }

    /**
     * Legacy test case: wildI007.v
     */
    @Test
    @Tag("positive")
    public void wildI007_document() throws Exception {
        validDocument("wildI007.xsd", "wildI007.xml", "wildi007-wildI007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI007_validationCheck() throws Exception {
        validationCheck("wildI007.xsd", "wildI007.xml");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in choice with namespaces (##other, ##local), this test is valid,
     * because ##other means NOT ##local or ##targetNamespace. Therefore, it is NOT non-deterministic
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildI008() throws Exception {
        checkSignature("wildI008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in choice with namespaces (##other, A), non-deterministic declaration
     */
    @Test
    @Tag("negative")
    public void wildI009() {
        assertCompilationFails("wildI009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in choice with namespaces (A, A), non-deterministic declaration
     */
    @Test
    @Tag("negative")
    public void wildI010() {
        assertCompilationFails("wildI010.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in sequence with namespaces (##other{1}, A{1}), non-deterministic
     * declaration
     */
    @Test
    @Tag("positive")
    public void wildI011() {
        assertCompiles("wildI011.xsd");
    }

    /**
     * Legacy test case: wildI011.v
     */
    @Test
    @Tag("positive")
    public void wildI011_document() throws Exception {
        validDocument("wildI011.xsd", "wildI011.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI011_validationCheck() throws Exception {
        validationCheck("wildI011.xsd", "wildI011.xml");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in sequence with namespaces (##other{1}, A{2}), non-deterministic
     * declaration
     */
    @Test
    @Tag("positive")
    public void wildI012() {
        assertCompiles("wildI012.xsd");
    }

    /**
     * Legacy test case: wildI012.v
     */
    @Test
    @Tag("positive")
    public void wildI012_document() throws Exception {
        validDocument("wildI012.xsd", "wildI012.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildI012_validationCheck() throws Exception {
        validationCheck("wildI012.xsd", "wildI012.xml");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in sequence with namespaces (##other{2}, A{1}), non-deterministic
     * declaration
     */
    @Test
    @Tag("negative")
    public void wildI013() {
        assertCompilationFails("wildI013.xsd");
    }

    /**
     * TEST :Syntax Validation - any : multiple any in sequence with namespaces (A{1},##other{2}, A{1}), non-deterministic
     * declaration
     */
    @Test
    @Tag("negative")
    public void wildI014() {
        assertCompilationFails("wildI014.xsd");
    }
}
