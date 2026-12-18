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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.namespace;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlType
 *
 * Test of @XmlType annotations that is used to map a Java class to a schema type.
 * The schema type is computed from its annotation element values.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/namespace/NameSpace010.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class NameSpace010Test extends J2XTestSupport {

    public NameSpace010Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.namespace.NameSpace010.NameSpace010s",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlType.namespace.NameSpace010.NameSpace010d"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/namespace/NameSpace010/NameSpace010s.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/namespace/NameSpace010/NameSpace010d.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/namespace/NameSpace010/package-info.java"
            });
    }

    /**
     * Positive test. Assertion from Jakarta XML Binding Specification - @XmlType {target namespace}:
     * If the class contains a single mapped property or field that is
     * annotated with @XmlValue then class must be mapped as specified:
     * Mapping: Class to Simple Type Definition
     * If @XmlType.namespace() is ?##default? and @XmlType.name() is empty string and
     * class is not annotated with @XmlRootElement, then the {target namespace}
     * of the attribute or element to which the property or field,
     * from where this class is referenced, is mapped.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("NameSpace010.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("NameSpace010.p.xml", true);
    }

    /**
     * Negative test. Assertion from Jakarta XML Binding Specification - @XmlType {target namespace}:
     * If the class contains a single mapped property or field that is
     * annotated with @XmlValue then class must be mapped as specified:
     * Mapping: Class to Simple Type Definition
     * If @XmlType.namespace() is ?##default? and @XmlType.name() is empty string and
     * class is not annotated with @XmlRootElement, then the {target namespace}
     * of the attribute or element to which the property or field,
     * from where this class is referenced, is mapped.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("NameSpace010.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("NameSpace010.n.xml", false);
    }
}
