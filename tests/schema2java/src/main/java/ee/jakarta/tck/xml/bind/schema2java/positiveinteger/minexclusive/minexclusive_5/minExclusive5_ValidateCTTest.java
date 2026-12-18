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

package ee.jakarta.tck.xml.bind.schema2java.positiveinteger.minexclusive.minexclusive_5;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive5 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a minExclusive-5.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a positiveInteger restricted SimpleType with minExclusive value 99999999999999999998.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/positiveInteger/minExclusive/minExclusive5_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive5_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive5_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.positiveinteger.minexclusive.minexclusive_5", "minExclusive-5.xsd", "minExclusive-5.xsd");
    }



    final BigInteger[] validValues = {new BigInteger("99999999999999999999"), new BigInteger("999999999999999999980")};
    final BigInteger[] invalidValues = {new BigInteger("99999999999999999998"), new BigInteger("99999999999999999997"), 
                                        new BigInteger("2222222222222"), new BigInteger("1"), new BigInteger("0"), 
                                        new BigInteger("-99999999999999999999")};

    JAXBElement<BigInteger> elemObj;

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
     * NIST XML positiveInteger minExclusive-5.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-5-1.xml document which specifies
     * valid value 99999999999999999999 for the positiveInteger restricted SimpleType NISTSchema-positiveInteger-minExclusive-5
     * element, sets the values: 99999999999999999999, 999999999999999999980 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "minExclusive-5-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML positiveInteger minExclusive-5.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-5-1.xml document which specifies
     * valid value 99999999999999999999 for the positiveInteger restricted SimpleType NISTSchema-positiveInteger-minExclusive-5
     * element, sets the values: 99999999999999999998, 99999999999999999997, 2222222222222, -99999999999999999999, 1, 0
     * and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "minExclusive-5-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML positiveInteger minExclusive-5.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of positiveInteger restricted SimpleType NISTSchema-positiveInteger-minExclusive-5 type,
     * sets the values: 99999999999999999999, 999999999999999999980 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaPositiveIntegerMinExclusive5(new BigInteger("99999999999999999999"));

        testValid();
    }

    /**
     * NIST XML positiveInteger minExclusive-5.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of positiveInteger restricted SimpleType NISTSchema-positiveInteger-minExclusive-5 type,
     * sets the values: 99999999999999999998, 99999999999999999997, 2222222222222, -99999999999999999999, 1, 0 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaPositiveIntegerMinExclusive5(new BigInteger("99999999999999999999"));

        testInvalid();
    }

    /**
     * Validation check of minExclusive-5-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_5_1() throws Exception {
        validationCheck("minExclusive-5-1.xml");
    }
}
