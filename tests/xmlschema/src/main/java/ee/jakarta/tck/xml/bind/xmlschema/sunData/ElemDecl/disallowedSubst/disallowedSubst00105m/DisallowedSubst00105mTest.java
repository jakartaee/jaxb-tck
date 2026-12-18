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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.disallowedSubst.disallowedSubst00105m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/disallowedSubst/disallowedSubst00105m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class DisallowedSubst00105mTest extends MultiSchemaTestSupport {

    public DisallowedSubst00105mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.disallowedsubst.disallowedsubst00105m");
    }

    /**
     * Blocking any extension. (valid schema)
     *
     * <p>Define an element within a substitution group headed by another element. The first element has a type extended
     * from the type of the head. Block (disallow) an extension of the head. Try to substitute the head element with the
     * first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00105m() throws Exception {
        checkSignature("disallowedSubst00105m.xsd");
    }

    /**
     * Legacy test case: disallowedSubst00105m1_p
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00105m_document() throws Exception {
        validDocument("disallowedSubst00105m.xsd",
                "disallowedSubst00105m1_p.xml", "disallowedsubst00105m-disallowedSubst00105m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00105m_validationCheck() throws Exception {
        validationCheck("disallowedSubst00105m.xsd", "disallowedSubst00105m1_p.xml");
    }
}
