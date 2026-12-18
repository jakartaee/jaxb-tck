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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.substGroupAffilation.substGrpAffil00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/substGroupAffilation/substGrpAffil00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class SubstGrpAffil00201mTest extends MultiSchemaTestSupport {

    public SubstGrpAffil00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.substgroupaffilation.substgrpaffil00201m");
    }

    /**
     * Substitution group memebership is transitive but not symmetric. (valid schema)
     *
     * <p>Define an element within a substitution group of another one. Then the last one within another group. Check the
     * following: 1. the first element substitutes the element of the second group 2. the second element doesn't
     * substitute the first one
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpaffil00201m() throws Exception {
        checkSignature("substGrpAffil00201m.xsd");
    }

    /**
     * Legacy test case: substGrpAffil00201m1_p
     */
    @Test
    @Tag("positive")
    public void substgrpaffil00201m_document() throws Exception {
        validDocument("substGrpAffil00201m.xsd",
                "substGrpAffil00201m1_p.xml", "substgrpaffil00201m-substGrpAffil00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpaffil00201m_validationCheck() throws Exception {
        validationCheck("substGrpAffil00201m.xsd", "substGrpAffil00201m1_p.xml");
    }
}
