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
 * Jakarta XML Binding specification assertion &lt;i&gt;JAXB:SPEC:J2S:00049&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlAccessorOrder&lt;/b&gt; annotation allows control over the default ordering of properties&lt;br&gt;
 * and fields that are mapped to XML elements.&lt;br&gt;&lt;br&gt;
 * If the value of @XmlAccessorOrder.value() is XmlAccessOrder.(ALHPHABETICAL),&lt;br&gt;
 * then the default ordering of fields/prop erti es is lexicographic order as determined by&lt;br&gt;
 * java.lang.String.CompareTo((String anotherString).
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorOrder/XmlAccessorOrder001.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class XmlAccessorOrder001Test extends J2XTestSupport {

    public XmlAccessorOrder001Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorOrder001.XmlAccessorOrder001"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorOrder001/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorOrder001/XmlAccessorOrder001.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion &lt;i&gt;JAXB:SPEC:J2S:00049&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorOrder&lt;/b&gt; annotation allows control over the default ordering of properties&lt;br&gt;
     * and fields that are mapped to XML elements.&lt;br&gt;&lt;br&gt;
     * If the value of @XmlAccessorOrder.value() is XmlAccessOrder.(ALHPHABETICAL),&lt;br&gt;
     * then the default ordering of fields/properties is lexicographic order as determined by&lt;br&gt;
     * java.lang.String.CompareTo((String anotherString).&lt;br&gt;
     * Positive test: Xml elements are in alphabetical order.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlAccessorOrder001.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorOrder001.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion &lt;i&gt;JAXB:SPEC:J2S:00049&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlAccessorOrder&lt;/b&gt; annotation allows control over the default ordering of properties&lt;br&gt;
     * and fields that are mapped to XML elements.&lt;br&gt;&lt;br&gt;
     * If the value of @XmlAccessorOrder.value() is XmlAccessOrder.(ALHPHABETICAL),&lt;br&gt;
     * then the default ordering of fields/properties is lexicographic order as determined by&lt;br&gt;
     * java.lang.String.CompareTo((String anotherString).&lt;br&gt;
     * Negative test: Xml elements are not in alphabetical order.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlAccessorOrder001.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlAccessorOrder001.n.xml", false);
    }
}
