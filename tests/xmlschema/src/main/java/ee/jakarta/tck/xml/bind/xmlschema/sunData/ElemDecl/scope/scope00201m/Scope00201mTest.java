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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.scope.scope00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/scope/scope00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Scope00201mTest extends MultiSchemaTestSupport {

    public Scope00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.scope.scope00201m");
    }

    /**
     * Locally scoped element (positive case). (valid schema)
     *
     * <p>Using localy scoped element within the complex type.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void scope00201m1() throws Exception {
        checkSignature("scope00201m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void scope00201m1_document() throws Exception {
        validDocument("scope00201m1.xsd", "scope00201m1_p.xml", "scope00201m1-scope00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void scope00201m1_validationCheck() throws Exception {
        validationCheck("scope00201m1.xsd", "scope00201m1_p.xml");
    }

    /**
     * Locally scoped element (negative case). (invalid schema)
     *
     * <p>Using localy scoped element within the complex type.
     */
    @Test
    @Tag("negative")
    public void scope00201m2() {
        assertCompilationFails("scope00201m2.xsd");
    }
}
