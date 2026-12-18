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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.xsd003b;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/xsd003b/jaxb}.
 */
public class Xsd003bTest extends MultiSchemaTestSupport {

    public Xsd003bTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.xsd003b");
    }

    /**
     * Element redefinition. Test with redefinition with self-reference. &#64;add in xsd003b.n00.xml must be number.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void xsd003b() throws Exception {
        checkSignature("xsd003b.xsd");
    }

    /**
     * Legacy test case: xsd003b.v00
     */
    @Test
    @Tag("positive")
    public void xsd003b_document() throws Exception {
        validDocument("xsd003b.xsd", "xsd003b.v00.xml", "xsd003b-xsd003b.v00.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void xsd003b_validationCheck() throws Exception {
        validationCheck("xsd003b.xsd", "xsd003b.v00.xml");
    }

    /**
     * Test with redefinition with self-reference. Undefined name. For some reason, this breaks MSV.
     */
    @Test
    @Tag("negative")
    public void xsd003b_e() {
        assertCompilationFails("xsd003b.e.xsd");
    }
}
