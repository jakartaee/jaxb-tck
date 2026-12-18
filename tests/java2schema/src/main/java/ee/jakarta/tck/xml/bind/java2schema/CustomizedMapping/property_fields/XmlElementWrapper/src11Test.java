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

package ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementWrapper;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.J2XTestSupport;

/**
 * XmlElementWrapper
 *
 * Test of XmlElementWrapper annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlElementWrapper/src11.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class src11Test extends J2XTestSupport {

    public src11Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementWrapper.src11.src11",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlElementWrapper.src11.CoverType"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlElementWrapper/src11/src11.java"
            });
    }

    /**
     * JAXB:SPEC:J2S:0236(0237)
     * A field or property annotated with the @XmlElementWrapper annotation must be mapped as follows:
     * If @XmlElementWrapper.namespace() is not "##default" and different from the {target namespace} of the enclosing class, then
     * it must be mapped as specified as specified in Section Table 8-25, "Mapping: Property/field Element Wrapper with ref attribute,":
     * {min occurs} ::= 1 {max occurs} ::= 1
     *
     * <p>Legacy test case: testCase0001
     */
    @Test
    public void testCase0001() {
        generateSchema();
        compileAndValidate("pos10_1.xml", true);
    }

    /**
     * Same as {@link #testCase0001}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0001_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("pos10_1.xml", true);
    }

    /**
     * JAXB:SPEC:J2S:0236(0237)
     * A field or property annotated with the @XmlElementWrapper annotation must be mapped as follows:
     * If @XmlElementWrapper.namespace() is not "##default" and different from the {target namespace} of the enclosing class, then
     * it must be mapped as specified as specified in Section Table 8-25, "Mapping: Property/field Element Wrapper with ref attribute,":
     * {min occurs} ::= 1 {max occurs} ::= 1
     *
     * <p>Legacy test case: testCase0002
     */
    @Test
    public void testCase0002() {
        generateSchema();
        compileAndValidate("neg11_1.xml", false);
    }

    /**
     * Same as {@link #testCase0002}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0002_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg11_1.xml", false);
    }

    /**
     * JAXB:SPEC:J2S:0236(0237)
     * A field or property annotated with the @XmlElementWrapper annotation must be mapped as follows:
     * If @XmlElementWrapper.namespace() is not "##default" and different from the {target namespace} of the enclosing class, then
     * it must be mapped as specified as specified in Section Table 8-25, "Mapping: Property/field Element Wrapper with ref attribute,":
     * {min occurs} ::= 1 {max occurs} ::= 1
     *
     * <p>Legacy test case: testCase0003
     */
    @Test
    public void testCase0003() {
        generateSchema();
        compileAndValidate("neg11_2.xml", false);
    }

    /**
     * Same as {@link #testCase0003}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void testCase0003_schemagen() throws Exception {
        runSchemagen();
        compileAndValidate("neg11_2.xml", false);
    }
}
