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

package ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_4;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the pattern-4.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a boolean restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/boolean/pattern/pattern-4_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class pattern4CTTest extends GeneratedCodeTestSupport {

    public pattern4CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_4", "pattern-4.xsd", "pattern-4.xsd");
    }

    /**
     * GetSet001 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-4-1.xml document, changes the document value to
     * the valid value 'false' and validates the content tree.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        JAXBElement<Boolean> pattern_4_1 = (JAXBElement<Boolean>) unmarshal("pattern-4-1.xml");
        pattern_4_1.setValue(false);

        boolean valid = isValid(pattern_4_1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        if (pattern_4_1.getValue()) {
            String msg = "Wrong value: true. Expected: false.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-4-1.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        JAXBElement<Boolean> pattern_4_1 = (JAXBElement<Boolean>) unmarshal("pattern-4-1.xml");
        pattern_4_1.setValue(true);

        boolean valid = isValid(pattern_4_1);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the for the value 'true'.");
        }
    }

    /**
     * GetSet003 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value 'false' and validates the content tree.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        JAXBElement<Boolean> pattern4 = new ObjectFactory().createNISTSchemaBooleanPattern4(null);

        pattern4.setValue(false);

        boolean valid = isValid(pattern4);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        if (pattern4.getValue()) {
            String msg = "Wrong value: true. Expected: false.";
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting an invalid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        JAXBElement<Boolean> pattern4 = new ObjectFactory().createNISTSchemaBooleanPattern4(null);

        pattern4.setValue(true);

        boolean valid = isValid(pattern4);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'true'.");
        }
    }

    /**
     * Validation check of pattern-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_4_1() throws Exception {
        validationCheck("pattern-4-1.xml");
    }
}
