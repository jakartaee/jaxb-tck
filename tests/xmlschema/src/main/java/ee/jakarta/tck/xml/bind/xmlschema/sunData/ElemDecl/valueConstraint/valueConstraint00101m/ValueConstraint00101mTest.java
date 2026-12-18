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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00101mTest extends MultiSchemaTestSupport {

    public ValueConstraint00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00101m");
    }

    /**
     * Validation of the default value attribute (positive case). (valid schema)
     *
     * <p>Define an elements with default value defined. Ensure that the value is validated.
     */
    @Test
    @Tag("positive")
    public void valueconstraint00101m1() {
        assertCompiles("valueConstraint00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00101m1_document() throws Exception {
        validDocument("valueConstraint00101m1.xsd",
                "valueConstraint00101m1_p.xml", "valueconstraint00101m1-valueConstraint00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00101m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00101m1.xsd", "valueConstraint00101m1_p.xml");
    }

    /**
     * Validation of the default value attribute (negative case). (invalid schema)
     *
     * <p>Define an elements with default value defined. Ensure that the value is validated.
     */
    @Test
    @Tag("negative")
    public void valueconstraint00101m2() {
        assertCompilationFails("valueConstraint00101m2.xsd");
    }
}
