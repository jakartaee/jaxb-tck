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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.MGroupDef.modelGroup.modelGroup00102m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/MGroupDef/modelGroup/modelGroup00102m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cModel_Group_Definitions">cModel_Group_Definitions</a>
 */
public class ModelGroup00102mTest extends MultiSchemaTestSupport {

    public ModelGroup00102mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.mgroupdef.modelgroup.modelgroup00102m");
    }

    /**
     * 2 model groups: &lt;all&gt;, &lt;all&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m1() {
        assertCompilationFails("modelGroup00102m1.xsd");
    }

    /**
     * 2 model groups: &lt;all&gt;, &lt;choice&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m2() {
        assertCompilationFails("modelGroup00102m2.xsd");
    }

    /**
     * 2 model groups: &lt;all&gt;, &lt;sequence&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m3() {
        assertCompilationFails("modelGroup00102m3.xsd");
    }

    /**
     * 2 model groups: &lt;choice&gt;, &lt;choice&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m4() {
        assertCompilationFails("modelGroup00102m4.xsd");
    }

    /**
     * 2 model groups: &lt;choice&gt;, &lt;sequence&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m5() {
        assertCompilationFails("modelGroup00102m5.xsd");
    }

    /**
     * 2 model groups: &lt;sequence&gt;, &lt;sequence&gt; (invalid schema)
     *
     * <p>A model group must be one.
     */
    @Test
    @Tag("negative")
    public void modelgroup00102m6() {
        assertCompilationFails("modelGroup00102m6.xsd");
    }
}
