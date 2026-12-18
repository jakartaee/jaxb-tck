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

package ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.minexclusive.minexclusive_4;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minExclusive4 GetSet Tree Content tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the minExclusive-4.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a nonPositiveInteger restricted SimpleType with minExclusive value -990226385260806198.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/nonPositiveInteger/minExclusive/minExclusive4_GetSet.test.xml}.
 */
@Tag("positive")
public class minExclusive4_GetSetCTTest extends GeneratedCodeTestSupport {

    public minExclusive4_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.nonpositiveinteger.minexclusive.minexclusive_4", "minExclusive-4.xsd", "minExclusive-4.xsd");
    }

    /**
     * NIST XML nonPositiveInteger minExclusive-4.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls minExclusive-4-1.xml,...,minExclusive-4-5.xml documents which specify
     * the values -990226385260806197, -766146509779750255, -116372577185606329, -407345381971923453, 0 for
     * the nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4
     * element and expects that elemObj.getValue() returns specified in xml value, then invokes
     * elemObj.setValue(byte), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "minExclusive-4-1.xml", "minExclusive-4-2.xml", "minExclusive-4-3.xml",
            "minExclusive-4-4.xml", "minExclusive-4-5.xml"
        };
        Long[] expectedValues = {new Long("-990226385260806197"), new Long("-766146509779750255"), 
                                       new Long("-116372577185606329"), new Long("-407345381971923453"), 
                                       new Long("0")};
        Long[] anExpectedValues = {new Long("-990226385260806197"), new Long("-76614650"), 
                                         new Long("0"), new Long("-1"), new Long("-990226385260806197")};

        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<Long> elemObj = (JAXBElement<Long>)unmarshal(xmlDocNames[i]);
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
     * NIST XML nonPositiveInteger minExclusive-4.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of nonPositiveInteger restricted SimpleType NISTSchema-nonPositiveInteger-minExclusive-4 type
     * with the values: -990226385260806197, -766146509779750255, -116372577185606329, -407345381971923453, 0 and
     * expects that elemObj.getValue() returns specified
     * values, then invokes elemObj.setValue(byte) with various values, elemObj.getValue() should return
     * set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        Long[] setValues = {new Long("-990226385260806197"), new Long("-766146509779750255"), 
                                       new Long("-116372577185606329"), new Long("-407345381971923453"), 
                                       new Long("0")};
        Long[] anSetValues = {new Long("-990226385260806197"), new Long("-76614650"), 
                                         new Long("0"), new Long("-1"), new Long("-990226385260806197")};

        JAXBElement<Long> elemObj = null;
        for (int i = 0; i < setValues.length; ++i){

                elemObj = (JAXBElement<Long>)(new ObjectFactory()).createNISTSchemaNonPositiveIntegerMinExclusive4(setValues[i]);

            if (!elemObj.getValue().equals(setValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Long>, elemObj.getValue() != " + setValues[i]);
            }
            elemObj.setValue(anSetValues[i]);
            if (!elemObj.getValue().equals(anSetValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<Long>, elemObj.setValue(" + anSetValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + anSetValues[i]);
            }
        }
    }

    /**
     * Validation check of minExclusive-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_1() throws Exception {
        validationCheck("minExclusive-4-1.xml");
    }

    /**
     * Validation check of minExclusive-4-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_2() throws Exception {
        validationCheck("minExclusive-4-2.xml");
    }

    /**
     * Validation check of minExclusive-4-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_3() throws Exception {
        validationCheck("minExclusive-4-3.xml");
    }

    /**
     * Validation check of minExclusive-4-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_4() throws Exception {
        validationCheck("minExclusive-4-4.xml");
    }

    /**
     * Validation check of minExclusive-4-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minExclusive_4_5() throws Exception {
        validationCheck("minExclusive-4-5.xml");
    }
}
