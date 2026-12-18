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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/additional/jaxb}.
 */
public class IsDefaultTest extends MultiSchemaTestSupport {

    public IsDefaultTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) for Empty Element with no end tag
     */
    @Test
    @Tag("positive")
    public void isDefault001() {
        assertCompiles("isdefault001.xsd");
    }

    /**
     * Legacy test case: isDefault001.v
     */
    @Test
    @Tag("positive")
    public void isDefault001_document() throws Exception {
        validDocument("isdefault001.xsd", "isdefault001.xml", "isdefault001-isdefault001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault001_validationCheck() throws Exception {
        validationCheck("isdefault001.xsd", "isdefault001.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) for Empty Element with start and end tag
     */
    @Test
    @Tag("positive")
    public void isDefault002() {
        assertCompiles("isdefault001.xsd");
    }

    /**
     * Legacy test case: isDefault002.v
     */
    @Test
    @Tag("positive")
    public void isDefault002_document() throws Exception {
        validDocument("isdefault001.xsd", "isdefault002.xml", "isdefault002-isdefault002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault002_validationCheck() throws Exception {
        validationCheck("isdefault001.xsd", "isdefault002.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) for Empty Element with fixed value already present
     */
    @Test
    @Tag("positive")
    public void isDefault003() {
        assertCompiles("isdefault001.xsd");
    }

    /**
     * Legacy test case: isDefault003.v
     */
    @Test
    @Tag("positive")
    public void isDefault003_document() throws Exception {
        validDocument("isdefault001.xsd", "isdefault003.xml", "isdefault003-isdefault003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault003_validationCheck() throws Exception {
        validationCheck("isdefault001.xsd", "isdefault003.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) for Element with invalid value
     */
    @Test
    @Tag("positive")
    public void isDefault004() {
        assertCompiles("isdefault001.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with no end tags
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault005() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with start and end tags
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault006() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with fixed values present
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault007() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * Legacy test case: isDefault007.v
     */
    @Test
    @Tag("positive")
    public void isDefault007_document() throws Exception {
        validDocument("isdefault002.xsd", "isdefault007.xml", "isdefault007-isdefault007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault007_validationCheck() throws Exception {
        validationCheck("isdefault002.xsd", "isdefault007.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with invalid values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault008() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with one invalid value(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault009() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with one invalid value (2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault010() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(fixed) a sequence with elements with one invalid value(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault011() throws Exception {
        checkSignature("isdefault002.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) for Empty Element with no end tag
     */
    @Test
    @Tag("positive")
    public void isDefault021() {
        assertCompiles("isdefault003.xsd");
    }

    /**
     * Legacy test case: isDefault021.v
     */
    @Test
    @Tag("positive")
    public void isDefault021_document() throws Exception {
        validDocument("isdefault003.xsd", "isdefault021.xml", "isdefault021-isdefault021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault021_validationCheck() throws Exception {
        validationCheck("isdefault003.xsd", "isdefault021.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) for Empty Element with start and end tag
     */
    @Test
    @Tag("positive")
    public void isDefault022() {
        assertCompiles("isdefault003.xsd");
    }

    /**
     * Legacy test case: isDefault022.v
     */
    @Test
    @Tag("positive")
    public void isDefault022_document() throws Exception {
        validDocument("isdefault003.xsd", "isdefault022.xml", "isdefault022-isdefault022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault022_validationCheck() throws Exception {
        validationCheck("isdefault003.xsd", "isdefault022.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) for Empty Element with fixed value already present
     */
    @Test
    @Tag("positive")
    public void isDefault023() {
        assertCompiles("isdefault003.xsd");
    }

    /**
     * Legacy test case: isDefault023.v
     */
    @Test
    @Tag("positive")
    public void isDefault023_document() throws Exception {
        validDocument("isdefault003.xsd", "isdefault023.xml", "isdefault023-isdefault023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault023_validationCheck() throws Exception {
        validationCheck("isdefault003.xsd", "isdefault023.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) for Element with invalid value
     */
    @Test
    @Tag("positive")
    public void isDefault024() {
        assertCompiles("isdefault003.xsd");
    }

    /**
     * Legacy test case: isDefault024.v
     */
    @Test
    @Tag("positive")
    public void isDefault024_document() throws Exception {
        validDocument("isdefault003.xsd", "isdefault024.xml", "isdefault024-isdefault024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault024_validationCheck() throws Exception {
        validationCheck("isdefault003.xsd", "isdefault024.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) a sequence with elements with no end tags
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault025() throws Exception {
        checkSignature("isdefault004.xsd");
    }

    /**
     * Legacy test case: isDefault025.v
     */
    @Test
    @Tag("positive")
    public void isDefault025_document() throws Exception {
        validDocument("isdefault004.xsd", "isdefault025.xml", "isdefault025-isdefault025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault025_validationCheck() throws Exception {
        validationCheck("isdefault004.xsd", "isdefault025.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) a sequence with elements with start and end tags
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault026() throws Exception {
        checkSignature("isdefault004.xsd");
    }

    /**
     * Legacy test case: isDefault026.v
     */
    @Test
    @Tag("positive")
    public void isDefault026_document() throws Exception {
        validDocument("isdefault004.xsd", "isdefault026.xml", "isdefault026-isdefault026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault026_validationCheck() throws Exception {
        validationCheck("isdefault004.xsd", "isdefault026.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) a sequence with elements with fixed values present
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault027() throws Exception {
        checkSignature("isdefault004.xsd");
    }

    /**
     * Legacy test case: isDefault027.v
     */
    @Test
    @Tag("positive")
    public void isDefault027_document() throws Exception {
        validDocument("isdefault004.xsd", "isdefault027.xml", "isdefault027-isdefault027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault027_validationCheck() throws Exception {
        validationCheck("isdefault004.xsd", "isdefault027.xml");
    }

    /**
     * TEST :Adhoc XSD: : Check IsDefault(default) a sequence with elements with invalid values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault028() throws Exception {
        checkSignature("isdefault004.xsd");
    }

    /**
     * Legacy test case: isDefault028.v
     */
    @Test
    @Tag("positive")
    public void isDefault028_document() throws Exception {
        validDocument("isdefault004.xsd", "isdefault028.xml", "isdefault028-isdefault028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault028_validationCheck() throws Exception {
        validationCheck("isdefault004.xsd", "isdefault028.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema has no targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault051() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * Legacy test case: isDefault051.v
     */
    @Test
    @Tag("positive")
    public void isDefault051_document() throws Exception {
        validDocument("isdefault051.xsd", "isdefault051.xml", "isdefault051-isdefault051.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault051_validationCheck() throws Exception {
        validationCheck("isdefault051.xsd", "isdefault051.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema has no targetNamespace, one
     * invalid(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault052() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema has no targetNamespace, one
     * invalid(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault053() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema has no targetNamespace, one
     * invalid(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault054() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) No attributes on root element(empty element no end tag), schema has
     * no targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault055() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * Legacy test case: isDefault055.v
     */
    @Test
    @Tag("positive")
    public void isDefault055_document() throws Exception {
        validDocument("isdefault051.xsd", "isdefault055.xml", "isdefault055-isdefault055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault055_validationCheck() throws Exception {
        validationCheck("isdefault051.xsd", "isdefault055.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) no attributes on root element (empty element WITH end tag), schema
     * has no targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault056() throws Exception {
        checkSignature("isdefault051.xsd");
    }

    /**
     * Legacy test case: isDefault056.v
     */
    @Test
    @Tag("positive")
    public void isDefault056_document() throws Exception {
        validDocument("isdefault051.xsd", "isdefault056.xml", "isdefault056-isdefault056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault056_validationCheck() throws Exception {
        validationCheck("isdefault051.xsd", "isdefault056.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) Local Element with all attributes, schema has no targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault057() throws Exception {
        checkSignature("isdefault052.xsd");
    }

    /**
     * Legacy test case: isDefault057.v
     */
    @Test
    @Tag("positive")
    public void isDefault057_document() throws Exception {
        validDocument("isdefault052.xsd", "isdefault057.xml", "isdefault057-isdefault057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault057_validationCheck() throws Exception {
        validationCheck("isdefault052.xsd", "isdefault057.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) Local Element with no attributes, schema has no targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault058() throws Exception {
        checkSignature("isdefault052.xsd");
    }

    /**
     * Legacy test case: isDefault058.v
     */
    @Test
    @Tag("positive")
    public void isDefault058_document() throws Exception {
        validDocument("isdefault052.xsd", "isdefault058.xml", "isdefault058-isdefault058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault058_validationCheck() throws Exception {
        validationCheck("isdefault052.xsd", "isdefault058.xml");
    }

    /**
     * TEST :Adhoc XSD: : test empty element typed as xsd:int with default value set in schema.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault060_1() throws Exception {
        checkSignature("test95960_1.xsd");
    }

    /**
     * Legacy test case: isDefault060_1.v
     */
    @Test
    @Tag("positive")
    public void isDefault060_1_document() throws Exception {
        validDocument("test95960_1.xsd", "test95960_1.xml", "isdefault060_1-test95960_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault060_1_validationCheck() throws Exception {
        validationCheck("test95960_1.xsd", "test95960_1.xml");
    }

    /**
     * TEST :Adhoc XSD: : test empty element typed as xsd:int with default value set in schema(2).
     */
    @Test
    @Tag("positive")
    public void isDefault060_2() {
        assertCompiles("test95960_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema HAS targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault061() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * Legacy test case: isDefault061.v
     */
    @Test
    @Tag("positive")
    public void isDefault061_document() throws Exception {
        validDocument("isdefault061.xsd", "isdefault061.xml", "isdefault061-isdefault061.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault061_validationCheck() throws Exception {
        validationCheck("isdefault061.xsd", "isdefault061.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema HAS targetNamespace, one
     * invalid(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault062() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema HAS targetNamespace, one
     * invalid(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault063() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) attributes on root element, schema HAS targetNamespace, one
     * invalid(3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault064() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) No attributes on root element(empty element no end tag), schema HAS
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault065() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * Legacy test case: isDefault065.v
     */
    @Test
    @Tag("positive")
    public void isDefault065_document() throws Exception {
        validDocument("isdefault061.xsd", "isdefault065.xml", "isdefault065-isdefault065.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault065_validationCheck() throws Exception {
        validationCheck("isdefault061.xsd", "isdefault065.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) no attributes on root element (empty element WITH end tag), schema
     * HAS targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault066() throws Exception {
        checkSignature("isdefault061.xsd");
    }

    /**
     * Legacy test case: isDefault066.v
     */
    @Test
    @Tag("positive")
    public void isDefault066_document() throws Exception {
        validDocument("isdefault061.xsd", "isdefault066.xml", "isdefault066-isdefault066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault066_validationCheck() throws Exception {
        validationCheck("isdefault061.xsd", "isdefault066.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) Local Element with all attributes, schema HAS targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault067() throws Exception {
        checkSignature("isdefault062.xsd");
    }

    /**
     * Legacy test case: isDefault067.v
     */
    @Test
    @Tag("positive")
    public void isDefault067_document() throws Exception {
        validDocument("isdefault062.xsd", "isdefault067.xml", "isdefault067-isdefault067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault067_validationCheck() throws Exception {
        validationCheck("isdefault062.xsd", "isdefault067.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attributes: IsDefault(fixed) Local Element with no attributes, schema HAS targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault068() throws Exception {
        checkSignature("isdefault062.xsd");
    }

    /**
     * Legacy test case: isDefault068.v
     */
    @Test
    @Tag("positive")
    public void isDefault068_document() throws Exception {
        validDocument("isdefault062.xsd", "isdefault068.xml", "isdefault068-isdefault068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault068_validationCheck() throws Exception {
        validationCheck("isdefault062.xsd", "isdefault068.xml");
    }

    /**
     * TEST :Adhoc XSD: : test empty element typed as xsd:int with default value set in schema(3).
     */
    @Test
    @Tag("positive")
    public void isDefault069() {
        assertCompiles("test95960_2.xsd");
    }

    /**
     * TEST :Adhoc XSD: : element of type xs:anyType with value not matching the fixed value in the schema should
     * error(invalid)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault070() throws Exception {
        checkSignature("isdefault070.xsd");
    }

    /**
     * TEST :Adhoc XSD: : element of type xs:anyType with value not matching the fixed value in the schema should
     * error(valid)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault071() throws Exception {
        checkSignature("isdefault070.xsd");
    }

    /**
     * Legacy test case: isDefault071.v
     */
    @Test
    @Tag("positive")
    public void isDefault071_document() throws Exception {
        validDocument("isdefault070.xsd", "isdefault071.xml", "isdefault071-isdefault071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault071_validationCheck() throws Exception {
        validationCheck("isdefault070.xsd", "isdefault071.xml");
    }

    /**
     * TEST :Adhoc XSD: : While adding default attributes with form="qualified", should lookup all prefixes for its
     * namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault072() throws Exception {
        checkSignature("isdefault072.xsd");
    }

    /**
     * Legacy test case: isDefault072.v
     */
    @Test
    @Tag("positive")
    public void isDefault072_document() throws Exception {
        validDocument("isdefault072.xsd", "isdefault072.xml", "isdefault072-isdefault072.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault072_validationCheck() throws Exception {
        validationCheck("isdefault072.xsd", "isdefault072.xml");
    }

    /**
     * TEST :Adhoc XSD: : element of type xs:anyType with a default and fixed value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault073() throws Exception {
        checkSignature("isdefault073.xsd");
    }

    /**
     * Legacy test case: isDefault073.v
     */
    @Test
    @Tag("positive")
    public void isDefault073_document() throws Exception {
        validDocument("isdefault073.xsd", "isdefault073.xml", "isdefault073-isdefault073.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault073_validationCheck() throws Exception {
        validationCheck("isdefault073.xsd", "isdefault073.xml");
    }

    /**
     * TEST :Adhoc XSD: : attribute of type xs:anySimpleType with a default and fixed value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault074() throws Exception {
        checkSignature("isdefault074.xsd");
    }

    /**
     * Legacy test case: isDefault074.v
     */
    @Test
    @Tag("positive")
    public void isDefault074_document() throws Exception {
        validDocument("isdefault074.xsd", "isdefault074.xml", "isdefault074-isdefault074.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault074_validationCheck() throws Exception {
        validationCheck("isdefault074.xsd", "isdefault074.xml");
    }

    /**
     * TEST :Adhoc XSD: : default value on mixed content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault075() throws Exception {
        checkSignature("isdefault075.xsd");
    }

    /**
     * Legacy test case: isDefault075.v
     */
    @Test
    @Tag("positive")
    public void isDefault075_document() throws Exception {
        validDocument("isdefault075.xsd", "isdefault075.xml", "isdefault075-isdefault075.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault075_validationCheck() throws Exception {
        validationCheck("isdefault075.xsd", "isdefault075.xml");
    }

    /**
     * TEST :Adhoc XSD: : fixed value on mixed content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault076() throws Exception {
        checkSignature("isdefault076.xsd");
    }

    /**
     * Legacy test case: isDefault076.v
     */
    @Test
    @Tag("positive")
    public void isDefault076_document() throws Exception {
        validDocument("isdefault076.xsd", "isdefault075.xml", "isdefault076-isdefault075.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault076_validationCheck() throws Exception {
        validationCheck("isdefault076.xsd", "isdefault075.xml");
    }

    /**
     * TEST :Adhoc XSD: : fixed value on mixed content with invalid value in XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault077() throws Exception {
        checkSignature("isdefault076.xsd");
    }

    /**
     * TEST :Adhoc XSD: : map xml namespace in the instance to be able to insert default attributes from xml namespace
     */
    @Test
    @Tag("positive")
    public void isDefault078() {
        assertCompiles("isdefault078.xsd");
    }

    /**
     * Legacy test case: isDefault078.v
     */
    @Test
    @Tag("positive")
    public void isDefault078_document() throws Exception {
        validDocument("isdefault078.xsd", "isdefault078.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault078_validationCheck() throws Exception {
        validationCheck("isdefault078.xsd", "isdefault078.xml");
    }

    /**
     * TEST :Adhoc XSD: : multiple 'fixed' constraints
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void isDefault079() throws Exception {
        checkSignature("isdefault079.xsd");
    }

    /**
     * Legacy test case: isDefault079.v
     */
    @Test
    @Tag("positive")
    public void isDefault079_document() throws Exception {
        validDocument("isdefault079.xsd", "isdefault079.xml", "isdefault079-isdefault079.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void isDefault079_validationCheck() throws Exception {
        validationCheck("isdefault079.xsd", "isdefault079.xml");
    }
}
