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

package ee.jakarta.tck.xml.bind.schema_bind.bind_factoryMethod;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization with factoryMethod. (valid schema with bindinfo)
 *
 * Tests customization of factory method names using
 * &lt;factoryMethod&gt;.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_factoryMethod/factoryMethod00101m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
// On the exclude list (tests/TCK_Excludes.md): bug 6732214 (ri_bug)
public class factoryMethod00101m1Test extends XjcTestSupport {

    public factoryMethod00101m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.factorymethod00101m1", "factoryMethod00101m1.xsd", "factoryMethod00101m1.xsd");
    }

    /**
     * Checks that schema can be loaded. (valid schema)
     *
     * <p>Legacy test case: factoryMethod00101m1
     */
    @Test
    public void factoryMethod00101m1() throws Exception {
        checkSignature("factoryMethod00101m1.sig");
    }

    /**
     * Checks that document can be loaded. (valid document)
     *
     * <p>Legacy test case: factoryMethod00101m1_p
     */
    @Test
    public void factoryMethod00101m1_p() throws Exception {
        validDocument("factoryMethod00101m1_p.xml", null);
    }

    /**
     * Validation check of factoryMethod00101m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_factoryMethod00101m1_p() throws Exception {
        validationCheck("factoryMethod00101m1_p.xml");
    }

    /**
     * Checks that document cannot be loaded. (invalid document)
     *
     * <p>Legacy test case: factoryMethod00101m1_n
     */
    @Test
    public void factoryMethod00101m1_n() throws Exception {
        invalidDocument("factoryMethod00101m1_n.xml");
    }
}
