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

package ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.minexclusive.minexclusive_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive1 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the minExclusive-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a unsignedByte restricted SimpleType with minExclusive value 0.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/unsignedByte/minExclusive/minExclusive1_GetSet.test.xml}.
 */
@Tag("positive")
public class minExclusive1_GetSetCTTest extends GeneratedCodeTestSupport {

    public minExclusive1_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.minexclusive.minexclusive_1", "minExclusive-1.xsd", "minExclusive-1.xsd");
    }

    /**
     * NIST XML unsignedByte minExclusive-1.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls minExclusive-1-1.xml,...,minExclusive-1-5.xml documents which specify
     * the values 1, 198, 61, 216, 255 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-minExclusive-1
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(short), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "minExclusive-1-1.xml", "minExclusive-1-2.xml", "minExclusive-1-3.xml",
            "minExclusive-1-4.xml", "minExclusive-1-5.xml"
        };
        short[] expectedValues = {(short)1, (short)198, (short)61, (short)216, (short)255};
        short[] anExpectedValues = {(short)255, (short)1, (short)61, (short)255, (short)254};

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
     * NIST XML unsignedByte minExclusive-1.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-minExclusive-1 type
     * with the values 1, 198, 61, 216, 255 and expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(short) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        short[] setValues = {(short)1, (short)198, (short)61, (short)216, (short)255};
        short[] anSetValues = {(short)255, (short)1, (short)61, (short)255, (short)254};

        JAXBElement<Short> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteMinExclusive1(setValues[i]);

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
     * Validation check of minExclusive-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_1_1() throws Exception {
        validationCheck("minExclusive-1-1.xml");
    }

    /**
     * Validation check of minExclusive-1-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_1_2() throws Exception {
        validationCheck("minExclusive-1-2.xml");
    }

    /**
     * Validation check of minExclusive-1-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_1_3() throws Exception {
        validationCheck("minExclusive-1-3.xml");
    }

    /**
     * Validation check of minExclusive-1-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_1_4() throws Exception {
        validationCheck("minExclusive-1-4.xml");
    }

    /**
     * Validation check of minExclusive-1-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_1_5() throws Exception {
        validationCheck("minExclusive-1-5.xml");
    }
}
