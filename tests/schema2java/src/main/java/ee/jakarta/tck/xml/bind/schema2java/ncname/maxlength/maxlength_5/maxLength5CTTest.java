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

package ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_5;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the maxLength-5.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/maxLength/maxLength-5_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class maxLength5CTTest extends GeneratedCodeTestSupport {

    public maxLength5CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_5", "maxLength-5.xsd", "maxLength-5.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the maxLength-5-1.xml document, checks that the document
     * has the value '_'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "_";
        JAXBElement<String> maxLength_5_1 = (JAXBElement<String>) unmarshal("maxLength-5-1.xml");

        String testedValue = maxLength_5_1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the maxLength-5-2.xml document, changes the document value to
     * another value 'x' and checks that the value is changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String expectedValue = "x";
        JAXBElement<String> maxLength_5_2 = (JAXBElement<String>) unmarshal("maxLength-5-2.xml");
        maxLength_5_2.setValue(expectedValue);

        String testedValue = maxLength_5_2.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet003 - checking that the method 'get()' returns a set value
     *
     * The test creates a document, sets the document value to
     * the value 'a' and checks that the value is
     * set.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "a";
        JAXBElement<String> maxLength5 = new ObjectFactory().createNISTSchemaNCNameMaxLength5(null);

        maxLength5.setValue(expectedValue);

        String testedValue = maxLength5.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the maxLength-5-3.xml document, changes the document value to
     * the valid value 'dto_t' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        String expectedValue = "dto_t";
        JAXBElement<String> maxLength_5_3 = (JAXBElement<String>) unmarshal("maxLength-5-3.xml");
        maxLength_5_3.setValue(expectedValue);

        boolean valid = isValid(maxLength_5_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = maxLength_5_3.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet005 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the maxLength-5-4.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        String invalidValue = "";
        for (int i = 0; i < 65; i++) {
            invalidValue += "y";
        }
        JAXBElement<String> maxLength_5_4 = (JAXBElement<String>) unmarshal("maxLength-5-4.xml");
        maxLength_5_4.setValue(invalidValue);

        boolean valid = isValid(maxLength_5_4);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value '" + invalidValue + "'.");
        }
    }

    /**
     * GetSet006 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value 'dto_t' and validates the content tree.
     *
     * <p>Legacy test case: GetSet006
     */
    @Test
    public void GetSet006() throws Exception {
        String expectedValue = "dto_t";
        JAXBElement<String> maxLength5 = new ObjectFactory().createNISTSchemaNCNameMaxLength5(null);

        maxLength5.setValue(expectedValue);

        boolean valid = isValid(maxLength5);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = maxLength5.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet007 - setting an invalid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet007
     */
    @Test
    public void GetSet007() throws Exception {
        String invalidValue = "";
        for (int i = 0; i < 65; i++) {
            invalidValue += "z";
        }

        JAXBElement<String> maxLength5 = new ObjectFactory().createNISTSchemaNCNameMaxLength5(null);

        maxLength5.setValue(invalidValue);

        boolean valid = isValid(maxLength5);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value '" + invalidValue + "'.");
        }
    }

    /**
     * Validation check of maxLength-5-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxLength_5_1() throws Exception {
        validationCheck("maxLength-5-1.xml");
    }

    /**
     * Validation check of maxLength-5-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxLength_5_2() throws Exception {
        validationCheck("maxLength-5-2.xml");
    }

    /**
     * Validation check of maxLength-5-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxLength_5_3() throws Exception {
        validationCheck("maxLength-5-3.xml");
    }

    /**
     * Validation check of maxLength-5-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_maxLength_5_4() throws Exception {
        validationCheck("maxLength-5-4.xml");
    }
}
