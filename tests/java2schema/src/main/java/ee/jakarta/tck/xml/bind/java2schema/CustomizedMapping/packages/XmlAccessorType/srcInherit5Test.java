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
 * Test of XmlAccessorType annotation checks inheritance of class
 * XmlAccessType from parent class
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorType/srcInherit5.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class srcInherit5Test extends J2XTestSupport {

    public srcInherit5Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType.srcInherit5.Parent",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType.srcInherit5.Child"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType/srcInherit5/srcInherit5.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:1047&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;XmlAccessorType(AccessType.NONE)&lt;/b&gt;&lt;br&gt;&lt;br&gt;
     * The annotation  XmlAccessorType  on a package applies to all classes in the package.&lt;br&gt;
     * The following inheritance semantics apply:&lt;br&gt;
     * If there is a XmlAccessorType on a class, then it is used.&lt;br&gt;
     * Otherwise, if a XmlAccessorType exists on one of its super classes, then it is inherited.&lt;br&gt;
     * Otherwise, the XmlAccessorType  on a package is inherited. &lt;br&gt;
     * Note: Positive test. Xml consists of all required fileds and properties&lt;br&gt;
     * that are specifically annotated with some of the Jakarta XML Binding annotations without extra fields or properties.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("posNone1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("posNone1.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:1047&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;XmlAccessorType(AccessType.NONE)&lt;/b&gt;&lt;br&gt;&lt;br&gt;
     * The annotation  XmlAccessorType  on a package applies to all classes in the package.&lt;br&gt;
     * The following inheritance semantics apply:&lt;br&gt;
     * If there is a XmlAccessorType on a class, then it is used.&lt;br&gt;
     * Otherwise, if a XmlAccessorType exists on one of its super classes, then it is inherited.&lt;br&gt;
     * Otherwise, the XmlAccessorType  on a package is inherited. &lt;br&gt;
     * Note: Negative test. Required field that are specifically annotated with &lt;br&gt;
     * some of the Jakarta XML Binding annotations is absent in xml file.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("negNone1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negNone1.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00047
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:1047&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;XmlAccessorType(AccessType.NONE)&lt;/b&gt;&lt;br&gt;&lt;br&gt;
     * The annotation  XmlAccessorType  on a package applies to all classes in the package.&lt;br&gt;
     * The following inheritance semantics apply:&lt;br&gt;
     * If there is a XmlAccessorType on a class, then it is used.&lt;br&gt;
     * Otherwise, if a XmlAccessorType exists on one of its super classes, then it is inherited.&lt;br&gt;
     * Otherwise, the XmlAccessorType  on a package is inherited. &lt;br&gt;
     * Note: Negative test. Xml consists of public fileds and properties
     * that are not specifically annotated with some of the Jakarta XML Binding annotations
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("negNone2.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negNone2.xml", false);
    }
}
