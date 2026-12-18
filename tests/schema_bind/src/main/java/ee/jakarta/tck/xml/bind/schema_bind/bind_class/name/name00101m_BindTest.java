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
 * Name customization of element's interface. (valid schema with bindinfo)
 *
 * Declare two elements with incompatible types. Bind the firts element
 *         to interface TestRoot.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_class/name/name00101m_Bind.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class name00101m_BindTest extends XjcTestSupport {

    public name00101m_BindTest() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.name00101m_bind", "name00101m_Bind.bind.xsd", "name00101m_Bind.bind.xsd");
    }

    /**
     * <p>Legacy test case: name00101m_Bind
     */
    @Test
    public void name00101m_Bind() throws Exception {
        checkSignature("name00101m_Bind.sig");
    }

    /**
     * General check of the {name} property. (valid document)
     *
     * <p>Legacy test case: name00101m1_Bind_p
     */
    @Test
    public void name00101m1_Bind_p() throws Exception {
        validDocument("name00101m1_p.xml", "name00101m_bind-name00101m1_p.jbx");
    }

    /**
     * Validation check of name00101m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_name00101m1_Bind_p() throws Exception {
        validationCheck("name00101m1_p.xml");
    }

    /**
     * General check of the {name} property. (invalid document)
     *
     * <p>Legacy test case: name00101m1_Bind_n
     */
    @Test
    public void name00101m1_Bind_n() throws Exception {
        invalidDocument("name00101m1_n.xml");
    }
}
