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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.substGroupExclusions.substGrpExcl00401m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/substGroupExclusions/substGrpExcl00401m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class SubstGrpExcl00401mTest extends MultiSchemaTestSupport {

    public SubstGrpExcl00401mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.substgroupexclusions.substgrpexcl00401m");
    }

    /**
     * Rule out nothing (valid schema)
     *
     * <p>Omit the finalDefault attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m1() throws Exception {
        checkSignature("substGrpExcl00401m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m1_document() throws Exception {
        validDocument("substGrpExcl00401m1.xsd",
                "substGrpExcl00401m1_p.xml", "substgrpexcl00401m1-substGrpExcl00401m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m1_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m1.xsd", "substGrpExcl00401m1_p.xml");
    }

    /**
     * Rule out #all (valid schema)
     *
     * <p>Set finalDefault attribute to "#all"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m2() throws Exception {
        checkSignature("substGrpExcl00401m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m2_document() throws Exception {
        validDocument("substGrpExcl00401m2.xsd",
                "substGrpExcl00401m2_p.xml", "substgrpexcl00401m2-substGrpExcl00401m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m2_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m2.xsd", "substGrpExcl00401m2_p.xml");
    }

    /**
     * Rule out restriction (valid schema)
     *
     * <p>Set finalDefault attribute to "restriction"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m3() throws Exception {
        checkSignature("substGrpExcl00401m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m3_document() throws Exception {
        validDocument("substGrpExcl00401m3.xsd",
                "substGrpExcl00401m3_p.xml", "substgrpexcl00401m3-substGrpExcl00401m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m3_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m3.xsd", "substGrpExcl00401m3_p.xml");
    }

    /**
     * Rule out extension (valid schema)
     *
     * <p>Set finalDefault attribute to "extension"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m4() throws Exception {
        checkSignature("substGrpExcl00401m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m4_document() throws Exception {
        validDocument("substGrpExcl00401m4.xsd",
                "substGrpExcl00401m4_p.xml", "substgrpexcl00401m4-substGrpExcl00401m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m4_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m4.xsd", "substGrpExcl00401m4_p.xml");
    }

    /**
     * Rule out extension restriction (valid schema)
     *
     * <p>Set finalDefault attribute to "extension restriction"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m5() throws Exception {
        checkSignature("substGrpExcl00401m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m5_document() throws Exception {
        validDocument("substGrpExcl00401m5.xsd",
                "substGrpExcl00401m5_p.xml", "substgrpexcl00401m5-substGrpExcl00401m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m5_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m5.xsd", "substGrpExcl00401m5_p.xml");
    }

    /**
     * Rule out restriction extension (valid schema)
     *
     * <p>Set finalDefault attribute to "restriction extension"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00401m6() throws Exception {
        checkSignature("substGrpExcl00401m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00401m6_document() throws Exception {
        validDocument("substGrpExcl00401m6.xsd",
                "substGrpExcl00401m6_p.xml", "substgrpexcl00401m6-substGrpExcl00401m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00401m6_validationCheck() throws Exception {
        validationCheck("substGrpExcl00401m6.xsd", "substGrpExcl00401m6_p.xml");
    }
}
