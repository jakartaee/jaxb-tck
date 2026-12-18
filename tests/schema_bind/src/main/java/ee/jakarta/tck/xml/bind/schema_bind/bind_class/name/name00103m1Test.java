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
 * Classs declaration to customize the binding of a schema component to
 * an element class, value class or interface/implementation class (valid schema with bindinfo)
 *
 * Test verifies class customization: Complex Type Definition To Java value class.
 * When class customization specified in the annotation element of the
 * complex type definition, the complex type definition must be bound to a Java
 * value class applying the customization overrides:
 * name of value class:: The name is className if specified.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_class/name/name00103m1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class name00103m1Test extends XjcTestSupport {

    public name00103m1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.name00103m1", "name00103m1.xsd", "name00103m1.xsd");
    }

    /**
     * <p>Legacy test case: name00103m1
     */
    @Test
    public void name00103m1() throws Exception {
        checkSignature("name00103m1.sig");
    }

    /**
     * General check of the {name} property. (valid document)
     *
     * <p>Legacy test case: name00103m1_p
     */
    @Test
    public void name00103m1_p() throws Exception {
        validDocument("name00103m1_p.xml", "name00103m1-name00103m1_p.jbx");
    }

    /**
     * Validation check of name00103m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_name00103m1_p() throws Exception {
        validationCheck("name00103m1_p.xml");
    }

    /**
     * General check of the {name} property. (invalid document)
     *
     * <p>Legacy test case: name00103m1_n
     */
    @Test
    public void name00103m1_n() throws Exception {
        invalidDocument("name00103m1_n.xml");
    }
}
