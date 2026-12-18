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

package ee.jakarta.tck.xml.bind.schema2java.string.enumeration.enumeration_4_bind1;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Typesafe enumeration class customization with split inline annotation. (valid schema with bindinfo)
 *
 * Declare a simple type enumeration restriction based on string type.
 *         Bind the type to a Typesafe enumeration class named NISTSchemaStringEnumeration4Type with
 *         memebers named Software, Computing, For, Xml, Obtained. Use split inline annotation.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/string/enumeration/enumeration-4_Bind1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class enumeration4_Bind1Test extends XjcTestSupport {

    public enumeration4_Bind1Test() {
        super("ee.jakarta.tck.xml.bind.schema2java.string.enumeration.enumeration_4_bind1", "enumeration-4_Bind1.bind.xsd", "enumeration-4_Bind1.bind.xsd");
    }

    /**
     * <p>Legacy test case: enumeration4_Bind1
     */
    @Test
    public void enumeration4_Bind1() throws Exception {
        checkSignature("enumeration-4_Bind1.sig");
    }

    /**
     * General check of binding to typesafe enum class. (valid document)
     *
     * <p>Legacy test case: enumeration4_Bind1_p
     */
    @Test
    public void enumeration4_Bind1_p() throws Exception {
        validDocument("enumeration-4-1.xml", "enumeration4_bind1-enumeration-4-1.jbx");
    }

    /**
     * Validation check of enumeration-4-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_4_1() throws Exception {
        validationCheck("enumeration-4-1.xml");
    }
}
