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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint01001m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint01001m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint01001mTest extends MultiSchemaTestSupport {

    public ValueConstraint01001mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint01001m");
    }

    /**
     * no value constraint with ID type (valid schema)
     *
     * <p>Declare an element. Specify the following: type="xsd:ID". Check that the declaration is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m1() {
        assertCompiles("valueConstraint01001m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m1_document() throws Exception {
        validDocument("valueConstraint01001m1.xsd",
                "valueConstraint01001m1_p.xml", "valueconstraint01001m1-valueConstraint01001m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01001m1_validationCheck() throws Exception {
        validationCheck("valueConstraint01001m1.xsd", "valueConstraint01001m1_p.xml");
    }

    /**
     * fixed value constraint with ID type (invalid schema)
     *
     * <p>Declare an element. Specify the following: type="xsd:ID" fixed="alpha". Check that the declaration is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint01001m2() {
        assertCompilationFails("valueConstraint01001m2.xsd");
    }

    /**
     * default value constraint with ID type (invalid schema)
     *
     * <p>Declare an element. Specify the following: type="xsd:ID" default="alpha". Check that the declaration is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint01001m3() {
        assertCompilationFails("valueConstraint01001m3.xsd");
    }

    /**
     * no value constraint with a type derived from ID (valid schema)
     *
     * <p>Declare an element. Specify the following: type="derivedFromID". Check that the declaration is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m4() {
        assertCompiles("valueConstraint01001m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m4_document() throws Exception {
        validDocument("valueConstraint01001m4.xsd",
                "valueConstraint01001m4_p.xml", "valueconstraint01001m4-valueConstraint01001m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01001m4_validationCheck() throws Exception {
        validationCheck("valueConstraint01001m4.xsd", "valueConstraint01001m4_p.xml");
    }

    /**
     * fixed value constraint with a type derived from ID (invalid schema)
     *
     * <p>Declare an element. Specify the following: type="derivedFromID" fixed="alpha". Check that the declaration is
     * invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint01001m5() {
        assertCompilationFails("valueConstraint01001m5.xsd");
    }

    /**
     * default value constraint with a type derived from ID (invalid schema)
     *
     * <p>Declare an element. Specify the following: type="derivedFromID" default="alpha". Check that the declaration is
     * invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint01001m6() {
        assertCompilationFails("valueConstraint01001m6.xsd");
    }

    /**
     * fixed value constraint with string type (valid schema)
     *
     * <p>Declare an element. Specify the following: type="xsd:string" fixed="alpha". Check that the declaration is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m7() {
        assertCompiles("valueConstraint01001m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m7_document() throws Exception {
        validDocument("valueConstraint01001m7.xsd",
                "valueConstraint01001m7_p.xml", "valueconstraint01001m7-valueConstraint01001m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01001m7_validationCheck() throws Exception {
        validationCheck("valueConstraint01001m7.xsd", "valueConstraint01001m7_p.xml");
    }

    /**
     * default value constraint with string type (valid schema)
     *
     * <p>Declare an element. Specify the following: type="xsd:string" default="alpha". Check that the declaration is
     * valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m8() {
        assertCompiles("valueConstraint01001m8.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01001m8_document() throws Exception {
        validDocument("valueConstraint01001m8.xsd",
                "valueConstraint01001m8_p.xml", "valueconstraint01001m8-valueConstraint01001m8_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01001m8_validationCheck() throws Exception {
        validationCheck("valueConstraint01001m8.xsd", "valueConstraint01001m8_p.xml");
    }
}
