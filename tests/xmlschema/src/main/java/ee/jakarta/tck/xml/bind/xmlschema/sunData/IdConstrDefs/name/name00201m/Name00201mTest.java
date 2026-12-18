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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.IdConstrDefs.name.name00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/IdConstrDefs/name/name00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class Name00201mTest extends MultiSchemaTestSupport {

    public Name00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.idconstrdefs.name.name00201m");
    }

    /**
     * constraints have separate symbol space (valid schema)
     *
     * <p>With the same name declare a global element, a local element, an attribute, define a type and a constraint.
     * Check that there is no name clash.
     */
    @Test
    @Tag("positive")
    public void name00201m1() {
        assertCompiles("name00201m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00201m1_document() throws Exception {
        validDocument("name00201m1.xsd", "name00201m1_p.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00201m1_validationCheck() throws Exception {
        validationCheck("name00201m1.xsd", "name00201m1_p.xml");
    }
}
