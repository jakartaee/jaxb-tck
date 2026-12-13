/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.java2schema.CustomizedMapping.classes.XmlType.namespace;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import javasoft.sqe.tests.api.jakarta.xml.bind.J2XTestSupport;

/**
 * XmlElement
 *
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:0072.1&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlType&lt;/b&gt; is used to map a Java class to a schema type.&lt;br&gt;
 * A class annotated with @XmlType must be mapped as specified:&lt;br&gt;
 * Mapping: Class to Complex Type Definition&lt;br&gt;
 * {target namespace} ::=&lt;br&gt;
 * if @XmlType.namespace() is "##default" &amp;&amp; @XmlType.name() is "" and class is annotated with @XmlRootElement, then&lt;br&gt;
 * as specified in Table 8-7, "Mapping: Class to Element Declaration,"&lt;br&gt;
 * if @XmlRootElement.namespace() is not "##default", then&lt;br&gt;
 * @XmlRootElement.namespace()
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlType/namespace/NameSpace015.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class NameSpace015Test extends J2XTestSupport {

    public NameSpace015Test() {
        super(new String[] {
                "CustomizedMapping.classes.XmlType.namespace.NameSpace015"
            }, new String[] {
                "CustomizedMapping/classes/XmlType/namespace/NameSpace015.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:0072.1&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlType&lt;/b&gt; is used to map a Java class to a schema type.&lt;br&gt;
     * A class annotated with @XmlType must be mapped as specified:&lt;br&gt;
     * Mapping: Class to Complex Type Definition&lt;br&gt;
     * {target namespace} ::=&lt;br&gt;
     * if @XmlType.namespace() is "##default" &amp;&amp; @XmlType.name() is "" and class is annotated with @XmlRootElement, then&lt;br&gt;
     * as specified in Table 8-7, "Mapping: Class to Element Declaration,"&lt;br&gt;
     * if @XmlRootElement.namespace() is not "##default", then&lt;br&gt;
     * @XmlRootElement.namespace()
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("NameSpace015.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("NameSpace015.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:0072.1&lt;/i&gt;&lt;br&gt;
     * &lt;b&gt;@XmlType&lt;/b&gt; is used to map a Java class to a schema type.&lt;br&gt;
     * A class annotated with @XmlType must be mapped as specified:&lt;br&gt;
     * Mapping: Class to Complex Type Definition&lt;br&gt;
     * {target namespace} ::=&lt;br&gt;
     * if @XmlType.namespace() is "##default" &amp;&amp; @XmlType.name() is "" and class is annotated with @XmlRootElement, then&lt;br&gt;
     * as specified in Table 8-7, "Mapping: Class to Element Declaration,"&lt;br&gt;
     * if @XmlRootElement.namespace() is not "##default", then&lt;br&gt;
     * @XmlRootElement.namespace()
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("NameSpace015.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("NameSpace015.n.xml", false);
    }
}
