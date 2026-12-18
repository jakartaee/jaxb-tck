/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.enum_type.XmlType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlType
 *
 * Test of XmlType annotation. Mapping class to XML type definition:
 * if @XmlType.name() is "", then absent
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/enum_type/XmlType/srcNameAnonymous.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class srcNameAnonymousTest extends J2XTestSupport {

    public srcNameAnonymousTest() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.enum_type.XmlType.srcNameAnonymous.src",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.enum_type.XmlType.srcNameAnonymous.src$Card"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/enum_type/XmlType/srcNameAnonymous/srcNameAnonymous.java"
            });
    }

    /**
     * Positive test. Generated xml schema contains description of xml type inside xml element.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("posName1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("posName1.xml", true);
    }
}
