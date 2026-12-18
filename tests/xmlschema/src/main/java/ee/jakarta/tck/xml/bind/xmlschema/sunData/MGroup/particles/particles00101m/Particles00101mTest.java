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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.MGroup.particles.particles00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/MGroup/particles/particles00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Model_Groups">Model_Groups</a>
 */
public class Particles00101mTest extends MultiSchemaTestSupport {

    public Particles00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.mgroup.particles.particles00101m");
    }

    /**
     * {particles}: 1 &lt;element&gt; (valid schema)
     *
     * <p>The {particles} of 'all' must be &lt;element&gt;.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particles00101m1() throws Exception {
        checkSignature("particles00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void particles00101m1_document() throws Exception {
        validDocument("particles00101m1.xsd", "particles00101m1_p.xml", "particles00101m1-particles00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particles00101m1_validationCheck() throws Exception {
        validationCheck("particles00101m1.xsd", "particles00101m1_p.xml");
    }

    /**
     * {particles}: 2 &lt;element&gt; (valid schema)
     *
     * <p>The {particles} of 'all' must be &lt;element&gt;.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particles00101m2() throws Exception {
        checkSignature("particles00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void particles00101m2_document() throws Exception {
        validDocument("particles00101m2.xsd", "particles00101m2_p.xml", "particles00101m2-particles00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particles00101m2_validationCheck() throws Exception {
        validationCheck("particles00101m2.xsd", "particles00101m2_p.xml");
    }
}
