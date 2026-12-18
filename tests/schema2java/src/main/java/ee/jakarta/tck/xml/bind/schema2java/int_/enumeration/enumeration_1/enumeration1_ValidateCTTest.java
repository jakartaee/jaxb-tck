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

package ee.jakarta.tck.xml.bind.schema2java.int_.enumeration.enumeration_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a enumeration-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a int restricted SimpleType with enumeration values:
 * 9129683, -20676679, 981445, -427396, 96552477, -671392302, 50712232, -941186, 13, -83484226.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/int/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.int_.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final int[] validValues = {9129683, -20676679, 981445, -427396, 96552477,
                               -671392302, 50712232, -941186, 13, -83484226};
    final int[] invalidValues = {2147483647, -2147483648, 0, -222, 222, 14};

    JAXBElement<Integer> elemObj;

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
     * NIST XML int enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -671392302 for the int restricted SimpleType NISTSchema-int-enumeration-1
     * element, sets the values: 9129683, -20676679, 981445, -427396, 96552477, -671392302, 50712232, -941186, 13, -83484226
     * and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Integer>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML int enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -671392302 for the int restricted SimpleType NISTSchema-int-enumeration-1
     * element, sets the values: 2147483647, -2147483648, 0, -222, 222, 14 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Integer>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML int enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of int restricted SimpleType NISTSchema-int-enumeration-1 type,
     * sets the values: 9129683, -20676679, 981445, -427396, 96552477, -671392302, 50712232, -941186, 13, -83484226
     * and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Integer>)(new ObjectFactory()).createNISTSchemaIntEnumeration1(13);

        testValid();
    }

    /**
     * NIST XML int enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of int restricted SimpleType NISTSchema-int-enumeration-1 type,
     * sets the values: 2147483647, -2147483648, 0, -222, 222, 14 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Integer>)(new ObjectFactory()).createNISTSchemaIntEnumeration1(13);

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
