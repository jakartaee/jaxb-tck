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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.abstract_.abstract00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/abstract/abstract00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Abstract00201mTest extends MultiSchemaTestSupport {

    public Abstract00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.abstract_.abstract00201m");
    }

    /**
     * use abstarct explicitly set to true (valid schema)
     *
     * <p>Declare an element with abstarct explicitly set to true. Try to use it in the xml document.
     */
    @Test
    @Tag("positive")
    public void abstract00201m1() {
        assertCompiles("abstract00201m1.xsd");
    }

    /**
     * use abstarct explicitly set to false (valid schema)
     *
     * <p>Declare an element with abstarct explicitly set to false. Try to use it in the xml document.
     */
    @Test
    @Tag("positive")
    public void abstract00201m2() {
        assertCompiles("abstract00201m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void abstract00201m2_document() throws Exception {
        validDocument("abstract00201m2.xsd", "abstract00201m2_p.xml", "abstract00201m2-abstract00201m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void abstract00201m2_validationCheck() throws Exception {
        validationCheck("abstract00201m2.xsd", "abstract00201m2_p.xml");
    }

    /**
     * use default value of the attribute abstract (valid schema)
     *
     * <p>Declare an element with default value of the attribute abstract. Try to use it in the xml document.
     */
    @Test
    @Tag("positive")
    public void abstract00201m3() {
        assertCompiles("abstract00201m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void abstract00201m3_document() throws Exception {
        validDocument("abstract00201m3.xsd", "abstract00201m3_p.xml", "abstract00201m3-abstract00201m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void abstract00201m3_validationCheck() throws Exception {
        validationCheck("abstract00201m3.xsd", "abstract00201m3_p.xml");
    }
}
