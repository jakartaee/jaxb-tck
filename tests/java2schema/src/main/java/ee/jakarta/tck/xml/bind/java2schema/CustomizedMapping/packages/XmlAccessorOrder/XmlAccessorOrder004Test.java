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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorOrder;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlAccessorOrder
 *
 * Test on XmlAccessorOrder annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorOrder/XmlAccessorOrder004.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class XmlAccessorOrder004Test extends J2XTestSupport {

    public XmlAccessorOrder004Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType004.XmlAccessorOrder004",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType004.XmlAccessorOrder004a",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType004.XmlAccessorOrder004b",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType004.Price"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType004/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType004/XmlAccessorOrder004.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00052&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorOrder&lt;/b&gt; annotation allows control over the default ordering of&lt;br&gt;
     * properties and fields that are mapped to XML elements.&lt;br&gt;
     * @XmlAccessorOrder  annotation can be used only with the following other annotations:&lt;br&gt;
     * @XmlType&lt;br&gt;
     * @XmlRootElement&lt;br&gt;
     * @XmlAccessorType&lt;br&gt;
     * @XmlSchema
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlAccessorOrder004.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorOrder004.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00052&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorOrder&lt;/b&gt; annotation allows control over the default ordering of&lt;br&gt;
     * properties and fields that are mapped to XML elements.&lt;br&gt;
     * @XmlAccessorOrder  annotation can be used only with the following other annotations:&lt;br&gt;
     * @XmlType&lt;br&gt;
     * @XmlRootElement&lt;br&gt;
     * @XmlAccessorType&lt;br&gt;
     * @XmlSchema
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlAccessorOrder004.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorOrder004.n.xml", false);
    }
}
