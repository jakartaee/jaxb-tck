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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlRootElement.name;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElement
 *
 * Test of @XmlRooElement that can be used to associate a global element with the schema
 * type to which a class is mapped.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/classes/XmlRootElement/name/Name001.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class Name001Test extends J2XTestSupport {

    public Name001Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.classes.XmlRootElement.name.Name001.Name001"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/classes/XmlRootElement/name/Name001/Name001.java"
            });
    }

    /**
     * Positive test. Assertion from Jakarta XML Binding Specification - @XmlRootElement {name}:
     * Mapping:  Class to Element Declaration
     * if @XmlRootElement.name() is ?##default?, then the XML name derived
     * from the class name as specified:
     * A class name is mapped to an XML name by decapitalization
     * using java.beans.Introspector.decapitalize(class name ).
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("Name001.p.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Name001.p.xml", true);
    }

    /**
     * Negative test. Assertion from Jakarta XML Binding Specification - @XmlRootElement {name}:
     * Mapping:  Class to Element Declaration
     * if @XmlRootElement.name() is ?##default?, then the XML name derived
     * from the class name as specified:
     * A class name is mapped to an XML name by decapitalization
     * using java.beans.Introspector.decapitalize(class name ).
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("Name001.n.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("Name001.n.xml", false);
    }
}
