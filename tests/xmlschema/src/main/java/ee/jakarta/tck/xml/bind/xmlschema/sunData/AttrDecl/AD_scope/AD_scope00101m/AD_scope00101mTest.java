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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_scope.AD_scope00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_scope/AD_scope00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_scope00101mTest extends MultiSchemaTestSupport {

    public AD_scope00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_scope.ad_scope00101m");
    }

    /**
     * Attribute declared with global scope (valid schema)
     *
     * <p>Attribute declared with global scope can be referenced in any declaration in the schema.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_scope00101m1() throws Exception {
        checkSignature("AD_scope00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ad_scope00101m1_document() throws Exception {
        validDocument("AD_scope00101m1.xsd", "AD_scope00101m1_p.xml", "ad_scope00101m1-AD_scope00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_scope00101m1_validationCheck() throws Exception {
        validationCheck("AD_scope00101m1.xsd", "AD_scope00101m1_p.xml");
    }

    /**
     * Attribute declared within complex type (invalid schema)
     *
     * <p>Attribute declared within complex type can not be referenced out of this type definition.
     */
    @Test
    @Tag("negative")
    public void ad_scope00101m2() {
        assertCompilationFails("AD_scope00101m2.xsd");
    }
}
