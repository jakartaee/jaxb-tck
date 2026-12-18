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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.identityConstraintDefs.idConstrDefs00501m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/identityConstraintDefs/idConstrDefs00501m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class IdConstrDefs00501mTest extends MultiSchemaTestSupport {

    public IdConstrDefs00501mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.identityconstraintdefs.idconstrdefs00501m");
    }

    /**
     * there must be no multiply-defined ID (valid schema)
     *
     * <p>Declare an attribute of a type derived from ID. Ensure that two element information items may not have that
     * attributes with the same values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idconstrdefs00501m() throws Exception {
        checkSignature("idConstrDefs00501m.xsd");
    }

    /**
     * Legacy test case: idConstrDefs00501m1_p
     */
    @Test
    @Tag("positive")
    public void idconstrdefs00501m_document() throws Exception {
        validDocument("idConstrDefs00501m.xsd",
                "idConstrDefs00501m1_p.xml", "idconstrdefs00501m-idConstrDefs00501m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idconstrdefs00501m_validationCheck() throws Exception {
        validationCheck("idConstrDefs00501m.xsd", "idConstrDefs00501m1_p.xml");
    }
}
