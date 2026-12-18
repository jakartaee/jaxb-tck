/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00505m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00505m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00505mTest extends MultiSchemaTestSupport {

    public ST_facets00505mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00505m");
    }

    /**
     * Enumeration values end with the combining characters 0x0300, 0x0322, 0x0344, 0x0360, 0x0360, 0x0361, 0x0483,
     * 0x0484, 0x0486, 0x0591, 0x0599, 0x05a1, 0x05a3, 0x05ae, 0x05b9, 0x05bb, 0x05bc, 0x05bd, 0x05bf, 0x05c1, 0x05c1,
     * 0x05c2, 0x05c4, 0x064b, 0x064e, 0x0652 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 26 enumeration values that end with the combining
     * characters 0x0300, 0x0322, 0x0344, 0x0360, 0x0360, 0x0361, 0x0483, 0x0484, 0x0486, 0x0591, 0x0599, 0x05a1, 0x05a3,
     * 0x05ae, 0x05b9, 0x05bb, 0x05bc, 0x05bd, 0x05bf, 0x05c1, 0x05c1, 0x05c2, 0x05c4, 0x064b, 0x064e, 0x0652. The
     * document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m1() throws Exception {
        checkSignature("ST_facets00505m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m1_document() throws Exception {
        validDocument("ST_facets00505m1.xsd", "ST_facets00505m1_p.xml", "st_facets00505m1-ST_facets00505m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m1_validationCheck() throws Exception {
        validationCheck("ST_facets00505m1.xsd", "ST_facets00505m1_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x20d0, 0x20d6, 0x20dc, 0x20e1, 0x302a, 0x302c, 0x302f,
     * 0x3099, 0x309a (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 9 enumeration values that end with the combining
     * characters 0x20d0, 0x20d6, 0x20dc, 0x20e1, 0x302a, 0x302c, 0x302f, 0x3099, 0x309a. The document uses each of the
     * values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m10() throws Exception {
        checkSignature("ST_facets00505m10.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m10_document() throws Exception {
        validDocument("ST_facets00505m10.xsd", "ST_facets00505m10_p.xml", "st_facets00505m10-ST_facets00505m10_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m10_validationCheck() throws Exception {
        validationCheck("ST_facets00505m10.xsd", "ST_facets00505m10_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0670, 0x06d6, 0x06d9, 0x06dc, 0x06dd, 0x06de, 0x06df,
     * 0x06e0, 0x06e2, 0x06e4, 0x06e7, 0x06e7, 0x06e8, 0x06ea, 0x06eb, 0x06ed, 0x0901, 0x0902, 0x0903, 0x093c, 0x093e,
     * 0x0945, 0x094c, 0x094d (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 24 enumeration values that end with the combining
     * characters 0x0670, 0x06d6, 0x06d9, 0x06dc, 0x06dd, 0x06de, 0x06df, 0x06e0, 0x06e2, 0x06e4, 0x06e7, 0x06e7, 0x06e8,
     * 0x06ea, 0x06eb, 0x06ed, 0x0901, 0x0902, 0x0903, 0x093c, 0x093e, 0x0945, 0x094c, 0x094d. The document uses each of
     * the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m2() throws Exception {
        checkSignature("ST_facets00505m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m2_document() throws Exception {
        validDocument("ST_facets00505m2.xsd", "ST_facets00505m2_p.xml", "st_facets00505m2-ST_facets00505m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m2_validationCheck() throws Exception {
        validationCheck("ST_facets00505m2.xsd", "ST_facets00505m2_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0951, 0x0952, 0x0954, 0x0962, 0x0962, 0x0963, 0x0981,
     * 0x0982, 0x0983, 0x09bc, 0x09be, 0x09bf, 0x09c0, 0x09c2, 0x09c4, 0x09c7, 0x09c7, 0x09c8, 0x09cb, 0x09cc, 0x09cd,
     * 0x09d7 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 22 enumeration values that end with the combining
     * characters 0x0951, 0x0952, 0x0954, 0x0962, 0x0962, 0x0963, 0x0981, 0x0982, 0x0983, 0x09bc, 0x09be, 0x09bf, 0x09c0,
     * 0x09c2, 0x09c4, 0x09c7, 0x09c7, 0x09c8, 0x09cb, 0x09cc, 0x09cd, 0x09d7. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m3() throws Exception {
        checkSignature("ST_facets00505m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m3_document() throws Exception {
        validDocument("ST_facets00505m3.xsd", "ST_facets00505m3_p.xml", "st_facets00505m3-ST_facets00505m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m3_validationCheck() throws Exception {
        validationCheck("ST_facets00505m3.xsd", "ST_facets00505m3_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x09e2, 0x09e2, 0x09e3, 0x0a02, 0x0a3c, 0x0a3e, 0x0a3f,
     * 0x0a40, 0x0a41, 0x0a42, 0x0a47, 0x0a47, 0x0a48, 0x0a4b, 0x0a4c, 0x0a4d, 0x0a70, 0x0a70, 0x0a71, 0x0a81, 0x0a82,
     * 0x0a83 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 22 enumeration values that end with the combining
     * characters 0x09e2, 0x09e2, 0x09e3, 0x0a02, 0x0a3c, 0x0a3e, 0x0a3f, 0x0a40, 0x0a41, 0x0a42, 0x0a47, 0x0a47, 0x0a48,
     * 0x0a4b, 0x0a4c, 0x0a4d, 0x0a70, 0x0a70, 0x0a71, 0x0a81, 0x0a82, 0x0a83. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m4() throws Exception {
        checkSignature("ST_facets00505m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m4_document() throws Exception {
        validDocument("ST_facets00505m4.xsd", "ST_facets00505m4_p.xml", "st_facets00505m4-ST_facets00505m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m4_validationCheck() throws Exception {
        validationCheck("ST_facets00505m4.xsd", "ST_facets00505m4_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0abc, 0x0abe, 0x0ac1, 0x0ac5, 0x0ac7, 0x0ac8, 0x0ac9,
     * 0x0acb, 0x0acc, 0x0acd, 0x0b01, 0x0b02, 0x0b03, 0x0b3c, 0x0b3e, 0x0b40, 0x0b43, 0x0b47, 0x0b47, 0x0b48, 0x0b4b,
     * 0x0b4c, 0x0b4d, 0x0b56, 0x0b56, 0x0b57 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 26 enumeration values that end with the combining
     * characters 0x0abc, 0x0abe, 0x0ac1, 0x0ac5, 0x0ac7, 0x0ac8, 0x0ac9, 0x0acb, 0x0acc, 0x0acd, 0x0b01, 0x0b02, 0x0b03,
     * 0x0b3c, 0x0b3e, 0x0b40, 0x0b43, 0x0b47, 0x0b47, 0x0b48, 0x0b4b, 0x0b4c, 0x0b4d, 0x0b56, 0x0b56, 0x0b57. The
     * document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m5() throws Exception {
        checkSignature("ST_facets00505m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m5_document() throws Exception {
        validDocument("ST_facets00505m5.xsd", "ST_facets00505m5_p.xml", "st_facets00505m5-ST_facets00505m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m5_validationCheck() throws Exception {
        validationCheck("ST_facets00505m5.xsd", "ST_facets00505m5_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0b82, 0x0b82, 0x0b83, 0x0bbe, 0x0bc0, 0x0bc2, 0x0bc6,
     * 0x0bc7, 0x0bc8, 0x0bca, 0x0bcb, 0x0bcd, 0x0bd7, 0x0c01, 0x0c02, 0x0c03, 0x0c3e, 0x0c41, 0x0c44, 0x0c46, 0x0c47,
     * 0x0c48, 0x0c4a, 0x0c4b, 0x0c4d, 0x0c55, 0x0c55, 0x0c56 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 28 enumeration values that end with the combining
     * characters 0x0b82, 0x0b82, 0x0b83, 0x0bbe, 0x0bc0, 0x0bc2, 0x0bc6, 0x0bc7, 0x0bc8, 0x0bca, 0x0bcb, 0x0bcd, 0x0bd7,
     * 0x0c01, 0x0c02, 0x0c03, 0x0c3e, 0x0c41, 0x0c44, 0x0c46, 0x0c47, 0x0c48, 0x0c4a, 0x0c4b, 0x0c4d, 0x0c55, 0x0c55,
     * 0x0c56. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m6() throws Exception {
        checkSignature("ST_facets00505m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m6_document() throws Exception {
        validDocument("ST_facets00505m6.xsd", "ST_facets00505m6_p.xml", "st_facets00505m6-ST_facets00505m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m6_validationCheck() throws Exception {
        validationCheck("ST_facets00505m6.xsd", "ST_facets00505m6_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0c82, 0x0c82, 0x0c83, 0x0cbe, 0x0cc1, 0x0cc4, 0x0cc6,
     * 0x0cc7, 0x0cc8, 0x0cca, 0x0ccb, 0x0ccd, 0x0cd5, 0x0cd5, 0x0cd6, 0x0d02, 0x0d02, 0x0d03, 0x0d3e, 0x0d40, 0x0d43,
     * 0x0d46, 0x0d47, 0x0d48, 0x0d4a, 0x0d4b, 0x0d4d, 0x0d57 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 28 enumeration values that end with the combining
     * characters 0x0c82, 0x0c82, 0x0c83, 0x0cbe, 0x0cc1, 0x0cc4, 0x0cc6, 0x0cc7, 0x0cc8, 0x0cca, 0x0ccb, 0x0ccd, 0x0cd5,
     * 0x0cd5, 0x0cd6, 0x0d02, 0x0d02, 0x0d03, 0x0d3e, 0x0d40, 0x0d43, 0x0d46, 0x0d47, 0x0d48, 0x0d4a, 0x0d4b, 0x0d4d,
     * 0x0d57. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m7() throws Exception {
        checkSignature("ST_facets00505m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m7_document() throws Exception {
        validDocument("ST_facets00505m7.xsd", "ST_facets00505m7_p.xml", "st_facets00505m7-ST_facets00505m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m7_validationCheck() throws Exception {
        validationCheck("ST_facets00505m7.xsd", "ST_facets00505m7_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0e31, 0x0e34, 0x0e37, 0x0e3a, 0x0e47, 0x0e4a, 0x0e4e,
     * 0x0eb1, 0x0eb4, 0x0eb6, 0x0eb9, 0x0ebb, 0x0ebb, 0x0ebc, 0x0ec8, 0x0eca, 0x0ecd, 0x0f18, 0x0f18, 0x0f19, 0x0f35,
     * 0x0f37 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 22 enumeration values that end with the combining
     * characters 0x0e31, 0x0e34, 0x0e37, 0x0e3a, 0x0e47, 0x0e4a, 0x0e4e, 0x0eb1, 0x0eb4, 0x0eb6, 0x0eb9, 0x0ebb, 0x0ebb,
     * 0x0ebc, 0x0ec8, 0x0eca, 0x0ecd, 0x0f18, 0x0f18, 0x0f19, 0x0f35, 0x0f37. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m8() throws Exception {
        checkSignature("ST_facets00505m8.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m8_document() throws Exception {
        validDocument("ST_facets00505m8.xsd", "ST_facets00505m8_p.xml", "st_facets00505m8-ST_facets00505m8_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m8_validationCheck() throws Exception {
        validationCheck("ST_facets00505m8.xsd", "ST_facets00505m8_p.xml");
    }

    /**
     * Enumeration values end with the combining characters 0x0f39, 0x0f3e, 0x0f3f, 0x0f71, 0x0f7a, 0x0f84, 0x0f86,
     * 0x0f86, 0x0f87, 0x0f90, 0x0f92, 0x0f95, 0x0f97, 0x0f99, 0x0fa3, 0x0fad, 0x0fb1, 0x0fb4, 0x0fb7, 0x0fb9 (valid
     * schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 20 enumeration values that end with the combining
     * characters 0x0f39, 0x0f3e, 0x0f3f, 0x0f71, 0x0f7a, 0x0f84, 0x0f86, 0x0f86, 0x0f87, 0x0f90, 0x0f92, 0x0f95, 0x0f97,
     * 0x0f99, 0x0fa3, 0x0fad, 0x0fb1, 0x0fb4, 0x0fb7, 0x0fb9. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00505m9() throws Exception {
        checkSignature("ST_facets00505m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00505m9_document() throws Exception {
        validDocument("ST_facets00505m9.xsd", "ST_facets00505m9_p.xml", "st_facets00505m9-ST_facets00505m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00505m9_validationCheck() throws Exception {
        validationCheck("ST_facets00505m9.xsd", "ST_facets00505m9_p.xml");
    }
}
