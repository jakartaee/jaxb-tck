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

package ee.jakarta.tck.xml.bind.schema2java.negativeinteger.enumeration.enumeration_1;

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
 * The schema defines a negativeInteger restricted SimpleType with enumeration values:
 * -59, -1100366, -27354619498689081, -528658858, -4155613, -998174005610134473, -709647298338194731,
 * -5195709623, -246111632071438, -16605891804330308, -716908467, -7631138542947550895,
 * -3027941073677, -4233598, -7729606, -53236688, -67291024, -716648.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/negativeInteger/enumeration/enumeration1_GetSet.test.xml}.
 */
@Tag("positive")
public class enumeration1_GetSetCTTest extends GeneratedCodeTestSupport {

    public enumeration1_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.negativeinteger.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }

    /**
     * NIST XML negativeInteger enumeration-1.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls enumeration-1-1.xml,...,enumeration-1-5.xml documents which specify
     * the values -1100366, -67291024, -53236688, -709647298338194731, -5195709623 for the negativeInteger
     * restricted SimpleType NISTSchema-negativeInteger-enumeration-1
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(negativeInteger) with valid values, elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "enumeration-1-1.xml", "enumeration-1-2.xml", "enumeration-1-3.xml",
            "enumeration-1-4.xml", "enumeration-1-5.xml"
        };
        BigInteger[] expectedValues = {new BigInteger("-1100366"), new BigInteger("-67291024"), new BigInteger("-53236688"),
                                       new BigInteger("-709647298338194731"), new BigInteger("-5195709623")};
        BigInteger[] anExpectedValues = {new BigInteger("-59"), new BigInteger("-3027941073677"), new BigInteger("-67291024"),
                                         new BigInteger("-998174005610134473"), new BigInteger("-1100366")};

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
     * NIST XML negativeInteger enumeration-1.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of negativeInteger restricted SimpleType NISTSchema-negativeInteger-enumeration-1 type
     * with the values -1100366, -67291024, -53236688, -709647298338194731, -5195709623 and expects that elemObj.getValue()
     * returns specified values, then invokes elemObj.setValue(negativeInteger) with various valid values, elemObj.getValue()
     * should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        BigInteger[] setValues = {new BigInteger("-1100366"), new BigInteger("-67291024"), new BigInteger("-53236688"),
                                  new BigInteger("-709647298338194731"), new BigInteger("-5195709623")};
        BigInteger[] anSetValues = {new BigInteger("-59"), new BigInteger("-3027941073677"), new BigInteger("-67291024"),
                                    new BigInteger("-998174005610134473"), new BigInteger("-1100366")};

        JAXBElement<BigInteger> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNegativeIntegerEnumeration1(setValues[i]);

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
