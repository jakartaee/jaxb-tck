/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.java2schema.CustomizedMapping.packages.XmlSchema.location;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import javasoft.sqe.tests.api.jakarta.xml.bind.J2XTestSupport;

/**
 * XmlSchema
 *
 * Test on XmlSchema annotation.
 *
 * <p>Migrated from {@code tests/java2schema/CustomizedMapping/packages/XmlSchema/location/Location001.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class Location001Test extends J2XTestSupport {

    public Location001Test() {
        super(new String[] {
                "CustomizedMapping.packages.XmlSchema.location.Location001"
            }, new String[] {
                "CustomizedMapping/packages/XmlSchema/location/package-info.java",
                "CustomizedMapping/packages/XmlSchema/location/Location001.java"
            });
    }

    /**
     * Jakarta XML Binding specification assertion: JAXB:SPEC:J2S:00391
     * Mapping: Package to XML target namespace
     * If location() is not "", a package will not produce any schema document.
     *
     * <p>Legacy test case: Location001n
     */
    @Test
    public void Location001n() {
        generateSchema();
        assertNoSchema();
    }

    /**
     * Same as {@link #Location001n}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void Location001n_schemagen() throws Exception {
        runSchemagen();
        assertNoSchema();
    }
}
