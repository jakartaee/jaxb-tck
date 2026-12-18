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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.abstract_.abstract00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/abstract/abstract00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class Abstract00101mTest extends MultiSchemaTestSupport {

    public Abstract00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.abstract_.abstract00101m");
    }

    /**
     * abstract type extension (valid schema)
     *
     * <p>Abstract complex types can be used as {base type definition}s.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void abstract00101m1() throws Exception {
        checkSignature("abstract00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void abstract00101m1_document() throws Exception {
        validDocument("abstract00101m1.xsd", "abstract00101m1_p.xml", "abstract00101m1-abstract00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void abstract00101m1_validationCheck() throws Exception {
        validationCheck("abstract00101m1.xsd", "abstract00101m1_p.xml");
    }

    /**
     * declaration of element of abstract type (valid schema)
     *
     * <p>Complex types for which {abstract} is true must not be used as the {type definition} for the *validation* of
     * element information items.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void abstract00101m2() throws Exception {
        checkSignature("abstract00101m2.xsd");
    }
}
