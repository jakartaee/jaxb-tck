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

package ee.jakarta.tck.xml.bind.schema2java.byte_.totaldigits.totaldigits_3;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * totalDigits3 Validate Tree Content tests
 *
 * The tests for checking the on-demand validator of trees got by unmarshalling
 * of a totalDigits-3.xsd based XML document and created dynamically via ObjectFactory.
 * The schema defines a byte restricted SimpleType with totalDigits value 3.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/byte/totalDigits/totalDigits3_Validate.test.xml}.
 */
@Tag("positive")
public class totalDigits3_ValidateCTTest extends GeneratedCodeTestSupport {

    public totalDigits3_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.byte_.totaldigits.totaldigits_3", "totalDigits-3.xsd", "totalDigits-3.xsd");
    }



    final byte[] validValues = {(byte)-128, (byte)-10, (byte)0, (byte)10, (byte)127};

    JAXBElement<Byte> elemObj;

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
     * NIST XML byte totalDigits-3.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls totalDigits-3-1.xml document which specifies
     * valid value 4 for the byte restricted SimpleType NISTSchema-byte-totalDigits-3
     * element, sets the values: -128, -10, 0, 10, 127 and expects validation to pass.
     *
     * <p>Legacy test case: Validate001
     */
    @Test
    public void Validate001() throws Exception {
        String xmlDocName = "totalDigits-3-1.xml";
        elemObj = (JAXBElement<Byte>)unmarshal(xmlDocName);
        testValid();
    }

    /**
     * NIST XML byte totalDigits-3.xsd validate dynamically created then legally changed content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-totalDigits-3 type,
     * sets the values: -128, -10, 0, 10, 127 and expects validation to pass.
     *
     * <p>Legacy test case: Validate003
     */
    @Test
    public void Validate003() throws Exception {


            elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteTotalDigits3((byte)-10);

        testValid();
    }

    /**
     * Validation check of totalDigits-3-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_1() throws Exception {
        validationCheck("totalDigits-3-1.xml");
    }
}
