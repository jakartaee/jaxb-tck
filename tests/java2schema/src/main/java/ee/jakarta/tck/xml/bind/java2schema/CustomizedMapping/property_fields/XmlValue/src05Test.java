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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlValue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlValue
 *
 * Test of XmlValue annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlValue/src05.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class src05Test extends J2XTestSupport {

    public src05Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlValue.src05.src"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlValue/src05/src05.java"
            });
    }

    /**
     * Positive test. JAXB2.0 spec, 8.9.10.2:
     * If the type of the field or property is a collection type, then the collection
     * item type must map to a simple schema type.
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("pos01_1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos01_1.xml", true);
    }

    /**
     * Negative test. JAXB2.0 spec, 8.9.10.2:
     * If the type of the field or property is a collection type, then the collection
     * item type must map to a simple schema type.
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("neg01_1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg01_1.xml", false);
    }

    /**
     * Positive test. JAXB2.0 spec, 8.9.10.3:
     * If the type of the property or field is a collection type, then the type must
     * be must be mapped as specified in Table 8-31, "@XmlValue: Mapping
     * to list simple type," on page 263".
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("pos05_1.xml", true);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos05_1.xml", true);
    }
}
