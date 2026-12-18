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

package ee.jakarta.tck.xml.bind.schema2java.base64binary.enumeration.enumeration_2;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration2 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the enumeration-2.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a base64Binary restricted SimpleType with enumeration values
 * "YW13aHRyYXdocGh0eG11aGt2dGluZGt2Z2hjZ21jam5qZnRwZW12cWl1YmVydGRwZQ==",
 * "cmhlYmd0aG9uZnFraXluZWJraGdyYXlsZmI=",
 * "bHlsY2JmaXFjaW9ubmg=",
 * "eXl0dWRlY2NjcW9tcGxhb2lsc2JwcGNnb3R4cWlsZnRsb3ZqaGF3dWJxdmNqZ2dpZ3Jrcw==",
 * "Z2t1dHJtb3lqZmtzZ2d4cWVob29mdnhybWVvdmJ4c3dhZHF0cXZoZWh1ZmJic2RhZ3ljYmVuZXljanJobm5uZHlocw==",
 * "ZmxvZA==".
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/base64Binary/enumeration/enumeration-2_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration2_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration2_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.base64binary.enumeration.enumeration_2", "enumeration-2.xsd", "enumeration-2.xsd");
    }


    final String[] validValues = {
      "YW13aHRyYXdocGh0eG11aGt2dGluZGt2Z2hjZ21jam5qZnRwZW12cWl1YmVydGRwZQ==",
      "cmhlYmd0aG9uZnFraXluZWJraGdyYXlsZmI=",
      "bHlsY2JmaXFjaW9ubmg=",
      "eXl0dWRlY2NjcW9tcGxhb2lsc2JwcGNnb3R4cWlsZnRsb3ZqaGF3dWJxdmNqZ2dpZ3Jrcw==",
      "Z2t1dHJtb3lqZmtzZ2d4cWVob29mdnhybWVvdmJ4c3dhZHF0cXZoZWh1ZmJic2RhZ3ljYmVuZXljanJobm5uZHlocw==",
      "ZmxvZA=="
    };

    final String[] invalidValues = {"abcd", "1234", "1w==", "FBI=", ""};

    JAXBElement<byte[]> elemObj;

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

    void testInvalid() {
        for (int i = 0; i < invalidValues.length; ++i){

                elemObj.setValue(getBytes(invalidValues[i]));
                boolean valid = isValid(elemObj);
                if (valid) {
                    throw new AssertionFailedError("" + invalidValues[i] + " is unexpectedly valid");
                }

        }
    }

    void testValid() {
        for (int i = 0; i < validValues.length; ++i){
            elemObj.setValue(getBytes(validValues[i]));
            boolean valid = isValid(elemObj);
            if (!valid){
                throw new AssertionFailedError("" + validValues[i] + " is unexpectedly invalid");
            }
        }
    }

    /**
     * NIST XML base64Binary enumeration-2.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-2-4.xml document, sets
     * valid values
     *       "YW13aHRyYXdocGh0eG11aGt2dGluZGt2Z2hjZ21jam5qZnRwZW12cWl1YmVydGRwZQ==",
     *       "cmhlYmd0aG9uZnFraXluZWJraGdyYXlsZmI=",
     *       "bHlsY2JmaXFjaW9ubmg=",
     *       "eXl0dWRlY2NjcW9tcGxhb2lsc2JwcGNnb3R4cWlsZnRsb3ZqaGF3dWJxdmNqZ2dpZ3Jrcw==",
     *       "Z2t1dHJtb3lqZmtzZ2d4cWVob29mdnhybWVvdmJ4c3dhZHF0cXZoZWh1ZmJic2RhZ3ljYmVuZXljanJobm5uZHlocw==",
     *       "ZmxvZA=="
     * for the base64Binary restricted SimpleType NISTSchema-base64Binary-enumeration-2 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<byte[]>)unmarshal("enumeration-2-4.xml");
        testValid();
    }

    /**
     * NIST XML base64Binary enumeration-2.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-2-4.xml document, sets the invalid values
     * "abcd", "1234", "1w==", "FBI=" for the base64Binary
     * restricted SimpleType NISTSchema-base64Binary-enumeration-2 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<byte[]>)unmarshal("enumeration-2-4.xml");
        testInvalid();
    }

    /**
     * NIST XML base64Binary enumeration-2.xsd, validate created content tree with valid content
     *
     * The test creates the base64Binary restricted SimpleType NISTSchema-base64Binary-enumeration-2 element with
     * a valid value, sets its value to
     *       "YW13aHRyYXdocGh0eG11aGt2dGluZGt2Z2hjZ21jam5qZnRwZW12cWl1YmVydGRwZQ==",
     *       "cmhlYmd0aG9uZnFraXluZWJraGdyYXlsZmI=",
     *       "bHlsY2JmaXFjaW9ubmg=",
     *       "eXl0dWRlY2NjcW9tcGxhb2lsc2JwcGNnb3R4cWlsZnRsb3ZqaGF3dWJxdmNqZ2dpZ3Jrcw==",
     *       "Z2t1dHJtb3lqZmtzZ2d4cWVob29mdnhybWVvdmJ4c3dhZHF0cXZoZWh1ZmJic2RhZ3ljYmVuZXljanJobm5uZHlocw==",
     *       "ZmxvZA=="
     * and expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<byte[]>)(new ObjectFactory()).createNISTSchemaBase64BinaryEnumeration2(getBytes(validValues[0]));

        testValid();
    }

    /**
     * NIST XML base64Binary enumeration-2.xsd, validate created content tree with invalid content
     *
     * The test creates the base64Binary restricted SimpleType NISTSchema-base64Binary-enumeration-2 element with
     * a valid value, sets its value to "abcd", "1234", "1w==", "FBI="
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<byte[]>)(new ObjectFactory()).createNISTSchemaBase64BinaryEnumeration2(getBytes(validValues[0]));

        testInvalid();
    }

    /**
     * Validation check of enumeration-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_2_4() throws Exception {
        validationCheck("enumeration-2-4.xml");
    }
}
