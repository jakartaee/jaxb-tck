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

package ee.jakarta.tck.xml.bind.schema2java.float_.maxinclusive.maxinclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxInclusive4 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the maxInclusive-4.xsd based XML documents or
 * created dynamically via ObjectFactory.
 * The schema defines a float restricted SimpleType with maxInclusive value
 * 13663412E67 that corresponds to INF value of the basic value space of type float.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/float/maxInclusive/maxInclusive-4_GetSet.test.xml}.
 */
@Tag("positive")
public class maxInclusive4_GetSetCTTest extends GeneratedCodeTestSupport {

    public maxInclusive4_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.float_.maxinclusive.maxinclusive_4", "maxInclusive-4.xsd", "maxInclusive-4.xsd");
    }

    static strictfp boolean equal(float a, float b) { return a == b; };

    /**
     * NIST XML float maxInclusive-4.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls maxInclusive-4-1.xml, maxInclusive-4-2.xml, maxInclusive-4-3.xml,
     * maxInclusive-4-4.xml, maxInclusive-4-5.xml documents which specify
     * the values 1E-149, 4837947E-135, 7861749E-76, 4391583E-13, 13663412E67
     * for the float restricted SimpleType NISTSchema-float-maxInclusive-4 element and
     * expects that elemObj.getValue() returns respectively 0.0F, 0.0F, 0.0F, 4.391583E-7F,
     * Infinity, then invokes elemObj.setValue(float), elemObj.getValue()
     * should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "maxInclusive-4-1.xml", "maxInclusive-4-2.xml", "maxInclusive-4-3.xml",
            "maxInclusive-4-4.xml", "maxInclusive-4-5.xml"
        };
        float[] expectedValues = {0.0F, 0.0F, 0.0F, 4.391583E-7F, Float.POSITIVE_INFINITY};
        float[] anExpectedValues = {0.0F, - Float.MAX_VALUE, Float.MIN_VALUE, - Float.MIN_VALUE
                                   , Float.POSITIVE_INFINITY};
        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<Float> elemObj = (JAXBElement<Float>)unmarshal(xmlDocNames[i]);
            if (!equal(elemObj.getValue(), expectedValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.getValue() != " + expectedValues[i]);
            }
            elemObj.setValue(anExpectedValues[i]);
            if (!equal(elemObj.getValue(), anExpectedValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.setValue(" + anExpectedValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anExpectedValues[i]);
            }
        }
    }

    /**
     * NIST XML float maxInclusive-4.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of float restricted SimpleType NISTSchema-float-maxInclusive-4 type
     * with the values 0.0F, 4.391583E-7F, Infinity and expects that elemObj.getValue() returns
     * specified values, then invokes elemObj.setValue(float) with various values,
     * elemObj.getValue() should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        float[] setValues = {0.0F, 4.391583E-7F, Float.POSITIVE_INFINITY
                            , Float.MAX_VALUE, Float.MIN_VALUE};
        float[] anSetValues = {0.0F, Float.MAX_VALUE, Float.MIN_VALUE, - Float.MIN_VALUE
                              , Float.POSITIVE_INFINITY};
        JAXBElement<Float> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Float>)(new ObjectFactory()).createNISTSchemaFloatMaxInclusive4(setValues[i]);

            if (!equal(elemObj.getValue(), setValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Float>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (!equal(elemObj.getValue(), anSetValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Float>, elemObj.setValue(" + anSetValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anSetValues[i]);
            }
        }
    }

    /**
     * Validation check of maxInclusive-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_1() throws Exception {
        validationCheck("maxInclusive-4-1.xml");
    }

    /**
     * Validation check of maxInclusive-4-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_2() throws Exception {
        validationCheck("maxInclusive-4-2.xml");
    }

    /**
     * Validation check of maxInclusive-4-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_3() throws Exception {
        validationCheck("maxInclusive-4-3.xml");
    }

    /**
     * Validation check of maxInclusive-4-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_4() throws Exception {
        validationCheck("maxInclusive-4-4.xml");
    }

    /**
     * Validation check of maxInclusive-4-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_4_5() throws Exception {
        validationCheck("maxInclusive-4-5.xml");
    }
}
