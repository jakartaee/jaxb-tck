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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_variety.ST_variety00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_variety/ST_variety00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_variety00201mTest extends MultiSchemaTestSupport {

    public ST_variety00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_variety.st_variety00201m");
    }

    /**
     * The {variety} is list (invalid schema)
     *
     * <p>If the {variety} is list, then all of the following must be true: 1. The {item type definition} must have a
     * {variety} of atomic or union (in which case all the {member type definitions} must be atomic). 2. Only length,
     * minLength, maxLength, pattern and enumeration facet components are allowed among the {facets}. 3. If the {base type
     * definition} is not the *simple ur-type definition*, then all of the following must be true: 3.1. The {base type
     * definition} must have a {variety} of list. 3.2. The {final} of the {base type definition} must not contain
     * restriction. 3.3. For each facet in the {facets} there must be a facet of the same kind in the {facets} of the
     * {base type definition} of whose {value} the facet in question's {value} must be a valid restriction as defined in
     * [XML Schemas: Datatypes].
     */
    @Test
    @Tag("negative")
    public void st_variety00201m1() {
        assertCompilationFails("ST_variety00201m1.xsd");
    }

    /**
     * The {variety} is list (invalid schema)
     *
     * <p>If the {variety} is list, then all of the following must be true: 1. The {item type definition} must have a
     * {variety} of atomic or union (in which case all the {member type definitions} must be atomic). 2. Only length,
     * minLength, maxLength, pattern and enumeration facet components are allowed among the {facets}. 3. If the {base type
     * definition} is not the *simple ur-type definition*, then all of the following must be true: 3.1. The {base type
     * definition} must have a {variety} of list. 3.2. The {final} of the {base type definition} must not contain
     * restriction. 3.3. For each facet in the {facets} there must be a facet of the same kind in the {facets} of the
     * {base type definition} of whose {value} the facet in question's {value} must be a valid restriction as defined in
     * [XML Schemas: Datatypes].
     */
    @Test
    @Tag("negative")
    public void st_variety00201m2() {
        assertCompilationFails("ST_variety00201m2.xsd");
    }
}
