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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.derivationMethod.derivationMethod00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/derivationMethod/derivationMethod00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class DerivationMethod00101mTest extends MultiSchemaTestSupport {

    public DerivationMethod00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.derivationmethod.derivationmethod00101m");
    }

    /**
     * items: 1.1, 1.2, 1.3, 1.4.1 (valid schema)
     *
     * <p>Schema Component Constraint: Derivation Valid (Extension). The {base type definition} is a complex type
     * definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void derivationmethod00101m1() throws Exception {
        checkSignature("derivationMethod00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void derivationmethod00101m1_document() throws Exception {
        validDocument("derivationMethod00101m1.xsd",
                "derivationMethod00101m1_p.xml", "derivationmethod00101m1-derivationMethod00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void derivationmethod00101m1_validationCheck() throws Exception {
        validationCheck("derivationMethod00101m1.xsd", "derivationMethod00101m1_p.xml");
    }

    /**
     * items: 1.1, 1.2, 1.3, 1.4.2.1, 1.4.2.2.1 (valid schema)
     *
     * <p>Schema Component Constraint: Derivation Valid (Extension). The {base type definition} is a complex type
     * definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void derivationmethod00101m2() throws Exception {
        checkSignature("derivationMethod00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void derivationmethod00101m2_document() throws Exception {
        validDocument("derivationMethod00101m2.xsd",
                "derivationMethod00101m2_p.xml", "derivationmethod00101m2-derivationMethod00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void derivationmethod00101m2_validationCheck() throws Exception {
        validationCheck("derivationMethod00101m2.xsd", "derivationMethod00101m2_p.xml");
    }
}
