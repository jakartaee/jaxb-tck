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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Notation.systemId.systemId00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Notation/systemId/systemId00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cNotation_Declarations">cNotation_Declarations</a>
 */
public class SystemId00201mTest extends MultiSchemaTestSupport {

    public SystemId00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.notation.systemid.systemid00201m");
    }

    /**
     * Declare a notation without the {system identifier} (valid schema)
     *
     * <p>The property {system identifier} is optional.
     */
    @Test
    @Tag("positive")
    public void systemid00201m1() {
        assertCompiles("systemId00201m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void systemid00201m1_document() throws Exception {
        validDocument("systemId00201m1.xsd", "systemId00201m1_p.xml", "systemid00201m1-systemId00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void systemid00201m1_validationCheck() throws Exception {
        validationCheck("systemId00201m1.xsd", "systemId00201m1_p.xml");
    }
}
