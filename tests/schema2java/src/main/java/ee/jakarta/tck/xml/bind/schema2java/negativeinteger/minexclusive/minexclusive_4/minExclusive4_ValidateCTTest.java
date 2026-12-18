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

package ee.jakarta.tck.xml.bind.schema2java.negativeinteger.minexclusive.minexclusive_4;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive4 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a minExclusive-4.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a negativeInteger restricted SimpleType with minExclusive value -88651049463528008854.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/negativeInteger/minExclusive/minExclusive4_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.negativeinteger.minexclusive.minexclusive_4", "minExclusive-4.xsd", "minExclusive-4.xsd");
    }



    final BigInteger[] validValues = {new BigInteger("-88651049463528008853"), new BigInteger("-8865104946352800885"), 
                                      new BigInteger("-1")};
    final BigInteger[] invalidValues = {new BigInteger("-886510494635280088530"), new BigInteger("-88651049463528008854"), 
                                        new BigInteger("0"), new BigInteger("88651049463528008854")};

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
     * NIST XML negativeInteger minExclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value -88651049463528008853 for the negativeInteger restricted SimpleType NISTSchema-negativeInteger-minExclusive-4
     * element, sets the values: -88651049463528008853, -8865104946352800885, -1 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML negativeInteger minExclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value -88651049463528008853 for the negativeInteger restricted SimpleType NISTSchema-negativeInteger-minExclusive-4
     * element, sets the values: -886510494635280088530, -88651049463528008854, 0, 88651049463528008854 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML negativeInteger minExclusive-4.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of negativeInteger restricted SimpleType NISTSchema-negativeInteger-minExclusive-4 type,
     * sets the values: -88651049463528008853, -8865104946352800885, -1  and expects validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {


            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNegativeIntegerMinExclusive4(new BigInteger("-10"));

        testValid();
    }

    /**
     * NIST XML negativeInteger minExclusive-4.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of negativeInteger restricted SimpleType NISTSchema-negativeInteger-minExclusive-4 type,
     * sets the values: -886510494635280088530, -88651049463528008854, 0, 88651049463528008854 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNegativeIntegerMinExclusive4(new BigInteger("-10"));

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
