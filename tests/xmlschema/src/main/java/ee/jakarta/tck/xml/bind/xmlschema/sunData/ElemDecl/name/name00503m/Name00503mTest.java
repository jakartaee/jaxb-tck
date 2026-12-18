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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.name.name00503m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/name/name00503m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Name00503mTest extends MultiSchemaTestSupport {

    public Name00503mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.name.name00503m");
    }

    /**
     * element declaration with simple type (valid schema)
     *
     * <p>Declare an element using inline simple type definition. Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void name00503m1() {
        assertCompiles("name00503m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00503m1_document() throws Exception {
        validDocument("name00503m1.xsd", "name00503m1_p.xml", "name00503m1-name00503m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00503m1_validationCheck() throws Exception {
        validationCheck("name00503m1.xsd", "name00503m1_p.xml");
    }

    /**
     * element declaration with simple type when ref attribute is used (invalid schema)
     *
     * <p>Declare an element using inline simple type definition. Set its ref attribute. Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00503m2() {
        assertCompilationFails("name00503m2.xsd");
    }
}
