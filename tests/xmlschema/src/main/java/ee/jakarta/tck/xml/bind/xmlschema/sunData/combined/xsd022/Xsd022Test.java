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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.xsd022;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/xsd022/jaxb}.
 */
public class Xsd022Test extends MultiSchemaTestSupport {

    public Xsd022Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.xsd022");
    }

    /**
     * Various forms of forward reference to the simple type.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void xsd022() throws Exception {
        checkSignature("xsd022.xsd");
    }

    /**
     * Legacy test case: xsd022.v00
     */
    @Test
    @Tag("positive")
    public void xsd022_document() throws Exception {
        validDocument("xsd022.xsd", "xsd022.v00.xml", "xsd022-xsd022.v00.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void xsd022_validationCheck() throws Exception {
        validationCheck("xsd022.xsd", "xsd022.v00.xml");
    }
}
