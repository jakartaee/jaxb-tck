/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlElementRef/src04.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class src04Test extends J2XTestSupport {

    public src04Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementRef.src04.src",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementRef.src04.Person"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlElementRef/src04/src04.java"
            });
    }

    /**
     * Positive test. Assertion from jaxb20 spec, XmlElementRef,
     * table 8-18 "Mapping: Property/field to Element declaration with ref attribute",
     * {name}:
     * if @XmlElementRef.type() is
     * @XmlElementRef.DEFAULT.class and the
     * property type is not
     * jakarta.xml.bind.JAXBElement, then the XML
     * name @XmlRootElement.name() on the type
     * being referenced.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("pos04_1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos04_1.xml", true);
    }

    /**
     * Negative test. Assertion from jaxb20 spec, XmlElementRef,
     * Table 8-17 Mapping: Property/field (property type single valued) to Particle with ref attribute
     * {min occurs}: 1
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("neg04_1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg04_1.xml", false);
    }

    /**
     * Negative test. Assertion from jaxb20 spec, XmlElementRef,
     * Table 8-17 Mapping: Property/field (property type single valued) to Particle with ref attribute
     * {max occurs}: 1
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("neg04_2.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg04_2.xml", false);
    }
}
