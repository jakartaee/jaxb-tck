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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.MGroupDef.targetNS.targetNS00101m;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/MGroupDef/targetNS/targetNS00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cModel_Group_Definitions">cModel_Group_Definitions</a>
 */
public class TargetNS00101mTest extends MultiSchemaTestSupport {

    public TargetNS00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.mgroupdef.targetns.targetns00101m");
    }

    /**
     * The auxiliary schema for targetNS00101m2.xsd (valid schema)
     *
     * <p>Model group definitions are identified by their {name} and {target namespace}; model group identities must be
     * unique within an *XML Schema*.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00101m1() throws Exception {
        checkSignature("targetNS00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00101m1_document() throws Exception {
        validDocument("targetNS00101m1.xsd", "targetNS00101m1_p.xml", "targetns00101m1-targetNS00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00101m1_validationCheck() throws Exception {
        validationCheck("targetNS00101m1.xsd", "targetNS00101m1_p.xml");
    }

    /**
     * Use the model group definition defined in other namespace (valid schema)
     *
     * <p>Model group definitions are identified by their {name} and {target namespace}; model group identities must be
     * unique within an *XML Schema*.
     */
    @Test
    @Tag("positive")
    public void targetns00101m2() {
        assertCompiles("targetNS00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00101m2_document() throws Exception {
        validDocument("targetNS00101m2.xsd", "targetNS00101m2_p.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00101m2_validationCheck() throws Exception {
        validationCheck(List.of("targetNS00101m2.xsd"),
                "targetNS00101m2_p.xml", "targetNS00101m2.xsd", "targetNS00101m1.xsd");
    }
}
