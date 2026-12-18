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

package ee.jakarta.tck.xml.bind.schema2java.double_.minexclusive.minexclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive4 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the minExclusive-4.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines a double restricted SimpleType with minExclusive value
 * 3877207345453194E213. Various XML documents specify various values in
 * the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/double/minExclusive/minExclusive-4_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.double_.minexclusive.minexclusive_4", "minExclusive-4.xsd", "minExclusive-4.xsd");
    }


    final double[] validValues = {3877207345453194.0001E214, 7563290780183318.7943E247
                                , Double.MAX_VALUE
                                , Double.POSITIVE_INFINITY};

    final double[] invalidValues = {3877207345453194E213, 0.0, -Double.MAX_VALUE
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
     * NIST XML double minExclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document, sets
     * valid values
     *     3877207345453194.0001E214,
     *     7563290780183318.7943E247,
     *     Double.MAX_VALUE,
     *     Double.POSITIVE_INFINITY,
     *     Double.NaN
     * for the double restricted SimpleType NISTSchema-double-minExclusive-4 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<Double>)unmarshal("minExclusive-4-1.xml");
        testValid();
    }

    /**
     * NIST XML double minExclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document, sets the invalid values
     *     3877207345453194E213,
     *     0.0,
     *     -Double.MAX_VALUE,
     *     Double.NEGATIVE_INFINITY
     * for the double restricted SimpleType NISTSchema-double-minExclusive-4 element
     * and expects validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<Double>)unmarshal("minExclusive-4-1.xml");
        testInvalid();
    }

    /**
     * NIST XML double minExclusive-4.xsd, validate created content tree with valid content
     *
     * The test creates the double restricted SimpleType NISTSchema-double-minExclusive-4 element with
     * a valid value, sets its value to
     *     3877207345453194.0001E214,
     *     7563290780183318.7943E247,
     *     Double.MAX_VALUE,
     *     Double.POSITIVE_INFINITY,
     *     Double.NaN
     * then expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<Double>)(new ObjectFactory()).createNISTSchemaDoubleMinExclusive4(1.0);

        testValid();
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
