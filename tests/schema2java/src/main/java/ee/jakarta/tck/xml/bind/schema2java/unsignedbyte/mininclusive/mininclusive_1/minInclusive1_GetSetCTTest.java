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

package ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.mininclusive.mininclusive_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minInclusive1 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the minInclusive-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a unsignedByte restricted SimpleType with minInclusive value 0.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/unsignedByte/minInclusive/minInclusive1_GetSet.test.xml}.
 */
@Tag("positive")
public class minInclusive1_GetSetCTTest extends GeneratedCodeTestSupport {

    public minInclusive1_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.unsignedbyte.mininclusive.mininclusive_1", "minInclusive-1.xsd", "minInclusive-1.xsd");
    }

    /**
     * NIST XML unsignedByte minInclusive-1.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls minInclusive-1-1.xml,...,minInclusive-1-5.xml documents which specify
     * the values 0, 125, 180, 222, 255 for the unsignedByte restricted SimpleType NISTSchema-unsignedByte-minInclusive-1
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(short), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "minInclusive-1-1.xml", "minInclusive-1-2.xml", "minInclusive-1-3.xml",
            "minInclusive-1-4.xml", "minInclusive-1-5.xml"
        };
        short[] expectedValues = {(short)0, (short)125, (short)180, (short)222, (short)255};
        short[] anExpectedValues = {(short)255, (short)0, (short)181, (short)25, (short)254};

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
     * NIST XML unsignedByte minInclusive-1.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of unsignedByte restricted SimpleType NISTSchema-unsignedByte-minInclusive-1 type
     * with the values 0, 125, 180, 222, 255 and expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(short) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        short[] setValues = {(short)0, (short)125, (short)180, (short)222, (short)255};
        short[] anSetValues = {(short)255, (short)0, (short)181, (short)25, (short)254};

        JAXBElement<Short> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Short>)(new ObjectFactory()).createNISTSchemaUnsignedByteMinInclusive1(setValues[i]);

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
     * Validation check of minInclusive-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_1() throws Exception {
        validationCheck("minInclusive-1-1.xml");
    }

    /**
     * Validation check of minInclusive-1-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_2() throws Exception {
        validationCheck("minInclusive-1-2.xml");
    }

    /**
     * Validation check of minInclusive-1-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_3() throws Exception {
        validationCheck("minInclusive-1-3.xml");
    }

    /**
     * Validation check of minInclusive-1-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_4() throws Exception {
        validationCheck("minInclusive-1-4.xml");
    }

    /**
     * Validation check of minInclusive-1-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minInclusive_1_5() throws Exception {
        validationCheck("minInclusive-1-5.xml");
    }
}
