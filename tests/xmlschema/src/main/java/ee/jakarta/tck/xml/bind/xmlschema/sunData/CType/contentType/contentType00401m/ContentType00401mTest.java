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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.CType.contentType.contentType00401m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/CType/contentType/contentType00401m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class ContentType00401mTest extends MultiSchemaTestSupport {

    public ContentType00401mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.ctype.contenttype.contenttype00401m");
    }

    /**
     * An mixed content type (valid schema)
     *
     * <p>A mixed {content type} *validates* elements whose element [children] (i.e. specifically ignoring other
     * [children] such as character information items) conform to the supplied *content model*.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void contenttype00401m() throws Exception {
        checkSignature("contentType00401m.xsd");
    }

    /**
     * Legacy test case: contentType00401m1_p
     */
    @Test
    @Tag("positive")
    public void contenttype00401m_document() throws Exception {
        validDocument("contentType00401m.xsd",
                "contentType00401m1_p.xml", "contenttype00401m-contentType00401m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void contenttype00401m_validationCheck() throws Exception {
        validationCheck("contentType00401m.xsd", "contentType00401m1_p.xml");
    }
}
