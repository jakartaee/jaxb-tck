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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.totaldigits.totaldigits_3;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * totalDigits3 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the totalDigits-3.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a nonPositiveInteger restricted SimpleType with totalDigits value 9.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/totalDigits/totalDigits3_GetSet.test.xml}.
 */
@Tag("positive")
public class totalDigits3_GetSetCTTest extends GeneratedCodeTestSupport {

    public totalDigits3_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.totaldigits.totaldigits_3", "totalDigits-3.xsd", "totalDigits-3.xsd");
    }

    /**
     * NIST XML nonPositiveInteger totalDigits-3.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls totalDigits-3-1.xml,...,totalDigits-3-5.xml documents which specify
     * the values -2, -209, -62220, -2733613, -385521297 for the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-totalDigits-3
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(nonPositiveInteger), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "totalDigits-3-1.xml", "totalDigits-3-2.xml", "totalDigits-3-3.xml",
            "totalDigits-3-4.xml", "totalDigits-3-5.xml"
        };
        BigInteger[] expectedValues = {new BigInteger("-2"), new BigInteger("-209"), new BigInteger("-62220"), 
                                       new BigInteger("-2733613"), new BigInteger("-385521297")};
        BigInteger[] anExpectedValues = {new BigInteger("-1"), new BigInteger("0"), new BigInteger("-100000000"), 
                                         new BigInteger("-2733613"), new BigInteger("-325024874")};

        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<BigInteger> elemObj = (JAXBElement<BigInteger>)unmarshal(xmlDocNames[i]);
            if (!elemObj.getValue().equals(expectedValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.getValue() != " + expectedValues[i]);
            }
            elemObj.setValue(anExpectedValues[i]);
            if (!elemObj.getValue().equals(anExpectedValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.setValue(" + anExpectedValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anExpectedValues[i]);
            }
        }
    }

    /**
     * NIST XML nonPositiveInteger totalDigits-3.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-totalDigits-3 type
     * with the values -2, -209, -62220, -2733613, -385521297 and expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(nonPositiveInteger) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        BigInteger[] setValues = {new BigInteger("-2"), new BigInteger("-209"), new BigInteger("-62220"), 
                                       new BigInteger("-2733613"), new BigInteger("-385521297")};
        BigInteger[] anSetValues = {new BigInteger("-1"), new BigInteger("0"), new BigInteger("-100000000"), 
                                         new BigInteger("-2733613"), new BigInteger("-325024874")};

        JAXBElement<BigInteger> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerTotalDigits3(setValues[i]);

            if (!elemObj.getValue().equals(setValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<BigInteger>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (!elemObj.getValue().equals(anSetValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<BigInteger>, elemObj.setValue(" + anSetValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anSetValues[i]);
            }
        }
    }

    /**
     * Validation check of totalDigits-3-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_1() throws Exception {
        validationCheck("totalDigits-3-1.xml");
    }

    /**
     * Validation check of totalDigits-3-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_2() throws Exception {
        validationCheck("totalDigits-3-2.xml");
    }

    /**
     * Validation check of totalDigits-3-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_3() throws Exception {
        validationCheck("totalDigits-3-3.xml");
    }

    /**
     * Validation check of totalDigits-3-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_4() throws Exception {
        validationCheck("totalDigits-3-4.xml");
    }

    /**
     * Validation check of totalDigits-3-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_totalDigits_3_5() throws Exception {
        validationCheck("totalDigits-3-5.xml");
    }
}
