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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00301m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00301m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00301mTest extends MultiSchemaTestSupport {

    public ValueConstraint00301mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00301m");
    }

    /**
     * only default is present (valid schema)
     *
     * <p>Define an element. Set default="0". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00301m1() {
        assertCompiles("valueConstraint00301m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00301m1_document() throws Exception {
        validDocument("valueConstraint00301m1.xsd",
                "valueConstraint00301m1_p.xml", "valueconstraint00301m1-valueConstraint00301m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00301m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00301m1.xsd", "valueConstraint00301m1_p.xml");
    }

    /**
     * only fixed is present (valid schema)
     *
     * <p>Define an element. Set fixed="0". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00301m2() {
        assertCompiles("valueConstraint00301m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00301m2_document() throws Exception {
        validDocument("valueConstraint00301m2.xsd",
                "valueConstraint00301m2_p.xml", "valueconstraint00301m2-valueConstraint00301m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00301m2_validationCheck() throws Exception {
        validationCheck("valueConstraint00301m2.xsd", "valueConstraint00301m2_p.xml");
    }

    /**
     * both default and fixed have identical values (invalid schema)
     *
     * <p>Define an element. Set default="0" fixed="0". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00301m3() {
        assertCompilationFails("valueConstraint00301m3.xsd");
    }

    /**
     * default and fixed have different values 0 and 1 respectively (invalid schema)
     *
     * <p>Define an element. Set default="0" fixed="1". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00301m4() {
        assertCompilationFails("valueConstraint00301m4.xsd");
    }

    /**
     * default and fixed have different values 1 and 0 respectively (invalid schema)
     *
     * <p>Define an element. Set default="1" fixed="0". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00301m5() {
        assertCompilationFails("valueConstraint00301m5.xsd");
    }
}
