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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.combined._008;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/combined/008/jaxb}.
 */
public class Combined_008Test extends MultiSchemaTestSupport {

    public Combined_008Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.combined._008");
    }

    /**
     * test
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void test008() throws Exception {
        checkSignature("test.xsd");
    }

    /**
     * Legacy test case: test.2.v
     */
    @Test
    @Tag("positive")
    public void test008_document() throws Exception {
        validDocument("test.xsd", "test.2.v.xml", "test008-test.2.v.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void test008_validationCheck() throws Exception {
        validationCheck("test.xsd", "test.2.v.xml");
    }
}
