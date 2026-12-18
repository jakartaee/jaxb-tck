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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.MGroup.particles.particles00304m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/MGroup/particles/particles00304m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Model_Groups">Model_Groups</a>
 */
public class Particles00304mTest extends MultiSchemaTestSupport {

    public Particles00304mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.mgroup.particles.particles00304m");
    }

    /**
     * {particles}: 2 &lt;sequence&gt; (valid schema)
     *
     * <p>The {particles} of 'sequence' must be one of &lt;element&gt;, &lt;group&gt;, &lt;choice&gt;, &lt;sequence&gt;
     * &lt;any&gt;.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void particles00304m1() throws Exception {
        checkSignature("particles00304m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void particles00304m1_document() throws Exception {
        validDocument("particles00304m1.xsd", "particles00304m1_p.xml", "particles00304m1-particles00304m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void particles00304m1_validationCheck() throws Exception {
        validationCheck("particles00304m1.xsd", "particles00304m1_p.xml");
    }
}
