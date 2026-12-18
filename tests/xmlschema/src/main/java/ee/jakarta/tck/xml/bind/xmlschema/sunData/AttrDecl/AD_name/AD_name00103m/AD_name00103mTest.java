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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00103m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00103m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00103mTest extends MultiSchemaTestSupport {

    public AD_name00103mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00103m");
    }

    /**
     * Attributes have names that end with the extender characters 0x00b7, 0x02d0, 0x02d1, 0x0387, 0x0640, 0x0e46, 0x0ec6,
     * 0x3005, 0x3031, 0x3033, 0x3035, 0x309d, 0x309d, 0x309e (valid schema)
     *
     * <p>Declare 14 local string attributes with the names that end with the following extender characters: 0x00b7,
     * 0x02d0, 0x02d1, 0x0387, 0x0640, 0x0e46, 0x0ec6, 0x3005, 0x3031, 0x3033, 0x3035, 0x309d, 0x309d, 0x309e
     * respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00103m1() throws Exception {
        checkSignature("AD_name00103m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00103m1_document() throws Exception {
        validDocument("AD_name00103m1.xsd", "AD_name00103m1_p.xml", "ad_name00103m1-AD_name00103m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00103m1_validationCheck() throws Exception {
        validationCheck("AD_name00103m1.xsd", "AD_name00103m1_p.xml");
    }

    /**
     * Attributes have names that end with the extender characters 0x30fc, 0x30fd, 0x30fe (valid schema)
     *
     * <p>Declare 3 local string attributes with the names that end with the following extender characters: 0x30fc,
     * 0x30fd, 0x30fe respectively. The document set their values to 0, 1 or 2.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00103m2() throws Exception {
        checkSignature("AD_name00103m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00103m2_document() throws Exception {
        validDocument("AD_name00103m2.xsd", "AD_name00103m2_p.xml", "ad_name00103m2-AD_name00103m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00103m2_validationCheck() throws Exception {
        validationCheck("AD_name00103m2.xsd", "AD_name00103m2_p.xml");
    }
}
