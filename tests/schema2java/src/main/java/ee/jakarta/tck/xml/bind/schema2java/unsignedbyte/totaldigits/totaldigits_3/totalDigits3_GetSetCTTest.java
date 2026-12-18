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

package ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.totaldigits.totaldigits_3;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * totalDigits3 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the totalDigits-3.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a unsignedByte restricted SimpleType with totalDigits value 3.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/unsignedByte/totalDigits/totalDigits3_GetSet.test.xml}.
 */
@Tag("positive")
public class totalDigits3_GetSetCTTest extends GeneratedCodeTestSupport {

    public totalDigits3_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.totaldigits.totaldigits_3", "totalDigits-3.xsd", "totalDigits-3.xsd");
    }

    /**
     * NIST XML unsignedByte totalDigits-3.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls totalDigits-3-1.xml,...,totalDigits-3-5.xml documents which specify
     * the values 1, 88, 151, 4, 72 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-3
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(short), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "totalDigits-3-1.xml", "totalDigits-3-2.xml", "totalDigits-3-3.xml",
            "totalDigits-3-4.xml", "totalDigits-3-5.xml"
        };
        short[] expectedValues = {(short)1, (short)88, (short)151, (short)4, (short)72};
        short[] anExpectedValues = {(short)0, (short)255, (short)151, (short)5, (short)71};

        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<Short> elemObj = (JAXBElement<Short>)unmarshal(xmlDocNames[i]);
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
     * NIST XML unsignedByte totalDigits-3.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-totalDigits-3 type
     * with the values 1, 88, 151, 4, 72 and expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(short) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        short[] setValues = {(short)1, (short)88, (short)151, (short)4, (short)72};
        short[] anSetValues = {(short)0, (short)255, (short)151, (short)5, (short)71};

        JAXBElement<Short> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteTotalDigits3(setValues[i]);

            if (elemObj.getValue() != setValues[i]){
                throw new AssertionFailedError("dynamically created JAXBElement<Short>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (elemObj.getValue() != anSetValues[i]){
                throw new AssertionFailedError("dynamically created JAXBElement<Short>, elemObj.setValue(" + anSetValues[i] + 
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
