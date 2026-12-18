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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.proporder;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElement
 *
 * Test of @XmlType annotations that is used to map a Java class to a schema type.
 * The schema type is computed from its annotation element values.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/proporder/PropOrder002.test.xml}.
 */
@Tag("negative")
@Tag("runtime")
public class PropOrder002Test extends J2XTestSupport {

    public PropOrder002Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.proporder.PropOrder002"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/proporder/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/proporder/PropOrder002.java"
            });
    }

    /**
     *  Negative test. Assertion from Jakarta XML Binding Specification - @XmlType
     *  @XmlType.propOrder
     * if @XmlType.propOrder is not {} or {??}, then the set must include
     * all of the properties and fields mapped to particles as specified for:
     * @XmlElement, @XmlElements, @XmlElementRef,  @XmlElementRefs?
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
