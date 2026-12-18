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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attribute;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attribute/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AttOTest extends MultiSchemaTestSupport {

    public AttOTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attribute");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: type=int,
     * instant xml value ='abc'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO001() throws Exception {
        checkSignature("attO001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: type=int,
     * fixed='abc'
     */
    @Test
    @Tag("negative")
    public void attO002() {
        assertCompilationFails("attO002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: type=int,
     * default='abc'
     */
    @Test
    @Tag("negative")
    public void attO003() {
        assertCompilationFails("attO003.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid:
     * type=enumeration, instant xml value ='not a enumeration type'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO004() throws Exception {
        checkSignature("attO004.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=int, default=" 1 2"
     */
    @Test
    @Tag("negative")
    public void attO005() {
        assertCompilationFails("attO005.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=int, fixed=' 123', instant xml value=' 123 '
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO006() throws Exception {
        checkSignature("attO006.xsd");
    }

    /**
     * Legacy test case: attO006.v
     */
    @Test
    @Tag("positive")
    public void attO006_document() throws Exception {
        validDocument("attO006.xsd", "attO006.xml", "atto006-attO006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attO006_validationCheck() throws Exception {
        validationCheck("attO006.xsd", "attO006.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=string, fixed=' 1 2 3', instant xml value=' 1 2 3'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO007() throws Exception {
        checkSignature("attO007.xsd");
    }

    /**
     * Legacy test case: attO007.v
     */
    @Test
    @Tag("positive")
    public void attO007_document() throws Exception {
        validDocument("attO007.xsd", "attO007.xml", "atto007-attO007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attO007_validationCheck() throws Exception {
        validationCheck("attO007.xsd", "attO007.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=string, fixed=' 1 2 3', instant xml value=' 1 2 3'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO008() throws Exception {
        checkSignature("attO008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=NMTOKENS, fixed=" -linebreak -tab X -tab -linebreak Y -linebreak Z -linebreak", instant xml
     * value='X Y Z'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO009() throws Exception {
        checkSignature("attO009.xsd");
    }

    /**
     * Legacy test case: attO009.v
     */
    @Test
    @Tag("positive")
    public void attO009_document() throws Exception {
        validDocument("attO009.xsd", "attO009.xml", "atto009-attO009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attO009_validationCheck() throws Exception {
        validationCheck("attO009.xsd", "attO009.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=NMTOKENS, fixed="#xd; #xd;A #xa; #xa;B #xd; #xa;" instant xml value='#xD #xD A #xA #xA B #xD
     * #xA'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO010() throws Exception {
        checkSignature("attO010.xsd");
    }

    /**
     * Legacy test case: attO010.v
     */
    @Test
    @Tag("positive")
    public void attO010_document() throws Exception {
        validDocument("attO010.xsd", "attO010.xml", "atto010-attO010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attO010_validationCheck() throws Exception {
        validationCheck("attO010.xsd", "attO010.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=string, fixed=" -linebreak -tab X -tab -linebreak Y -linebreak Z -linebreak", instant xml
     * value=' X Y Z '
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO011() throws Exception {
        checkSignature("attO011.xsd");
    }

    /**
     * Legacy test case: attO011.v
     */
    @Test
    @Tag("positive")
    public void attO011_document() throws Exception {
        validDocument("attO011.xsd", "attO011.xml", "atto011-attO011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attO011_validationCheck() throws Exception {
        validationCheck("attO011.xsd", "attO011.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid (check
     * normalization): type=string, fixed="#xd; #xd;A #xa; #xa;B #xd; #xa;" instant xml value='A B'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO012() throws Exception {
        checkSignature("attO012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=required, referenced in complexType with use=absent
     */
    @Test
    @Tag("negative")
    public void attO013() {
        assertCompilationFails("attO013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=required, referenced in complexType with use=optional
     */
    @Test
    @Tag("negative")
    public void attO014() {
        assertCompilationFails("attO014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=required, referenced in complexType with use=required
     */
    @Test
    @Tag("negative")
    public void attO015() {
        assertCompilationFails("attO015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=required, referenced in complexType with use=prohibited
     */
    @Test
    @Tag("negative")
    public void attO016() {
        assertCompilationFails("attO016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=optional, referenced in complexType with use=absent
     */
    @Test
    @Tag("negative")
    public void attO017() {
        assertCompilationFails("attO017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=optional, referenced in complexType with use=optional
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attO018() throws Exception {
        checkSignature("attO018.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=optional, referenced in complexType with use=required
     */
    @Test
    @Tag("negative")
    public void attO019() {
        assertCompilationFails("attO019.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=optional, referenced in complexType with use=prohibited
     */
    @Test
    @Tag("negative")
    public void attO020() {
        assertCompilationFails("attO020.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=prohibited, referenced in complexType with use=absent
     */
    @Test
    @Tag("negative")
    public void attO021() {
        assertCompilationFails("attO021.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=prohibited, referenced in complexType with use=optional
     */
    @Test
    @Tag("negative")
    public void attO022() {
        assertCompilationFails("attO022.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=prohibited, referenced in complexType with use=required
     */
    @Test
    @Tag("negative")
    public void attO023() {
        assertCompilationFails("attO023.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with use=prohibited, referenced in complexType with use=prohibited
     */
    @Test
    @Tag("negative")
    public void attO024() {
        assertCompilationFails("attO024.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (form) : Validation Rule: Attribute Locally Valid: global attribute
     * 'foo' with, fixed="123", referenced in complexType fixed="345"
     */
    @Test
    @Tag("negative")
    public void attO025() {
        assertCompilationFails("attO025.xsd");
    }
}
