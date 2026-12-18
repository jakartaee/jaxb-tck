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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00501m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00501m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00501mTest extends MultiSchemaTestSupport {

    public ValueConstraint00501mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00501m");
    }

    /**
     * fixed value is valid (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the fixed value is
     * valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m1() throws Exception {
        checkSignature("valueConstraint00501m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00501m1_document() throws Exception {
        validDocument("valueConstraint00501m1.xsd",
                "valueConstraint00501m1_p.xml", "valueconstraint00501m1-valueConstraint00501m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00501m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00501m1.xsd", "valueConstraint00501m1_p.xml");
    }

    /**
     * fixed value is valid (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the fixed value is
     * valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m2() throws Exception {
        checkSignature("valueConstraint00501m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00501m2_document() throws Exception {
        validDocument("valueConstraint00501m2.xsd",
                "valueConstraint00501m2_p.xml", "valueconstraint00501m2-valueConstraint00501m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00501m2_validationCheck() throws Exception {
        validationCheck("valueConstraint00501m2.xsd", "valueConstraint00501m2_p.xml");
    }

    /**
     * fixed value is invalid for the local type definition (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the fixed value is
     * invalid for the local type definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m3() throws Exception {
        checkSignature("valueConstraint00501m3.xsd");
    }

    /**
     * default value is valid (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the default value is
     * valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m4() throws Exception {
        checkSignature("valueConstraint00501m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00501m4_document() throws Exception {
        validDocument("valueConstraint00501m4.xsd",
                "valueConstraint00501m4_p.xml", "valueconstraint00501m4-valueConstraint00501m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00501m4_validationCheck() throws Exception {
        validationCheck("valueConstraint00501m4.xsd", "valueConstraint00501m4_p.xml");
    }

    /**
     * default value is valid (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the default value is
     * valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m5() throws Exception {
        checkSignature("valueConstraint00501m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00501m5_document() throws Exception {
        validDocument("valueConstraint00501m5.xsd",
                "valueConstraint00501m5_p.xml", "valueconstraint00501m5-valueConstraint00501m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00501m5_validationCheck() throws Exception {
        validationCheck("valueConstraint00501m5.xsd", "valueConstraint00501m5_p.xml");
    }

    /**
     * default value is invalid for the local type definition (valid schema)
     *
     * <p>If the declaration has a {value constraint}, the item has neither element nor character [children] and xsi:nil
     * is not specified, the actual type definition is a local type definition then the lexical representation of the
     * {value constraint} value must be a valid default for the actual type definition . In the test the default value is
     * invalid for the local type definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00501m6() throws Exception {
        checkSignature("valueConstraint00501m6.xsd");
    }
}
