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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.identity.idc002b;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/identity/idc002b/jaxb}.
 */
public class Idc002bTest extends MultiSchemaTestSupport {

    public Idc002bTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.identity.idc002b");
    }

    /**
     * ID Constraints. Reference to an undeclared key in an undeclared namespace.
     */
    @Test
    @Tag("negative")
    public void idc002b_e() {
        assertCompilationFails("idc002b.e.xsd");
    }
}
