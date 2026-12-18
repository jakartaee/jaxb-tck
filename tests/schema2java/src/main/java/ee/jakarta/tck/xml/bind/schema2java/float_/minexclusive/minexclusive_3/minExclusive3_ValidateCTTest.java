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

package ee.jakarta.tck.xml.bind.schema2java.float_.minexclusive.minexclusive_3;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive3 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the minExclusive-3.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a float restricted SimpleType with minExclusive value
 * 3385806E15. Various XML documents specify various values in
 * the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/float/minExclusive/minExclusive-3_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive3_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive3_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.float_.minexclusive.minexclusive_3", "minExclusive-3.xsd", "minExclusive-3.xsd");
    }


    final float[] validValues = {3385806.0000000000001E16F, 5204608.815243518342E16F
                                , Float.POSITIVE_INFINITY};

    final float[] invalidValues = {3385806E15F, 0.0F, - Float.MAX_VALUE
                                , Float.NEGATIVE_INFINITY, Float.NaN};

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
     * NIST XML float minExclusive-3.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-3-1.xml document, sets
     * valid values 3385806.0000000000001E16, 5204608.815243518342E16, Float.POSITIVE_INFINITY, Float.NaN
     * for the float restricted SimpleType NISTSchema-float-minExclusive-3 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<Float>)unmarshal("minExclusive-3-1.xml");
        testValid();
    }

    /**
     * NIST XML float minExclusive-3.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-3-1.xml document, sets the invalid values
     * 3385806E15, 0.0, - Float.MAX_VALUE, Float.NEGATIVE_INFINITY for the float
     * restricted SimpleType NISTSchema-float-minExclusive-3 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<Float>)unmarshal("minExclusive-3-1.xml");
        testInvalid();
    }

    /**
     * NIST XML float minExclusive-3.xsd, validate created content tree with valid content
     *
     * The test creates the float restricted SimpleType NISTSchema-float-minExclusive-3 element with
     * a valid value, sets its value to 3385806.0000000000001E16, 5204608.815243518342E16,
     * Float.POSITIVE_INFINITY, Float.NaN then expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<Float>)(new ObjectFactory()).createNISTSchemaFloatMinExclusive3(1.0F);

        testValid();
    }

    /**
     * NIST XML float minExclusive-3.xsd, validate created content tree with invalid content
     *
     * The test creates the float restricted SimpleType NISTSchema-float-minExclusive-3 element with
     * a valid value, sets its value to 3385806E15, 0.0, - Float.MAX_VALUE, Float.NEGATIVE_INFINITY
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<Float>)(new ObjectFactory()).createNISTSchemaFloatMinExclusive3(1.0F);

        testInvalid();
    }

    /**
     * Validation check of minExclusive-3-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_3_1() throws Exception {
        validationCheck("minExclusive-3-1.xml");
    }
}
