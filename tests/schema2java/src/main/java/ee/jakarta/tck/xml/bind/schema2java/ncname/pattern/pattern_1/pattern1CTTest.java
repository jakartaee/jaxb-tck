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

package ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_1;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the pattern-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/pattern/pattern-1_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class pattern1CTTest extends GeneratedCodeTestSupport {

    public pattern1CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_1", "pattern-1.xsd", "pattern-1.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the pattern-1-1.xml document, checks that the document
     * has the value '_software.through_a_ways-used_as.within'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "_software.through_a_ways-used_as.within";
        JAXBElement<String> pattern_1_1 = (JAXBElement<String>) unmarshal("pattern-1-1.xml");

        String testedValue = pattern_1_1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the pattern-1-2.xml document, changes the document value to
     * another value '_measurement_creating-software_and.web-' and checks that the value is changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String expectedValue = "_measurement_creating-software_and.web-";
        JAXBElement<String> pattern_1_2 = (JAXBElement<String>) unmarshal("pattern-1-2.xml");
        pattern_1_2.setValue(expectedValue);

        String testedValue = pattern_1_2.getValue();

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
     * the value '_contained_standards_joint.next_must.an' and checks that the value is
     * set.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "_contained_standards_joint.next_must.an";
        JAXBElement<String> pattern1 = new ObjectFactory().createNISTSchemaNCNamePattern1(null);

        pattern1.setValue(expectedValue);

        String testedValue = pattern1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-1-3.xml document, changes the document value to
     * the valid value 'dthat-and_manipulate.and_ultimate-set-k' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        String expectedValue = "dthat-and_manipulate.and_ultimate-set-k";
        JAXBElement<String> pattern_1_3 = (JAXBElement<String>) unmarshal("pattern-1-3.xml");
        pattern_1_3.setValue(expectedValue);

        boolean valid = isValid(pattern_1_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = pattern_1_3.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet005 - setting an invalid value and validating a content tree using Validator
     *
     * The test unmarshalls the pattern-1-4.xml document, changes the document value to
     * the invalid value and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        JAXBElement<String> pattern_1_4 = (JAXBElement<String>) unmarshal("pattern-1-4.xml");
        pattern_1_4.setValue("qthat-and_manipulate.and_ultimate-set-kq");

        boolean valid = isValid(pattern_1_4);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the for the value 'qthat-and_manipulate.and_ultimate-set-kq'.");
        }
    }

    /**
     * GetSet006 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value 'pbrowsers.including-of-base-object_comp' and validates the content tree.
     *
     * <p>Legacy test case: GetSet006
     */
    @Test
    public void GetSet006() throws Exception {
        String expectedValue = "pbrowsers.including-of-base-object_comp";
        JAXBElement<String> pattern1 = new ObjectFactory().createNISTSchemaNCNamePattern1(null);

        pattern1.setValue(expectedValue);

        boolean valid = isValid(pattern1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = pattern1.getValue();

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
        JAXBElement<String> pattern1 = new ObjectFactory().createNISTSchemaNCNamePattern1(null);

        pattern1.setValue("xbrowsers.including-of-base-object_compx");

        boolean valid = isValid(pattern1);
        if (valid) {
            throw new AssertionFailedError("Unexpectedly passed for the value 'xbrowsers.including-of-base-object_compx'.");
        }
    }

    /**
     * Validation check of pattern-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_1_1() throws Exception {
        validationCheck("pattern-1-1.xml");
    }

    /**
     * Validation check of pattern-1-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_1_2() throws Exception {
        validationCheck("pattern-1-2.xml");
    }

    /**
     * Validation check of pattern-1-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_1_3() throws Exception {
        validationCheck("pattern-1-3.xml");
    }

    /**
     * Validation check of pattern-1-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_pattern_1_4() throws Exception {
        validationCheck("pattern-1-4.xml");
    }
}
