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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrUse.AU_attrDecl.AU_attrDecl00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrUse/AU_attrDecl/AU_attrDecl00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttributeUse">cAttributeUse</a>
 */
public class AU_attrDecl00101mTest extends MultiSchemaTestSupport {

    public AU_attrDecl00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attruse.au_attrdecl.au_attrdecl00101m");
    }

    /**
     * Attribute declaration is resolved for attribute use. (invalid schema)
     *
     * <p>Attribute use should has proper ref value to be resolved to its declaration.
     */
    @Test
    @Tag("negative")
    public void au_attrdecl00101m1_n() {
        assertCompilationFails("AU_attrDecl00101m1_n.xsd");
    }

    /**
     * Attribute declaration is resolved for attribute use. (valid schema)
     *
     * <p>Attribute use should has proper ref value to be resolved to its declaration.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void au_attrdecl00101m1_p() throws Exception {
        checkSignature("AU_attrDecl00101m1_p.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void au_attrdecl00101m1_p_document() throws Exception {
        validDocument("AU_attrDecl00101m1_p.xsd",
                "AU_attrDecl00101m1.xml", "au_attrdecl00101m1_p-AU_attrDecl00101m1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void au_attrdecl00101m1_p_validationCheck() throws Exception {
        validationCheck("AU_attrDecl00101m1_p.xsd", "AU_attrDecl00101m1.xml");
    }
}
