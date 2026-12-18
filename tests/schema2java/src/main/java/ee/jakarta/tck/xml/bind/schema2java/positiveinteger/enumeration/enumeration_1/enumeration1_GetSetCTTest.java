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

package ee.jakarta.tck.xml.bind.schema2java.positiveinteger.enumeration.enumeration_1;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration1 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the enumeration-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a positiveInteger restricted SimpleType with enumeration values:
 * 550215893734272, 846254534438580785, 43876110718277, 7792480394466, 9936, 5547, 4305434507488021,
 * 652408347111, 68527470033184856301, 421066425355950, 6991035, 9793440067111577, 865014204294391.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/positiveInteger/enumeration/enumeration1_GetSet.test.xml}.
 */
@Tag("positive")
public class enumeration1_GetSetCTTest extends GeneratedCodeTestSupport {

    public enumeration1_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.positiveinteger.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }

    /**
     * NIST XML positiveInteger enumeration-1.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls enumeration-1-1.xml,...,enumeration-1-5.xml documents which specify
     * the values 9936, 4305434507488021, 43876110718277, 43876110718277, 5547 for the positiveInteger
     * restricted SimpleType NISTSchema-positiveInteger-enumeration-1
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(positiveInteger) with valid values, elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "enumeration-1-1.xml", "enumeration-1-2.xml", "enumeration-1-3.xml",
            "enumeration-1-4.xml", "enumeration-1-5.xml"
        };
        BigInteger[] expectedValues = {new BigInteger("9936"), new BigInteger("4305434507488021"), new BigInteger("43876110718277"),
                                       new BigInteger("43876110718277"), new BigInteger("5547")};
        BigInteger[] anExpectedValues = {new BigInteger("550215893734272"), new BigInteger("5547"), new BigInteger("43876110718277"),
                                         new BigInteger("865014204294391"), new BigInteger("43876110718277")};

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
     * NIST XML positiveInteger enumeration-1.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of positiveInteger restricted SimpleType NISTSchema-positiveInteger-enumeration-1 type
     * with the values 9936, 4305434507488021, 43876110718277, 43876110718277, 5547 and expects that elemObj.getValue()
     * returns specified values, then invokes elemObj.setValue(positiveInteger) with various valid values, elemObj.getValue()
     * should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        BigInteger[] setValues = {new BigInteger("9936"), new BigInteger("4305434507488021"), new BigInteger("43876110718277"),
                                       new BigInteger("43876110718277"), new BigInteger("5547")};
        BigInteger[] anSetValues = {new BigInteger("550215893734272"), new BigInteger("5547"), new BigInteger("43876110718277"),
                                         new BigInteger("865014204294391"), new BigInteger("43876110718277")};

        JAXBElement<BigInteger> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaPositiveIntegerEnumeration1(setValues[i]);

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
     * Validation check of enumeration-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_1() throws Exception {
        validationCheck("enumeration-1-1.xml");
    }

    /**
     * Validation check of enumeration-1-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_2() throws Exception {
        validationCheck("enumeration-1-2.xml");
    }

    /**
     * Validation check of enumeration-1-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_3() throws Exception {
        validationCheck("enumeration-1-3.xml");
    }

    /**
     * Validation check of enumeration-1-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_4() throws Exception {
        validationCheck("enumeration-1-4.xml");
    }

    /**
     * Validation check of enumeration-1-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_5() throws Exception {
        validationCheck("enumeration-1-5.xml");
    }
}
