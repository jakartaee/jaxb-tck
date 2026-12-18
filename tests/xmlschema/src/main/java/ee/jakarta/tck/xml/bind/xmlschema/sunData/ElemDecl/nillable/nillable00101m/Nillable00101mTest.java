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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.nillable.nillable00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/nillable/nillable00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Nillable00101mTest extends MultiSchemaTestSupport {

    public Nillable00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.nillable.nillable00101m");
    }

    /**
     * nillable=false (positive case) (valid schema)
     *
     * <p>Define nillable element with content type which requires content. Try nillable=false.
     */
    @Test
    @Tag("positive")
    public void nillable00101m1() {
        assertCompiles("nillable00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void nillable00101m1_document() throws Exception {
        validDocument("nillable00101m1.xsd", "nillable00101m1_p.xml", "nillable00101m1-nillable00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nillable00101m1_validationCheck() throws Exception {
        validationCheck("nillable00101m1.xsd", "nillable00101m1_p.xml");
    }

    /**
     * nillable=false (negative case) (valid schema)
     *
     * <p>Define nillable element with content type which requires content. Try nillable=false.
     */
    @Test
    @Tag("positive")
    public void nillable00101m2() {
        assertCompiles("nillable00101m2.xsd");
    }
}
