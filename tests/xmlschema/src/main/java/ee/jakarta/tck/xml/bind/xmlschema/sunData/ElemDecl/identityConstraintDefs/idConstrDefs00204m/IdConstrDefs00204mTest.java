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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.identityConstraintDefs.idConstrDefs00204m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/identityConstraintDefs/idConstrDefs00204m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class IdConstrDefs00204mTest extends MultiSchemaTestSupport {

    public IdConstrDefs00204mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.identityconstraintdefs.idconstrdefs00204m");
    }

    /**
     * keyref must refer to a key that is defined (valid schema)
     *
     * <p>Define a key identity constraint. Define a keyref to that key. Ensure that the keyref field is not allowed to
     * refer to a key that is not defined.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idconstrdefs00204m() throws Exception {
        checkSignature("idConstrDefs00204m.xsd");
    }

    /**
     * Legacy test case: idConstrDefs00204m1_p
     */
    @Test
    @Tag("positive")
    public void idconstrdefs00204m_document() throws Exception {
        validDocument("idConstrDefs00204m.xsd",
                "idConstrDefs00204m1_p.xml", "idconstrdefs00204m-idConstrDefs00204m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idconstrdefs00204m_validationCheck() throws Exception {
        validationCheck("idConstrDefs00204m.xsd", "idConstrDefs00204m1_p.xml");
    }
}
