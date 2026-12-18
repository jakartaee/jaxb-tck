/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00401m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00401m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00401mTest extends MultiSchemaTestSupport {

    public ValueConstraint00401mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00401m");
    }

    /**
     * default value is set for type boolean (valid schema)
     *
     * <p>Declare an element. Set type="xsd:boolean" default="true". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m1() {
        assertCompiles("valueConstraint00401m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m1_document() throws Exception {
        validDocument("valueConstraint00401m1.xsd",
                "valueConstraint00401m1_p.xml", "valueconstraint00401m1-valueConstraint00401m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m1.xsd", "valueConstraint00401m1_p.xml");
    }

    /**
     * invalid default value is set for type boolean (invalid schema)
     *
     * <p>Declare an element. Set type="xsd:boolean" default="Yes". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00401m2() {
        assertCompilationFails("valueConstraint00401m2.xsd");
    }

    /**
     * default value is set for ur-type (valid schema)
     *
     * <p>Declare an element. Set default="alpha". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m3() {
        assertCompiles("valueConstraint00401m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m3_document() throws Exception {
        validDocument("valueConstraint00401m3.xsd",
                "valueConstraint00401m3_p.xml", "valueconstraint00401m3-valueConstraint00401m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m3_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m3.xsd", "valueConstraint00401m3_p.xml");
    }

    /**
     * default value is set for anyType (valid schema)
     *
     * <p>Declare an element. Set type="xsd:anyType" default="alpha". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m4() {
        assertCompiles("valueConstraint00401m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m4_document() throws Exception {
        validDocument("valueConstraint00401m4.xsd",
                "valueConstraint00401m4_p.xml", "valueconstraint00401m4-valueConstraint00401m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m4_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m4.xsd", "valueConstraint00401m4_p.xml");
    }

    /**
     * default value is set for a complex type with a simple content (valid schema)
     *
     * <p>Declare an element. Set type="answer" default="true". The content type of type answer is boolean . Check that
     * the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00401m5() throws Exception {
        checkSignature("valueConstraint00401m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m5_document() throws Exception {
        validDocument("valueConstraint00401m5.xsd",
                "valueConstraint00401m5_p.xml", "valueconstraint00401m5-valueConstraint00401m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m5_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m5.xsd", "valueConstraint00401m5_p.xml");
    }

    /**
     * invalid default value is set for a complex type with a simple content (invalid schema)
     *
     * <p>Declare an element. Set type="answer" default="Yes". The content type of type answer is boolean . Check that the
     * schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00401m6() {
        assertCompilationFails("valueConstraint00401m6.xsd");
    }

    /**
     * default value is set for a simple type (valid schema)
     *
     * <p>Declare an element. Set type="answer" default="true". The content type of type answer allows only "true". Check
     * that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m7() {
        assertCompiles("valueConstraint00401m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m7_document() throws Exception {
        validDocument("valueConstraint00401m7.xsd",
                "valueConstraint00401m7_p.xml", "valueconstraint00401m7-valueConstraint00401m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m7_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m7.xsd", "valueConstraint00401m7_p.xml");
    }

    /**
     * invalid default value is set for a simple type (invalid schema)
     *
     * <p>Declare an element. Set type="answer" default="false". The content type of type answer allows only "true". Check
     * that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00401m8() {
        assertCompilationFails("valueConstraint00401m8.xsd");
    }

    /**
     * default value is set for anySimpleType (valid schema)
     *
     * <p>Declare an element. Set type="xsd:anySimpleType" default="alpha". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m9() {
        assertCompiles("valueConstraint00401m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00401m9_document() throws Exception {
        validDocument("valueConstraint00401m9.xsd",
                "valueConstraint00401m9_p.xml", "valueconstraint00401m9-valueConstraint00401m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00401m9_validationCheck() throws Exception {
        validationCheck("valueConstraint00401m9.xsd", "valueConstraint00401m9_p.xml");
    }
}
