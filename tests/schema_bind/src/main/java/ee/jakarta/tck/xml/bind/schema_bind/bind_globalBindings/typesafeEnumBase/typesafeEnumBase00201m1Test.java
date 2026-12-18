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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.typesafeEnumBase;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Global customization of typesafeEnumBase. (valid schema with
 * bindinfo)
 *
 * Test checks that defining "typesafeEnumBase" affects declaration of
 * specified type wiht enumeration facet.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/typesafeEnumBase/typesafeEnumBase00201m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class typesafeEnumBase00201m1Test extends XjcTestSupport {

    public typesafeEnumBase00201m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.typesafeenumbase.typesafeenumbase00201m1", "typesafeEnumBase00201m1.xsd", "typesafeEnumBase00201m1.xsd");
    }

    /**
     * <p>Legacy test case: typesafeEnumBase00201m1
     */
    @Test
    public void typesafeEnumBase00201m1() throws Exception {
        checkSignature("typesafeEnumBase00201m1.sig");
    }

    /**
     * General check of binding schema components to java
     * representation. (valid document)
     *
     * <p>Legacy test case: typesafeEnumBase00201m1_p
     */
    @Test
    public void typesafeEnumBase00201m1_p() throws Exception {
        validDocument("typesafeEnumBase00201m1.xml", "typesafeenumbase00201m1-typesafeEnumBase00201m1.jbx");
    }

    /**
     * Validation check of typesafeEnumBase00201m1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_typesafeEnumBase00201m1_p() throws Exception {
        validationCheck("typesafeEnumBase00201m1.xml");
    }
}
