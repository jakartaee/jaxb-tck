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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class DatatypesOther_1Test extends MultiSchemaTestSupport {

    public DatatypesOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : ID data type validation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_test64335_2240() throws Exception {
        checkSignature("ID_test64335.xsd");
    }

    /**
     * Legacy test case: ID_test64335_2240.v
     */
    @Test
    @Tag("positive")
    public void ID_test64335_2240_document() throws Exception {
        validDocument("ID_test64335.xsd", "ID_test64335.xml", "id_test64335_2240-ID_test64335.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_test64335_2240_validationCheck() throws Exception {
        validationCheck("ID_test64335.xsd", "ID_test64335.xml");
    }

    /**
     * TEST :Facet Schemas for string : ID/IDREF should not allow heading or trailing whitespace like NCNAME
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_test70681_2241() throws Exception {
        checkSignature("datatypes.xsd");
    }

    /**
     * Legacy test case: ID_test70681_2241.v
     */
    @Test
    @Tag("positive")
    public void ID_test70681_2241_document() throws Exception {
        validDocument("datatypes.xsd", "ID_test70681.xml", "id_test70681_2241-ID_test70681.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ID_test70681_2241_validationCheck() throws Exception {
        validationCheck("datatypes.xsd", "ID_test70681.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName001_2130() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=_foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName002_2131() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * Legacy test case: NCName002_2131.v
     */
    @Test
    @Tag("positive")
    public void NCName002_2131_document() throws Exception {
        validDocument("NCName.xsd", "NCName002.xml", "ncname002_2131-NCName002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName002_2131_validationCheck() throws Exception {
        validationCheck("NCName.xsd", "NCName002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo124
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName003_2132() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * Legacy test case: NCName003_2132.v
     */
    @Test
    @Tag("positive")
    public void NCName003_2132_document() throws Exception {
        validDocument("NCName.xsd", "NCName003.xml", "ncname003_2132-NCName003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName003_2132_validationCheck() throws Exception {
        validationCheck("NCName.xsd", "NCName003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName004_2133() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=.foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName005_2134() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName006_2135() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=fo_124-.sda3
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName007_2136() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * Legacy test case: NCName007_2136.v
     */
    @Test
    @Tag("positive")
    public void NCName007_2136_document() throws Exception {
        validDocument("NCName.xsd", "NCName007.xml", "ncname007_2136-NCName007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NCName007_2136_validationCheck() throws Exception {
        validationCheck("NCName.xsd", "NCName007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName008_2137() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName009_2138() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=&#64;test
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName010_2139() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=//foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName011_2140() throws Exception {
        checkSignature("NCName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName001_2084() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=_foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName002_2085() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * Legacy test case: QName002_2085.v
     */
    @Test
    @Tag("positive")
    public void QName002_2085_document() throws Exception {
        validDocument("QName.xsd", "QName002.xml", "qname002_2085-QName002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName002_2085_validationCheck() throws Exception {
        validationCheck("QName.xsd", "QName002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=fo124
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName003_2086() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * Legacy test case: QName003_2086.v
     */
    @Test
    @Tag("positive")
    public void QName003_2086_document() throws Exception {
        validDocument("QName.xsd", "QName003.xml", "qname003_2086-QName003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName003_2086_validationCheck() throws Exception {
        validationCheck("QName.xsd", "QName003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName004_2087() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName005_2088() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName006_2089() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * Legacy test case: QName006_2089.v
     */
    @Test
    @Tag("positive")
    public void QName006_2089_document() throws Exception {
        validDocument("QName.xsd", "QName006.xml", "qname006_2089-QName006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName006_2089_validationCheck() throws Exception {
        validationCheck("QName.xsd", "QName006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=:foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName007_2090() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=fo:1fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName008_2091() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=xmlns:xsi
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName009_2092() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * Legacy test case: QName009_2092.v
     */
    @Test
    @Tag("positive")
    public void QName009_2092_document() throws Exception {
        validDocument("QName.xsd", "QName009.xml", "qname009_2092-QName009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName009_2092_validationCheck() throws Exception {
        validationCheck("QName.xsd", "QName009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=&#64;test
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName010_2093() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=//foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName011_2094() throws Exception {
        checkSignature("QName.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary001_2071() throws Exception {
        checkSignature("base64Binary.xsd");
    }

    /**
     * Legacy test case: base64Binary001_2071.v
     */
    @Test
    @Tag("positive")
    public void base64Binary001_2071_document() throws Exception {
        validDocument("base64Binary.xsd", "base64Binary001.xml", "base64binary001_2071-base64Binary001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary001_2071_validationCheck() throws Exception {
        validationCheck("base64Binary.xsd", "base64Binary001.xml");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType list of base64Binary
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary002_2072() throws Exception {
        checkSignature("base64Binary002.xsd");
    }

    /**
     * Legacy test case: base64Binary002_2072.v
     */
    @Test
    @Tag("positive")
    public void base64Binary002_2072_document() throws Exception {
        validDocument("base64Binary002.xsd", "base64Binary002.xml", "base64binary002_2072-base64Binary002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void base64Binary002_2072_validationCheck() throws Exception {
        validationCheck("base64Binary002.xsd", "base64Binary002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte001_2193() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte002_2194() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * Legacy test case: byte002_2194.v
     */
    @Test
    @Tag("positive")
    public void byte002_2194_document() throws Exception {
        validDocument("byte.xsd", "byte002.xml", "byte002_2194-byte002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte002_2194_validationCheck() throws Exception {
        validationCheck("byte.xsd", "byte002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte003_2195() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * Legacy test case: byte003_2195.v
     */
    @Test
    @Tag("positive")
    public void byte003_2195_document() throws Exception {
        validDocument("byte.xsd", "byte003.xml", "byte003_2195-byte003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte003_2195_validationCheck() throws Exception {
        validationCheck("byte.xsd", "byte003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte004_2196() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * Legacy test case: byte004_2196.v
     */
    @Test
    @Tag("positive")
    public void byte004_2196_document() throws Exception {
        validDocument("byte.xsd", "byte004.xml", "byte004_2196-byte004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte004_2196_validationCheck() throws Exception {
        validationCheck("byte.xsd", "byte004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=127
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte005_2197() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * Legacy test case: byte005_2197.v
     */
    @Test
    @Tag("positive")
    public void byte005_2197_document() throws Exception {
        validDocument("byte.xsd", "byte005.xml", "byte005_2197-byte005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte005_2197_validationCheck() throws Exception {
        validationCheck("byte.xsd", "byte005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=128
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte006_2198() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-128
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte007_2199() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * Legacy test case: byte007_2199.v
     */
    @Test
    @Tag("positive")
    public void byte007_2199_document() throws Exception {
        validDocument("byte.xsd", "byte007.xml", "byte007_2199-byte007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte007_2199_validationCheck() throws Exception {
        validationCheck("byte.xsd", "byte007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-129
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte008_2200() throws Exception {
        checkSignature("byte.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Test simpleType List of byte
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte009_2201() throws Exception {
        checkSignature("byte009.xsd");
    }

    /**
     * Legacy test case: byte009_2201.v
     */
    @Test
    @Tag("positive")
    public void byte009_2201_document() throws Exception {
        validDocument("byte009.xsd", "byte009.xml", "byte009_2201-byte009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void byte009_2201_validationCheck() throws Exception {
        validationCheck("byte009.xsd", "byte009.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date001_2031() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date002_2032() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * Legacy test case: date002_2032.v
     */
    @Test
    @Tag("positive")
    public void date002_2032_document() throws Exception {
        validDocument("date.xsd", "date002.xml", "date002_2032-date002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date002_2032_validationCheck() throws Exception {
        validationCheck("date.xsd", "date002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-32
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date003_2033() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-02-29
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date004_2034() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=2000-02-29
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date005_2035() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * Legacy test case: date005_2035.v
     */
    @Test
    @Tag("positive")
    public void date005_2035_document() throws Exception {
        validDocument("date.xsd", "date005.xml", "date005_2035-date005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date005_2035_validationCheck() throws Exception {
        validationCheck("date.xsd", "date005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=01-01-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date006_2036() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=2000-13-14
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date009_2037() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=2000-10-05-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date010_2038() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * Legacy test case: date010_2038.v
     */
    @Test
    @Tag("positive")
    public void date010_2038_document() throws Exception {
        validDocument("date.xsd", "date010.xml", "date010_2038-date010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void date010_2038_validationCheck() throws Exception {
        validationCheck("date.xsd", "date010.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=123456
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date011_2039() throws Exception {
        checkSignature("date.xsd");
    }

    /**
     * TEST :Facet Schemas for string : xs:ENTITY is not derived from xs:NCName, xs:NOTATION is incorrectly derived from
     * xs:QName
     */
    @Test
    @Tag("positive")
    public void dtZ100507_2242() {
        assertCompiles("test100507.xsd");
    }

    /**
     * TEST :Facet Schemas for string : XSD:whitespace handling for xs:token should be collapse(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dtZ107447_1_2244() throws Exception {
        checkSignature("test107447.xsd");
    }

    /**
     * Legacy test case: dtZ107447_1_2244.v
     */
    @Test
    @Tag("positive")
    public void dtZ107447_1_2244_document() throws Exception {
        validDocument("test107447.xsd", "test107447_1.xml", "dtz107447_1_2244-test107447_1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dtZ107447_1_2244_validationCheck() throws Exception {
        validationCheck("test107447.xsd", "test107447_1.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD:whitespace handling for xs:token should be collapse.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dtZ107447_2243() throws Exception {
        checkSignature("test107447.xsd");
    }

    /**
     * Legacy test case: dtZ107447_2243.v
     */
    @Test
    @Tag("positive")
    public void dtZ107447_2243_document() throws Exception {
        validDocument("test107447.xsd", "test107447.xml", "dtz107447_2243-test107447.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void dtZ107447_2243_validationCheck() throws Exception {
        validationCheck("test107447.xsd", "test107447.xml");
    }

    /**
     * TEST :Facet Schemas for string : XSD:whitespace handling for xs:token should be collapse(2)
     */
    @Test
    @Tag("positive")
    public void dtZ107447_a_2245() {
        assertCompiles("test107447_a.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Validation: xsi:type with built-in types should not allow content other than text.
     */
    @Test
    @Tag("positive")
    public void dtZ86723_2246() {
        assertCompiles("test86723.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay001_2055() throws Exception {
        checkSignature("gDay.xsd");
    }

    /**
     * Legacy test case: gDay001_2055.v
     */
    @Test
    @Tag("positive")
    public void gDay001_2055_document() throws Exception {
        validDocument("gDay.xsd", "gDay001.xml", "gday001_2055-gDay001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay001_2055_validationCheck() throws Exception {
        validationCheck("gDay.xsd", "gDay001.xml");
    }
}
