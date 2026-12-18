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
public class WildZTest extends MultiSchemaTestSupport {

    public WildZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : validate namespace set to a valid namespace URI and instance document has correct
     * elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ001() throws Exception {
        checkSignature("wildZ001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : attribute on xsd:any processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ002() throws Exception {
        checkSignature("wildZ002.xsd", "wildZ002_a.xsd", "wildZ002_b.xsd");
    }

    /**
     * Legacy test case: wildZ002.v
     */
    @Test
    @Tag("positive")
    public void wildZ002_document() throws Exception {
        validDocument(List.of("wildZ002.xsd",
                "wildZ002_a.xsd", "wildZ002_b.xsd"), "wildZ002.xml", "wildz002-wildZ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ002_validationCheck() throws Exception {
        validationCheck(List.of("wildZ002.xsd",
                "wildZ002_a.xsd", "wildZ002_b.xsd"), "wildZ002.xml", "wildZ002.xsd", "wildZ002_a.xsd", "wildZ002_b.xsd");
    }

    /**
     * TEST :Syntax Validation - any : xsd: test valid instance with elements from a different namespace where xsd defint
     * 'any' with ##other
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ003() throws Exception {
        checkSignature("wildZ003_b.xsd", "wildZ003_a.xsd");
    }

    /**
     * Legacy test case: wildZ003.v
     */
    @Test
    @Tag("positive")
    public void wildZ003_document() throws Exception {
        validDocument(List.of("wildZ003_b.xsd", "wildZ003_a.xsd"), "wildZ003.xml", "wildz003-wildZ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ003_validationCheck() throws Exception {
        validationCheck(List.of("wildZ003_b.xsd",
                "wildZ003_a.xsd"), "wildZ003.xml", "wildZ003_b.xsd", "wildZ003_a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : xsd: un-declared element when content is xsd:anyType.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ004() throws Exception {
        checkSignature("wildZ004.xsd");
    }

    /**
     * Legacy test case: wildZ004.v
     */
    @Test
    @Tag("positive")
    public void wildZ004_document() throws Exception {
        validDocument("wildZ004.xsd", "wildZ004.xml", "wildz004-wildZ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ004_validationCheck() throws Exception {
        validationCheck("wildZ004.xsd", "wildZ004.xml");
    }

    /**
     * TEST :Syntax Validation - any : any with namespace ##other should not allow targetNamespace's element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ005() throws Exception {
        checkSignature("wildZ005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : any with namespace ##other should not allow local element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ006() throws Exception {
        checkSignature("wildZ006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : XSD: When processContents=lax, xsd:any doesn't allow attributes from target
     * namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ007() throws Exception {
        checkSignature("wildZ007.xsd");
    }

    /**
     * Legacy test case: wildZ007.v
     */
    @Test
    @Tag("positive")
    public void wildZ007_document() throws Exception {
        validDocument("wildZ007.xsd", "wildZ007.xml", "wildz007-wildZ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ007_validationCheck() throws Exception {
        validationCheck("wildZ007.xsd", "wildZ007.xml");
    }

    /**
     * TEST :Syntax Validation - any : XSD: processContents on derivation
     */
    @Test
    @Tag("negative")
    public void wildZ008() {
        assertCompilationFails("wildZ008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : XSD: processContents on derivation(2)
     */
    @Test
    @Tag("negative")
    public void wildZ009() {
        assertCompilationFails("wildZ009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : XSD: processContents on derivation(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ009b() throws Exception {
        checkSignature("wildZ009b.xsd");
    }

    /**
     * TEST :Syntax Validation - any : xsd: namespace='' on wildcard any should match against ##any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ010() throws Exception {
        checkSignature("wildZ010_a.xsd");
    }

    /**
     * Legacy test case: wildZ010.v
     */
    @Test
    @Tag("positive")
    public void wildZ010_document() throws Exception {
        validDocument("wildZ010_a.xsd", "wildZ010.xml", "wildz010-wildZ010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ010_validationCheck() throws Exception {
        validationCheck(List.of("wildZ010_a.xsd"), "wildZ010.xml", "wildZ010_a.xsd", "wildZ010_b.xsd");
    }

    /**
     * TEST :Syntax Validation - any : XSD: process Contents for the complete wildcard component
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ011() throws Exception {
        checkSignature("wildZ011a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("negative")
    public void wildZ013() {
        assertCompilationFails("test328873i.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013a() throws Exception {
        checkSignature("test328873.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013b() throws Exception {
        checkSignature("test328873.xsd");
    }

    /**
     * Legacy test case: wildZ013b.v
     */
    @Test
    @Tag("positive")
    public void wildZ013b_document() throws Exception {
        validDocument("test328873.xsd", "test328873b.xml", "wildz013b-test328873b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ013b_validationCheck() throws Exception {
        validationCheck(List.of("test328873.xsd"), "test328873b.xml", "test328873.xsd", "test328873_imp.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013c() throws Exception {
        checkSignature("test328873.xsd");
    }

    /**
     * Legacy test case: wildZ013c.v
     */
    @Test
    @Tag("positive")
    public void wildZ013c_document() throws Exception {
        validDocument("test328873.xsd", "test328873c.xml", "wildz013c-test328873c.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildZ013c_validationCheck() throws Exception {
        validationCheck(List.of("test328873.xsd"), "test328873c.xml", "test328873.xsd", "test328873_imp.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013d() throws Exception {
        checkSignature("test328873.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013e() throws Exception {
        checkSignature("test328873.xsd");
    }

    /**
     * TEST :Syntax Validation - any : 328873: Attribute Wildcard Intersection and Union rules according to Errata E1-10
     * in schema set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildZ013f() throws Exception {
        checkSignature("test328873.xsd");
    }
}
