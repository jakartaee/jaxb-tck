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

package ee.jakarta.tck.xml.bind.xmlschema.msData.additional;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/additional/jaxb}.
 */
public class AdditionalOtherTest extends MultiSchemaTestSupport {

    public AdditionalOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : include same schema twice with unique Ids
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addA001() throws Exception {
        checkSignature("adhocAddA001v.xsd");
    }

    /**
     * TEST :Adhoc XSD: : include two schemas with same Ids
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addA002() throws Exception {
        checkSignature("adhocAddA002e.xsd");
    }

    /**
     * TEST :Adhoc XSD: : XSD has element pointing to nonexistant type, XML uses xsi:type to access the same nonexistant
     * type
     */
    @Test
    @Tag("negative")
    public void addA003() {
        assertCompilationFails("adhocAddA003e.xsd");
    }

    /**
     * TEST :Adhoc XSD: : substitution group usage in the same XSD file with instance XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addA005() throws Exception {
        checkSignature("adhocAddB001.xsd");
    }

    /**
     * Legacy test case: addA005.v
     */
    @Test
    @Tag("positive")
    public void addA005_document() throws Exception {
        validDocument("adhocAddB001.xsd", "adhocAddB001.xml", "adda005-adhocAddB001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addA005_validationCheck() throws Exception {
        validationCheck("adhocAddB001.xsd", "adhocAddB001.xml");
    }

    /**
     * TEST :Adhoc XSD: : use of xml:base
     */
    @Test
    @Tag("positive")
    public void addC001() {
        assertCompiles("adhocAddC001.xsd");
    }

    /**
     * Legacy test case: addC001.v
     */
    @Test
    @Tag("positive")
    public void addC001_document() throws Exception {
        validDocument("adhocAddC001.xsd", "adhocAddC001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addC001_validationCheck() throws Exception {
        validationCheck("adhocAddC001.xsd", "adhocAddC001.xml");
    }

    /**
     * TEST :Adhoc XSD: : xml prefix in path
     */
    @Test
    @Tag("positive")
    public void addC002() {
        assertCompiles("adhocAddC002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : xsd 1.0 Prima: the po.xml and po.xsd without targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addD001() throws Exception {
        checkSignature("po1.xsd");
    }

    /**
     * Legacy test case: addD001.v
     */
    @Test
    @Tag("positive")
    public void addD001_document() throws Exception {
        validDocument("po1.xsd", "po1.xml", "addd001-po1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addD001_validationCheck() throws Exception {
        validationCheck("po1.xsd", "po1.xml");
    }

    /**
     * TEST :Adhoc XSD: : xsd 1.0 Prima: the po.xml and po.xsd declared as targetNamespace 'foo'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addD002() throws Exception {
        checkSignature("po.xsd");
    }

    /**
     * Legacy test case: addD002.v
     */
    @Test
    @Tag("positive")
    public void addD002_document() throws Exception {
        validDocument("po.xsd", "po.xml", "addd002-po.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addD002_validationCheck() throws Exception {
        validationCheck("po.xsd", "po.xml");
    }

    /**
     * TEST :Adhoc XSD: : xsd 1.0 Structure: the XSD for XSD at the end of the spec, modify to load - striped the DTD,
     * change any Entity Reference to 'foo' - added some simpleType for missing types - removed some invalid partical
     * derication of 'group', 'any' and 'anyAttribute'
     */
    @Test
    @Tag("positive")
    public void addD003() {
        assertCompiles("xsd.xsd");
    }

    /**
     * TEST :Adhoc XSD: : SAMPLE: xsd 1.0 Sturcture spec : the ipo.xsd with a simplify version of ipo.xml without the
     * xsi:type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addD004() throws Exception {
        checkSignature("ipo_s1.xsd");
    }

    /**
     * Legacy test case: addD004.v
     */
    @Test
    @Tag("positive")
    public void addD004_document() throws Exception {
        validDocument("ipo_s1.xsd", "ipo_s1.xml", "addd004-ipo_s1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addD004_validationCheck() throws Exception {
        validationCheck(List.of("ipo_s1.xsd"), "ipo_s1.xml", "ipo_s1.xsd", "ipo_s1_address.xsd");
    }

    /**
     * TEST :Adhoc XSD: : SAMPLE: xsd 1.0 Sturcture spec : the ipo.xsd with a simplify version of ipo.xml with the
     * xsi:type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void addD004a() throws Exception {
        checkSignature("ipo.xsd");
    }

    /**
     * Legacy test case: addD004a.v
     */
    @Test
    @Tag("positive")
    public void addD004a_document() throws Exception {
        validDocument("ipo.xsd", "ipo.xml", "addd004a-ipo.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void addD004a_validationCheck() throws Exception {
        validationCheck(List.of("ipo.xsd"), "ipo.xml", "ipo.xsd", "ipo_address.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Whitespace is collapsed for element with type xs:anySimpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void test93160() throws Exception {
        checkSignature("test93160.xsd");
    }
}
