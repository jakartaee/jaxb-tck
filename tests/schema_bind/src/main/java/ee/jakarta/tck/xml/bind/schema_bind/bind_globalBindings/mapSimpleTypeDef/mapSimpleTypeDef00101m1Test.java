/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.mapSimpleTypeDef;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Global customization of mapSimpleTypeDef. (valid schema with
 * bindinfo)
 *
 * Test verifies generation of Jakarta XML Binding mapped class for simple type if
 * mapSimpleTypeDef customization is true. (See specification CODE
 * EXAMPLE 6-10 )
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/mapSimpleTypeDef/mapSimpleTypeDef00101m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class mapSimpleTypeDef00101m1Test extends XjcTestSupport {

    public mapSimpleTypeDef00101m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.mapsimpletypedef.mapsimpletypedef00101m1", "mapSimpleTypeDef00101m1.xsd", "mapSimpleTypeDef00101m1.xsd");
    }

    /**
     * <p>Legacy test case: mapSimpleTypeDef00101m1
     */
    @Test
    public void mapSimpleTypeDef00101m1() throws Exception {
        validDocument("mapSimpleTypeDef00101m1.xml", "typesafeenummembername00101m2-mapSimpleTypeDef00101m1.jbx");
    }

    /**
     * Validation check of mapSimpleTypeDef00101m1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_mapSimpleTypeDef00101m1() throws Exception {
        validationCheck("mapSimpleTypeDef00101m1.xml");
    }
}
