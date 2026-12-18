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

package ee.jakarta.tck.xml.bind.schema_bind.bind_javaType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization using javaType declaration. (invalid customization)
 *
 * Checks that javaType invalid customization is invalid if is used
 * inside &lt;globalBindings&gt; and xmlType is absent.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_javaType/javaType00101m3.test.xml}.
 */
@Tag("negative")
@Tag("bindinfo")
public class javaType00101m3Test extends XjcTestSupport {

    public javaType00101m3Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.javatype00101m3", "javaType00101m3.xsd");
    }

    /**
     * Checks that schema cannot be loaded. (invalid schema
     * customization)
     *
     * <p>Legacy test case: javaType00101m3
     */
    @Test
    public void javaType00101m3() {
        assertCompilationFails();
    }
}
