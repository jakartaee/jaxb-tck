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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.minexclusive.minexclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive4 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a minExclusive-4.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a nonPositiveInteger restricted SimpleType with minExclusive value -990226385260806198.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/minExclusive/minExclusive4_Validate.test.xml}.
 */
@Tag("positive")
public class minExclusive4_ValidateCTTest extends GeneratedCodeTestSupport {

    public minExclusive4_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.minexclusive.minexclusive_4", "minExclusive-4.xsd", "minExclusive-4.xsd");
    }



    final Long[] validValues = {new Long("-990226385260806197"), new Long("-9902263"), 
                                      new Long("-1"), new Long("0")};
    final Long[] invalidValues = {new Long("-990226385260806198"), new Long("-990226385260806199"), 
                                        new Long("1"), new Long("990226385260806197")};

    JAXBElement<Long> elemObj;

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
     * NIST XML nonPositiveInteger minExclusive-4.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value -990226385260806197 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4
     * element, sets the values: -990226385260806197, -9902263, -1, 0 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<Long>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML nonPositiveInteger minExclusive-4.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minExclusive-4-1.xml document which specifies
     * valid value -990226385260806197 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4
     * element, sets the values: -990226385260806198, -990226385260806199999, 1, 990226385260806197 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "minExclusive-4-1.xml";
        elemObj = (JAXBElement<Long>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML nonPositiveInteger minExclusive-4.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4 type,
     * sets the values: -990226385260806197, -9902263, -1, 0  and expects validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {


            elemObj = (JAXBElement<Long>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerMinExclusive4(new Long("-10"));

        testValid();
    }

    /**
     * NIST XML nonPositiveInteger minExclusive-4.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4 type,
     * sets the values: -990226385260806198, -990226385260806199999, 1, 990226385260806197 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Long>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerMinExclusive4(new Long("-10"));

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
