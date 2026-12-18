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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.abstract_.abstract00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/abstract/abstract00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Abstract00101mTest extends MultiSchemaTestSupport {

    public Abstract00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.abstract_.abstract00101m");
    }

    /**
     * Abstract declarations may not be used to validate element content. (valid schema)
     *
     * <p>Define an element within a substitution group headed by another element which is abstract. The elements have the
     * same type. Try to substitute the head element with the first one. Try to use the head itself.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void abstract00101m() throws Exception {
        checkSignature("abstract00101m.xsd");
    }

    /**
     * Legacy test case: abstract00101m1_p
     */
    @Test
    @Tag("positive")
    public void abstract00101m_document() throws Exception {
        validDocument("abstract00101m.xsd", "abstract00101m1_p.xml", "abstract00101m-abstract00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void abstract00101m_validationCheck() throws Exception {
        validationCheck("abstract00101m.xsd", "abstract00101m1_p.xml");
    }
}
