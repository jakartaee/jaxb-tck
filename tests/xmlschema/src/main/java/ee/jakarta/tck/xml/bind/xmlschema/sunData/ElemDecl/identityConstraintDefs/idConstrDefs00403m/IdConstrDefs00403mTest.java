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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.identityConstraintDefs.idConstrDefs00403m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/identityConstraintDefs/idConstrDefs00403m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class IdConstrDefs00403mTest extends MultiSchemaTestSupport {

    public IdConstrDefs00403mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.identityconstraintdefs.idconstrdefs00403m");
    }

    /**
     * derived IDREFS must refer to IDs that are defined (valid schema)
     *
     * <p>Declare an attribute of a type derived from ID. Declare an attribute of a type derived from IDREFS. Ensure that
     * the second attribute is not allowed to refer to a values that are not defined by the first attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idconstrdefs00403m() throws Exception {
        checkSignature("idConstrDefs00403m.xsd");
    }

    /**
     * Legacy test case: idConstrDefs00403m1_p
     */
    @Test
    @Tag("positive")
    public void idconstrdefs00403m_document() throws Exception {
        validDocument("idConstrDefs00403m.xsd",
                "idConstrDefs00403m1_p.xml", "idconstrdefs00403m-idConstrDefs00403m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idconstrdefs00403m_validationCheck() throws Exception {
        validationCheck("idConstrDefs00403m.xsd", "idConstrDefs00403m1_p.xml");
    }
}
