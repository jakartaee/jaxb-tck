/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.schema2java.base64binary.length.length_2;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * length2 GetSet Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the length-2.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a base64Binary restricted SimpleType with length value 2.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/base64Binary/length/length-2_GetSet.test.xml}.
 */
@Tag("positive")
public class length2_GetSetCTTest extends GeneratedCodeTestSupport {

    public length2_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.base64binary.length.length_2", "length-2.xsd", "length-2.xsd");
    }

    static strictfp boolean equal(byte [] a, byte [] b) { 
        if (a.length != b.length) {
            return false;
        }
        for (int i = a.length; --i >= 0; ) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    };

    static final String base64Chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=";

    static byte [] getBytes(String base64) {
        if (base64.length()%4 != 0) {
            throw new AssertionFailedError("test error: wrong length of base64 encoded data:" + base64);
        }
        int nOctets = base64.length() / 4 * 3;
        if (base64.endsWith("==")) {
            nOctets -= 2;
        } else if (base64.endsWith("=")) {
            nOctets -= 1;
        }
        byte [] bytes = new byte[nOctets];
        for (int i = (base64.length() / 4) - 1; i >= 0; --i) {
            int threeBytes = ((base64Chars.indexOf(base64.charAt(i*4)) & 0x3f) << 18)
                       | ((base64Chars.indexOf(base64.charAt(i*4 + 1)) & 0x3f) << 12)
                       | ((base64Chars.indexOf(base64.charAt(i*4 + 2)) & 0x3f) << 6)
                       | ((base64Chars.indexOf(base64.charAt(i*4 + 3)) & 0x3f));
            bytes[i*3] = (byte)((threeBytes >> 16) & 0xff);
            if (base64.charAt(i*4 + 2) != '=') {
                bytes[i*3 + 1] = (byte)((threeBytes >> 8) & 0xff);
                if (base64.charAt(i*4 + 3) != '=') {
                    bytes[i*3 + 2] = (byte)((threeBytes) & 0xff);
                }
            }
        }
        return bytes;
    }

    JAXBElement<byte[]> elemObj;

    /**
     * NIST XML base64Binary length-2.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls length-2-1.xml, length-2-2.xml, length-2-3.xml,
     * length-2-4.xml, length-2-5.xml documents which specify
     * the values "cmM=", "Ynk=", "cXM=", "a3c=", "c20="
     * for the base64Binary restricted SimpleType NISTSchema-base64Binary-length-2 element and
     * expects that elemObj.getValue() returns appropriate byte sequences, then
     * invokes elemObj.setValue(byte[]), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "length-2-1.xml", "length-2-2.xml", "length-2-3.xml",
            "length-2-4.xml", "length-2-5.xml"
        };
        String [] initialValues = {"cmM=", "Ynk=", "cXM=", "a3c=", "c20="};
        String [] setValues = {"AAA=", "/nk=", "Y3c=", "//M=", "--k="};
        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<byte[]> elemObj = (JAXBElement<byte[]>)unmarshal(xmlDocNames[i]);
            if (!equal(elemObj.getValue(), getBytes(initialValues[i]))){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.getValue() != " + initialValues[i]);
            }
            elemObj.setValue(getBytes(setValues[i]));
            if (!equal(elemObj.getValue(), getBytes(setValues[i]))){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.setValue(" + setValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + setValues[i]);
            }
        }
    }

    /**
     * NIST XML base64Binary length-2.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of base64Binary restricted SimpleType NISTSchema-base64Binary-length-2 type
     * with the values "cmM=", "Ynk=", "cXM=", "a3c=", "c20=" and expects that
     * elemObj.getValue() returns specified values, then invokes elemObj.setValue(byte[]) with
     * various values, elemObj.getValue() should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String [] initialValues = {"cmM=", "Ynk=", "cXM=", "a3c=", "c20="};
        String [] setValues = {"AAA=", "/nk=", "Y3c=", "//M=", "--k="};

        for (int i = 0; i < initialValues.length; ++i){

                elemObj = (JAXBElement<byte[]>)(new ObjectFactory()).createNISTSchemaBase64BinaryLength2(getBytes(initialValues[i]));

            if (!equal(elemObj.getValue(), getBytes(initialValues[i]))){
                throw new AssertionFailedError("dynamically created JAXBElement<byte[]>, elemObj.getValue() != " + initialValues[i]);
            }
            elemObj.setValue(getBytes(setValues[i]));
            if (!equal(elemObj.getValue(), getBytes(setValues[i]))){
                throw new AssertionFailedError("dynamically created JAXBElement<byte[]>, elemObj.setValue(" + setValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + setValues[i]);
            }
        }
    }

    /**
     * Validation check of length-2-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_1() throws Exception {
        validationCheck("length-2-1.xml");
    }

    /**
     * Validation check of length-2-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_2() throws Exception {
        validationCheck("length-2-2.xml");
    }

    /**
     * Validation check of length-2-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_3() throws Exception {
        validationCheck("length-2-3.xml");
    }

    /**
     * Validation check of length-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_4() throws Exception {
        validationCheck("length-2-4.xml");
    }

    /**
     * Validation check of length-2-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_5() throws Exception {
        validationCheck("length-2-5.xml");
    }
}
