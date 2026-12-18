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

package ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_2;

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
 * The schema defines a boolean restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/boolean/pattern/pattern-2_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class pattern2CTTest extends GeneratedCodeTestSupport {

    public pattern2CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_2", "pattern-2.xsd", "pattern-2.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the pattern-2-1.xml document, checks that the document
     * has the value 'true'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        Object obj = unmarshal("pattern-2-1.xml");
        JAXBElement<Boolean> pattern_2_1 = (JAXBElement<Boolean>) unmarshal("pattern-2-1.xml");

        if (!pattern_2_1.getValue()) {
            String msg = "Wrong value: false. Expected: true.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the pattern-2-1.xml document, changes the document value to
     * another value 'true' and checks that the value is changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        JAXBElement<Boolean> pattern_2_1 = (JAXBElement<Boolean>) unmarshal("pattern-2-1.xml");
        pattern_2_1.setValue(true);

        if (!pattern_2_1.getValue()) {
            String msg = "Wrong value: false. Expected: true.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet003 - checking that the method 'get()' returns a set value
     *
     * The test creates a document, sets the document value to
     * the value 'true' and checks that the value is
     * set.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        JAXBElement<Boolean> pattern2 = new ObjectFactory().createNISTSchemaBooleanPattern2(null);

        pattern2.setValue(true);

        if (!pattern2.getValue()) {
            String msg = "Wrong value: false. Expected: true.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-2-1.xml document, changes the document value to
     * the valid value 'true' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        JAXBElement<Boolean> pattern_2_1 = (JAXBElement<Boolean>) unmarshal("pattern-2-1.xml");
        pattern_2_1.setValue(true);

        boolean valid = isValid(pattern_2_1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        if (!pattern_2_1.getValue()) {
            String msg = "Wrong value: false. Expected: true.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet005 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-2-1.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        JAXBElement<Boolean> pattern_2_1 = (JAXBElement<Boolean>) unmarshal("pattern-2-1.xml");
        pattern_2_1.setValue(false);

        boolean valid = isValid(pattern_2_1);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the for the value 'false'.");
        }
    }

    /**
     * GetSet006 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value 'true' and validates the content tree.
     *
     * <p>Legacy test case: GetSet006
     */
    @Test
    public void GetSet006() throws Exception {
        JAXBElement<Boolean> pattern2 = new ObjectFactory().createNISTSchemaBooleanPattern2(null);

        pattern2.setValue(true);

        boolean valid = isValid(pattern2);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        if (!pattern2.getValue()) {
            String msg = "Wrong value: false. Expected: true.";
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
        JAXBElement<Boolean> pattern2 = new ObjectFactory().createNISTSchemaBooleanPattern2(null);

        pattern2.setValue(false);

        boolean valid = isValid(pattern2);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'false'.");
        }
    }

    /**
     * Validation check of pattern-2-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_2_1() throws Exception {
        validationCheck("pattern-2-1.xml");
    }
}
