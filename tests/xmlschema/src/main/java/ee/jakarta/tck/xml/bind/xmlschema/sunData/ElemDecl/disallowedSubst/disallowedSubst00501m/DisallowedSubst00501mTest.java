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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.disallowedSubst.disallowedSubst00501m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/disallowedSubst/disallowedSubst00501m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class DisallowedSubst00501mTest extends MultiSchemaTestSupport {

    public DisallowedSubst00501mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.disallowedsubst.disallowedsubst00501m");
    }

    /**
     * no blocking constraints (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Blockong constraints of the first element is empty, so the second element is substitutable for the first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00501m1() throws Exception {
        checkSignature("disallowedSubst00501m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00501m1_document() throws Exception {
        validDocument("disallowedSubst00501m1.xsd",
                "disallowedSubst00501m1_p.xml", "disallowedsubst00501m1-disallowedSubst00501m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00501m1_validationCheck() throws Exception {
        validationCheck("disallowedSubst00501m1.xsd", "disallowedSubst00501m1_p.xml");
    }

    /**
     * restriction is blocked (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Blockong constraints of the first element contain 'restriction', so the second element is not substitutable for the
     * first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00501m2() throws Exception {
        checkSignature("disallowedSubst00501m2.xsd");
    }
}
