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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00101mTest extends MultiSchemaTestSupport {

    public AD_name00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00101m");
    }

    /**
     * Attribute explicitly declared "qualified" while default form is "unqualified" (valid schema)
     *
     * <p>Attribute with explicitly declared form should be used in this form only.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00101m1() throws Exception {
        checkSignature("AD_name00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00101m1_document() throws Exception {
        validDocument("AD_name00101m1.xsd", "AD_name00101m1_p.xml", "ad_name00101m1-AD_name00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00101m1_validationCheck() throws Exception {
        validationCheck("AD_name00101m1.xsd", "AD_name00101m1_p.xml");
    }

    /**
     * Attribute in schema with "unqualified" default form (valid schema)
     *
     * <p>Attribute which has no explicitly declared form should be used in default for the schema form only.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00101m2() throws Exception {
        checkSignature("AD_name00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00101m2_document() throws Exception {
        validDocument("AD_name00101m2.xsd", "AD_name00101m2_p.xml", "ad_name00101m2-AD_name00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00101m2_validationCheck() throws Exception {
        validationCheck("AD_name00101m2.xsd", "AD_name00101m2_p.xml");
    }

    /**
     * Attribute explicitly declared "unqualified" while default form is "qualified" (valid schema)
     *
     * <p>Attribute with explicitly declared form should be used in this form only.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00101m3() throws Exception {
        checkSignature("AD_name00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00101m3_document() throws Exception {
        validDocument("AD_name00101m3.xsd", "AD_name00101m3_p.xml", "ad_name00101m3-AD_name00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00101m3_validationCheck() throws Exception {
        validationCheck("AD_name00101m3.xsd", "AD_name00101m3_p.xml");
    }

    /**
     * Attribute in schema with "qualified" default form (valid schema)
     *
     * <p>Attribute which has no explicitly declared form should be used in default for the schema form only.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00101m4() throws Exception {
        checkSignature("AD_name00101m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_name00101m4_document() throws Exception {
        validDocument("AD_name00101m4.xsd", "AD_name00101m4_p.xml", "ad_name00101m4-AD_name00101m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00101m4_validationCheck() throws Exception {
        validationCheck("AD_name00101m4.xsd", "AD_name00101m4_p.xml");
    }
}
