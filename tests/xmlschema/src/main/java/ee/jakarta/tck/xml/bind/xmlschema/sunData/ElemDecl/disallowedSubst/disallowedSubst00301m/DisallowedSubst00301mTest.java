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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.disallowedSubst.disallowedSubst00301m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/disallowedSubst/disallowedSubst00301m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class DisallowedSubst00301mTest extends MultiSchemaTestSupport {

    public DisallowedSubst00301mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.disallowedsubst.disallowedsubst00301m");
    }

    /**
     * substitution is allowed (valid schema)
     *
     * <p>The blocking constraint must not contain substitution for an element declaration to be validly substituteable
     * for another element declaration. In the test any substitution for element Head is allowed.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00301m1() throws Exception {
        checkSignature("disallowedSubst00301m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00301m1_document() throws Exception {
        validDocument("disallowedSubst00301m1.xsd",
                "disallowedSubst00301m1_p.xml", "disallowedsubst00301m1-disallowedSubst00301m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00301m1_validationCheck() throws Exception {
        validationCheck("disallowedSubst00301m1.xsd", "disallowedSubst00301m1_p.xml");
    }

    /**
     * substitution is disallowed (valid schema)
     *
     * <p>The blocking constraint must not contain substitution for an element declaration to be validly substituteable
     * for another element declaration. In the test any substitution for element Head is disallowed.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00301m2() throws Exception {
        checkSignature("disallowedSubst00301m2.xsd");
    }
}
