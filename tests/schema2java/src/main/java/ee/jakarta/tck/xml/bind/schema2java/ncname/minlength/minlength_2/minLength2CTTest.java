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

package ee.jakarta.tck.xml.bind.schema2java.ncname.minlength.minlength_2;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the minLength-2.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/minLength/minLength-2_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class minLength2CTTest extends GeneratedCodeTestSupport {

    public minLength2CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.minlength.minlength_2", "minLength-2.xsd", "minLength-2.xsd");
    }

    /**
     * GetSet001 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the minLength-2-3.xml document, changes the document value to
     * the valid value '_popular_of_applications-allow-' and validates the content tree.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "_popular_of_applications-allow-";
        JAXBElement<String> minLength_2_3 = (JAXBElement<String>) unmarshal("minLength-2-3.xml");
        minLength_2_3.setValue(expectedValue);

        boolean valid = isValid(minLength_2_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = minLength_2_3.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the minLength-2-4.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        JAXBElement<String> minLength_2_4 = (JAXBElement<String>) unmarshal("minLength-2-4.xml");
        minLength_2_4.setValue("xx");

        boolean valid = isValid(minLength_2_4);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'xx'.");
        }
    }

    /**
     * GetSet003 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value '_popular_of_applications-allow-' and validates the content tree.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "_popular_of_applications-allow-";
        JAXBElement<String> minLength2 = new ObjectFactory().createNISTSchemaNCNameMinLength2(null);

        minLength2.setValue(expectedValue);

        boolean valid = isValid(minLength2);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = minLength2.getValue();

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
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        JAXBElement<String> minLength2 = new ObjectFactory().createNISTSchemaNCNameMinLength2(null);

        minLength2.setValue("qq");

        boolean valid = isValid(minLength2);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'qq'.");
        }
    }

    /**
     * Validation check of minLength-2-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minLength_2_3() throws Exception {
        validationCheck("minLength-2-3.xml");
    }

    /**
     * Validation check of minLength-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minLength_2_4() throws Exception {
        validationCheck("minLength-2-4.xml");
    }
}
