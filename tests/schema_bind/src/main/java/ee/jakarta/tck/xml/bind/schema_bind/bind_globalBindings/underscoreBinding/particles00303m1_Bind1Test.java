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
 * Customization of underscore handling: underscoreBinding="asWordSeparator". (valid schema with bindinfo)
 *
 * Define an element named 'id_str'. Set underscoreBinding to 'asWordSeparator'.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/underscoreBinding/particles00303m1_Bind1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class particles00303m1_Bind1Test extends XjcTestSupport {

    public particles00303m1_Bind1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.underscorebinding.particles00303m1_bind1", "particles00303m1_Bind1.bind.xsd", "particles00303m1_Bind1.bind.xsd");
    }

    /**
     * <p>Legacy test case: particles00303m1_Bind1
     */
    @Test
    public void particles00303m1_Bind1() throws Exception {
        checkSignature("particles00303m1_Bind1.sig");
    }

    /**
     * General test of underscore handling. (valid document)
     *
     * <p>Legacy test case: particles00303m1_Bind1_p
     */
    @Test
    public void particles00303m1_Bind1_p() throws Exception {
        validDocument("particles00303m1_p.xml", "particles00303m1_bind1-particles00303m1_p.jbx");
    }

    /**
     * Validation check of particles00303m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_particles00303m1_Bind1_p() throws Exception {
        validationCheck("particles00303m1_p.xml");
    }

    /**
     * General test of underscore handling. (invalid document)
     *
     * <p>Legacy test case: particles00303m1_Bind1_n
     */
    @Test
    public void particles00303m1_Bind1_n() throws Exception {
        invalidDocument("particles00303m1_n.xml");
    }
}
