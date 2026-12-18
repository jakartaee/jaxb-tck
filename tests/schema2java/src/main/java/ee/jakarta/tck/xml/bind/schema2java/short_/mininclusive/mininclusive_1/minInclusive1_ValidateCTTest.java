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

package ee.jakarta.tck.xml.bind.schema2java.short_.mininclusive.mininclusive_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minInclusive1 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a minInclusive-1.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a short restricted SimpleType with minInclusive value -32768.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/short/minInclusive/minInclusive1_Validate.test.xml}.
 */
@Tag("positive")
public class minInclusive1_ValidateCTTest extends GeneratedCodeTestSupport {

    public minInclusive1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.short_.mininclusive.mininclusive_1", "minInclusive-1.xsd", "minInclusive-1.xsd");
    }



    final short[] validValues = {(short)-32768, (short)-10, (short)0, (short)120, (short)32767};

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
     * NIST XML short minInclusive-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minInclusive-1-1.xml document which specifies
     * valid value -32768 for the short restricted SimpleType NISTSchema-short-minInclusive-1
     * element, sets the values: -32768, -10, 0, 120, 32767 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "minInclusive-1-1.xml";
        elemObj = (JAXBElement<Short>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML short minInclusive-1.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of short restricted SimpleType NISTSchema-short-minInclusive-1 type,
     * sets the values: -32768, -10, 0, 120, 32767 and expects the validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {

            elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaShortMinInclusive1((short)0);

        testValid();
    }

    /**
     * Validation check of minInclusive-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_1() throws Exception {
        validationCheck("minInclusive-1-1.xml");
    }
}
