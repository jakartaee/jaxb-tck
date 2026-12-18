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

package ee.jakarta.tck.xml.bind.schema_bind.bind_dom;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * dom declaration to customize the binding of a schema component to DOM java representation.
 *
 * Test verifies dom customization for XML Schema component: model group xsd:sequence.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_dom/bind_dom00102m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class bind_dom00102m1Test extends XjcTestSupport {

    public bind_dom00102m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.bind_dom00102m1", "bind_dom00102m1.xsd", "bind_dom00102m1.xsd");
    }

    /**
     * <p>Legacy test case: bind_dom00102m1
     */
    @Test
    public void bind_dom00102m1() throws Exception {
        checkSignature("bind_dom00102m1.sig");
    }

    /**
     * General check of binding schema components to DOM java representation. (valid document)
     *
     * <p>Legacy test case: bind_dom00102m1_p
     */
    @Test
    public void bind_dom00102m1_p() throws Exception {
        validDocument("bind_dom00102m1_p.xml", "bind_dom00102m1-bind_dom00102m1_p.jbx");
    }

    /**
     * Validation check of bind_dom00102m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_bind_dom00102m1_p() throws Exception {
        validationCheck("bind_dom00102m1_p.xml");
    }

    /**
     * General check of binding schema components to DOM java representation. (invalid document)
     *
     * <p>Legacy test case: bind_dom00102m1_n
     */
    @Test
    public void bind_dom00102m1_n() throws Exception {
        invalidDocument("bind_dom00102m1_n.xml");
    }
}
