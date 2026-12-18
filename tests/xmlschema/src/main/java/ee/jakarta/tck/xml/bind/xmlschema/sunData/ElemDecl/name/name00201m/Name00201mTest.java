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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.name.name00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/name/name00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Name00201mTest extends MultiSchemaTestSupport {

    public Name00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.name.name00201m");
    }

    /**
     * complexType definitions and element declarations have different symbol spaces. (valid schema)
     *
     * <p>Declare an element. Define a complexType with the same name. Check that there is no name clash.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00201m1() throws Exception {
        checkSignature("name00201m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00201m1_document() throws Exception {
        validDocument("name00201m1.xsd", "name00201m1_p.xml", "name00201m1-name00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00201m1_validationCheck() throws Exception {
        validationCheck("name00201m1.xsd", "name00201m1_p.xml");
    }

    /**
     * simpleType definitions and element declarations have different symbol spaces. (valid schema)
     *
     * <p>Declare an element. Define a simpleType with the same name. Check that there is no name clash.
     */
    @Test
    @Tag("positive")
    public void name00201m2() {
        assertCompiles("name00201m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00201m2_document() throws Exception {
        validDocument("name00201m2.xsd", "name00201m2_p.xml", "name00201m2-name00201m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00201m2_validationCheck() throws Exception {
        validationCheck("name00201m2.xsd", "name00201m2_p.xml");
    }
}
