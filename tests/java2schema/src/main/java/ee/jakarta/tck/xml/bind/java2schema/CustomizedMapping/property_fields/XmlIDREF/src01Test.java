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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlIDREF;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlIDREF
 *
 * Test of XmlIDREF annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlIDREF/src01.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class src01Test extends J2XTestSupport {

    public src01Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlIDREF.src01.Customer",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlIDREF.src01.Currency",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlIDREF.src01.Invoice",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlIDREF.src01.CustomerData"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlIDREF/src01/src01.java"
            });
    }

    /**
     * Positive test. Assertion from API doc, XmlIDREF:
     * The @XmlIDREF annotation can be used with the following program elements:
     * - a JavaBean property
     * - field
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
}
