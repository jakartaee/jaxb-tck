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
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlAccessorType/srcDefault.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class srcDefaultTest extends J2XTestSupport {

    public srcDefaultTest() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlAccessorType.srcDefault.src"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlAccessorType/srcDefault/srcDefault.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Positive test. Xml consists of all required fileds and properties&lt;br&gt;
     * without extra fields or properties.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("posPublic1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("posPublic1.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Required field is absent in xml file.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("negPublic1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic1.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Required property is absent in xml file.
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("negPublic2.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic2.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous field (field with a default access in java file)
     *
     * <p>Legacy test case: testCase0004
     */
    @Test
    public void testCase0004() {
        generateSchema();
        compileAndValidate("negPublic3.xml", false);
    }

    /**
     * Same as {@link #testCase0004}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0004_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic3.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous property (getter/setter with a default access in java file)
     *
     * <p>Legacy test case: testCase0005
     */
    @Test
    public void testCase0005() {
        generateSchema();
        compileAndValidate("negPublic4.xml", false);
    }

    /**
     * Same as {@link #testCase0005}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0005_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic4.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous field (transient field in java file)
     *
     * <p>Legacy test case: testCase0006
     */
    @Test
    public void testCase0006() {
        generateSchema();
        compileAndValidate("negPublic5.xml", false);
    }

    /**
     * Same as {@link #testCase0006}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0006_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic5.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00044&lt;/i&gt;&lt;br&gt;
     * Mapping: &lt;b&gt;@XmlAccessorType&lt;/b&gt; annotation allows control over default serialization of fields and properties.&lt;br&gt;&lt;br&gt;
     * XmlAccessorType(AccessType.PUBLIC_MEMBER) By Default&lt;br&gt;
     * PUBLIC_MEMBER - Every public getter/setter pair and every public field
     * will be automatically bound to XML, unless annotated by XmlTransient.&lt;br&gt;
     * Note: Negative test. Xml file contains extraneous property (transient getter/setter in java file)
     *
     * <p>Legacy test case: testCase0007
     */
    @Test
    public void testCase0007() {
        generateSchema();
        compileAndValidate("negPublic6.xml", false);
    }

    /**
     * Same as {@link #testCase0007}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0007_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("negPublic6.xml", false);
    }
}
