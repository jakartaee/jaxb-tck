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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.underscoreBinding;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization of underscore handling: underscoreBinding="asCharInWord". (valid schema with bindinfo)
 *
 * Define an element named 'id_str'. Set underscoreBinding to 'asCharInWord'.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/underscoreBinding/particles00303m1_Bind.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class particles00303m1_BindTest extends XjcTestSupport {

    public particles00303m1_BindTest() {
        super("ee.jakarta.tck.xml.bind.schema_bind.underscorebinding.particles00303m1_bind", "particles00303m1_Bind.bind.xsd", "particles00303m1_Bind.bind.xsd");
    }

    /**
     * <p>Legacy test case: particles00303m1_Bind
     */
    @Test
    public void particles00303m1_Bind() throws Exception {
        checkSignature("particles00303m1_Bind.sig");
    }

    /**
     * General test of underscore handling. (valid document)
     *
     * <p>Legacy test case: particles00303m1_Bind_p
     */
    @Test
    public void particles00303m1_Bind_p() throws Exception {
        validDocument("particles00303m1_p.xml", "particles00303m1_bind-particles00303m1_p.jbx");
    }

    /**
     * Validation check of particles00303m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_particles00303m1_Bind_p() throws Exception {
        validationCheck("particles00303m1_p.xml");
    }

    /**
     * General test of underscore handling. (invalid document)
     *
     * <p>Legacy test case: particles00303m1_Bind_n
     */
    @Test
    public void particles00303m1_Bind_n() throws Exception {
        invalidDocument("particles00303m1_n.xml");
    }
}
