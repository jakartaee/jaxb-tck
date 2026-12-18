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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint01101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint01101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint01101mTest extends MultiSchemaTestSupport {

    public ValueConstraint01101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint01101m");
    }

    /**
     * fixed value is valid (valid schema)
     *
     * <p>For a string to be a valid default with respect to a type definition, if the type definition is a simple type
     * definition, then the string must be valid with respect to that definition. In the test the fixed value is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint01101m1() throws Exception {
        checkSignature("valueConstraint01101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01101m1_document() throws Exception {
        validDocument("valueConstraint01101m1.xsd",
                "valueConstraint01101m1_p.xml", "valueconstraint01101m1-valueConstraint01101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01101m1_validationCheck() throws Exception {
        validationCheck("valueConstraint01101m1.xsd", "valueConstraint01101m1_p.xml");
    }

    /**
     * fixed value is invalid for the local type definition (valid schema)
     *
     * <p>For a string to be a valid default with respect to a type definition, if the type definition is a simple type
     * definition, then the string must be valid with respect to that definition. In the test the fixed value is invalid
     * for the local type definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint01101m2() throws Exception {
        checkSignature("valueConstraint01101m2.xsd");
    }

    /**
     * default value is valid (valid schema)
     *
     * <p>For a string to be a valid default with respect to a type definition, if the type definition is a simple type
     * definition, then the string must be valid with respect to that definition. In the test the default value is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint01101m3() throws Exception {
        checkSignature("valueConstraint01101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint01101m3_document() throws Exception {
        validDocument("valueConstraint01101m3.xsd",
                "valueConstraint01101m3_p.xml", "valueconstraint01101m3-valueConstraint01101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint01101m3_validationCheck() throws Exception {
        validationCheck("valueConstraint01101m3.xsd", "valueConstraint01101m3_p.xml");
    }

    /**
     * default value is invalid for the local type definition (valid schema)
     *
     * <p>For a string to be a valid default with respect to a type definition, if the type definition is a simple type
     * definition, then the string must be valid with respect to that definition. In the test the default value is invalid
     * for the local type definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint01101m4() throws Exception {
        checkSignature("valueConstraint01101m4.xsd");
    }
}
