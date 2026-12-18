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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.typeDef.typeDef01202m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/typeDef/typeDef01202m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class TypeDef01202mTest extends MultiSchemaTestSupport {

    public TypeDef01202mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.typedef.typedef01202m");
    }

    /**
     * element of a simple type has noNamespaceSchemaLocation, type and nil attributes (valid schema)
     *
     * <p>If the type definition is a simple type definition, then the element information item's attributes must be
     * empty, excepting those whose namespace name is identical to http://www.w3.org/2001/XMLSchema-instance and whose
     * local name is one of type , nil , schemaLocation or noNamespaceSchemaLocation . The negative case uses an element
     * with an extra attribute.
     */
    @Test
    @Tag("positive")
    public void typedef01202m1() {
        assertCompiles("typeDef01202m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void typedef01202m1_document() throws Exception {
        validDocument("typeDef01202m1.xsd", "typeDef01202m1_p.xml", "typedef01202m1-typeDef01202m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void typedef01202m1_validationCheck() throws Exception {
        validationCheck("typeDef01202m1.xsd", "typeDef01202m1_p.xml");
    }
}
