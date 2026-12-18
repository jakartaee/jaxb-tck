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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00601m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00601m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00601mTest extends MultiSchemaTestSupport {

    public ValueConstraint00601mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00601m");
    }

    /**
     * fixed value of built-in type is valid (valid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the fixed value of built-in
     * type is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m1() {
        assertCompiles("valueConstraint00601m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m1_document() throws Exception {
        validDocument("valueConstraint00601m1.xsd",
                "valueConstraint00601m1_p.xml", "valueconstraint00601m1-valueConstraint00601m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00601m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00601m1.xsd", "valueConstraint00601m1_p.xml");
    }

    /**
     * fixed value of built-in type is invalid (invalid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the fixed value of built-in
     * type is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00601m2() {
        assertCompilationFails("valueConstraint00601m2.xsd");
    }

    /**
     * default value of built-in type is valid (valid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the default value of
     * built-in type is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m3() {
        assertCompiles("valueConstraint00601m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m3_document() throws Exception {
        validDocument("valueConstraint00601m3.xsd",
                "valueConstraint00601m3_p.xml", "valueconstraint00601m3-valueConstraint00601m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00601m3_validationCheck() throws Exception {
        validationCheck("valueConstraint00601m3.xsd", "valueConstraint00601m3_p.xml");
    }

    /**
     * default value of built-in type is invalid (invalid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the default value of
     * built-in type is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00601m4() {
        assertCompilationFails("valueConstraint00601m4.xsd");
    }

    /**
     * fixed value of a derived type is valid (valid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the fixed value of a
     * derived type is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m5() {
        assertCompiles("valueConstraint00601m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m5_document() throws Exception {
        validDocument("valueConstraint00601m5.xsd",
                "valueConstraint00601m5_p.xml", "valueconstraint00601m5-valueConstraint00601m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00601m5_validationCheck() throws Exception {
        validationCheck("valueConstraint00601m5.xsd", "valueConstraint00601m5_p.xml");
    }

    /**
     * fixed value of a derived type is invalid (invalid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the fixed value of a
     * derived type is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00601m6() {
        assertCompilationFails("valueConstraint00601m6.xsd");
    }

    /**
     * default value a derived type is valid (valid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the default value a derived
     * type is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m7() {
        assertCompiles("valueConstraint00601m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00601m7_document() throws Exception {
        validDocument("valueConstraint00601m7.xsd",
                "valueConstraint00601m7_p.xml", "valueconstraint00601m7-valueConstraint00601m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00601m7_validationCheck() throws Exception {
        validationCheck("valueConstraint00601m7.xsd", "valueConstraint00601m7_p.xml");
    }

    /**
     * default value a derived type is invalid (invalid schema)
     *
     * <p>The element information item with the lexical representation of the {value constraint} value used as its
     * normalized value must be valid with respect to the actual type definition . In the test the default value a derived
     * type is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00601m8() {
        assertCompilationFails("valueConstraint00601m8.xsd");
    }
}
