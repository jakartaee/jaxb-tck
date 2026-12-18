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
 * Negative test. JAXB2.0 spec, 8.9.10.2:
 * If the type of the field or property is not a collection type, then the type
 * of the property or field must map to a schema simple type.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/property_fields/XmlValue/src06.test.xml}.
 */
@Tag("negative")
@Tag("runtime")
public class src06Test extends J2XTestSupport {

    public src06Test() {
        super(new String[] {
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlValue.src06.src",
                "ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.property_fields.XmlValue.src06.Bar"
            }, new String[] {
                "ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/property_fields/XmlValue/src06/src06.java"
            });
    }

    /**
     * <p>Legacy test case: stub
     */
    @Test
    public void stub() {
        assertGenerationFails();
    }

    /**
     * Same as {@link #stub}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void stub_schemagen() throws Exception {
        assertSchemagenFails();
    }
}
