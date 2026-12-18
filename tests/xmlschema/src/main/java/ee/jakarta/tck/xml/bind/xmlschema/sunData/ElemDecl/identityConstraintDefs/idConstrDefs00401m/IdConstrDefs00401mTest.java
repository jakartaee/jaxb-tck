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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.identityConstraintDefs.idConstrDefs00401m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/identityConstraintDefs/idConstrDefs00401m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class IdConstrDefs00401mTest extends MultiSchemaTestSupport {

    public IdConstrDefs00401mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.identityconstraintdefs.idconstrdefs00401m");
    }

    /**
     * derived IDREF must refer to an ID that is defined (cyclic) (valid schema)
     *
     * <p>Declare an attribute of a type derived from ID. Declare an attribute of a type derived from IDREF. Ensure that
     * the second attribute is allowed to refer to a value that is defined by the first attribute defined in the same
     * element information item.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idconstrdefs00401m() throws Exception {
        checkSignature("idConstrDefs00401m.xsd");
    }

    /**
     * Legacy test case: idConstrDefs00401m1_p
     */
    @Test
    @Tag("positive")
    public void idconstrdefs00401m_document() throws Exception {
        validDocument("idConstrDefs00401m.xsd",
                "idConstrDefs00401m1_p.xml", "idconstrdefs00401m-idConstrDefs00401m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idconstrdefs00401m_validationCheck() throws Exception {
        validationCheck("idConstrDefs00401m.xsd", "idConstrDefs00401m1_p.xml");
    }
}
