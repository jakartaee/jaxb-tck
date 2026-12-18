/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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
 * Jakarta XML Binding specification assertion: &lt;i&gt;JAXB:SPEC:J2S:00059&lt;/i&gt;&lt;br&gt;
 * &lt;b&gt;@XmlSchemaType&lt;/b&gt; annotation allows a customized mapping to a XML Schema built in type.&lt;br&gt;
 * @XmlSchemaType can only be used with the following other annotations:
 * @XmlElement, @XmlAttribute, @XmlJavaTypeAdapter, @XmlJavaTypeAdapters.
 *
 * <p>Restored in 4.1.0: the class and its documents were in the JavaTest version, but without a test description.
 *
 * <p>Excluded (TCK_Excludes.md, R-49): the class uses {@code @XmlSchemaType} with Java types that the named schema
 * types don't map to (Table 1 of the specification: {@code unsignedShort} to {@code int}, {@code unsignedByte} to
 * {@code short}, {@code QName} to {@code QName}; the class has {@code Short}, {@code Byte} and {@code String}).
 * 8.6.4.2 makes this a mapping constraint, and 8.4 requires {@code JAXBContext.newInstance} to reject a violation,
 * so a conforming implementation may fail the test.
 */
@Tag("positive")
@Tag("runtime")
public class XmlSchemaType010Test extends J2XTestSupport {

    public XmlSchemaType010Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchemaType010.XmlSchemaType010"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType010/XmlSchemaType010.java"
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
