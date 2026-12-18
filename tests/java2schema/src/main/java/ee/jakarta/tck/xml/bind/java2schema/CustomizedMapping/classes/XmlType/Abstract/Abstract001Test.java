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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.Abstract;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElement
 *
 * Test of @XmlType annotations that is used to map a Java class to a schema type.
 * The schema type is computed from its annotation element values.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/Abstract/Abstract001.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class Abstract001Test extends J2XTestSupport {

    public Abstract001Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.Abstract.Abstract001c",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.Abstract.Class001d",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.Abstract.Abstract001d"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/Abstract/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/Abstract/Abstract001c.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/Abstract/Abstract001d.java"
            });
    }

    /**
     * Positive test. Assertion from Jakarta XML Binding Specification - @XmlType {abstract}:
     * Mapping: Class to Complex Type Definition
     * {abstract} Component
     * True if the class modifier abstract is present.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("Abstract001.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Abstract001.p.xml", true);
    }

    /**
     * Negative test. Assertion from Jakarta XML Binding Specification - @XmlType {abstract}:
     * Mapping: Class to Complex Type Definition
     * {abstract} Component
     * True if the class modifier abstract is present.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("Abstract001.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Abstract001.n.xml", false);
    }
}
