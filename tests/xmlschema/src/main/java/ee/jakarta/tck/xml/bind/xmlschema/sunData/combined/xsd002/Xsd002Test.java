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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.xsd002;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/xsd002/jaxb}.
 */
public class Xsd002Test extends MultiSchemaTestSupport {

    public Xsd002Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.xsd002");
    }

    /**
     * - use of elementFormDefault="unqualified". - use of elementFormDefault and form attribute. - implicit use of
     * "ur-type" as the content model of element.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void xsd002() throws Exception {
        checkSignature("xsd002.xsd");
    }

    /**
     * Legacy test case: xsd002.v00
     */
    @Test
    @Tag("positive")
    public void xsd002_document() throws Exception {
        validDocument("xsd002.xsd", "xsd002.v00.xml", "xsd002-xsd002.v00.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void xsd002_validationCheck() throws Exception {
        validationCheck("xsd002.xsd", "xsd002.v00.xml");
    }
}
