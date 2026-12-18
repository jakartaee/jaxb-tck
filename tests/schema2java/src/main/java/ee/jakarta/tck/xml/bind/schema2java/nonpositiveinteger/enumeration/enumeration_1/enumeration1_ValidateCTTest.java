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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.enumeration.enumeration_1;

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
 * The schema defines a nonPositiveInteger restricted SimpleType with enumeration values:
 * -17416230241, -8643589967190224987, -676843, -497359738618, -45554400334776878, -8782453402663260577,
 * -1874884102, -941995830152, -72, -117573, -1437611345877, -51399307227677, -821329, -716997651572763294,
 * -39713096218389, -8095, -905538, -69233349799300.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final BigInteger[] validValues = {new BigInteger("-17416230241"), new BigInteger("-8643589967190224987"), new BigInteger("-676843"),
                                      new BigInteger("-497359738618"), new BigInteger("-45554400334776878"), new BigInteger("-8782453402663260577"),
                                      new BigInteger("-1874884102"), new BigInteger("-941995830152"), new BigInteger("-72"),
                                      new BigInteger("-117573"), new BigInteger("-1437611345877"), new BigInteger("-51399307227677"),
                                      new BigInteger("-821329"), new BigInteger("-716997651572763294"), new BigInteger("-39713096218389"),
                                      new BigInteger("-8095"), new BigInteger("-905538"), new BigInteger("-69233349799300")};
    final BigInteger[] invalidValues = {new BigInteger("0"), new BigInteger("-1"), new BigInteger("-71"), 
                                        new BigInteger("-10000"), new BigInteger("51399307227677"), new BigInteger("-51399307227678")};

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
     * NIST XML nonPositiveInteger enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -905538 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-enumeration-1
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
     * NIST XML nonPositiveInteger enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -905538 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-enumeration-1
     * element, sets the values: 0, -1, -71, -10000, 51399307227677, -51399307227678 and expects validation to fail.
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
     * NIST XML nonPositiveInteger enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-enumeration-1 type,
     * sets all values specified in enumeration-1.xsd and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerEnumeration1(new BigInteger("-72"));

        testValid();
    }

    /**
     * NIST XML nonPositiveInteger enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-enumeration-1 type,
     * sets the values: 0, -1, -71, -10000, 51399307227677, -51399307227678 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerEnumeration1(new BigInteger("-72"));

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
