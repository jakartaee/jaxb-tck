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

package ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_2;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the pattern-2.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/pattern/pattern-2_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class pattern2CTTest extends GeneratedCodeTestSupport {

    public pattern2CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_2", "pattern-2.xsd", "pattern-2.xsd");
    }

    /**
     * GetSet001 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-2-3.xml document, changes the document value to
     * the valid value 'uena' and validates the content tree.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "uena";
        JAXBElement<String> pattern_2_3 = (JAXBElement<String>) unmarshal("pattern-2-3.xml");
        pattern_2_3.setValue(expectedValue);

        boolean valid = isValid(pattern_2_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = pattern_2_3.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-2-4.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        JAXBElement<String> pattern_2_4 = (JAXBElement<String>) unmarshal("pattern-2-4.xml");
        pattern_2_4.setValue("xx.zz");

        boolean valid = isValid(pattern_2_4);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'xx.zz'.");
        }
    }

    /**
     * GetSet003 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value 'vthi' and validates the content tree.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "vthi";
        JAXBElement<String> pattern2 = new ObjectFactory().createNISTSchemaNCNamePattern2(null);

        pattern2.setValue(expectedValue);

        boolean valid = isValid(pattern2);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = pattern2.getValue();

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
        JAXBElement<String> pattern2 = new ObjectFactory().createNISTSchemaNCNamePattern2(null);

        pattern2.setValue("qq_qq");

        boolean valid = isValid(pattern2);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'qq_qq'.");
        }
    }

    /**
     * Validation check of pattern-2-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_2_3() throws Exception {
        validationCheck("pattern-2-3.xml");
    }

    /**
     * Validation check of pattern-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_2_4() throws Exception {
        validationCheck("pattern-2-4.xml");
    }
}
