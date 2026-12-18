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

package ee.jakarta.tck.xml.bind.schema2java.byte_.minexclusive.minexclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive4 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a minExclusive-4.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a byte restricted SimpleType with minExclusive value 51.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/byte/minExclusive/minExclusive4_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.byte_.minexclusive.minexclusive_4", "minExclusive-4.xsd", "minExclusive-4.xsd");
    }


    final byte[] validValues = {(byte)52, (byte)70, (byte)127};

    final byte[] invalidValues = {(byte)-128, (byte)51, (byte)0};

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
     * NIST XML byte minExclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value 52 for the byte restricted SimpleType NISTSchema-byte-minExclusive-4
     * element, sets the values: 52, 70, 127 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<Byte>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML byte minExclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value 52 for the byte restricted SimpleType NISTSchema-byte-minExclusive-4
     * element, sets the values: -128, 51, 0 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<Byte>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML byte minExclusive-4.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-minExclusive-4 type,
     * sets the values: 52, 70, 127  and expects validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {


            elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteMinExclusive4((byte)53);

        testValid();
    }

    /**
     * NIST XML byte minExclusive-4.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-minExclusive-4 type,
     * sets the values: -128, 51, 0 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteMinExclusive4((byte)53);

        testInvalid();
    }

    /**
     * Validation check of minExclusive-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_1() throws Exception {
        validationCheck("minExclusive-4-1.xml");
    }
}
