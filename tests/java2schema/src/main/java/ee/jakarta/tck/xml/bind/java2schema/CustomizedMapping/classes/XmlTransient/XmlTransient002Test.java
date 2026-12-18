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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlTransient;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlTransient
 *
 * Test on XmlTransient annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlTransient/XmlTransient002.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class XmlTransient002Test extends J2XTestSupport {

    public XmlTransient002Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlTransient002.XmlTransient002c",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlTransient002.Class002c",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlTransient002.XmlTransient002d"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlTransient002/package-info.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlTransient002/XmlTransient002c.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlTransient002/XmlTransient002d.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:01221
     * Mapping: &lt;b&gt;@XmlTransient&lt;/b&gt; is used to prevent the mapping of a class.&lt;br&gt;
     * The class must not be mapped.&lt;br&gt;
     * Any reference to this class from the other XML bound classes will treated as&lt;br&gt;
     * if they are refering to the nearest XML-bound ancestor of this class&lt;br&gt;
     * (which could be java.lang.Object, which guarantees that there always exists such a class.) .
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlTransient002.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlTransient002.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:01221
     * Mapping: &lt;b&gt;@XmlTransient&lt;/b&gt; is used to prevent the mapping of a class.&lt;br&gt;
     * The class must not be mapped.&lt;br&gt;
     * Any reference to this class from the other XML bound classes will treated as&lt;br&gt;
     * if they are refering to the nearest XML-bound ancestor of this class&lt;br&gt;
     * (which could be java.lang.Object, which guarantees that there always exists such a class.) .
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlTransient002a.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlTransient002a.n.xml", false);
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:01221
     * Mapping: &lt;b&gt;@XmlTransient&lt;/b&gt; is used to prevent the mapping of a class.&lt;br&gt;
     * The class must not be mapped.&lt;br&gt;
     * Any reference to this class from the other XML bound classes will treated as&lt;br&gt;
     * if they are refering to the nearest XML-bound ancestor of this class&lt;br&gt;
     * (which could be java.lang.Object, which guarantees that there always exists such a class.) .
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("XmlTransient002b.n.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlTransient002b.n.xml", false);
    }
}
