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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00504m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00504m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00504mTest extends MultiSchemaTestSupport {

    public ST_facets00504mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00504m");
    }

    /**
     * Enumeration values end with the digit characters 0x0030, 0x0034, 0x0039, 0x0660, 0x0664, 0x0669, 0x06f0, 0x06f4,
     * 0x06f9, 0x0966, 0x096a, 0x096f, 0x09e6, 0x09ea, 0x09ef, 0x0a66, 0x0a6a, 0x0a6f, 0x0ae6, 0x0aea, 0x0aef, 0x0b66,
     * 0x0b6a, 0x0b6f, 0x0be7, 0x0beb, 0x0bef, 0x0c66, 0x0c6a, 0x0c6f (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 30 enumeration values that end with the digit
     * characters 0x0030, 0x0034, 0x0039, 0x0660, 0x0664, 0x0669, 0x06f0, 0x06f4, 0x06f9, 0x0966, 0x096a, 0x096f, 0x09e6,
     * 0x09ea, 0x09ef, 0x0a66, 0x0a6a, 0x0a6f, 0x0ae6, 0x0aea, 0x0aef, 0x0b66, 0x0b6a, 0x0b6f, 0x0be7, 0x0beb, 0x0bef,
     * 0x0c66, 0x0c6a, 0x0c6f. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00504m1() throws Exception {
        checkSignature("ST_facets00504m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00504m1_document() throws Exception {
        validDocument("ST_facets00504m1.xsd", "ST_facets00504m1_p.xml", "st_facets00504m1-ST_facets00504m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00504m1_validationCheck() throws Exception {
        validationCheck("ST_facets00504m1.xsd", "ST_facets00504m1_p.xml");
    }

    /**
     * Enumeration values end with the digit characters 0x0ce6, 0x0cea, 0x0cef, 0x0d66, 0x0d6a, 0x0d6f, 0x0e50, 0x0e54,
     * 0x0e59, 0x0ed0, 0x0ed4, 0x0ed9, 0x0f20, 0x0f24, 0x0f29 (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 15 enumeration values that end with the digit
     * characters 0x0ce6, 0x0cea, 0x0cef, 0x0d66, 0x0d6a, 0x0d6f, 0x0e50, 0x0e54, 0x0e59, 0x0ed0, 0x0ed4, 0x0ed9, 0x0f20,
     * 0x0f24, 0x0f29. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00504m2() throws Exception {
        checkSignature("ST_facets00504m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00504m2_document() throws Exception {
        validDocument("ST_facets00504m2.xsd", "ST_facets00504m2_p.xml", "st_facets00504m2-ST_facets00504m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00504m2_validationCheck() throws Exception {
        validationCheck("ST_facets00504m2.xsd", "ST_facets00504m2_p.xml");
    }
}
