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
 * Customization using javaType declaration. (valid schema with
 * bindinfo)
 *
 * Checks javaType customization for Java Built-in Type.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_javaType/javaType00101m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class javaType00101m1Test extends XjcTestSupport {

    public javaType00101m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.javatype00101m1", "javaType00101m1.xsd", "javaType00101m1.xsd");
    }

    /**
     * Checks that schema can be loaded. (valid schema)
     *
     * <p>Legacy test case: javaType00101m1
     */
    @Test
    public void javaType00101m1() throws Exception {
        checkSignature("javaType00101m1.sig");
    }

    /**
     * Checks that document can be loaded. (valid document)
     *
     * <p>Legacy test case: javaType00101m1_p
     */
    @Test
    public void javaType00101m1_p() throws Exception {
        validDocument("javaType00101m1_p.xml", "javatype00101m1-javaType00101m1_p.jbx");
    }

    /**
     * Validation check of javaType00101m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_javaType00101m1_p() throws Exception {
        validationCheck("javaType00101m1_p.xml");
    }

    /**
     * Checks that document cannot be loaded. (invalid document)
     *
     * <p>Legacy test case: javaType00101m1_n
     */
    @Test
    public void javaType00101m1_n() throws Exception {
        invalidDocument("javaType00101m1_n.xml");
    }
}
