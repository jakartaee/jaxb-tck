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

package ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.totaldigits.totaldigits_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * totalDigits1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a totalDigits-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a unsignedByte restricted SimpleType with totalDigits value 1.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/unsignedByte/totalDigits/totalDigits1_Validate.test.xml}.
 */
@Tag("positive")
public class totalDigits1_ValidateCTTest extends GeneratedCodeTestSupport {

    public totalDigits1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.totaldigits.totaldigits_1", "totalDigits-1.xsd", "totalDigits-1.xsd");
    }



    final short[] validValues = {(short)9, (short)0, (short)5};
    final short[] invalidValues = {(short)-400, (short)-1, (short)10, (short)11, 
                                   (short)255, (short)256, (short)400};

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
     * NIST XML unsignedByte totalDigits-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls totalDigits-1-1.xml document which specifies
     * valid value 9 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-1
     * element, sets the values: 9, 0, 5 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "totalDigits-1-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML unsignedByte totalDigits-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls totalDigits-1-1.xml document which specifies
     * valid value 9 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-1
     * element, sets the values: -400, -1, 10, 11, 255, 256, 400 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "totalDigits-1-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML unsignedByte totalDigits-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-1 type,
     * sets the values: 9, 0, 5 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteTotalDigits1((short)5);

        testValid();
    }

    /**
     * NIST XML unsignedByte totalDigits-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-1 type,
     * sets the values: -400, -1, 10, 11, 255, 256, 400 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteTotalDigits1((short)5);

        testInvalid();
    }

    /**
     * Validation check of totalDigits-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_1_1() throws Exception {
        validationCheck("totalDigits-1-1.xml");
    }
}
