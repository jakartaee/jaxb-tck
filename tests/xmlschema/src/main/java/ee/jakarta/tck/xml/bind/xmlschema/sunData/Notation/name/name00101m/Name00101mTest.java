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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Notation.name.name00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Notation/name/name00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cNotation_Declarations">cNotation_Declarations</a>
 */
public class Name00101mTest extends MultiSchemaTestSupport {

    public Name00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.notation.name.name00101m");
    }

    /**
     * Use the declared notation with the name 'png' (valid schema)
     *
     * <p>Notation declarations are referenced in the course of *validating* strings as members of the NOTATION simple
     * type. A schema is invalid if it is contain a referebce to undeclared notation.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00101m1() throws Exception {
        checkSignature("name00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00101m1_document() throws Exception {
        validDocument("name00101m1.xsd", "name00101m1_p.xml", "name00101m1-name00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00101m1_validationCheck() throws Exception {
        validationCheck("name00101m1.xsd", "name00101m1_p.xml");
    }

    /**
     * Use the undeclared notation with the name 'jpeg' (invalid schema)
     *
     * <p>Notation declarations are referenced in the course of *validating* strings as members of the NOTATION simple
     * type. A schema is invalid if it is contain a referebce to undeclared notation.
     */
    @Test
    @Tag("negative")
    public void name00101m2() {
        assertCompilationFails("name00101m2.xsd");
    }
}
