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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.nillable.nillable00302m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/nillable/nillable00302m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Nillable00302mTest extends MultiSchemaTestSupport {

    public Nillable00302mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.nillable.nillable00302m");
    }

    /**
     * the element information item must have no element information children if nil is specified (valid schema)
     *
     * <p>Declare a nillable element of a complex type. Set the element to be nil . Negative case tries to have children.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nillable00302m() throws Exception {
        checkSignature("nillable00302m.xsd");
    }

    /**
     * Legacy test case: nillable00302m1_p
     */
    @Test
    @Tag("positive")
    public void nillable00302m_document() throws Exception {
        validDocument("nillable00302m.xsd", "nillable00302m1_p.xml", "nillable00302m-nillable00302m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nillable00302m_validationCheck() throws Exception {
        validationCheck("nillable00302m.xsd", "nillable00302m1_p.xml");
    }
}
