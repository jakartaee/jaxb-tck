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

package ee.jakarta.tck.xml.bind.schema2java.byte_.maxexclusive.maxexclusive_5;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxExclusive5 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the maxExclusive-5.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a byte restricted SimpleType with maxExclusive value 127.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/byte/maxExclusive/maxExclusive5_GetSet.test.xml}.
 */
@Tag("positive")
public class maxExclusive5_GetSetCTTest extends GeneratedCodeTestSupport {

    public maxExclusive5_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.byte_.maxexclusive.maxexclusive_5", "maxExclusive-5.xsd", "maxExclusive-5.xsd");
    }

    /**
     * NIST XML byte maxExclusive-5.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls maxExclusive-5-1.xml,...,maxExclusive-5-5.xml documents which specify
     * the values -128, -55, 71, 0, 126 for the byte restricted SimpleType NISTSchema-byte-maxExclusive-5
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
        byte[] expectedValues = {(byte)-128, (byte)-55, (byte)71, (byte)0, (byte)126};
        byte[] anExpectedValues = {(byte)-127, (byte)-54, (byte)72, (byte)1, (byte)125};

        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<Byte> elemObj = (JAXBElement<Byte>)unmarshal(xmlDocNames[i]);
            if (elemObj.getValue() != expectedValues[i]){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.getValue() != " + expectedValues[i]);
            }
            elemObj.setValue(anExpectedValues[i]);
            if (elemObj.getValue() != anExpectedValues[i]){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.setValue(" + anExpectedValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anExpectedValues[i]);
            }
        }
    }

    /**
     * NIST XML byte maxExclusive-5.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of byte restricted SimpleType NISTSchema-byte-maxExclusive-5 type
     * with the values -128, -55, 71, 0, 126 and expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(byte) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        byte[] setValues = {(byte)-128, (byte)-55, (byte)71, (byte)0, (byte)126};
        byte[] anSetValues = {(byte)-127, (byte)-54, (byte)72, (byte)1, (byte)125};
        JAXBElement<Byte> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Byte>)(new ObjectFactory()).createNISTSchemaByteMaxExclusive5(setValues[i]);

            if (elemObj.getValue() != setValues[i]){
                throw new AssertionFailedError("dynamically created JAXBElement<Byte>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (elemObj.getValue() != anSetValues[i]){
                throw new AssertionFailedError("dynamically created JAXBElement<Byte>, elemObj.setValue(" + anSetValues[i] + 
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
