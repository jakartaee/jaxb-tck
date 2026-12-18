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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AGroupDef.AG_attrWCard.AG_attrWCard00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AGroupDef/AG_attrWCard/AG_attrWCard00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Group_Definitions">cAttribute_Group_Definitions</a>
 */
public class AG_attrWCard00101mTest extends MultiSchemaTestSupport {

    public AG_attrWCard00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.agroupdef.ag_attrwcard.ag_attrwcard00101m");
    }

    /**
     * Attribute wildcard is declared in attribute group. (valid schema)
     *
     * <p>According to declared attribute wildcard content of the attributes in the document should not be processed.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ag_attrwcard00101m1() throws Exception {
        checkSignature("AG_attrWCard00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void ag_attrwcard00101m1_document() throws Exception {
        validDocument("AG_attrWCard00101m1.xsd",
                "AG_attrWCard00101m1_p.xml", "ag_attrwcard00101m1-AG_attrWCard00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ag_attrwcard00101m1_validationCheck() throws Exception {
        validationCheck("AG_attrWCard00101m1.xsd", "AG_attrWCard00101m1_p.xml");
    }
}
