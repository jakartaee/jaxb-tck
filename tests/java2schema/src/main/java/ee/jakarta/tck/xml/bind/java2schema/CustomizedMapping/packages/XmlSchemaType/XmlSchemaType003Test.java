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
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00053&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
 * @XmlAccessorOrder(name)&lt;br&gt;
 * name() must be an atomic simple type schema type (or a type that derives from it)&lt;br&gt;
 * to which the type of the property or field can be mapped from XML Schema -&gt; Java&lt;br&gt;
 * as specified in Section 6.2.2, "Atomic Datatype".&lt;br&gt;
 * @XmlSchemaType annotation can be used with the following program elements:&lt;br&gt;
 * package.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchemaType/XmlSchemaType003.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class XmlSchemaType003Test extends J2XTestSupport {

    public XmlSchemaType003Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchemaType003.XmlSchemaType003"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType003/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType003/XmlSchemaType003.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00053&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
     * @XmlAccessorOrder(name)&lt;br&gt;
     * name() must be an atomic simple type schema type (or a type that derives from it)&lt;br&gt;
     * to which the type of the property or field can be mapped from XML Schema -&gt; Java&lt;br&gt;
     * as specified in Section 6.2.2, "Atomic Datatype".&lt;br&gt;
     * @XmlSchemaType annotation can be used with the following program elements:&lt;br&gt;
     * package.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlSchemaType003.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType003.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00053&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation  annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
     * @XmlAccessorOrder(name)&lt;br&gt;
     * name() must be an atomic simple type schema type (or a type that derives from it)&lt;br&gt;
     * to which the type of the property or field can be mapped from XML Schema -&gt; Java&lt;br&gt;
     * as specified in Section 6.2.2, "Atomic Datatype".&lt;br&gt;
     * @XmlSchemaType annotation can be used with the following program elements:&lt;br&gt;
     * package.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlSchemaType003.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType003.n.xml", false);
    }
}
