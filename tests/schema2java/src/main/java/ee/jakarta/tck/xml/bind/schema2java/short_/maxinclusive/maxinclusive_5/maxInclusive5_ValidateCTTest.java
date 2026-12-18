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

package ee.jakarta.tck.xml.bind.schema2java.short_.maxinclusive.maxinclusive_5;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxInclusive5 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a maxInclusive-5.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a short restricted SimpleType with maxInclusive value 32767.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/short/maxInclusive/maxInclusive5_Validate.test.xml}.
 */
@Tag("positive")
public class maxInclusive5_ValidateCTTest extends GeneratedCodeTestSupport {

    public maxInclusive5_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.short_.maxinclusive.maxinclusive_5", "maxInclusive-5.xsd", "maxInclusive-5.xsd");
    }



    final short[] validValues = {(short)-32768, (short)-70, (short)0, (short)70, (short)32767};

    JAXBElement<Short> elemObj;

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
     * NIST XML short maxInclusive-5.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls maxInclusive-5-1.xml document which specifies
     * valid value -32768 for the short restricted SimpleType NISTSchema-short-maxInclusive-5
     * element, sets the values: -32768, -70, 0, 70, 32767 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "maxInclusive-5-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML short maxInclusive-5.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of short restricted SimpleType NISTSchema-short-maxInclusive-5 type,
     * sets the values: -32768, -70, 0, 70, 32767 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaShortMaxInclusive5((short)0);

        testValid();
    }

    /**
     * Validation check of maxInclusive-5-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_5_1() throws Exception {
        validationCheck("maxInclusive-5-1.xml");
    }
}
