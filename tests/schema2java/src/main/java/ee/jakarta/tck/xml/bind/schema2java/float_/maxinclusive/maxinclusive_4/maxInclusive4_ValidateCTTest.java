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

package ee.jakarta.tck.xml.bind.schema2java.float_.maxinclusive.maxinclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxInclusive4 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the maxInclusive-4.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a float restricted SimpleType with maxInclusive value
 * 13663412E67 that corresponds to INF value of the basic value space of type
 * float. Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/float/maxInclusive/maxInclusive-4_Validate.test.xml}.
 */
@Tag("positive")
public class maxInclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public maxInclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.float_.maxinclusive.maxinclusive_4", "maxInclusive-4.xsd", "maxInclusive-4.xsd");
    }


    final float[] validValues = {0.0F, 4.391583E-7F, Float.POSITIVE_INFINITY};

    final float[] invalidValues = {Float.NaN};

    JAXBElement<Float> elemObj;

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
     * NIST XML float maxInclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls maxInclusive-4-1.xml document, sets
     * valid values 0.0, 4.391583E-7, Float.POSITIVE_INFINITY for the float restricted
     * SimpleType NISTSchema-float-maxInclusive-4 element and expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<Float>)unmarshal("maxInclusive-4-1.xml");
        testValid();
    }

    /**
     * NIST XML float maxInclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls maxInclusive-4-1.xml document, sets the value Float.NaN for the float
     * restricted SimpleType NISTSchema-float-maxInclusive-4 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<Float>)unmarshal("maxInclusive-4-1.xml");
        testInvalid();
    }

    /**
     * NIST XML float maxInclusive-4.xsd, validate created content tree with valid content
     *
     * The test creates the float restricted SimpleType NISTSchema-float-maxInclusive-4 element with a
     * valid value, sets its value to 0.0, 4.391583E-7, Float.POSITIVE_INFINITY then
     * expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<Float>)(new ObjectFactory()).createNISTSchemaFloatMaxInclusive4(validValues[0]);

        testValid();
    }

    /**
     * NIST XML float maxInclusive-4.xsd, validate created content tree with invalid content
     *
     * The test creates the float restricted SimpleType NISTSchema-float-maxInclusive-4 element with a
     * valid value, sets its value to Float.NaN then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<Float>)(new ObjectFactory()).createNISTSchemaFloatMaxInclusive4(validValues[0]);

        testInvalid();
    }

    /**
     * Validation check of maxInclusive-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_1() throws Exception {
        validationCheck("maxInclusive-4-1.xml");
    }
}
