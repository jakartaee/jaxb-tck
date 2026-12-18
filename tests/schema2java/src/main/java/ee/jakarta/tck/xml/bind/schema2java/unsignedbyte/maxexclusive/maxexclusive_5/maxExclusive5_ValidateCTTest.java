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

package ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.maxexclusive.maxexclusive_5;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxExclusive5 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a maxExclusive-5.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a unsignedByte restricted SimpleType with maxExclusive value 255.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/unsignedByte/maxExclusive/maxExclusive5_Validate.test.xml}.
 */
@Tag("positive")
public class maxExclusive5_ValidateCTTest extends GeneratedCodeTestSupport {

    public maxExclusive5_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.maxexclusive.maxexclusive_5", "maxExclusive-5.xsd", "maxExclusive-5.xsd");
    }



    final short[] validValues = {(short)0, (short)1, (short)200, (short)254};
    final short[] invalidValues = {(short)255, (short)256, (short)300, (short)-1, (short)-254};

    JAXBElement<Short> elemObj;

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
     * NIST XML unsignedByte maxExclusive-5.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls maxExclusive-5-1.xml document which specifies
     * valid value 0 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-maxExclusive-5
     * element, sets the values: 0, 1, 200, 254 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "maxExclusive-5-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML unsignedByte maxExclusive-5.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls maxExclusive-5-1.xml document which specifies
     * valid value 0 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-maxExclusive-5
     * element, sets the values: 255, 256, 300, -1, -254 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "maxExclusive-5-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML unsignedByte maxExclusive-5.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-maxExclusive-5 type,
     * sets the values: 0, 1, 200, 254 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteMaxExclusive5((short)10);

        testValid();
    }

    /**
     * NIST XML unsignedByte maxExclusive-5.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-maxExclusive-5 type,
     * sets the values: 255, 256, 300, -1, -254 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteMaxExclusive5((short)10);

        testInvalid();
    }

    /**
     * Validation check of maxExclusive-5-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_1() throws Exception {
        validationCheck("maxExclusive-5-1.xml");
    }
}
