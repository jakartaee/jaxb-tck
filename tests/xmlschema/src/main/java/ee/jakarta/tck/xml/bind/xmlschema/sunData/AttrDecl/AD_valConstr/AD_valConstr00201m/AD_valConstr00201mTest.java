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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_valConstr.AD_valConstr00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_valConstr/AD_valConstr00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_valConstr00201mTest extends MultiSchemaTestSupport {

    public AD_valConstr00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_valconstr.ad_valconstr00201m");
    }

    /**
     * Attribute with 'default' and 'fixed' values is declared entirely within element declaration (invalid schema)
     *
     * <p>Attribute may not have both 'default' and 'fixed' values defined.
     */
    @Test
    @Tag("negative")
    public void ad_valconstr00201m1() {
        assertCompilationFails("AD_valConstr00201m1.xsd");
    }

    /**
     * Attribute with 'default' value and "required" 'use' is declared entirely within element declaration (invalid
     * schema)
     *
     * <p>If 'default' and 'use' are both present, 'use' must have the actual value 'optional'.
     */
    @Test
    @Tag("negative")
    public void ad_valconstr00201m2() {
        assertCompilationFails("AD_valConstr00201m2.xsd");
    }

    /**
     * Attribute with 'default' value and "optional" 'use' is declared entirely within element declaration (valid schema)
     *
     * <p>If 'default' and 'use' are both present, 'use' must have the actual value 'optional'.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_valconstr00201m3() throws Exception {
        checkSignature("AD_valConstr00201m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_valconstr00201m3_document() throws Exception {
        validDocument("AD_valConstr00201m3.xsd",
                "AD_valConstr00201m3_p.xml", "ad_valconstr00201m3-AD_valConstr00201m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_valconstr00201m3_validationCheck() throws Exception {
        validationCheck("AD_valConstr00201m3.xsd", "AD_valConstr00201m3_p.xml");
    }

    /**
     * Attribute with 'default' and 'fixed' values is declared within element by reference (invalid schema)
     *
     * <p>Attribute may not have both 'default' and 'fixed' values defined.
     */
    @Test
    @Tag("negative")
    public void ad_valconstr00201m4() {
        assertCompilationFails("AD_valConstr00201m4.xsd");
    }

    /**
     * Attribute with 'default' value and "required" 'use' is declared within element by reference (invalid schema)
     *
     * <p>If 'default' and 'use' are both present, 'use' must have the actual value 'optional'.
     */
    @Test
    @Tag("negative")
    public void ad_valconstr00201m5() {
        assertCompilationFails("AD_valConstr00201m5.xsd");
    }
}
