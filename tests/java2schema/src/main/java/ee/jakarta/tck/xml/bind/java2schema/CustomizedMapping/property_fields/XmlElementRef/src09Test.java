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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementRef;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElementRef
 *
 * Test of XmlElementRef annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlElementRef/src09.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class src09Test extends J2XTestSupport {

    public src09Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementRef.src09.src",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementRef.src09.Person"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlElementRef/src09/src09.java"
            });
    }

    /**
     * JAXB:SPEC:J2S:0219
     * A field or property annotated with the @XmlElementRef annotation must be mapped as follows:
     * If the type of the property or field is a parametric type, then
     * it must be mapped as specified in Table 8-19, "Mapping: Property/Field (parametric type) to choice particle," :
     * {min occurs} ::=
     * 0
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("pos09_1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos09_1.xml", true);
    }

    /**
     * JAXB:SPEC:J2S:0220
     * A field or property annotated with the @XmlElementRef annotation must be mapped as follows:
     * If the type of the property or field is a parametric type, then
     * it must be mapped as specified in Table 8-19, "Mapping: Property/Field (parametric type) to choice particle," :
     * max occurs} ::=
     * unbounded
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("pos09_2.xml", true);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos09_2.xml", true);
    }

    /**
     * JAXB:SPEC:J2S:0219
     * A field or property annotated with the @XmlElementRef annotation must be mapped as follows:
     * If the type of the property or field is a parametric type, then
     * it must be mapped as specified in Table 8-19, "Mapping: Property/Field (parametric type) to choice particle," :
     * {min occurs} ::=
     * 0
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("pos09_3.xml", true);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos09_3.xml", true);
    }
}
