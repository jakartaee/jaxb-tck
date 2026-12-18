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

package ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_2;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests (enumeration-2.xsd)
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the enumeration-2.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/enumeration/enumeration-2_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class enumeration2CTTest extends GeneratedCodeTestSupport {

    public enumeration2CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_2", "enumeration-2.xsd", "enumeration-2.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the enumeration-2-1.xml document, checks that the document
     * has the value 'vknown_g'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "vknown_g";
        JAXBElement<NISTSchemaNCNameEnumeration2Type> enumeration_2_1 = (JAXBElement<NISTSchemaNCNameEnumeration2Type>) unmarshal("enumeration-2-1.xml");

        String testedValue = enumeration_2_1.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the enumeration-2-2.xml document, changes the document value to
     * another value 'itools_and_incorporate' and checks that the value is
     * changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String expectedValue = "itools_and_incorporate";
        JAXBElement<NISTSchemaNCNameEnumeration2Type> enumeration_2_2 = (JAXBElement<NISTSchemaNCNameEnumeration2Type>) unmarshal("enumeration-2-2.xml");
        enumeration_2_2.setValue(NISTSchemaNCNameEnumeration2Type.fromValue(expectedValue));

        String testedValue = enumeration_2_2.getValue().value();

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
     * the value 'itools_and_incorporate' and checks that the value is
     * set.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "itools_and_incorporate";
        JAXBElement<NISTSchemaNCNameEnumeration2Type> enumeration2 = new ObjectFactory().createNISTSchemaNCNameEnumeration2(null);

        enumeration2.setValue(NISTSchemaNCNameEnumeration2Type.fromValue(expectedValue));

        String testedValue = enumeration2.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the enumeration-2-3.xml document, changes the document value to
     * the valid value 'xfoster-a.is.information_ensure.re' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        String expectedValue = "xfoster-a.is.information_ensure.re";
        JAXBElement<NISTSchemaNCNameEnumeration2Type> enumeration_2_3 = (JAXBElement<NISTSchemaNCNameEnumeration2Type>) unmarshal("enumeration-2-3.xml");
        enumeration_2_3.setValue(NISTSchemaNCNameEnumeration2Type.fromValue(expectedValue));

        boolean valid = isValid(enumeration_2_3);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = enumeration_2_3.getValue().value();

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
     * the valid value 'sincorporat' and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        String expectedValue = "sincorporat";
        JAXBElement<NISTSchemaNCNameEnumeration2Type> enumeration2 = new ObjectFactory().createNISTSchemaNCNameEnumeration2(null);

        enumeration2.setValue(NISTSchemaNCNameEnumeration2Type.fromValue(expectedValue));

        boolean valid = isValid(enumeration2);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = enumeration2.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * Validation check of enumeration-2-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_2_1() throws Exception {
        validationCheck("enumeration-2-1.xml");
    }

    /**
     * Validation check of enumeration-2-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_2_2() throws Exception {
        validationCheck("enumeration-2-2.xml");
    }

    /**
     * Validation check of enumeration-2-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_2_3() throws Exception {
        validationCheck("enumeration-2-3.xml");
    }
}
