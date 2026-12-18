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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.constraints;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElement
 *
 * Test of @XmlType annotations that is used to map a Java class to a schema type.
 * The schema type is computed from its annotation element values.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/constraints/Constraint002.test.xml}.
 */
@Tag("negative")
@Tag("runtime")
public class Constraint002Test extends J2XTestSupport {

    public Constraint002Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.constraints.Constraint002"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/constraints/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/constraints/Constraint002.java"
            });
    }

    /**
     * Negative test. Assertion from Jakarta XML Binding Specification - @XmlType
     * If a class contains a mapped property or field annotated with
     * @XmlValue annotation, then all other mapped fields or properties in the
     * class must be mapped to an XML attribute.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        assertGenerationFails();
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        assertSchemagenFails();
    }
}
