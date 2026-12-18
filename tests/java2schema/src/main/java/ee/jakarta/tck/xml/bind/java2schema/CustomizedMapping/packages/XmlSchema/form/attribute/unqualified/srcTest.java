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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchema.form.attribute.unqualified;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlSchema
 *
 * Test of XmlSchema annotation
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchema/form/attribute/unqualified/src.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class srcTest extends J2XTestSupport {

    public srcTest() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchema.form.attribute.unqualified.src.src"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchema/form/attribute/unqualified/src/src.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchema/form/attribute/unqualified/src/package-info.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00042&amp;lt;br&amp;gt;
     * Mapping: Package to XML target namespace&amp;lt;br&amp;gt;
     * attributeFormDefault ::= if the value of @XmlSchema.attributeFormDefault() is @XmlNsForm.UNSET, then absent;&amp;lt;br&amp;gt;
     * otherwise, the value of @XmlSchema.attributeFormDefault()&amp;lt;br&amp;gt;
     *
     * <p>Legacy test case: XmlSchema0001
     */
    @Test
    public void XmlSchema0001() {
        generateSchema();
        compileAndValidate("pos1.xml", true);
    }

    /**
     * Same as {@link #XmlSchema0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void XmlSchema0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos1.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00042&amp;lt;br&amp;gt;
     * Mapping: Package to XML target namespace&amp;lt;br&amp;gt;
     * attributeFormDefault ::= if the value of @XmlSchema.attributeFormDefault() is @XmlNsForm.UNSET, then absent;&amp;lt;br&amp;gt;
     * otherwise, the value of @XmlSchema.attributeFormDefault()&amp;lt;br&amp;gt;
     *
     * <p>Legacy test case: XmlSchema0002
     */
    @Test
    public void XmlSchema0002() {
        generateSchema();
        compileAndValidate("neg1.xml", false);
    }

    /**
     * Same as {@link #XmlSchema0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void XmlSchema0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg1.xml", false);
    }
}
