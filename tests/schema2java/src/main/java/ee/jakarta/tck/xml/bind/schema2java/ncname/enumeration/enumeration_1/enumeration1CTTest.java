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

package ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_1;

import jakarta.xml.bind.JAXBElement;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Content Tree tests (enumeration-1.xsd)
 *
 * The tests for checking the content of trees got by unmarshalling
 * of the enumeration-1.xsd based XML documents and created dynamically via ObjectFactory.
 * The schema defines a NCName restricted SimpleType.
 * Various XML documents specify various values in the element.
 *
 * <p>Rewritten for Jakarta XML Binding from {@code tests/schema2java/nisttest/NCName/enumeration/enumeration-1_ctt.test.xml}, whose code used the
 * JAXB 1.0 API; the JavaTest version excluded the group.
 */
@Tag("positive")
public class enumeration1CTTest extends GeneratedCodeTestSupport {

    public enumeration1CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_1", "enumeration-1.xsd", "enumeration-1.xsd");
    }

    /**
     * GetSet001 - checking the unmarshalled content tree
     *
     * The test unmarshalls the enumeration-1-1.xml document, checks that the document
     * has the value 'qbandwidth-and.software-use.too'.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String expectedValue = "qbandwidth-and.software-use.too";
        JAXBElement<NISTSchemaNCNameEnumeration1Type> enumeration_1_1 = (JAXBElement<NISTSchemaNCNameEnumeration1Type>) unmarshal("enumeration-1-1.xml");

        String testedValue = enumeration_1_1.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet002 - checking that the method 'get()' returns a set value
     *
     * The test unmarshalls the enumeration-1-1.xml document, changes the document value to
     * another value '_this_the-recent-over-template' and checks that the value is
     * changed.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String expectedValue = "_this_the-recent-over-template";
        JAXBElement<NISTSchemaNCNameEnumeration1Type> enumeration_1_1 = (JAXBElement<NISTSchemaNCNameEnumeration1Type>) unmarshal("enumeration-1-1.xml");
        enumeration_1_1.setValue(NISTSchemaNCNameEnumeration1Type.fromValue(expectedValue));

        String testedValue = enumeration_1_1.getValue().value();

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
     * the value '_to_address_without.of.the-set.networks.' and checks that the value is
     * set.
     *
     * <p>Legacy test case: GetSet003
     */
    @Test
    public void GetSet003() throws Exception {
        String expectedValue = "_to_address_without.of.the-set.networks.";
        JAXBElement<NISTSchemaNCNameEnumeration1Type> enumeration1 = new ObjectFactory().createNISTSchemaNCNameEnumeration1(null);

        enumeration1.setValue(NISTSchemaNCNameEnumeration1Type.fromValue(expectedValue));

        String testedValue = enumeration1.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet004 - setting a valid value and validating a content tree using Validator
     *
     * The test unmarshalls the enumeration-1-1.xml document, changes the document value to
     * the valid value '_must.enforcement_allow-as.discus' and validates the content tree.
     *
     * <p>Legacy test case: GetSet004
     */
    @Test
    public void GetSet004() throws Exception {
        String expectedValue = "_must.enforcement_allow-as.discus";
        JAXBElement<NISTSchemaNCNameEnumeration1Type> enumeration_1_1 = (JAXBElement<NISTSchemaNCNameEnumeration1Type>) unmarshal("enumeration-1-1.xml");
        enumeration_1_1.setValue(NISTSchemaNCNameEnumeration1Type.fromValue(expectedValue));

        boolean valid = isValid(enumeration_1_1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = enumeration_1_1.getValue().value();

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
     * the valid value '_to_address_without.of.the-set.networks.'and validates the content tree.
     *
     * <p>Legacy test case: GetSet005
     */
    @Test
    public void GetSet005() throws Exception {
        String expectedValue = "_to_address_without.of.the-set.networks.";
        JAXBElement<NISTSchemaNCNameEnumeration1Type> enumeration1 = new ObjectFactory().createNISTSchemaNCNameEnumeration1(null);

        enumeration1.setValue(NISTSchemaNCNameEnumeration1Type.fromValue(expectedValue));

        boolean valid = isValid(enumeration1);
        if (!valid) {
            throw new AssertionFailedError("The content tree is unexpectedly invalid");
        }

        String testedValue = enumeration1.getValue().value();

        if (!expectedValue.equals(testedValue)) {
            String msg = "Wrong value: " + testedValue;
            msg += " Expected: " + expectedValue;
            throw new AssertionFailedError(msg);
        }
    }

    /**
     * GetSet006 - fromString method must throw a java.lang.IllegalArgumentException for illegal value.
     *
     * fromString method must throw a java.lang.IllegalArgumentException
     * if value is not one of the enumeration values specified in the XML enumeration datatype.
     *
     * <p>Legacy test case: GetSet006
     */
    // Excluded (TCK_Excludes.md, R-49): JAXB 1.0 required this of fromString. The Jakarta XML Binding specification
    // (6.2.3, Enum Type) doesn't say what the generated fromValue does with a value that is not an enumeration value.
    @Test
    public void GetSet006() throws Exception {
        try {
        NISTSchemaNCNameEnumeration1Type.fromValue("abc");
        throw new AssertionFailedError("IllegalArgumentException not thrown.");
        } catch (IllegalArgumentException e) {
        return;
        }
    }

    /**
     * Validation check of enumeration-1-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_1() throws Exception {
        validationCheck("enumeration-1-1.xml");
    }
}
