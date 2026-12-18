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

package ee.jakarta.tck.xml.bind.schema_bind.bind_class.name;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Name customization of local element's interface. (valid schema with bindinfo)
 *
 * Declare a local element referred to a global element declaration.
 *         Bind the local element to interface LocalRef. The binding should be ignored.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_class/name/term00101m_Bind.test.xml}.
 */
@Tag("negative")
@Tag("bindinfo")
public class term00101m_BindTest extends XjcTestSupport {

    public term00101m_BindTest() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.term00101m_bind", "term00101m_Bind.bind.xsd");
    }

    /**
     * <p>Legacy test case: term00101m_Bind
     */
    @Test
    public void term00101m_Bind() {
        assertCompilationFails();
    }
}
