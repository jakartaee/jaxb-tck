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

package ee.jakarta.tck.xml.bind.schema2java.base64binary.minlength.minlength_2;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minLength2 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the minLength-2.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a base64Binary restricted SimpleType with minLength value 37.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/base64Binary/minLength/minLength-2_Validate.test.xml}.
 */
@Tag("positive")
public class minLength2_ValidateCTTest extends GeneratedCodeTestSupport {

    public minLength2_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.base64binary.minlength.minlength_2", "minLength-2.xsd", "minLength-2.xsd");
    }

    final String[] validValues = {
      "eGZhbXBqYnNh",
      "bGpwc3RwYnV5cGNydHh5aW1mdXh0cnlvbg==",
      "ZWVpd2dhaXVqZmh5dGl5ZmJhbmFnbndzbmNsZmJ4cmlxd2puZ3Nub24=",
      "Z3l3cGdwb2N3ZHB0dnZhcGZwcGZoYmt1a2tvZGN3dGtwYmJ3aGRhcndnamVyaXluaHdqY3B3bGdy",
      "bXF0Z2Vza2NqZm9nc3VteWZicGdpdGNydGRjcmhmbnFoZmdvd2RmaXhpamtkaGRtY3FicGZrd3hwZmhtbHRhZmVxd2ptdXRtaw==",
    };

    final String[] invalidValues = {
        "", 
        "AA==",
        "AAA=",
        "eGZhbXBqYn4="
    };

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
     * NIST XML base64Binary minLength-2.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minLength-2-4.xml document, sets
     * valid values
     *       "eGZhbXBqYnNh",
     *       "bGpwc3RwYnV5cGNydHh5aW1mdXh0cnlvbg==",
     *       "ZWVpd2dhaXVqZmh5dGl5ZmJhbmFnbndzbmNsZmJ4cmlxd2puZ3Nub24=",
     *       "Z3l3cGdwb2N3ZHB0dnZhcGZwcGZoYmt1a2tvZGN3dGtwYmJ3aGRhcndnamVyaXluaHdqY3B3bGdy",
     *       "bXF0Z2Vza2NqZm9nc3VteWZicGdpdGNydGRjcmhmbnFoZmdvd2RmaXhpamtkaGRtY3FicGZrd3hwZmhtbHRhZmVxd2ptdXRtaw==",
     * for the base64Binary restricted SimpleType NISTSchema-base64Binary-minLength-2 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<byte[]>)unmarshal("minLength-2-4.xml");
        testValid();
    }

    /**
     * NIST XML base64Binary minLength-2.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minLength-2-4.xml document, sets the invalid values
     *         "",
     *         "AA==",
     *         "AAA=",
     *         "eGZhbXBqYn4="
     * for the base64Binary
     * restricted SimpleType NISTSchema-base64Binary-minLength-2 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<byte[]>)unmarshal("minLength-2-4.xml");
        testInvalid();
    }

    /**
     * NIST XML base64Binary minLength-2.xsd, validate created content tree with valid content
     *
     * The test creates the base64Binary restricted SimpleType NISTSchema-base64Binary-minLength-2 element with
     * a valid value, sets its value to
     *       "eGZhbXBqYnNh",
     *       "bGpwc3RwYnV5cGNydHh5aW1mdXh0cnlvbg==",
     *       "ZWVpd2dhaXVqZmh5dGl5ZmJhbmFnbndzbmNsZmJ4cmlxd2puZ3Nub24=",
     *       "Z3l3cGdwb2N3ZHB0dnZhcGZwcGZoYmt1a2tvZGN3dGtwYmJ3aGRhcndnamVyaXluaHdqY3B3bGdy",
     *       "bXF0Z2Vza2NqZm9nc3VteWZicGdpdGNydGRjcmhmbnFoZmdvd2RmaXhpamtkaGRtY3FicGZrd3hwZmhtbHRhZmVxd2ptdXRtaw==",
     * and expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<byte[]>)(new ObjectFactory()).createNISTSchemaBase64BinaryMinLength2(getBytes(validValues[0]));

        testValid();
    }

    /**
     * NIST XML base64Binary minLength-2.xsd, validate created content tree with invalid content
     *
     * The test creates the base64Binary restricted SimpleType NISTSchema-base64Binary-minLength-2 element with
     * a valid value, sets its value to
     *         "",
     *         "AA==",
     *         "AAA=",
     *         "eGZhbXBqYn4="
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<byte[]>)(new ObjectFactory()).createNISTSchemaBase64BinaryMinLength2(getBytes(validValues[0]));

        testInvalid();
    }

    /**
     * Validation check of minLength-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minLength_2_4() throws Exception {
        validationCheck("minLength-2-4.xml");
    }
}
