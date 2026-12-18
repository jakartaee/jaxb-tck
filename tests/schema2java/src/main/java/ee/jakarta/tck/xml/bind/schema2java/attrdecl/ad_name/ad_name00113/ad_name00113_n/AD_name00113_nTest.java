/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00113.ad_name00113_n;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Attribute names contain digits followed by a non-digit characters. (invalid schema)
 *
 * Declare an element with two attributes of type int. Name them as follows:
 *         "aa111a2Aa" and "aa111A2Aa".
 *         Jakarta XML Binding maps the names to the same Java identifier so the binding compiler
 *         is expected to fail.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00113/AD_name00113_n.test.xml}.
 */
@Tag("negative")
public class AD_name00113_nTest extends XjcTestSupport {

    public AD_name00113_nTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00113.ad_name00113_n", "AD_name00113_n.xsd");
    }

    /**
     * <p>Legacy test case: AD_name00113_n
     */
    @Test
    public void AD_name00113_n() {
        assertCompilationFails();
    }
}
