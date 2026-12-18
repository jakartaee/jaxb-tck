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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.final_.final00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/final/final00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class Final00101mTest extends MultiSchemaTestSupport {

    public Final00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.final_.final00101m");
    }

    /**
     * the value is extension (invalid schema)
     *
     * <p>The explicit values extension, and restriction prevent further derivations by extension and restriction
     * respectively. If all values are specified, then the complex type is said to be final, because no further
     * derivations are possible.
     */
    @Test
    @Tag("negative")
    public void final00101m2() {
        assertCompilationFails("final00101m2.xsd");
    }

    /**
     * the value is restriction (valid schema)
     *
     * <p>The explicit values extension, and restriction prevent further derivations by extension and restriction
     * respectively. If all values are specified, then the complex type is said to be final, because no further
     * derivations are possible.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void final00101m3() throws Exception {
        checkSignature("final00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void final00101m3_document() throws Exception {
        validDocument("final00101m3.xsd", "final00101m3_p.xml", "final00101m3-final00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void final00101m3_validationCheck() throws Exception {
        validationCheck("final00101m3.xsd", "final00101m3_p.xml");
    }

    /**
     * the value is restriction (invalid schema)
     *
     * <p>The explicit values extension, and restriction prevent further derivations by extension and restriction
     * respectively. If all values are specified, then the complex type is said to be final, because no further
     * derivations are possible.
     */
    @Test
    @Tag("negative")
    public void final00101m4() {
        assertCompilationFails("final00101m4.xsd");
    }

    /**
     * the value is #all (invalid schema)
     *
     * <p>The explicit values extension, and restriction prevent further derivations by extension and restriction
     * respectively. If all values are specified, then the complex type is said to be final, because no further
     * derivations are possible.
     */
    @Test
    @Tag("negative")
    public void final00101m5() {
        assertCompilationFails("final00101m5.xsd");
    }

    /**
     * the value is #all (invalid schema)
     *
     * <p>The explicit values extension, and restriction prevent further derivations by extension and restriction
     * respectively. If all values are specified, then the complex type is said to be final, because no further
     * derivations are possible.
     */
    @Test
    @Tag("negative")
    public void final00101m6() {
        assertCompilationFails("final00101m6.xsd");
    }
}
