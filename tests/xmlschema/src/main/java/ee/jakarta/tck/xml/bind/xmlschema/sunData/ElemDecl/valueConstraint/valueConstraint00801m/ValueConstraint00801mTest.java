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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.valueConstraint.valueConstraint00801m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/valueConstraint/valueConstraint00801m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class ValueConstraint00801mTest extends MultiSchemaTestSupport {

    public ValueConstraint00801mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.valueconstraint.valueconstraint00801m");
    }

    /**
     * value of mixed content type must match the fixed value (valid schema)
     *
     * <p>If the {content type} of the actual type definition is mixed, then the initial value of the item must match the
     * canonical lexical representation of the {value constraint} value. In the test, the value of the item does not match
     * the specified fixed value.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void valueconstraint00801m1() throws Exception {
        checkSignature("valueConstraint00801m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void valueconstraint00801m1_document() throws Exception {
        validDocument("valueConstraint00801m1.xsd",
                "valueConstraint00801m1_p.xml", "valueconstraint00801m1-valueConstraint00801m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void valueconstraint00801m1_validationCheck() throws Exception {
        validationCheck("valueConstraint00801m1.xsd", "valueConstraint00801m1_p.xml");
    }
}
