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

package ee.jakarta.tck.xml.bind.schema_bind.bind_inlineBinaryData;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization with schemaBindings. (valid schema with bindinfo)
 *
 * Checks using &lt;inlineBinaryData&gt; Declaration.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_inlineBinaryData/inlineBinaryData00101m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class inlineBinaryData00101m1Test extends XjcTestSupport {

    public inlineBinaryData00101m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.inlinebinarydata00101m1", "inlineBinaryData00101m1.xsd");
    }

    /**
     * Checks that schema can be loaded. (valid schema)
     *
     * <p>Legacy test case: inlineBinaryData00101m1
     */
    @Test
    public void inlineBinaryData00101m1() throws Exception {
        checkSignature("inlineBinaryData00101m1.sig");
    }
}
