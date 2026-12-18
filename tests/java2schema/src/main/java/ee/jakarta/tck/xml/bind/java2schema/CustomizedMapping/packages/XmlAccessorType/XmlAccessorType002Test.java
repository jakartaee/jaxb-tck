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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlAccessorType
 *
 * Test on XmlAccessorType annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorType/XmlAccessorType002.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class XmlAccessorType002Test extends J2XTestSupport {

    public XmlAccessorType002Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType002.XmlAccessorType002",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType002.XmlAccessorType002a",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType002.XmlAccessorType002b"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType002/XmlAccessorType002.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType002/package-info.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00048&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation can be used only with the following other annotations:&lt;br&gt;
     * @XmlSchemaType,&lt;br&gt;
     * @XmlSchemaTypes,&lt;br&gt;
     * @XmlJavaTypeAdapters.&lt;br&gt;
     * It can also be used with the following annotations at the package level: @XmlJavaTypeAdapter.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlAccessorType002.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorType002.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00048&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation can be used only with the following other annotations:&lt;br&gt;
     * @XmlSchemaType,&lt;br&gt;
     * @XmlSchemaTypes,&lt;br&gt;
     * @XmlJavaTypeAdapters.&lt;br&gt;
     * It can also be used with the following annotations at the package level: @XmlJavaTypeAdapter.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlAccessorType002.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorType002.n.xml", false);
    }
}
