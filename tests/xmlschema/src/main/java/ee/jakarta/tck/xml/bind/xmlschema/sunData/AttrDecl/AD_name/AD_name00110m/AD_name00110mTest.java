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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00110m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00110m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00110mTest extends MultiSchemaTestSupport {

    public AD_name00110mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00110m");
    }

    /**
     * Attributes have names that end with the combining characters 0x0300, 0x0322, 0x0344, 0x0360, 0x0360, 0x0361,
     * 0x0483, 0x0484, 0x0486, 0x0591, 0x0599, 0x05a1, 0x05a3, 0x05ae, 0x05b9, 0x05bb, 0x05bc, 0x05bd, 0x05bf, 0x05c1,
     * 0x05c1, 0x05c2, 0x05c4, 0x064b, 0x064e, 0x0652 (valid schema)
     *
     * <p>Declare 26 local string attributes with the names that end with the following combining characters: 0x0300,
     * 0x0322, 0x0344, 0x0360, 0x0360, 0x0361, 0x0483, 0x0484, 0x0486, 0x0591, 0x0599, 0x05a1, 0x05a3, 0x05ae, 0x05b9,
     * 0x05bb, 0x05bc, 0x05bd, 0x05bf, 0x05c1, 0x05c1, 0x05c2, 0x05c4, 0x064b, 0x064e, 0x0652 respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m1() throws Exception {
        checkSignature("AD_name00110m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m1_document() throws Exception {
        validDocument("AD_name00110m1.xsd", "AD_name00110m1_p.xml", "ad_name00110m1-AD_name00110m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m1_validationCheck() throws Exception {
        validationCheck("AD_name00110m1.xsd", "AD_name00110m1_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x20d0, 0x20d6, 0x20dc, 0x20e1, 0x302a, 0x302c,
     * 0x302f, 0x3099, 0x309a (valid schema)
     *
     * <p>Declare 9 local string attributes with the names that end with the following combining characters: 0x20d0,
     * 0x20d6, 0x20dc, 0x20e1, 0x302a, 0x302c, 0x302f, 0x3099, 0x309a respectively. The document set their values to 0, 1
     * or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m10() throws Exception {
        checkSignature("AD_name00110m10.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m10_document() throws Exception {
        validDocument("AD_name00110m10.xsd", "AD_name00110m10_p.xml", "ad_name00110m10-AD_name00110m10_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m10_validationCheck() throws Exception {
        validationCheck("AD_name00110m10.xsd", "AD_name00110m10_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0670, 0x06d6, 0x06d9, 0x06dc, 0x06dd, 0x06de,
     * 0x06df, 0x06e0, 0x06e2, 0x06e4, 0x06e7, 0x06e7, 0x06e8, 0x06ea, 0x06eb, 0x06ed, 0x0901, 0x0902, 0x0903, 0x093c,
     * 0x093e, 0x0945, 0x094c, 0x094d (valid schema)
     *
     * <p>Declare 24 local string attributes with the names that end with the following combining characters: 0x0670,
     * 0x06d6, 0x06d9, 0x06dc, 0x06dd, 0x06de, 0x06df, 0x06e0, 0x06e2, 0x06e4, 0x06e7, 0x06e7, 0x06e8, 0x06ea, 0x06eb,
     * 0x06ed, 0x0901, 0x0902, 0x0903, 0x093c, 0x093e, 0x0945, 0x094c, 0x094d respectively. The document set their values
     * to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m2() throws Exception {
        checkSignature("AD_name00110m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m2_document() throws Exception {
        validDocument("AD_name00110m2.xsd", "AD_name00110m2_p.xml", "ad_name00110m2-AD_name00110m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m2_validationCheck() throws Exception {
        validationCheck("AD_name00110m2.xsd", "AD_name00110m2_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0951, 0x0952, 0x0954, 0x0962, 0x0962, 0x0963,
     * 0x0981, 0x0982, 0x0983, 0x09bc, 0x09be, 0x09bf, 0x09c0, 0x09c2, 0x09c4, 0x09c7, 0x09c7, 0x09c8, 0x09cb, 0x09cc,
     * 0x09cd, 0x09d7 (valid schema)
     *
     * <p>Declare 22 local string attributes with the names that end with the following combining characters: 0x0951,
     * 0x0952, 0x0954, 0x0962, 0x0962, 0x0963, 0x0981, 0x0982, 0x0983, 0x09bc, 0x09be, 0x09bf, 0x09c0, 0x09c2, 0x09c4,
     * 0x09c7, 0x09c7, 0x09c8, 0x09cb, 0x09cc, 0x09cd, 0x09d7 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m3() throws Exception {
        checkSignature("AD_name00110m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m3_document() throws Exception {
        validDocument("AD_name00110m3.xsd", "AD_name00110m3_p.xml", "ad_name00110m3-AD_name00110m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m3_validationCheck() throws Exception {
        validationCheck("AD_name00110m3.xsd", "AD_name00110m3_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x09e2, 0x09e2, 0x09e3, 0x0a02, 0x0a3c, 0x0a3e,
     * 0x0a3f, 0x0a40, 0x0a41, 0x0a42, 0x0a47, 0x0a47, 0x0a48, 0x0a4b, 0x0a4c, 0x0a4d, 0x0a70, 0x0a70, 0x0a71, 0x0a81,
     * 0x0a82, 0x0a83 (valid schema)
     *
     * <p>Declare 22 local string attributes with the names that end with the following combining characters: 0x09e2,
     * 0x09e2, 0x09e3, 0x0a02, 0x0a3c, 0x0a3e, 0x0a3f, 0x0a40, 0x0a41, 0x0a42, 0x0a47, 0x0a47, 0x0a48, 0x0a4b, 0x0a4c,
     * 0x0a4d, 0x0a70, 0x0a70, 0x0a71, 0x0a81, 0x0a82, 0x0a83 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m4() throws Exception {
        checkSignature("AD_name00110m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m4_document() throws Exception {
        validDocument("AD_name00110m4.xsd", "AD_name00110m4_p.xml", "ad_name00110m4-AD_name00110m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m4_validationCheck() throws Exception {
        validationCheck("AD_name00110m4.xsd", "AD_name00110m4_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0abc, 0x0abe, 0x0ac1, 0x0ac5, 0x0ac7, 0x0ac8,
     * 0x0ac9, 0x0acb, 0x0acc, 0x0acd, 0x0b01, 0x0b02, 0x0b03, 0x0b3c, 0x0b3e, 0x0b40, 0x0b43, 0x0b47, 0x0b47, 0x0b48,
     * 0x0b4b, 0x0b4c, 0x0b4d, 0x0b56, 0x0b56, 0x0b57 (valid schema)
     *
     * <p>Declare 26 local string attributes with the names that end with the following combining characters: 0x0abc,
     * 0x0abe, 0x0ac1, 0x0ac5, 0x0ac7, 0x0ac8, 0x0ac9, 0x0acb, 0x0acc, 0x0acd, 0x0b01, 0x0b02, 0x0b03, 0x0b3c, 0x0b3e,
     * 0x0b40, 0x0b43, 0x0b47, 0x0b47, 0x0b48, 0x0b4b, 0x0b4c, 0x0b4d, 0x0b56, 0x0b56, 0x0b57 respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m5() throws Exception {
        checkSignature("AD_name00110m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m5_document() throws Exception {
        validDocument("AD_name00110m5.xsd", "AD_name00110m5_p.xml", "ad_name00110m5-AD_name00110m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m5_validationCheck() throws Exception {
        validationCheck("AD_name00110m5.xsd", "AD_name00110m5_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0b82, 0x0b82, 0x0b83, 0x0bbe, 0x0bc0, 0x0bc2,
     * 0x0bc6, 0x0bc7, 0x0bc8, 0x0bca, 0x0bcb, 0x0bcd, 0x0bd7, 0x0c01, 0x0c02, 0x0c03, 0x0c3e, 0x0c41, 0x0c44, 0x0c46,
     * 0x0c47, 0x0c48, 0x0c4a, 0x0c4b, 0x0c4d, 0x0c55, 0x0c55, 0x0c56 (valid schema)
     *
     * <p>Declare 28 local string attributes with the names that end with the following combining characters: 0x0b82,
     * 0x0b82, 0x0b83, 0x0bbe, 0x0bc0, 0x0bc2, 0x0bc6, 0x0bc7, 0x0bc8, 0x0bca, 0x0bcb, 0x0bcd, 0x0bd7, 0x0c01, 0x0c02,
     * 0x0c03, 0x0c3e, 0x0c41, 0x0c44, 0x0c46, 0x0c47, 0x0c48, 0x0c4a, 0x0c4b, 0x0c4d, 0x0c55, 0x0c55, 0x0c56
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m6() throws Exception {
        checkSignature("AD_name00110m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m6_document() throws Exception {
        validDocument("AD_name00110m6.xsd", "AD_name00110m6_p.xml", "ad_name00110m6-AD_name00110m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m6_validationCheck() throws Exception {
        validationCheck("AD_name00110m6.xsd", "AD_name00110m6_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0c82, 0x0c82, 0x0c83, 0x0cbe, 0x0cc1, 0x0cc4,
     * 0x0cc6, 0x0cc7, 0x0cc8, 0x0cca, 0x0ccb, 0x0ccd, 0x0cd5, 0x0cd5, 0x0cd6, 0x0d02, 0x0d02, 0x0d03, 0x0d3e, 0x0d40,
     * 0x0d43, 0x0d46, 0x0d47, 0x0d48, 0x0d4a, 0x0d4b, 0x0d4d, 0x0d57 (valid schema)
     *
     * <p>Declare 28 local string attributes with the names that end with the following combining characters: 0x0c82,
     * 0x0c82, 0x0c83, 0x0cbe, 0x0cc1, 0x0cc4, 0x0cc6, 0x0cc7, 0x0cc8, 0x0cca, 0x0ccb, 0x0ccd, 0x0cd5, 0x0cd5, 0x0cd6,
     * 0x0d02, 0x0d02, 0x0d03, 0x0d3e, 0x0d40, 0x0d43, 0x0d46, 0x0d47, 0x0d48, 0x0d4a, 0x0d4b, 0x0d4d, 0x0d57
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m7() throws Exception {
        checkSignature("AD_name00110m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m7_document() throws Exception {
        validDocument("AD_name00110m7.xsd", "AD_name00110m7_p.xml", "ad_name00110m7-AD_name00110m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m7_validationCheck() throws Exception {
        validationCheck("AD_name00110m7.xsd", "AD_name00110m7_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0e31, 0x0e34, 0x0e37, 0x0e3a, 0x0e47, 0x0e4a,
     * 0x0e4e, 0x0eb1, 0x0eb4, 0x0eb6, 0x0eb9, 0x0ebb, 0x0ebb, 0x0ebc, 0x0ec8, 0x0eca, 0x0ecd, 0x0f18, 0x0f18, 0x0f19,
     * 0x0f35, 0x0f37 (valid schema)
     *
     * <p>Declare 22 local string attributes with the names that end with the following combining characters: 0x0e31,
     * 0x0e34, 0x0e37, 0x0e3a, 0x0e47, 0x0e4a, 0x0e4e, 0x0eb1, 0x0eb4, 0x0eb6, 0x0eb9, 0x0ebb, 0x0ebb, 0x0ebc, 0x0ec8,
     * 0x0eca, 0x0ecd, 0x0f18, 0x0f18, 0x0f19, 0x0f35, 0x0f37 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m8() throws Exception {
        checkSignature("AD_name00110m8.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m8_document() throws Exception {
        validDocument("AD_name00110m8.xsd", "AD_name00110m8_p.xml", "ad_name00110m8-AD_name00110m8_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m8_validationCheck() throws Exception {
        validationCheck("AD_name00110m8.xsd", "AD_name00110m8_p.xml");
    }

    /**
     * Attributes have names that end with the combining characters 0x0f39, 0x0f3e, 0x0f3f, 0x0f71, 0x0f7a, 0x0f84,
     * 0x0f86, 0x0f86, 0x0f87, 0x0f90, 0x0f92, 0x0f95, 0x0f97, 0x0f99, 0x0fa3, 0x0fad, 0x0fb1, 0x0fb4, 0x0fb7, 0x0fb9
     * (valid schema)
     *
     * <p>Declare 20 local string attributes with the names that end with the following combining characters: 0x0f39,
     * 0x0f3e, 0x0f3f, 0x0f71, 0x0f7a, 0x0f84, 0x0f86, 0x0f86, 0x0f87, 0x0f90, 0x0f92, 0x0f95, 0x0f97, 0x0f99, 0x0fa3,
     * 0x0fad, 0x0fb1, 0x0fb4, 0x0fb7, 0x0fb9 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00110m9() throws Exception {
        checkSignature("AD_name00110m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00110m9_document() throws Exception {
        validDocument("AD_name00110m9.xsd", "AD_name00110m9_p.xml", "ad_name00110m9-AD_name00110m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00110m9_validationCheck() throws Exception {
        validationCheck("AD_name00110m9.xsd", "AD_name00110m9_p.xml");
    }
}
