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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_variety.ST_variety00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_variety/ST_variety00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_variety00101mTest extends MultiSchemaTestSupport {

    public ST_variety00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_variety.st_variety00101m");
    }

    /**
     * The {variety} is atomic (valid schema)
     *
     * <p>If the {variety} is atomic, then all of the following must be true: 1. The {base type definition} must be an
     * atomic simple type definition or a built-in primitive datatype. 2. The {final} of the {base type definition} must
     * not contain restriction. 3. For each facet in the {facets} there must be a facet of the same kind in the {facets}
     * of the {base type definition} of whose {value} the facet in question's {value} must be a valid restriction as
     * defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_variety00101m1() {
        assertCompiles("ST_variety00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_variety00101m1_document() throws Exception {
        validDocument("ST_variety00101m1.xsd", "ST_variety00101m1_p.xml", "st_variety00101m1-ST_variety00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_variety00101m1_validationCheck() throws Exception {
        validationCheck("ST_variety00101m1.xsd", "ST_variety00101m1_p.xml");
    }

    /**
     * The {variety} is atomic (valid schema)
     *
     * <p>If the {variety} is atomic, then all of the following must be true: 1. The {base type definition} must be an
     * atomic simple type definition or a built-in primitive datatype. 2. The {final} of the {base type definition} must
     * not contain restriction. 3. For each facet in the {facets} there must be a facet of the same kind in the {facets}
     * of the {base type definition} of whose {value} the facet in question's {value} must be a valid restriction as
     * defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_variety00101m2() {
        assertCompiles("ST_variety00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_variety00101m2_document() throws Exception {
        validDocument("ST_variety00101m2.xsd", "ST_variety00101m2_p.xml", "st_variety00101m2-ST_variety00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_variety00101m2_validationCheck() throws Exception {
        validationCheck("ST_variety00101m2.xsd", "ST_variety00101m2_p.xml");
    }
}
