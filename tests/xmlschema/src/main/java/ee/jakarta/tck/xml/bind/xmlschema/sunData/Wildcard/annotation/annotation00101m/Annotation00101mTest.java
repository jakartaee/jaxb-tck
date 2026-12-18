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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Wildcard.annotation.annotation00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Wildcard/annotation/annotation00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Wildcards">Wildcards</a>
 */
public class Annotation00101mTest extends MultiSchemaTestSupport {

    public Annotation00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcard.annotation.annotation00101m");
    }

    /**
     * human-targeted annotation for a wildcard schema component (anyAttribute) (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for a wildcard schema component (anyAttribute).
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotation00101m1() throws Exception {
        checkSignature("annotation00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotation00101m1_document() throws Exception {
        validDocument("annotation00101m1.xsd", "annotation00101m1_p.xml", "annotation00101m1-annotation00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotation00101m1_validationCheck() throws Exception {
        validationCheck("annotation00101m1.xsd", "annotation00101m1_p.xml");
    }

    /**
     * human-targeted double annotation for a wildcard schema component (anyAttribute) (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for a wildcard schema component (anyAttribute). The annotation is specified
     * twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m2() {
        assertCompilationFails("annotation00101m2.xsd");
    }

    /**
     * machine-targeted annotation for a wildcard schema component (anyAttribute) (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for a wildcard schema component (anyAttribute).
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotation00101m3() throws Exception {
        checkSignature("annotation00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotation00101m3_document() throws Exception {
        validDocument("annotation00101m3.xsd", "annotation00101m3_p.xml", "annotation00101m3-annotation00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotation00101m3_validationCheck() throws Exception {
        validationCheck("annotation00101m3.xsd", "annotation00101m3_p.xml");
    }

    /**
     * machine-targeted double annotation for a wildcard schema component (anyAttribute) (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for a wildcard schema component (anyAttribute). The annotation is specified
     * twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m4() {
        assertCompilationFails("annotation00101m4.xsd");
    }

    /**
     * human-targeted annotation for a wildcard schema component (any) (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for a wildcard schema component (any).
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotation00101m5() throws Exception {
        checkSignature("annotation00101m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotation00101m5_document() throws Exception {
        validDocument("annotation00101m5.xsd", "annotation00101m5_p.xml", "annotation00101m5-annotation00101m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotation00101m5_validationCheck() throws Exception {
        validationCheck("annotation00101m5.xsd", "annotation00101m5_p.xml");
    }

    /**
     * human-targeted double annotation for a wildcard schema component (any) (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for a wildcard schema component (any). The annotation is specified twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m6() {
        assertCompilationFails("annotation00101m6.xsd");
    }

    /**
     * machine-targeted annotation for a wildcard schema component (any) (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for a wildcard schema component (any).
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotation00101m7() throws Exception {
        checkSignature("annotation00101m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotation00101m7_document() throws Exception {
        validDocument("annotation00101m7.xsd", "annotation00101m7_p.xml", "annotation00101m7-annotation00101m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotation00101m7_validationCheck() throws Exception {
        validationCheck("annotation00101m7.xsd", "annotation00101m7_p.xml");
    }

    /**
     * machine-targeted double annotation for a wildcard schema component (any) (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for a wildcard schema component (any). The annotation is specified twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m8() {
        assertCompilationFails("annotation00101m8.xsd");
    }
}
