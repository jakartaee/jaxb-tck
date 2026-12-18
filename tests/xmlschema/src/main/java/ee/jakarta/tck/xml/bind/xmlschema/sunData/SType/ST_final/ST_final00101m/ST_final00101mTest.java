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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_final.ST_final00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_final/ST_final00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_final00101mTest extends MultiSchemaTestSupport {

    public ST_final00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_final.st_final00101m");
    }

    /**
     * derivation by restriction (invalid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("negative")
    public void st_final00101m1() {
        assertCompilationFails("ST_final00101m1.xsd");
    }

    /**
     * derivation by list (valid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("positive")
    public void st_final00101m2() {
        assertCompiles("ST_final00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_final00101m2_document() throws Exception {
        validDocument("ST_final00101m2.xsd", "ST_final00101m2_p.xml", "st_final00101m2-ST_final00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_final00101m2_validationCheck() throws Exception {
        validationCheck("ST_final00101m2.xsd", "ST_final00101m2_p.xml");
    }

    /**
     * derivation by union (valid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("positive")
    public void st_final00101m3() {
        assertCompiles("ST_final00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_final00101m3_document() throws Exception {
        validDocument("ST_final00101m3.xsd", "ST_final00101m3_p.xml", "st_final00101m3-ST_final00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_final00101m3_validationCheck() throws Exception {
        validationCheck("ST_final00101m3.xsd", "ST_final00101m3_p.xml");
    }

    /**
     * derivation by union (valid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("positive")
    public void st_final00101m4() {
        assertCompiles("ST_final00101m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_final00101m4_document() throws Exception {
        validDocument("ST_final00101m4.xsd", "ST_final00101m4_p.xml", "st_final00101m4-ST_final00101m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_final00101m4_validationCheck() throws Exception {
        validationCheck("ST_final00101m4.xsd", "ST_final00101m4_p.xml");
    }

    /**
     * derivation by union (valid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("positive")
    public void st_final00101m5() {
        assertCompiles("ST_final00101m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_final00101m5_document() throws Exception {
        validDocument("ST_final00101m5.xsd", "ST_final00101m5_p.xml", "st_final00101m5-ST_final00101m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_final00101m5_validationCheck() throws Exception {
        validationCheck("ST_final00101m5.xsd", "ST_final00101m5_p.xml");
    }

    /**
     * derivation by union (valid schema)
     *
     * <p>The explicit value restriction prevents further derivations by restriction (to yield a simple type).
     */
    @Test
    @Tag("positive")
    public void st_final00101m6() {
        assertCompiles("ST_final00101m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_final00101m6_document() throws Exception {
        validDocument("ST_final00101m6.xsd", "ST_final00101m6_p.xml", "st_final00101m6-ST_final00101m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_final00101m6_validationCheck() throws Exception {
        validationCheck("ST_final00101m6.xsd", "ST_final00101m6_p.xml");
    }
}
