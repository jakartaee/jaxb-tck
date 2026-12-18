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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Schema.annotations.annotations00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Schema/annotations/annotations00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Schemas">Schemas</a>
 */
public class Annotations00101mTest extends MultiSchemaTestSupport {

    public Annotations00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.schema.annotations.annotations00101m");
    }

    /**
     * human-targeted annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for the schema itself.
     */
    @Test
    @Tag("positive")
    public void annotations00101m1() {
        assertCompiles("annotations00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m1_document() throws Exception {
        validDocument("annotations00101m1.xsd",
                "annotations00101m1_p.xml", "annotations00101m1-annotations00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m1_validationCheck() throws Exception {
        validationCheck("annotations00101m1.xsd", "annotations00101m1_p.xml");
    }

    /**
     * human-targeted double annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for the schema itself. The annotation is specified twice.
     */
    @Test
    @Tag("positive")
    public void annotations00101m2() {
        assertCompiles("annotations00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m2_document() throws Exception {
        validDocument("annotations00101m2.xsd",
                "annotations00101m2_p.xml", "annotations00101m2-annotations00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m2_validationCheck() throws Exception {
        validationCheck("annotations00101m2.xsd", "annotations00101m2_p.xml");
    }

    /**
     * human-targeted placed at the end annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for the schema itself. The annotation is placed at the end.
     */
    @Test
    @Tag("positive")
    public void annotations00101m3() {
        assertCompiles("annotations00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m3_document() throws Exception {
        validDocument("annotations00101m3.xsd",
                "annotations00101m3_p.xml", "annotations00101m3-annotations00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m3_validationCheck() throws Exception {
        validationCheck("annotations00101m3.xsd", "annotations00101m3_p.xml");
    }

    /**
     * machine-targeted annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for the schema itself.
     */
    @Test
    @Tag("positive")
    public void annotations00101m4() {
        assertCompiles("annotations00101m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m4_document() throws Exception {
        validDocument("annotations00101m4.xsd",
                "annotations00101m4_p.xml", "annotations00101m4-annotations00101m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m4_validationCheck() throws Exception {
        validationCheck("annotations00101m4.xsd", "annotations00101m4_p.xml");
    }

    /**
     * machine-targeted double annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for the schema itself. The annotation is specified twice.
     */
    @Test
    @Tag("positive")
    public void annotations00101m5() {
        assertCompiles("annotations00101m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m5_document() throws Exception {
        validDocument("annotations00101m5.xsd",
                "annotations00101m5_p.xml", "annotations00101m5-annotations00101m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m5_validationCheck() throws Exception {
        validationCheck("annotations00101m5.xsd", "annotations00101m5_p.xml");
    }

    /**
     * machine-targeted placed at the end annotation for the schema itself (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for the schema itself. The annotation is placed at the end.
     */
    @Test
    @Tag("positive")
    public void annotations00101m6() {
        assertCompiles("annotations00101m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotations00101m6_document() throws Exception {
        validDocument("annotations00101m6.xsd",
                "annotations00101m6_p.xml", "annotations00101m6-annotations00101m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotations00101m6_validationCheck() throws Exception {
        validationCheck("annotations00101m6.xsd", "annotations00101m6_p.xml");
    }
}
