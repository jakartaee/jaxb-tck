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

package ee.jakarta.tck.xml.bind.schema2java.positiveinteger.enumeration.enumeration_1;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a enumeration-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a positiveInteger restricted SimpleType with enumeration values:
 * 550215893734272, 846254534438580785, 43876110718277, 7792480394466, 9936, 5547, 4305434507488021,
 * 652408347111, 68527470033184856301, 421066425355950, 6991035, 9793440067111577, 865014204294391.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/positiveInteger/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.positiveinteger.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final BigInteger[] validValues = {new BigInteger("550215893734272"), new BigInteger("846254534438580785"), new BigInteger("43876110718277"),
                                      new BigInteger("7792480394466"), new BigInteger("9936"), new BigInteger("5547"),
                                      new BigInteger("4305434507488021"), new BigInteger("652408347111"), new BigInteger("68527470033184856301"),
                                      new BigInteger("421066425355950"), new BigInteger("6991035"), new BigInteger("9793440067111577"),
                                      new BigInteger("865014204294391")};
    final BigInteger[] invalidValues = {new BigInteger("0"), new BigInteger("1"), new BigInteger("-1"), 
                                        new BigInteger("-9936"), new BigInteger("6991036")};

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
     * NIST XML positiveInteger enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value 9936 for the positiveInteger restricted SimpleType NISTSchema-positiveInteger-enumeration-1
     * element, sets all values specified in enumeration-1.xsd and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML positiveInteger enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value 9936 for the positiveInteger restricted SimpleType NISTSchema-positiveInteger-enumeration-1
     * element, sets the values: 0, 1, -1, -9936, 6991036 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML positiveInteger enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of positiveInteger restricted SimpleType NISTSchema-positiveInteger-enumeration-1 type,
     * sets all values specified in enumeration-1.xsd and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaPositiveIntegerEnumeration1(new BigInteger("7792480394466"));

        testValid();
    }

    /**
     * NIST XML positiveInteger enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of positiveInteger restricted SimpleType NISTSchema-positiveInteger-enumeration-1 type,
     * sets the values: 0, 1, -1, -9936, 6991036 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaPositiveIntegerEnumeration1(new BigInteger("7792480394466"));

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
