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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined.xsd001;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/xsd001/jaxb}.
 */
public class Xsd001Test extends MultiSchemaTestSupport {

    public Xsd001Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined.xsd001");
    }

    /**
     * - use of elementFormDefault="unqualified" - unusual minOccurs/maxOccurs (3 and 7 respectively) - complexType with
     * simpleContent, and restriction. - simpleType within restriction.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void xsd001() throws Exception {
        checkSignature("xsd001.xsd");
    }

    /**
     * Legacy test case: xsd001.v00
     */
    @Test
    @Tag("positive")
    public void xsd001_document() throws Exception {
        validDocument("xsd001.xsd", "xsd001.v00.xml", "xsd001-xsd001.v00.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void xsd001_validationCheck() throws Exception {
        validationCheck("xsd001.xsd", "xsd001.v00.xml");
    }
}
