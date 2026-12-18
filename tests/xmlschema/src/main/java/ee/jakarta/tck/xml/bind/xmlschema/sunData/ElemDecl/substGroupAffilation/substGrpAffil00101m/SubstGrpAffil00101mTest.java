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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.substGroupAffilation.substGrpAffil00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/substGroupAffilation/substGrpAffil00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class SubstGrpAffil00101mTest extends MultiSchemaTestSupport {

    public SubstGrpAffil00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.substgroupaffilation.substgrpaffil00101m");
    }

    /**
     * General check of the {substitution group affiliation} property. (valid schema)
     *
     * <p>Define two elements within one substitution group and one outside the group.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpaffil00101m() throws Exception {
        checkSignature("substGrpAffil00101m.xsd");
    }

    /**
     * Legacy test case: substGrpAffil00101m1_p
     */
    @Test
    @Tag("positive")
    public void substgrpaffil00101m_document() throws Exception {
        validDocument("substGrpAffil00101m.xsd",
                "substGrpAffil00101m1_p.xml", "substgrpaffil00101m-substGrpAffil00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpaffil00101m_validationCheck() throws Exception {
        validationCheck("substGrpAffil00101m.xsd", "substGrpAffil00101m1_p.xml");
    }
}
