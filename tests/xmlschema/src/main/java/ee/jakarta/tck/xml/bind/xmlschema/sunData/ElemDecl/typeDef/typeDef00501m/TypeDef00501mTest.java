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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.typeDef.typeDef00501m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/typeDef/typeDef00501m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class TypeDef00501mTest extends MultiSchemaTestSupport {

    public TypeDef00501mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.typedef.typedef00501m");
    }

    /**
     * complexType and type are mutually exclusive (valid schema)
     *
     * <p>Declare an element using type . Declare another element with a complexType . Ensure the schema is valid
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void typedef00501m1() throws Exception {
        checkSignature("typeDef00501m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void typedef00501m1_document() throws Exception {
        validDocument("typeDef00501m1.xsd", "typeDef00501m1_p.xml", "typedef00501m1-typeDef00501m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void typedef00501m1_validationCheck() throws Exception {
        validationCheck("typeDef00501m1.xsd", "typeDef00501m1_p.xml");
    }

    /**
     * complexType and type are mutually exclusive (invalid schema)
     *
     * <p>Declare an element using type . Declare another element with a complexType . Set type attribute of the element.
     * Ensure the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void typedef00501m2() {
        assertCompilationFails("typeDef00501m2.xsd");
    }
}
