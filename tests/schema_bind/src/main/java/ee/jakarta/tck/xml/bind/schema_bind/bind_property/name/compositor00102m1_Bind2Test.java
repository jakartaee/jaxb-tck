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

package ee.jakarta.tck.xml.bind.schema_bind.bind_property.name;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization of Model Group ref's name property. (valid schema with bindinfo)
 *
 * Refer to a model group. Set the reference's name property to TestChoice.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_property/name/compositor00102m1_Bind2.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class compositor00102m1_Bind2Test extends XjcTestSupport {

    public compositor00102m1_Bind2Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.compositor00102m1_bind2", "compositor00102m1_Bind2.bind.xsd", "compositor00102m1_Bind2.bind.xsd");
    }

    /**
     * <p>Legacy test case: compositor00102m1_Bind2
     */
    @Test
    public void compositor00102m1_Bind2() throws Exception {
        checkSignature("compositor00102m1_Bind2.sig");
    }

    /**
     * General test of Model Group reference binding. (valid document)
     *
     * <p>Legacy test case: compositor00102m1_Bind2_p
     */
    @Test
    public void compositor00102m1_Bind2_p() throws Exception {
        validDocument("compositor00102m1_Bind2_p.xml", "compositor00102m1_bind2-compositor00102m1_Bind2_p.jbx");
    }

    /**
     * Validation check of compositor00102m1_Bind2_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_compositor00102m1_Bind2_p() throws Exception {
        validationCheck("compositor00102m1_Bind2_p.xml");
    }

    /**
     * General test of Model Group reference binding. (invalid document)
     *
     * <p>Legacy test case: compositor00102m1_Bind2_n
     */
    @Test
    public void compositor00102m1_Bind2_n() throws Exception {
        invalidDocument("compositor00102m1_Bind2_n.xml");
    }
}
