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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.maxOccurs.maxOccurs00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/maxOccurs/maxOccurs00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class MaxOccurs00201mTest extends MultiSchemaTestSupport {

    public MaxOccurs00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.maxoccurs.maxoccurs00201m");
    }

    /**
     * Default value of the {maxOccurs} property when the ref attribute is used. (valid schema)
     *
     * <p>Define one local that refers to a global one. Omit maxOccurs attribute. Check that the value of the {maxOccurs}
     * property is 1.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void maxoccurs00201m() throws Exception {
        checkSignature("maxOccurs00201m.xsd");
    }

    /**
     * Legacy test case: maxOccurs00201m1_p
     */
    @Test
    @Tag("positive")
    public void maxoccurs00201m_document() throws Exception {
        validDocument("maxOccurs00201m.xsd", "maxOccurs00201m1_p.xml", "maxoccurs00201m-maxOccurs00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void maxoccurs00201m_validationCheck() throws Exception {
        validationCheck("maxOccurs00201m.xsd", "maxOccurs00201m1_p.xml");
    }
}
