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
 * Test of XmlAccessorType annotation
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorType/srcProperty.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class srcPropertyTest extends J2XTestSupport {

    public srcPropertyTest() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType.srcProperty.src"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType/srcProperty/srcProperty.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00046&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType(AccessType.PROPERTY)&lt;/b&gt;&lt;br&gt;
     * PROPERTY - Every getter/setter pair in a Jakarta XML Binding-bound class will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Positive test. Xml consists of all required properties without extra fields or properties.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("posProperty1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("posProperty1.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00046&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType(AccessType.PROPERTY)&lt;/b&gt;&lt;br&gt;
     * PROPERTY - Every getter/setter pair in a Jakarta XML Binding-bound class will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Required property is absent in xml file.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("negProperty1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negProperty1.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00046&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType(AccessType.PROPERTY)&lt;/b&gt;&lt;br&gt;
     * PROPERTY - Every getter/setter pair in a Jakarta XML Binding-bound class will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous field
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("negProperty2.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negProperty2.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00046&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;
     * &lt;b&gt;@XmlAccessorType(AccessType.PROPERTY)&lt;/b&gt;&lt;br&gt;
     * PROPERTY - Every getter/setter pair in a Jakarta XML Binding-bound class will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous property (transient getter/setter in java file)
     *
     * <p>Legacy test case: testCase0004
     */
    @Test
    public void testCase0004() {
        generateSchema();
        compileAndValidate("negProperty3.xml", false);
    }

    /**
     * Same as {@link #testCase0004}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0004_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negProperty3.xml", false);
    }
}
