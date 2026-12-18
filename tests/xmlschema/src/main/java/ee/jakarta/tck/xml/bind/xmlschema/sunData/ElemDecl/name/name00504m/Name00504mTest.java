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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.name.name00504m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/name/name00504m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Name00504mTest extends MultiSchemaTestSupport {

    public Name00504mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.name.name00504m");
    }

    /**
     * element declaration with key (valid schema)
     *
     * <p>Declare an element with key . Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void name00504m1() {
        assertCompiles("name00504m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00504m1_document() throws Exception {
        validDocument("name00504m1.xsd", "name00504m1_p.xml", "name00504m1-name00504m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00504m1_validationCheck() throws Exception {
        validationCheck("name00504m1.xsd", "name00504m1_p.xml");
    }

    /**
     * element declaration with key when ref attribute is used (invalid schema)
     *
     * <p>Declare an element with key . Set its ref attribute. Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00504m2() {
        assertCompilationFails("name00504m2.xsd");
    }

    /**
     * element declaration with unique (valid schema)
     *
     * <p>Declare an element with unique . Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    public void name00504m3() {
        assertCompiles("name00504m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00504m3_document() throws Exception {
        validDocument("name00504m3.xsd", "name00504m3_p.xml", "name00504m3-name00504m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00504m3_validationCheck() throws Exception {
        validationCheck("name00504m3.xsd", "name00504m3_p.xml");
    }

    /**
     * element declaration with unique when ref attribute is used (invalid schema)
     *
     * <p>Declare an element with unique . Set its ref attribute. Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00504m4() {
        assertCompilationFails("name00504m4.xsd");
    }
}
