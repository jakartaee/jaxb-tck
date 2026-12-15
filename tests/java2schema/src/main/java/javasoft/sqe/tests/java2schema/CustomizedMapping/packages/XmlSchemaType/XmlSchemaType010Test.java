/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

package javasoft.sqe.tests.java2schema.CustomizedMapping.packages.XmlSchemaType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import javasoft.sqe.tests.api.jakarta.xml.bind.J2XTestSupport;

/**
 * @XmlSchemaType
 *
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00059&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
 * @XmlSchemaType can only be used with the following other annotations:
 * @XmlElement, @XmlAttribute, @XmlJavaTypeAdapter, @XmlJavaTypeAdapters.
 *
 * <p>Restored in 4.1.0: the class and its documents were in the JavaTest version, but without a test description.
 */
@Tag("positive")
@Tag("runtime")
public class XmlSchemaType010Test extends J2XTestSupport {

    public XmlSchemaType010Test() {
        super(new String[] {
                "javasoft.sqe.tests.java2schema.CustomizedMapping.packages.XmlSchemaType010.XmlSchemaType010"
            }, new String[] {
                "javasoft/sqe/tests/java2schema/CustomizedMapping/packages/XmlSchemaType010/XmlSchemaType010.java"
            });
    }

    /**
     * The generated schema accepts a document with valid values of the customized types.
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("XmlSchemaType010.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType010.p.xml", true);
    }

    /**
     * The generated schema rejects a document with values outside the customized types.
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("XmlSchemaType010.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("XmlSchemaType010.n.xml", false);
    }
}
