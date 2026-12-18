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
 * Class declaration to customize the binding of a schema component to
 * an element class, value class or interface/implementation class (invalid schema with bindinfo)
 *
 * Test verifies constraint of class customization:
 * It is invalid to place a jaxb:class customization on an unnamed model group.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_class/name/name00106m1.test.xml}.
 */
@Tag("negative")
@Tag("bindinfo")
public class name00106m1Test extends XjcTestSupport {

    public name00106m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.name00106m1", "name00106m1.xsd");
    }

    /**
     * <p>Legacy test case: name00106m1
     */
    @Test
    public void name00106m1() {
        assertCompilationFails();
    }
}
