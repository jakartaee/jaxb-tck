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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.typeDef.typeDef01401m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/typeDef/typeDef01401m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class TypeDef01401mTest extends MultiSchemaTestSupport {

    public TypeDef01401mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.typedef.typedef01401m");
    }

    /**
     * normalized value must be valid with respect to the type definition (valid schema)
     *
     * <p>If the element information item of a simple type is not nil, then its normalized value must be valid with
     * respect to the type definition. Negative case uses invalid value.
     */
    @Test
    @Tag("positive")
    public void typedef01401m1() {
        assertCompiles("typeDef01401m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void typedef01401m1_document() throws Exception {
        validDocument("typeDef01401m1.xsd", "typeDef01401m1_p.xml", "typedef01401m1-typeDef01401m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void typedef01401m1_validationCheck() throws Exception {
        validationCheck("typeDef01401m1.xsd", "typeDef01401m1_p.xml");
    }
}
