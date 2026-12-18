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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.targetNS.targetNS00301m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/targetNS/targetNS00301m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class TargetNS00301mTest extends MultiSchemaTestSupport {

    public TargetNS00301mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.targetns.targetns00301m");
    }

    /**
     * The form attribute is set to qualified. The elementFormDefault attribute is omitted. (valid schema)
     *
     * <p>Set the form attribute of the local element declaration to qualified . Omit the elementFormDefault attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00301m1() throws Exception {
        checkSignature("targetNS00301m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00301m1_document() throws Exception {
        validDocument("targetNS00301m1.xsd", "targetNS00301m1_p.xml", "targetns00301m1-targetNS00301m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00301m1_validationCheck() throws Exception {
        validationCheck("targetNS00301m1.xsd", "targetNS00301m1_p.xml");
    }

    /**
     * The form attribute is set to unqualified. The elementFormDefault attribute is omitted. (valid schema)
     *
     * <p>Set the form attribute of the local element declaration to unqualified . Omit the elementFormDefault attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00301m2() throws Exception {
        checkSignature("targetNS00301m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00301m2_document() throws Exception {
        validDocument("targetNS00301m2.xsd", "targetNS00301m2_p.xml", "targetns00301m2-targetNS00301m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00301m2_validationCheck() throws Exception {
        validationCheck("targetNS00301m2.xsd", "targetNS00301m2_p.xml");
    }

    /**
     * Both the form and elementFormDefault attributes are omitted. (valid schema)
     *
     * <p>Omit the form attribute of the local element declaration. Omit the elementFormDefault attribute.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00301m3() throws Exception {
        checkSignature("targetNS00301m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00301m3_document() throws Exception {
        validDocument("targetNS00301m3.xsd", "targetNS00301m3_p.xml", "targetns00301m3-targetNS00301m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00301m3_validationCheck() throws Exception {
        validationCheck("targetNS00301m3.xsd", "targetNS00301m3_p.xml");
    }
}
