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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchemaType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * @XmlSchemaType
 *
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00055&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
 * @XmlAccessorOrder.type&lt;br&gt;
 * If the annotation @XmlSchemaType is used as a package level annotation or within @XmlSchemaTypes,&lt;br&gt;
 * value of @XmlSchemaType.type() must be specified and must be the Java type that is being customized.&lt;br&gt;
 * A @XmlSchemaType that is specified as a package level annotation must apply at the point of reference as follows:&lt;br&gt;
 * 1.&amp;nbsp;a property/field within a class in package (e.g example.po) whose reference type is @XmlSchemaType.type().
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchemaType/XmlSchemaType006.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class XmlSchemaType006Test extends J2XTestSupport {

    public XmlSchemaType006Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchemaType006.XmlSchemaType006"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType006/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType006/XmlSchemaType006.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00055&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
     * @XmlAccessorOrder.type&lt;br&gt;
     * If the annotation @XmlSchemaType is used as a package level annotation or within @XmlSchemaTypes,&lt;br&gt;
     * value of @XmlSchemaType.type() must be specified and must be the Java type that is being customized.&lt;br&gt;
     * A @XmlSchemaType that is specified as a package level annotation must apply at the point of reference as follows:&lt;br&gt;
     * 1.&amp;nbsp;a property/field within a class in package (e.g example.po) whose reference type is @XmlSchemaType.type().
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlSchemaType006.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType006.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00055&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
     * @XmlAccessorOrder.type&lt;br&gt;
     * If the annotation @XmlSchemaType is used as a package level annotation or within @XmlSchemaTypes,&lt;br&gt;
     * value of @XmlSchemaType.type() must be specified and must be the Java type that is being customized.&lt;br&gt;
     * A @XmlSchemaType that is specified as a package level annotation must apply at the point of reference as follows:&lt;br&gt;
     * 1.&amp;nbsp;a property/field within a class in package (e.g example.po) whose reference type is @XmlSchemaType.type().
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlSchemaType006.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType006.n.xml", false);
    }
}
