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

package ee.jakarta.tck.xml.bind.schema2java.double_.maxinclusive.maxinclusive_3;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * maxInclusive3 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the maxInclusive-3.xsd based XML documents or
 * created dynamically via ObjectFactory.
 * The schema defines a double restricted SimpleType with maxInclusive value of
 * 2868007748391511E-391 that corresponds to zero value of the basic value space of type double.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/double/maxInclusive/maxInclusive-3_GetSet.test.xml}.
 */
@Tag("positive")
public class maxInclusive3_GetSetCTTest extends GeneratedCodeTestSupport {

    public maxInclusive3_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.double_.maxinclusive.maxinclusive_3", "maxInclusive-3.xsd", "maxInclusive-3.xsd");
    }

    static strictfp boolean equal(double a, double b) { return a == b; };

    /**
     * NIST XML double maxInclusive-3.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls maxInclusive-3-1.xml, maxInclusive-3-2.xml, maxInclusive-3-3.xml,
     * maxInclusive-3-4.xml, maxInclusive-3-5.xml documents which specify
     * the values
     * 1E-1075,
     * 1908143394954933E-880,
     * 821963620586075E-396,
     * 1732066263503805E-816,
     * 2868007748391511E-391
     * for the double restricted SimpleType NISTSchema-double-maxInclusive-3 element and
     * expects that elemObj.getValue() returns 0.0 in all the cases, then invokes
     * elemObj.setValue(double), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "maxInclusive-3-1.xml", "maxInclusive-3-2.xml", "maxInclusive-3-3.xml",
            "maxInclusive-3-4.xml", "maxInclusive-3-5.xml"
        };
        double[] expectedValues = {0.0, 0.0, 0.0, 0.0, 0.0,};
        double[] anExpectedValues = {0.0, - Double.MIN_VALUE, -1.0, - Double.MAX_VALUE
                                    , Double.NEGATIVE_INFINITY};
        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<Double> elemObj = (JAXBElement<Double>)unmarshal(xmlDocNames[i]);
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
     * NIST XML double maxInclusive-3.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of double restricted SimpleType NISTSchema-double-maxInclusive-3 type
     * with the values
     *     0.0,
     *     -Double.MIN_VALUE,
     *     -1.0,
     *     -Double.MAX_VALUE,
     *     Double.NEGATIVE_INFINITY
     * and expects that elemObj.getValue() returns
     * specified values, then invokes elemObj.setValue(double) with various values,
     * elemObj.getValue() should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        double[] setValues = {0.0, - Double.MIN_VALUE, -1.0, - Double.MAX_VALUE
                             , Double.NEGATIVE_INFINITY};
        double[] anSetValues = {Double.NEGATIVE_INFINITY, -1.0, - Double.MAX_VALUE
                               , - Double.MIN_VALUE, 0.0};
        JAXBElement<Double> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Double>)(new ObjectFactory()).createNISTSchemaDoubleMaxInclusive3(setValues[i]);

            if (!equal(elemObj.getValue(), setValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Double>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (!equal(elemObj.getValue(), anSetValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Double>, elemObj.setValue(" + anSetValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anSetValues[i]);
            }
        }
    }

    /**
     * Validation check of maxInclusive-3-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_3_1() throws Exception {
        validationCheck("maxInclusive-3-1.xml");
    }

    /**
     * Validation check of maxInclusive-3-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_3_2() throws Exception {
        validationCheck("maxInclusive-3-2.xml");
    }

    /**
     * Validation check of maxInclusive-3-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_3_3() throws Exception {
        validationCheck("maxInclusive-3-3.xml");
    }

    /**
     * Validation check of maxInclusive-3-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_3_4() throws Exception {
        validationCheck("maxInclusive-3-4.xml");
    }

    /**
     * Validation check of maxInclusive-3-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxInclusive_3_5() throws Exception {
        validationCheck("maxInclusive-3-5.xml");
    }
}
