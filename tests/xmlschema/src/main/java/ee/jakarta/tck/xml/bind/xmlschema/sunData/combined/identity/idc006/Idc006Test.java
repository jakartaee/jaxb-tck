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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.identity.idc006;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/identity/idc006/jaxb}.
 */
public class Idc006Test extends MultiSchemaTestSupport {

    public Idc006Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.identity.idc006");
    }

    /**
     * ID Constaints. XPath engine test: ".//a/*&#47;b" and use of "." for both selector and field.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idc006_nogen() throws Exception {
        checkSignature("idc006.nogen.xsd");
    }

    /**
     * Legacy test case: idc006.nogen.v00
     */
    @Test
    @Tag("positive")
    public void idc006_nogen_document() throws Exception {
        validDocument("idc006.nogen.xsd", "idc006.nogen.v00.xml", "idc006.nogen-idc006.nogen.v00.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idc006_nogen_validationCheck() throws Exception {
        validationCheck("idc006.nogen.xsd", "idc006.nogen.v00.xml");
    }
}
