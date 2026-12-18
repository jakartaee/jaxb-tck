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

package ee.jakarta.tck.xml.bind.schema2java.ncname.whitespace.whitespace_1;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the whiteSpace-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/whiteSpace/whiteSpace-1_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class whiteSpace1CTTest extends GeneratedCodeTestSupport {

    public whiteSpace1CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.whitespace.whitespace_1", "whiteSpace-1.xsd", "whiteSpace-1.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the whiteSpace-1-1.xml document, checks that the document
     * has the value 'hmany.as_'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "hmany.as_";
        JAXBElement<String> whiteSpace_1_1 = (JAXBElement<String>) unmarshal("whiteSpace-1-1.xml");

        String testedValue = whiteSpace_1_1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the whiteSpace-1-2.xml document, changes the document value to
     * another value 'euse_thes' and checks that the value is changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String expectedValue = "euse_thes";
        JAXBElement<String> whiteSpace_1_2 = (JAXBElement<String>) unmarshal("whiteSpace-1-2.xml");
        whiteSpace_1_2.setValue(expectedValue);

        String testedValue = whiteSpace_1_2.getValue();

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
        String expectedValue = "euse_thes";
        JAXBElement<String> whiteSpace1 = new ObjectFactory().createNISTSchemaNCNameWhiteSpace1(null);

        whiteSpace1.setValue(expectedValue);

        String testedValue = whiteSpace1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the whiteSpace-1-3.xml document, changes the document value to
     * the valid value ' abc ' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        String expectedValue = " abc ";
        JAXBElement<String> whiteSpace_1_3 = (JAXBElement<String>) unmarshal("whiteSpace-1-3.xml");
        whiteSpace_1_3.setValue(expectedValue);

        boolean valid = isValid(whiteSpace_1_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = whiteSpace_1_3.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet005 - setting a valid value and validating a content tree using Validator
     *
     * The test creates a document, sets the document value to
     * the valid value ' zxc ' and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        String expectedValue = " zxc ";
        JAXBElement<String> whiteSpace1 = new ObjectFactory().createNISTSchemaNCNameWhiteSpace1(null);

        whiteSpace1.setValue(expectedValue);

        boolean valid = isValid(whiteSpace1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = whiteSpace1.getValue();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * Validation check of whiteSpace-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_whiteSpace_1_1() throws Exception {
        validationCheck("whiteSpace-1-1.xml");
    }

    /**
     * Validation check of whiteSpace-1-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_whiteSpace_1_2() throws Exception {
        validationCheck("whiteSpace-1-2.xml");
    }

    /**
     * Validation check of whiteSpace-1-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_whiteSpace_1_3() throws Exception {
        validationCheck("whiteSpace-1-3.xml");
    }
}
