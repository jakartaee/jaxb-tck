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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00102m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00102m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00102mTest extends MultiSchemaTestSupport {

    public AD_name00102mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00102m");
    }

    /**
     * Attributes have names that begin with the ideographic characters 0x4e00, 0x76d2, 0x9fa5, 0x3007, 0x3021, 0x3025,
     * 0x3029 (valid schema)
     *
     * <p>Declare 7 local integer attributes with the names that begin with the following ideographic characters: 0x4e00,
     * 0x76d2, 0x9fa5, 0x3007, 0x3021, 0x3025, 0x3029 respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00102m1() throws Exception {
        checkSignature("AD_name00102m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00102m1_document() throws Exception {
        validDocument("AD_name00102m1.xsd", "AD_name00102m1_p.xml", "ad_name00102m1-AD_name00102m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00102m1_validationCheck() throws Exception {
        validationCheck("AD_name00102m1.xsd", "AD_name00102m1_p.xml");
    }
}
