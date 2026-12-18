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

package ee.jakarta.tck.xml.bind.schema2java.negativeinteger.enumeration.enumeration_1;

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
 * The schema defines a negativeInteger restricted SimpleType with enumeration values:
 * -59, -1100366, -27354619498689081, -528658858, -4155613, -998174005610134473, -709647298338194731,
 * -5195709623, -246111632071438, -16605891804330308, -716908467, -7631138542947550895,
 * -3027941073677, -4233598, -7729606, -53236688, -67291024, -716648.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/negativeInteger/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.negativeinteger.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final BigInteger[] validValues = {new BigInteger("-59"), new BigInteger("-1100366"), new BigInteger("-27354619498689081"),
                                      new BigInteger("-528658858"), new BigInteger("-4155613"), new BigInteger("-998174005610134473"),
                                      new BigInteger("-709647298338194731"), new BigInteger("-5195709623"), new BigInteger("-246111632071438"),
                                      new BigInteger("-16605891804330308"), new BigInteger("-716908467"), new BigInteger("-7631138542947550895"),
                                      new BigInteger("-3027941073677"), new BigInteger("-4233598"), new BigInteger("-7729606"),
                                      new BigInteger("-53236688"), new BigInteger("-67291024"), new BigInteger("-716648")};
    final BigInteger[] invalidValues = {new BigInteger("0"), new BigInteger("-1"), new BigInteger("-60"), 
                                        new BigInteger("-10000"), new BigInteger("1100366"), new BigInteger("-716908468")};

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
     * NIST XML negativeInteger enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -1100366 for the negativeInteger restricted SimpleType NISTSchema-negativeInteger-enumeration-1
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
     * NIST XML negativeInteger enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -1100366 for the negativeInteger restricted SimpleType NISTSchema-negativeInteger-enumeration-1
     * element, sets the values: 0, -1, -60, -10000, 1100366, -716908468 and expects validation to fail.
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
     * NIST XML negativeInteger enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of negativeInteger restricted SimpleType NISTSchema-negativeInteger-enumeration-1 type,
     * sets all values specified in enumeration-1.xsd and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNegativeIntegerEnumeration1(new BigInteger("-59"));

        testValid();
    }

    /**
     * NIST XML negativeInteger enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of negativeInteger restricted SimpleType NISTSchema-negativeInteger-enumeration-1 type,
     * sets the values: 0, -1, -60, -10000, 1100366, -716908468 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNegativeIntegerEnumeration1(new BigInteger("-59"));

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
