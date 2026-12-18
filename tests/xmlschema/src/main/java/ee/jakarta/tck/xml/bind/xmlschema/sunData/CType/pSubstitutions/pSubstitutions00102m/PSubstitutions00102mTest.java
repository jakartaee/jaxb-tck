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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.pSubstitutions.pSubstitutions00102m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/pSubstitutions/pSubstitutions00102m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class PSubstitutions00102mTest extends MultiSchemaTestSupport {

    public PSubstitutions00102mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.psubstitutions.psubstitutions00102m");
    }

    /**
     * {prohibited substitutions} is extension (valid schema)
     *
     * <p>{prohibited substitutions} determine whether an element declaration appearing in a *content model* is prevented
     * from additionally *validating* element items with an xsi:type (p.2.6.1) attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void psubstitutions00102m() throws Exception {
        checkSignature("pSubstitutions00102m.xsd");
    }

    /**
     * Legacy test case: pSubstitutions00102m1_p
     */
    @Test
    @Tag("positive")
    public void psubstitutions00102m_document() throws Exception {
        validDocument("pSubstitutions00102m.xsd",
                "pSubstitutions00102m1_p.xml", "psubstitutions00102m-pSubstitutions00102m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void psubstitutions00102m_validationCheck() throws Exception {
        validationCheck("pSubstitutions00102m.xsd", "pSubstitutions00102m1_p.xml");
    }
}
