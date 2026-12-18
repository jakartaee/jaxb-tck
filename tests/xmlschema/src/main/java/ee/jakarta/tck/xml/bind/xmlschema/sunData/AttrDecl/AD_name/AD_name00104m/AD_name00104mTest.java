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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00104m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00104m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00104mTest extends MultiSchemaTestSupport {

    public AD_name00104mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00104m");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0041, 0x004d, 0x005a, 0x0061, 0x0064, 0x0068, 0x006a,
     * 0x0072, 0x007a, 0x00c0, 0x00cb, 0x00d6, 0x00d8, 0x00db, 0x00de, 0x00e0, 0x00eb, 0x00f6, 0x00f8, 0x00fb, 0x00ff,
     * 0x0100, 0x0118, 0x0131, 0x0134, 0x0139, 0x013e, 0x0141, 0x0144, 0x0148 (valid schema)
     *
     * <p>Declare 30 local integer attributes with the names that begin with the following basic characters: 0x0041,
     * 0x004d, 0x005a, 0x0061, 0x0064, 0x0068, 0x006a, 0x0072, 0x007a, 0x00c0, 0x00cb, 0x00d6, 0x00d8, 0x00db, 0x00de,
     * 0x00e0, 0x00eb, 0x00f6, 0x00f8, 0x00fb, 0x00ff, 0x0100, 0x0118, 0x0131, 0x0134, 0x0139, 0x013e, 0x0141, 0x0144,
     * 0x0148 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m1() throws Exception {
        checkSignature("AD_name00104m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m1_document() throws Exception {
        validDocument("AD_name00104m1.xsd", "AD_name00104m1_p.xml", "ad_name00104m1-AD_name00104m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m1_validationCheck() throws Exception {
        validationCheck("AD_name00104m1.xsd", "AD_name00104m1_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0b2a, 0x0b2d, 0x0b30, 0x0b32, 0x0b32, 0x0b33, 0x0b36,
     * 0x0b37, 0x0b39, 0x0b3d, 0x0b5c, 0x0b5c, 0x0b5d, 0x0b5f, 0x0b60, 0x0b61, 0x0b85, 0x0b87, 0x0b8a, 0x0b8e, 0x0b8f,
     * 0x0b90, 0x0b92, 0x0b93, 0x0b95, 0x0b99, 0x0b99, 0x0b9a (valid schema)
     *
     * <p>Declare 28 local integer attributes with the names that begin with the following basic characters: 0x0b2a,
     * 0x0b2d, 0x0b30, 0x0b32, 0x0b32, 0x0b33, 0x0b36, 0x0b37, 0x0b39, 0x0b3d, 0x0b5c, 0x0b5c, 0x0b5d, 0x0b5f, 0x0b60,
     * 0x0b61, 0x0b85, 0x0b87, 0x0b8a, 0x0b8e, 0x0b8f, 0x0b90, 0x0b92, 0x0b93, 0x0b95, 0x0b99, 0x0b99, 0x0b9a
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m10() throws Exception {
        checkSignature("AD_name00104m10.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m10_document() throws Exception {
        validDocument("AD_name00104m10.xsd", "AD_name00104m10_p.xml", "ad_name00104m10-AD_name00104m10_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m10_validationCheck() throws Exception {
        validationCheck("AD_name00104m10.xsd", "AD_name00104m10_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0b9c, 0x0b9e, 0x0b9e, 0x0b9f, 0x0ba3, 0x0ba3, 0x0ba4,
     * 0x0ba8, 0x0ba9, 0x0baa, 0x0bae, 0x0bb1, 0x0bb5, 0x0bb7, 0x0bb8, 0x0bb9, 0x0c05, 0x0c08, 0x0c0c, 0x0c0e, 0x0c0f,
     * 0x0c10, 0x0c12, 0x0c1d, 0x0c28, 0x0c2a, 0x0c2e, 0x0c33 (valid schema)
     *
     * <p>Declare 28 local integer attributes with the names that begin with the following basic characters: 0x0b9c,
     * 0x0b9e, 0x0b9e, 0x0b9f, 0x0ba3, 0x0ba3, 0x0ba4, 0x0ba8, 0x0ba9, 0x0baa, 0x0bae, 0x0bb1, 0x0bb5, 0x0bb7, 0x0bb8,
     * 0x0bb9, 0x0c05, 0x0c08, 0x0c0c, 0x0c0e, 0x0c0f, 0x0c10, 0x0c12, 0x0c1d, 0x0c28, 0x0c2a, 0x0c2e, 0x0c33
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m11() throws Exception {
        checkSignature("AD_name00104m11.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m11_document() throws Exception {
        validDocument("AD_name00104m11.xsd", "AD_name00104m11_p.xml", "ad_name00104m11-AD_name00104m11_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m11_validationCheck() throws Exception {
        validationCheck("AD_name00104m11.xsd", "AD_name00104m11_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0c35, 0x0c37, 0x0c39, 0x0c60, 0x0c60, 0x0c61, 0x0c85,
     * 0x0c88, 0x0c8c, 0x0c8e, 0x0c8f, 0x0c90, 0x0c92, 0x0c9d, 0x0ca8, 0x0caa, 0x0cae, 0x0cb3, 0x0cb5, 0x0cb7, 0x0cb9,
     * 0x0cde, 0x0ce0, 0x0ce0, 0x0ce1, 0x0d05, 0x0d08, 0x0d0c (valid schema)
     *
     * <p>Declare 28 local integer attributes with the names that begin with the following basic characters: 0x0c35,
     * 0x0c37, 0x0c39, 0x0c60, 0x0c60, 0x0c61, 0x0c85, 0x0c88, 0x0c8c, 0x0c8e, 0x0c8f, 0x0c90, 0x0c92, 0x0c9d, 0x0ca8,
     * 0x0caa, 0x0cae, 0x0cb3, 0x0cb5, 0x0cb7, 0x0cb9, 0x0cde, 0x0ce0, 0x0ce0, 0x0ce1, 0x0d05, 0x0d08, 0x0d0c
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m12() throws Exception {
        checkSignature("AD_name00104m12.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m12_document() throws Exception {
        validDocument("AD_name00104m12.xsd", "AD_name00104m12_p.xml", "ad_name00104m12-AD_name00104m12_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m12_validationCheck() throws Exception {
        validationCheck("AD_name00104m12.xsd", "AD_name00104m12_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0d0e, 0x0d0f, 0x0d10, 0x0d12, 0x0d1d, 0x0d28, 0x0d2a,
     * 0x0d31, 0x0d39, 0x0d60, 0x0d60, 0x0d61, 0x0e01, 0x0e17, 0x0e2e, 0x0e30, 0x0e32, 0x0e32, 0x0e33, 0x0e40, 0x0e42,
     * 0x0e45, 0x0e81, 0x0e81, 0x0e82, 0x0e84 (valid schema)
     *
     * <p>Declare 26 local integer attributes with the names that begin with the following basic characters: 0x0d0e,
     * 0x0d0f, 0x0d10, 0x0d12, 0x0d1d, 0x0d28, 0x0d2a, 0x0d31, 0x0d39, 0x0d60, 0x0d60, 0x0d61, 0x0e01, 0x0e17, 0x0e2e,
     * 0x0e30, 0x0e32, 0x0e32, 0x0e33, 0x0e40, 0x0e42, 0x0e45, 0x0e81, 0x0e81, 0x0e82, 0x0e84 respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m13() throws Exception {
        checkSignature("AD_name00104m13.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m13_document() throws Exception {
        validDocument("AD_name00104m13.xsd", "AD_name00104m13_p.xml", "ad_name00104m13-AD_name00104m13_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m13_validationCheck() throws Exception {
        validationCheck("AD_name00104m13.xsd", "AD_name00104m13_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0e87, 0x0e87, 0x0e88, 0x0e8a, 0x0e8d, 0x0e94, 0x0e95,
     * 0x0e97, 0x0e99, 0x0e9c, 0x0e9f, 0x0ea1, 0x0ea2, 0x0ea3, 0x0ea5, 0x0ea7, 0x0eaa, 0x0eaa, 0x0eab, 0x0ead, 0x0ead,
     * 0x0eae (valid schema)
     *
     * <p>Declare 22 local integer attributes with the names that begin with the following basic characters: 0x0e87,
     * 0x0e87, 0x0e88, 0x0e8a, 0x0e8d, 0x0e94, 0x0e95, 0x0e97, 0x0e99, 0x0e9c, 0x0e9f, 0x0ea1, 0x0ea2, 0x0ea3, 0x0ea5,
     * 0x0ea7, 0x0eaa, 0x0eaa, 0x0eab, 0x0ead, 0x0ead, 0x0eae respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m14() throws Exception {
        checkSignature("AD_name00104m14.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m14_document() throws Exception {
        validDocument("AD_name00104m14.xsd", "AD_name00104m14_p.xml", "ad_name00104m14-AD_name00104m14_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m14_validationCheck() throws Exception {
        validationCheck("AD_name00104m14.xsd", "AD_name00104m14_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0eb0, 0x0eb2, 0x0eb2, 0x0eb3, 0x0ebd, 0x0ec0, 0x0ec2,
     * 0x0ec4, 0x0f40, 0x0f43, 0x0f47, 0x0f49, 0x0f59, 0x0f69, 0x1100, 0x1102, 0x1102, 0x1103, 0x1105, 0x1106, 0x1107,
     * 0x1109 (valid schema)
     *
     * <p>Declare 22 local integer attributes with the names that begin with the following basic characters: 0x0eb0,
     * 0x0eb2, 0x0eb2, 0x0eb3, 0x0ebd, 0x0ec0, 0x0ec2, 0x0ec4, 0x0f40, 0x0f43, 0x0f47, 0x0f49, 0x0f59, 0x0f69, 0x1100,
     * 0x1102, 0x1102, 0x1103, 0x1105, 0x1106, 0x1107, 0x1109 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m15() throws Exception {
        checkSignature("AD_name00104m15.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m15_document() throws Exception {
        validDocument("AD_name00104m15.xsd", "AD_name00104m15_p.xml", "ad_name00104m15-AD_name00104m15_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m15_validationCheck() throws Exception {
        validationCheck("AD_name00104m15.xsd", "AD_name00104m15_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x110b, 0x110b, 0x110c, 0x110e, 0x1110, 0x1112, 0x113c,
     * 0x113e, 0x1140, 0x114c, 0x114e, 0x1150, 0x1154, 0x1154, 0x1155, 0x1159 (valid schema)
     *
     * <p>Declare 16 local integer attributes with the names that begin with the following basic characters: 0x110b,
     * 0x110b, 0x110c, 0x110e, 0x1110, 0x1112, 0x113c, 0x113e, 0x1140, 0x114c, 0x114e, 0x1150, 0x1154, 0x1154, 0x1155,
     * 0x1159 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m16() throws Exception {
        checkSignature("AD_name00104m16.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m16_document() throws Exception {
        validDocument("AD_name00104m16.xsd", "AD_name00104m16_p.xml", "ad_name00104m16-AD_name00104m16_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m16_validationCheck() throws Exception {
        validationCheck("AD_name00104m16.xsd", "AD_name00104m16_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x115f, 0x1160, 0x1161, 0x1163, 0x1165, 0x1167, 0x1169,
     * 0x116d, 0x116d, 0x116e, 0x1172, 0x1172, 0x1173, 0x1175, 0x119e, 0x11a8 (valid schema)
     *
     * <p>Declare 16 local integer attributes with the names that begin with the following basic characters: 0x115f,
     * 0x1160, 0x1161, 0x1163, 0x1165, 0x1167, 0x1169, 0x116d, 0x116d, 0x116e, 0x1172, 0x1172, 0x1173, 0x1175, 0x119e,
     * 0x11a8 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m17() throws Exception {
        checkSignature("AD_name00104m17.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m17_document() throws Exception {
        validDocument("AD_name00104m17.xsd", "AD_name00104m17_p.xml", "ad_name00104m17-AD_name00104m17_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m17_validationCheck() throws Exception {
        validationCheck("AD_name00104m17.xsd", "AD_name00104m17_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x11ab, 0x11ae, 0x11ae, 0x11af, 0x11b7, 0x11b7, 0x11b8,
     * 0x11ba, 0x11bc, 0x11bf, 0x11c2, 0x11eb, 0x11f0, 0x11f9, 0x1e00, 0x1e4a, 0x1e95, 0x1e9b (valid schema)
     *
     * <p>Declare 18 local integer attributes with the names that begin with the following basic characters: 0x11ab,
     * 0x11ae, 0x11ae, 0x11af, 0x11b7, 0x11b7, 0x11b8, 0x11ba, 0x11bc, 0x11bf, 0x11c2, 0x11eb, 0x11f0, 0x11f9, 0x1e00,
     * 0x1e4a, 0x1e95, 0x1e9b respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m18() throws Exception {
        checkSignature("AD_name00104m18.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m18_document() throws Exception {
        validDocument("AD_name00104m18.xsd", "AD_name00104m18_p.xml", "ad_name00104m18-AD_name00104m18_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m18_validationCheck() throws Exception {
        validationCheck("AD_name00104m18.xsd", "AD_name00104m18_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x1ea0, 0x1ecc, 0x1ef9, 0x1f00, 0x1f0a, 0x1f15, 0x1f18,
     * 0x1f1a, 0x1f1d, 0x1f20, 0x1f32, 0x1f45, 0x1f48, 0x1f4a, 0x1f4d, 0x1f51, 0x1f53, 0x1f55, 0x1f57, 0x1f59 (valid
     * schema)
     *
     * <p>Declare 20 local integer attributes with the names that begin with the following basic characters: 0x1ea0,
     * 0x1ecc, 0x1ef9, 0x1f00, 0x1f0a, 0x1f15, 0x1f18, 0x1f1a, 0x1f1d, 0x1f20, 0x1f32, 0x1f45, 0x1f48, 0x1f4a, 0x1f4d,
     * 0x1f51, 0x1f53, 0x1f55, 0x1f57, 0x1f59 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m19() throws Exception {
        checkSignature("AD_name00104m19.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m19_document() throws Exception {
        validDocument("AD_name00104m19.xsd", "AD_name00104m19_p.xml", "ad_name00104m19-AD_name00104m19_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m19_validationCheck() throws Exception {
        validationCheck("AD_name00104m19.xsd", "AD_name00104m19_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x014a, 0x0164, 0x017e, 0x0180, 0x018a, 0x0194, 0x0196,
     * 0x019d, 0x01a5, 0x01a7, 0x01a8, 0x01a9, 0x01ab, 0x01b4, 0x01bd, 0x01c0, 0x01c1, 0x01c3, 0x01cd, 0x01de, 0x01ef,
     * 0x01f4, 0x01f4, 0x01f5, 0x01fa, 0x0208, 0x0217, 0x0250, 0x0262, 0x0274 (valid schema)
     *
     * <p>Declare 30 local integer attributes with the names that begin with the following basic characters: 0x014a,
     * 0x0164, 0x017e, 0x0180, 0x018a, 0x0194, 0x0196, 0x019d, 0x01a5, 0x01a7, 0x01a8, 0x01a9, 0x01ab, 0x01b4, 0x01bd,
     * 0x01c0, 0x01c1, 0x01c3, 0x01cd, 0x01de, 0x01ef, 0x01f4, 0x01f4, 0x01f5, 0x01fa, 0x0208, 0x0217, 0x0250, 0x0262,
     * 0x0274 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m2() throws Exception {
        checkSignature("AD_name00104m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m2_document() throws Exception {
        validDocument("AD_name00104m2.xsd", "AD_name00104m2_p.xml", "ad_name00104m2-AD_name00104m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m2_validationCheck() throws Exception {
        validationCheck("AD_name00104m2.xsd", "AD_name00104m2_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x1f5b, 0x1f5d, 0x1f5f, 0x1f6e, 0x1f7d, 0x1fb0, 0x1fb0,
     * 0x1fb1, 0x1fb8, 0x1fb9, 0x1fbb, 0x1fc8, 0x1fc9, 0x1fcb, 0x1fd0, 0x1fd0, 0x1fd1, 0x1fd8, 0x1fd9, 0x1fdb, 0x1fe0,
     * 0x1fe0, 0x1fe1, 0x1fe5 (valid schema)
     *
     * <p>Declare 24 local integer attributes with the names that begin with the following basic characters: 0x1f5b,
     * 0x1f5d, 0x1f5f, 0x1f6e, 0x1f7d, 0x1fb0, 0x1fb0, 0x1fb1, 0x1fb8, 0x1fb9, 0x1fbb, 0x1fc8, 0x1fc9, 0x1fcb, 0x1fd0,
     * 0x1fd0, 0x1fd1, 0x1fd8, 0x1fd9, 0x1fdb, 0x1fe0, 0x1fe0, 0x1fe1, 0x1fe5 respectively. The document set their values
     * to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m20() throws Exception {
        checkSignature("AD_name00104m20.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m20_document() throws Exception {
        validDocument("AD_name00104m20.xsd", "AD_name00104m20_p.xml", "ad_name00104m20-AD_name00104m20_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m20_validationCheck() throws Exception {
        validationCheck("AD_name00104m20.xsd", "AD_name00104m20_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x1fe8, 0x1fea, 0x1fec, 0x1ff8, 0x1ff9, 0x1ffb, 0x2180,
     * 0x2181, 0x2182, 0x3041, 0x306a, 0x3094, 0x30a1, 0x30cd, 0x30fa, 0x3105, 0x3118, 0x312c, 0xac00, 0xc1d1, 0xd7a3
     * (valid schema)
     *
     * <p>Declare 21 local integer attributes with the names that begin with the following basic characters: 0x1fe8,
     * 0x1fea, 0x1fec, 0x1ff8, 0x1ff9, 0x1ffb, 0x2180, 0x2181, 0x2182, 0x3041, 0x306a, 0x3094, 0x30a1, 0x30cd, 0x30fa,
     * 0x3105, 0x3118, 0x312c, 0xac00, 0xc1d1, 0xd7a3 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m21() throws Exception {
        checkSignature("AD_name00104m21.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m21_document() throws Exception {
        validDocument("AD_name00104m21.xsd", "AD_name00104m21_p.xml", "ad_name00104m21-AD_name00104m21_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m21_validationCheck() throws Exception {
        validationCheck("AD_name00104m21.xsd", "AD_name00104m21_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0276, 0x027a, 0x027f, 0x0281, 0x0294, 0x02a8, 0x02bb,
     * 0x02be, 0x02c1, 0x0386, 0x0388, 0x0389, 0x038a, 0x038c, 0x038e, 0x038e, 0x038f, 0x0391, 0x0399, 0x03a1, 0x03a3,
     * 0x03a9, 0x03af, 0x03b1, 0x03bf, 0x03ce (valid schema)
     *
     * <p>Declare 26 local integer attributes with the names that begin with the following basic characters: 0x0276,
     * 0x027a, 0x027f, 0x0281, 0x0294, 0x02a8, 0x02bb, 0x02be, 0x02c1, 0x0386, 0x0388, 0x0389, 0x038a, 0x038c, 0x038e,
     * 0x038e, 0x038f, 0x0391, 0x0399, 0x03a1, 0x03a3, 0x03a9, 0x03af, 0x03b1, 0x03bf, 0x03ce respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m3() throws Exception {
        checkSignature("AD_name00104m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m3_document() throws Exception {
        validDocument("AD_name00104m3.xsd", "AD_name00104m3_p.xml", "ad_name00104m3-AD_name00104m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m3_validationCheck() throws Exception {
        validationCheck("AD_name00104m3.xsd", "AD_name00104m3_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x03d0, 0x03d3, 0x03d6, 0x03e2, 0x03e9, 0x03f1, 0x0401,
     * 0x0406, 0x040c, 0x040e, 0x042e, 0x044f, 0x0451, 0x0456, 0x045c, 0x045e, 0x046f, 0x0481, 0x0490, 0x04a7, 0x04bf,
     * 0x04c1, 0x04c2, 0x04c4, 0x04c7, 0x04c7, 0x04c8, 0x04cb, 0x04cb, 0x04cc (valid schema)
     *
     * <p>Declare 30 local integer attributes with the names that begin with the following basic characters: 0x03d0,
     * 0x03d3, 0x03d6, 0x03e2, 0x03e9, 0x03f1, 0x0401, 0x0406, 0x040c, 0x040e, 0x042e, 0x044f, 0x0451, 0x0456, 0x045c,
     * 0x045e, 0x046f, 0x0481, 0x0490, 0x04a7, 0x04bf, 0x04c1, 0x04c2, 0x04c4, 0x04c7, 0x04c7, 0x04c8, 0x04cb, 0x04cb,
     * 0x04cc respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m4() throws Exception {
        checkSignature("AD_name00104m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m4_document() throws Exception {
        validDocument("AD_name00104m4.xsd", "AD_name00104m4_p.xml", "ad_name00104m4-AD_name00104m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m4_validationCheck() throws Exception {
        validationCheck("AD_name00104m4.xsd", "AD_name00104m4_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x04d0, 0x04dd, 0x04eb, 0x04ee, 0x04f1, 0x04f5, 0x04f8,
     * 0x04f8, 0x04f9, 0x0531, 0x0543, 0x0556, 0x0559, 0x0561, 0x0573, 0x0586, 0x05d0, 0x05dd, 0x05ea, 0x05f0, 0x05f1,
     * 0x05f2, 0x0621, 0x062d, 0x063a, 0x0641, 0x0645, 0x064a (valid schema)
     *
     * <p>Declare 28 local integer attributes with the names that begin with the following basic characters: 0x04d0,
     * 0x04dd, 0x04eb, 0x04ee, 0x04f1, 0x04f5, 0x04f8, 0x04f8, 0x04f9, 0x0531, 0x0543, 0x0556, 0x0559, 0x0561, 0x0573,
     * 0x0586, 0x05d0, 0x05dd, 0x05ea, 0x05f0, 0x05f1, 0x05f2, 0x0621, 0x062d, 0x063a, 0x0641, 0x0645, 0x064a
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m5() throws Exception {
        checkSignature("AD_name00104m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m5_document() throws Exception {
        validDocument("AD_name00104m5.xsd", "AD_name00104m5_p.xml", "ad_name00104m5-AD_name00104m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m5_validationCheck() throws Exception {
        validationCheck("AD_name00104m5.xsd", "AD_name00104m5_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0671, 0x0694, 0x06b7, 0x06ba, 0x06bc, 0x06be, 0x06c0,
     * 0x06c7, 0x06ce, 0x06d0, 0x06d1, 0x06d3, 0x06d5, 0x06e5, 0x06e5, 0x06e6, 0x0905, 0x091f, 0x0939, 0x093d, 0x0958,
     * 0x095c, 0x0961, 0x0985, 0x0988, 0x098c (valid schema)
     *
     * <p>Declare 26 local integer attributes with the names that begin with the following basic characters: 0x0671,
     * 0x0694, 0x06b7, 0x06ba, 0x06bc, 0x06be, 0x06c0, 0x06c7, 0x06ce, 0x06d0, 0x06d1, 0x06d3, 0x06d5, 0x06e5, 0x06e5,
     * 0x06e6, 0x0905, 0x091f, 0x0939, 0x093d, 0x0958, 0x095c, 0x0961, 0x0985, 0x0988, 0x098c respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m6() throws Exception {
        checkSignature("AD_name00104m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m6_document() throws Exception {
        validDocument("AD_name00104m6.xsd", "AD_name00104m6_p.xml", "ad_name00104m6-AD_name00104m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m6_validationCheck() throws Exception {
        validationCheck("AD_name00104m6.xsd", "AD_name00104m6_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x098f, 0x098f, 0x0990, 0x0993, 0x099d, 0x09a8, 0x09aa,
     * 0x09ad, 0x09b0, 0x09b2, 0x09b6, 0x09b7, 0x09b9, 0x09dc, 0x09dc, 0x09dd, 0x09df, 0x09e0, 0x09e1, 0x09f0, 0x09f0,
     * 0x09f1, 0x0a05, 0x0a07, 0x0a0a, 0x0a0f, 0x0a0f, 0x0a10 (valid schema)
     *
     * <p>Declare 28 local integer attributes with the names that begin with the following basic characters: 0x098f,
     * 0x098f, 0x0990, 0x0993, 0x099d, 0x09a8, 0x09aa, 0x09ad, 0x09b0, 0x09b2, 0x09b6, 0x09b7, 0x09b9, 0x09dc, 0x09dc,
     * 0x09dd, 0x09df, 0x09e0, 0x09e1, 0x09f0, 0x09f0, 0x09f1, 0x0a05, 0x0a07, 0x0a0a, 0x0a0f, 0x0a0f, 0x0a10
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m7() throws Exception {
        checkSignature("AD_name00104m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m7_document() throws Exception {
        validDocument("AD_name00104m7.xsd", "AD_name00104m7_p.xml", "ad_name00104m7-AD_name00104m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m7_validationCheck() throws Exception {
        validationCheck("AD_name00104m7.xsd", "AD_name00104m7_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0a13, 0x0a1d, 0x0a28, 0x0a2a, 0x0a2d, 0x0a30, 0x0a32,
     * 0x0a32, 0x0a33, 0x0a35, 0x0a35, 0x0a36, 0x0a38, 0x0a38, 0x0a39, 0x0a59, 0x0a5a, 0x0a5c, 0x0a5e, 0x0a72, 0x0a73,
     * 0x0a74, 0x0a85, 0x0a88, 0x0a8b, 0x0a8d (valid schema)
     *
     * <p>Declare 26 local integer attributes with the names that begin with the following basic characters: 0x0a13,
     * 0x0a1d, 0x0a28, 0x0a2a, 0x0a2d, 0x0a30, 0x0a32, 0x0a32, 0x0a33, 0x0a35, 0x0a35, 0x0a36, 0x0a38, 0x0a38, 0x0a39,
     * 0x0a59, 0x0a5a, 0x0a5c, 0x0a5e, 0x0a72, 0x0a73, 0x0a74, 0x0a85, 0x0a88, 0x0a8b, 0x0a8d respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m8() throws Exception {
        checkSignature("AD_name00104m8.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m8_document() throws Exception {
        validDocument("AD_name00104m8.xsd", "AD_name00104m8_p.xml", "ad_name00104m8-AD_name00104m8_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m8_validationCheck() throws Exception {
        validationCheck("AD_name00104m8.xsd", "AD_name00104m8_p.xml");
    }

    /**
     * Attributes have names that begin with the basic characters 0x0a8f, 0x0a90, 0x0a91, 0x0a93, 0x0a9d, 0x0aa8, 0x0aaa,
     * 0x0aad, 0x0ab0, 0x0ab2, 0x0ab2, 0x0ab3, 0x0ab5, 0x0ab7, 0x0ab9, 0x0abd, 0x0ae0, 0x0b05, 0x0b08, 0x0b0c, 0x0b0f,
     * 0x0b0f, 0x0b10, 0x0b13, 0x0b1d, 0x0b28 (valid schema)
     *
     * <p>Declare 26 local integer attributes with the names that begin with the following basic characters: 0x0a8f,
     * 0x0a90, 0x0a91, 0x0a93, 0x0a9d, 0x0aa8, 0x0aaa, 0x0aad, 0x0ab0, 0x0ab2, 0x0ab2, 0x0ab3, 0x0ab5, 0x0ab7, 0x0ab9,
     * 0x0abd, 0x0ae0, 0x0b05, 0x0b08, 0x0b0c, 0x0b0f, 0x0b0f, 0x0b10, 0x0b13, 0x0b1d, 0x0b28 respectively. The document
     * set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00104m9() throws Exception {
        checkSignature("AD_name00104m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00104m9_document() throws Exception {
        validDocument("AD_name00104m9.xsd", "AD_name00104m9_p.xml", "ad_name00104m9-AD_name00104m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00104m9_validationCheck() throws Exception {
        validationCheck("AD_name00104m9.xsd", "AD_name00104m9_p.xml");
    }
}
