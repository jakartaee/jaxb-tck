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

package ee.jakarta.tck.xml.bind.schema2java.short_.enumeration.enumeration_1;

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
 * The schema defines a short restricted SimpleType with enumeration values:
 * 6154, -63, -74, 474, 75, -7, -4, 8, 604, 2, -69, 613, -77, 689, -262, 77, -6262, -54, -4, -37.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/short/enumeration/enumeration1_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration1_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.short_.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }



    final short[] validValues = {(short)6154, (short)-63, (short)-74, (short)474, (short)75, (short)-7, 
                                 (short)-4, (short)8, (short)604, (short)2, (short)-69, (short)613, (short)-77,
                                 (short)689, (short)-262, (short)77, (short)-6262, (short)-54, (short)-37};
    final short[] invalidValues = {(short)32767, (short)-32768, (short)0, (short)-75, (short)-222, (short)222};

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
     * NIST XML short enumeration-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -69 for the short restricted SimpleType NISTSchema-short-enumeration-1
     * element, sets the values: 6154, -63, -74, 474, 75, -7, -4, 8, 604, 2, -69, 613, -77, 689, -262, 77, -6262, -54, -4, -37
     * and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML short enumeration-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-1-1.xml document which specifies
     * valid value -69 for the short restricted SimpleType NISTSchema-short-enumeration-1
     * element, sets the values: 32767, -32768, 0, -75, -222, 222 and expects validation to fail.
     *
     * <p>Legacy test case: Validate002
     */
    @Test
    public void Validate002() throws Exception {
        String xmlDocName = "enumeration-1-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testInvalid();
    }

    /**
     * NIST XML short enumeration-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of short restricted SimpleType NISTSchema-short-enumeration-1 type,
     * sets the values: 6154, -63, -74, 474, 75, -7, -4, 8, 604, 2, -69, 613, -77, 689, -262, 77, -6262, -54, -4, -37
     * and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaShortEnumeration1((short)-69);

        testValid();
    }

    /**
     * NIST XML short enumeration-1.xsd validate dynamically created then illegally changed content tree
     *
     * The test creates an instance of short restricted SimpleType NISTSchema-short-enumeration-1 type,
     * sets the values: 32767, -32768, 0, -75, -222, 222 and expects validation to fail.
     *
     * <p>Legacy test case: Validate004
     */
    @Test
    public void Validate004() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaShortEnumeration1((short)-69);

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
