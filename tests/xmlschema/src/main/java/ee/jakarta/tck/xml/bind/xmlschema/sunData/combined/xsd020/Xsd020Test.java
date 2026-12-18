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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.xsd020;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/xsd020/jaxb}.
 */
public class Xsd020Test extends MultiSchemaTestSupport {

    public Xsd020Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.xsd020");
    }

    /**
     * Reference to undeclared attribute.
     */
    @Test
    @Tag("negative")
    public void xsd020_2_e() {
        assertCompilationFails("xsd020-2.e.xsd");
    }

    /**
     * Reference to undeclared model group.
     */
    @Test
    @Tag("negative")
    public void xsd020_3_e() {
        assertCompilationFails("xsd020-3.e.xsd");
    }

    /**
     * Reference to undeclared attribute group.
     */
    @Test
    @Tag("negative")
    public void xsd020_4_e() {
        assertCompilationFails("xsd020-4.e.xsd");
    }

    /**
     * Reference to undeclared simple type.
     */
    @Test
    @Tag("negative")
    public void xsd020_e() {
        assertCompilationFails("xsd020.e.xsd");
    }
}
