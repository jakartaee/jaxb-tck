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
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:0063&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlType&lt;/b&gt; is used to map a Java class to a schema type.&lt;br&gt;
 * The schema type is computed from its annotation element values.&lt;br&gt;
 * If a class annotated  with the @XmlType annotation, then the following mapping constraints must be enforced:&lt;br&gt;
 * If factoryClass() is other than DEFAULT.class, then factoryMethod() must be specified (i.e. the default value "" cannot be used.)
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/constraints/Constraint005.test.xml}.
 */
@Tag("negative")
@Tag("runtime")
public class Constraint005Test extends J2XTestSupport {

    public Constraint005Test() {
        super(new String[] {
                "CustomizedMapping.classes.XmlType.constraint.Constraint005a",
                "CustomizedMapping.classes.XmlType.constraint.Constraint005b"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlType/constraints/package-info.java",
                "CustomizedMapping/classes/XmlType/constraint/Constraint005a.java",
                "CustomizedMapping/classes/XmlType/constraint/Constraint005b.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:0063&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlType&lt;/b&gt; is used to map a Java class to a schema type.&lt;br&gt;
     * The schema type is computed from its annotation element values.&lt;br&gt;
     * If a class annotated  with the @XmlType annotation, then the following mapping constraints must be enforced:&lt;br&gt;
     * If factoryClass() is other than DEFAULT.class, then factoryMethod() must be specified (i.e. the default value "" cannot be used.)
     * Negative test.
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
