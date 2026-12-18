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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchema.xmlns;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlSchema
 *
 * Test on XmlSchema annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchema/xmlns/Xmlns001.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class Xmlns001Test extends J2XTestSupport {

    public Xmlns001Test() {
        super(new String[] {
                "CustomizedMapping.packages.XmlSchema.xmlns.Xmlns001a",
                "CustomizedMapping.packages.XmlSchema.xmlns.Xmlns001b",
                "CustomizedMapping.packages.XmlSchema.xmlns.Xmlns001c"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchema/xmlns/src/package-info.java",
                "CustomizedMapping/packages/XmlSchema/xmlns/Xmlns001a.java",
                "CustomizedMapping/packages/XmlSchema/xmlns/Xmlns001b.java",
                "CustomizedMapping/packages/XmlSchema/xmlns/Xmlns001c.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00043
     * Mapping: Package to XML target namespace
     * Namespace prefixes ::= if @XmlSchema.xmlns() is {} then implementation defined;
     * otherwise @XmlSchema.xmlns()
     *
     * <p>Legacy test case: Xmlns001p
     */
    @Test
    public void Xmlns001p() {
        generateSchema();
        compileAndValidate("Xmlns001a.p.xml", true);
    }

    /**
     * Same as {@link #Xmlns001p}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void Xmlns001p_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Xmlns001a.p.xml", true);
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00043
     * Mapping: Package to XML target namespace
     * Namespace prefixes ::= if @XmlSchema.xmlns() is {} then implementation defined;
     * otherwise @XmlSchema.xmlns()
     *
     * <p>Legacy test case: Xmlns002p
     */
    @Test
    public void Xmlns002p() {
        generateSchema();
        compileAndValidate("Xmlns001b.p.xml", true);
    }

    /**
     * Same as {@link #Xmlns002p}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void Xmlns002p_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Xmlns001b.p.xml", true);
    }
}
