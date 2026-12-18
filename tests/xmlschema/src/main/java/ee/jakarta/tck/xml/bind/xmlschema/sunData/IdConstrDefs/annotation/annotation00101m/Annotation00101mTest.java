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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.IdConstrDefs.annotation.annotation00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/IdConstrDefs/annotation/annotation00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class Annotation00101mTest extends MultiSchemaTestSupport {

    public Annotation00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.idconstrdefs.annotation.annotation00101m");
    }

    /**
     * human-targeted annotation for an Identity-constraint Definition (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for an Identity-constraint Definition.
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
     * human-targeted misplaced annotation for an Identity-constraint Definition (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for an Identity-constraint Definition. The annotation is misplaced.
     */
    @Test
    @Tag("negative")
    public void annotation00101m2() {
        assertCompilationFails("annotation00101m2.xsd");
    }

    /**
     * human-targeted double annotation for an Identity-constraint Definition (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * human-targeted annotation is provided for an Identity-constraint Definition. The annotation is specified twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m3() {
        assertCompilationFails("annotation00101m3.xsd");
    }

    /**
     * machine-targeted annotation for an Identity-constraint Definition (valid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for an Identity-constraint Definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotation00101m4() throws Exception {
        checkSignature("annotation00101m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void annotation00101m4_document() throws Exception {
        validDocument("annotation00101m4.xsd", "annotation00101m4_p.xml", "annotation00101m4-annotation00101m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void annotation00101m4_validationCheck() throws Exception {
        validationCheck("annotation00101m4.xsd", "annotation00101m4_p.xml");
    }

    /**
     * machine-targeted misplaced annotation for an Identity-constraint Definition (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for an Identity-constraint Definition. The annotation is misplaced.
     */
    @Test
    @Tag("negative")
    public void annotation00101m5() {
        assertCompilationFails("annotation00101m5.xsd");
    }

    /**
     * machine-targeted double annotation for an Identity-constraint Definition (invalid schema)
     *
     * <p>Annotations provide for human- and machine-targeted annotations of schema components. In the test the
     * machine-targeted annotation is provided for an Identity-constraint Definition. The annotation is specified twice.
     */
    @Test
    @Tag("negative")
    public void annotation00101m6() {
        assertCompilationFails("annotation00101m6.xsd");
    }
}
