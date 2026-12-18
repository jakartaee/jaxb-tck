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

package ee.jakarta.tck.xml.bind.schema2java.double_.mininclusive.mininclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minInclusive4 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the minInclusive-4.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a double restricted SimpleType with minInclusive value of
 * 2184496617705160E-251.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/double/minInclusive/minInclusive-4_Validate.test.xml}.
 */
@Tag("positive")
public class minInclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public minInclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.double_.mininclusive.mininclusive_4", "minInclusive-4.xsd", "minInclusive-4.xsd");
    }


    final double[] validValues = {2184496617705160E-251, 4628387998593314E-117, Double.MAX_VALUE
                                , Double.POSITIVE_INFINITY};

    final double[] invalidValues = {0.0, Double.MIN_VALUE, -Double.MAX_VALUE
                                   , Double.NEGATIVE_INFINITY, Double.NaN};

    JAXBElement<Double> elemObj;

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
     * NIST XML double minInclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minInclusive-4-1.xml document, sets
     * valid values
     *     2184496617705160E-251,
     *     4628387998593314E-117,
     *     Double.MAX_VALUE,
     *     Double.POSITIVE_INFINITY,
     *     Double.NaN
     * for the double restricted SimpleType NISTSchema-double-minInclusive-4 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<Double>)unmarshal("minInclusive-4-1.xml");
        testValid();
    }

    /**
     * NIST XML double minInclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minInclusive-4-1.xml document, sets the invalid values
     *     0.0,
     *     Double.MIN_VALUE,
     *     -Double.MAX_VALUE,
     *     Double.NEGATIVE_INFINITY
     * for the double restricted SimpleType NISTSchema-double-minInclusive-4 element
     * and expects validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<Double>)unmarshal("minInclusive-4-1.xml");
        testInvalid();
    }

    /**
     * NIST XML double minInclusive-4.xsd, validate created content tree with valid content
     *
     * The test creates the double restricted SimpleType NISTSchema-double-minInclusive-4 element with
     * a valid value, sets its value to
     *     2184496617705160E-251,
     *     4628387998593314E-117,
     *     Double.MAX_VALUE,
     *     Double.POSITIVE_INFINITY,
     *     Double.NaN
     * then expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<Double>)(new ObjectFactory()).createNISTSchemaDoubleMinInclusive4(validValues[0]);

        testValid();
    }

    /**
     * NIST XML double minInclusive-4.xsd, validate created content tree with invalid content
     *
     * The test creates the double restricted SimpleType NISTSchema-double-minInclusive-4 element with
     * a valid value, sets its value to
     *     0.0,
     *     Double.MIN_VALUE,
     *     -Double.MAX_VALUE,
     *     Double.NEGATIVE_INFINITY
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<Double>)(new ObjectFactory()).createNISTSchemaDoubleMinInclusive4(validValues[0]);

        testInvalid();
    }

    /**
     * Validation check of minInclusive-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_4_1() throws Exception {
        validationCheck("minInclusive-4-1.xml");
    }
}
