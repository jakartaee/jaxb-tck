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

package ee.jakarta.tck.xml.bind.schema2java.byte_.enumeration.enumeration_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a enumeration-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a byte restricted SimpleType with enumeration values:
 * 86, -128, 4, 127, -8, -33, -7, 86, 7, 7, -7, -19.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/byte/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.byte_.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final byte[] validValues = {(byte)86, (byte)-128, (byte)4, (byte)127, (byte)-8, (byte)-33, 
                                 (byte)-7, (byte)86, (byte)7, (byte)7, (byte)-7, (byte)-19};
    final byte[] invalidValues = {(byte)-127, (byte)-86, (byte)85, (byte)87, (byte)5, (byte)-6, 
                                  (byte)0, (byte)19, (byte)-20, (byte)126};

    JAXBElement<Byte> elemObj;

    void testInvalid() {
        for (int i = 0; i < invalidValues.length; ++i){

                elemObj.setValue(invalidValues[i]);
                boolean valid = isValid(elemObj);
                if (valid) {
                    throw new AssertionFailedError("" + invalidValues[i] + " is unexpectedly valid");
                }

        }
    }

    void testValid() {
        for (int i = 0; i < validValues.length; ++i){
            elemObj.setValue(validValues[i]);
            boolean valid = isValid(elemObj);
            if (!valid){
                throw new AssertionFailedError("" + validValues[i] + " is unexpectedly invalid");
            }
        }
    }

    /**
     * NIST XML byte enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -33 for the byte restricted SimpleType NISTSchema-byte-enumeration-1
     * element, sets the values: 86, -128, 4, 127, -8, -33, -7, 86, 7, 7, -7, -19 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Byte>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML byte enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -33 for the byte restricted SimpleType NISTSchema-byte-enumeration-1
     * element, sets the values: -127, -86, 85, 87, 5, -6, 0, 19, -20, 126 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Byte>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML byte enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-enumeration-1 type,
     * sets the values: 86, -128, 4, 127, -8, -33, -7, 86, 7, 7, -7, -19 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteEnumeration1((byte)-33);

        testValid();
    }

    /**
     * NIST XML byte enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-enumeration-1 type,
     * sets the values: -127, -86, 85, 87, 5, -6, 0, 19, -20, 126 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteEnumeration1((byte)-33);

        testInvalid();
    }

    /**
     * Validation check of enumeration-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_1() throws Exception {
        validationCheck("enumeration-1-1.xml");
    }
}
