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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.pattern.pattern_1;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * pattern1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a pattern-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a nonPositiveInteger restricted SimpleType with pattern value "\-\d{1}".
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/pattern/pattern1_Validate.test.xml}.
 */
@Tag("positive")
public class pattern1_ValidateCTTest extends GeneratedCodeTestSupport {

    public pattern1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.pattern.pattern_1", "pattern-1.xsd", "pattern-1.xsd");
    }



    final BigInteger[] invalidValues = {new BigInteger("-10"), new BigInteger("-100"), new BigInteger("-1000"), 
                                  new BigInteger("0"), new BigInteger("9"), new BigInteger("10"), new BigInteger("1000")};
    final BigInteger[] validValues = {new BigInteger("-1"), new BigInteger("-9")};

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
     * NIST XML nonPositiveInteger pattern-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls pattern-1-1.xml document which specifies
     * valid value -8 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-pattern-1
     * element, sets the values: -1, -9 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "pattern-1-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML nonPositiveInteger pattern-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls pattern-1-1.xml document which specifies
     * valid value -8 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-pattern-1
     * element, sets the values: -10, -100, -1000, 0, 9, 10, 1000 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "pattern-1-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML nonPositiveInteger pattern-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-pattern-1 type,
     * sets the values: -1, -9 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerPattern1(new BigInteger("-5"));

        testValid();
    }

    /**
     * NIST XML nonPositiveInteger pattern-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-pattern-1 type,
     * sets the values: -10, -100, -1000, 0, 9, 10, 1000 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerPattern1(new BigInteger("-5"));

        testInvalid();
    }

    /**
     * Validation check of pattern-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_1_1() throws Exception {
        validationCheck("pattern-1-1.xml");
    }
}
