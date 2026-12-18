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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.derivationMethod.derivationMethod00102m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/derivationMethod/derivationMethod00102m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class DerivationMethod00102mTest extends MultiSchemaTestSupport {

    public DerivationMethod00102mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.derivationmethod.derivationmethod00102m");
    }

    /**
     * extension of the type int (valid schema)
     *
     * <p>Schema Component Constraint: Derivation Valid (Extension). If the {base type definition} is a simple type
     * definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void derivationmethod00102m1() throws Exception {
        checkSignature("derivationMethod00102m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void derivationmethod00102m1_document() throws Exception {
        validDocument("derivationMethod00102m1.xsd",
                "derivationMethod00102m1_p.xml", "derivationmethod00102m1-derivationMethod00102m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void derivationmethod00102m1_validationCheck() throws Exception {
        validationCheck("derivationMethod00102m1.xsd", "derivationMethod00102m1_p.xml");
    }

    /**
     * extension of the type int by adding the attribute 't' of the type int (valid schema)
     *
     * <p>Schema Component Constraint: Derivation Valid (Extension). If the {base type definition} is a simple type
     * definition.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void derivationmethod00102m2() throws Exception {
        checkSignature("derivationMethod00102m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void derivationmethod00102m2_document() throws Exception {
        validDocument("derivationMethod00102m2.xsd",
                "derivationMethod00102m2_p.xml", "derivationmethod00102m2-derivationMethod00102m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void derivationmethod00102m2_validationCheck() throws Exception {
        validationCheck("derivationMethod00102m2.xsd", "derivationMethod00102m2_p.xml");
    }
}
