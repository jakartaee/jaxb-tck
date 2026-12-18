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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchema.namespace;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlSchema
 *
 * Test on XmlSchema annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchema/namespace/Namespace001.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class Namespace001Test extends J2XTestSupport {

    public Namespace001Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchema.namespace001.Namespace001"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchema/namespace001/Namespace001.java",
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchema/namespace001/package-info.java"
            });
    }

    /**
     * Positive test.
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00040
     * Mapping: Package to XML target namespace
     * targetNamespace ::= if @XmlSchema.namespace() is "", then absent;
     *                     otherwise  @XmlSchema.namespace()
     *
     * <p>Legacy test case: Positive001
     */
    @Test
    public void Positive001() {
        generateSchema();
        compileAndValidate("Namespace001.p.xml", true);
    }

    /**
     * Same as {@link #Positive001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void Positive001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Namespace001.p.xml", true);
    }

    /**
     * Negative test.
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00040
     * Mapping: Package to XML target namespace
     * targetNamespace ::= if @XmlSchema.namespace() is "", then absent;
     *                     otherwise  @XmlSchema.namespace()
     *
     * <p>Legacy test case: Negative001
     */
    @Test
    public void Negative001() {
        generateSchema();
        compileAndValidate("Namespace001.n.xml", false);
    }

    /**
     * Same as {@link #Negative001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void Negative001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Namespace001.n.xml", false);
    }
}
