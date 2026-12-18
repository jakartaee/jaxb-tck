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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.maxexclusive.maxexclusive_5;

import jakarta.xml.bind.*;
import java.math.BigInteger;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxExclusive5 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the maxExclusive-5.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a nonPositiveInteger restricted SimpleType with maxExclusive value 0.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/maxExclusive/maxExclusive5_GetSet.test.xml}.
 */
@Tag("positive")
public class maxExclusive5_GetSetCTTest extends GeneratedCodeTestSupport {

    public maxExclusive5_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.maxexclusive.maxexclusive_5", "maxExclusive-5.xsd", "maxExclusive-5.xsd");
    }

    /**
     * NIST XML nonPositiveInteger maxExclusive-5.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls maxExclusive-5-1.xml,...,maxExclusive-5-5.xml documents which specify
     * the values -99999999999999999999, -82542908187619623561, -4545387295768354986, -2049358255056310531, -1 for
     * the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-maxExclusive-5
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(byte), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "maxExclusive-5-1.xml", "maxExclusive-5-2.xml", "maxExclusive-5-3.xml",
            "maxExclusive-5-4.xml", "maxExclusive-5-5.xml"
        };
        BigInteger[] expectedValues = {new BigInteger("-99999999999999999999"), new BigInteger("-82542908187619623561"), 
                                       new BigInteger("-4545387295768354986"), new BigInteger("-2049358255056310531"), 
                                       new BigInteger("-1")};
        BigInteger[] anExpectedValues = {new BigInteger("-99999999999999999998"), new BigInteger("-11466563564055742842"), 
                                         new BigInteger("-83552316009832472421"), new BigInteger("-912086883376710844"), 
                                         new BigInteger("-1")};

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
     * NIST XML nonPositiveInteger maxExclusive-5.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-maxExclusive-5 type
     * with the values: -99999999999999999999, -82542908187619623561, -4545387295768354986, -2049358255056310531, -1 and
     * expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(byte) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        BigInteger[] setValues = {new BigInteger("-99999999999999999999"), new BigInteger("-82542908187619623561"), 
                                       new BigInteger("-4545387295768354986"), new BigInteger("-2049358255056310531"), 
                                       new BigInteger("-1")};
        BigInteger[] anSetValues = {new BigInteger("-99999999999999999998"), new BigInteger("-11466563564055742842"), 
                                         new BigInteger("-83552316009832472421"), new BigInteger("-912086883376710844"), 
                                         new BigInteger("-1")};

        JAXBElement<BigInteger> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<BigInteger>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerMaxExclusive5(setValues[i]);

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
     * Validation check of maxExclusive-5-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_1() throws Exception {
        validationCheck("maxExclusive-5-1.xml");
    }

    /**
     * Validation check of maxExclusive-5-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_2() throws Exception {
        validationCheck("maxExclusive-5-2.xml");
    }

    /**
     * Validation check of maxExclusive-5-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_3() throws Exception {
        validationCheck("maxExclusive-5-3.xml");
    }

    /**
     * Validation check of maxExclusive-5-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_4() throws Exception {
        validationCheck("maxExclusive-5-4.xml");
    }

    /**
     * Validation check of maxExclusive-5-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxExclusive_5_5() throws Exception {
        validationCheck("maxExclusive-5-5.xml");
    }
}
