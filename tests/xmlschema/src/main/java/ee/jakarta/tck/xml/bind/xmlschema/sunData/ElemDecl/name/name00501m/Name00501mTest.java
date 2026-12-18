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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.name.name00501m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/name/name00501m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class Name00501mTest extends MultiSchemaTestSupport {

    public Name00501mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.name.name00501m");
    }

    /**
     * nillable is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" nillable="true" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m1() throws Exception {
        checkSignature("name00501m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m1_document() throws Exception {
        validDocument("name00501m1.xsd", "name00501m1_p.xml", "name00501m1-name00501m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m1_validationCheck() throws Exception {
        validationCheck("name00501m1.xsd", "name00501m1_p.xml");
    }

    /**
     * block and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" block="#all". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m10() {
        assertCompilationFails("name00501m10.xsd");
    }

    /**
     * type is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m11() throws Exception {
        checkSignature("name00501m11.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m11_document() throws Exception {
        validDocument("name00501m11.xsd", "name00501m11_p.xml", "name00501m11-name00501m11_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m11_validationCheck() throws Exception {
        validationCheck("name00501m11.xsd", "name00501m11_p.xml");
    }

    /**
     * type and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" type="xsd:boolean". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m12() {
        assertCompilationFails("name00501m12.xsd");
    }

    /**
     * minOccurs and ref are present (valid schema)
     *
     * <p>Declare an element. Set ref="Main" minOccurs="0". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m13() throws Exception {
        checkSignature("name00501m13.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m13_document() throws Exception {
        validDocument("name00501m13.xsd", "name00501m13_p.xml", "name00501m13-name00501m13_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m13_validationCheck() throws Exception {
        validationCheck("name00501m13.xsd", "name00501m13_p.xml");
    }

    /**
     * maxOccurs and ref are present (valid schema)
     *
     * <p>Declare an element. Set ref="Main" maxOccurs="unbounded". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m14() throws Exception {
        checkSignature("name00501m14.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m14_document() throws Exception {
        validDocument("name00501m14.xsd", "name00501m14_p.xml", "name00501m14-name00501m14_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m14_validationCheck() throws Exception {
        validationCheck("name00501m14.xsd", "name00501m14_p.xml");
    }

    /**
     * id and ref are present (valid schema)
     *
     * <p>Declare an element. Set ref="Main" id="X123". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m15() throws Exception {
        checkSignature("name00501m15.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m15_document() throws Exception {
        validDocument("name00501m15.xsd", "name00501m15_p.xml", "name00501m15-name00501m15_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m15_validationCheck() throws Exception {
        validationCheck("name00501m15.xsd", "name00501m15_p.xml");
    }

    /**
     * nillable and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" nillable="true". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m2() {
        assertCompilationFails("name00501m2.xsd");
    }

    /**
     * default is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" default="true" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m3() throws Exception {
        checkSignature("name00501m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m3_document() throws Exception {
        validDocument("name00501m3.xsd", "name00501m3_p.xml", "name00501m3-name00501m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m3_validationCheck() throws Exception {
        validationCheck("name00501m3.xsd", "name00501m3_p.xml");
    }

    /**
     * default and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" default="true". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m4() {
        assertCompilationFails("name00501m4.xsd");
    }

    /**
     * fixed is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" fixed="true" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m5() throws Exception {
        checkSignature("name00501m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m5_document() throws Exception {
        validDocument("name00501m5.xsd", "name00501m5_p.xml", "name00501m5-name00501m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m5_validationCheck() throws Exception {
        validationCheck("name00501m5.xsd", "name00501m5_p.xml");
    }

    /**
     * fixed and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" fixed="true". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m6() {
        assertCompilationFails("name00501m6.xsd");
    }

    /**
     * form is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" form="qualified" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m7() throws Exception {
        checkSignature("name00501m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m7_document() throws Exception {
        validDocument("name00501m7.xsd", "name00501m7_p.xml", "name00501m7-name00501m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m7_validationCheck() throws Exception {
        validationCheck("name00501m7.xsd", "name00501m7_p.xml");
    }

    /**
     * form and ref are present (invalid schema)
     *
     * <p>Declare an element. Set ref="Main" form="qualified". Check that the schema is invalid.
     */
    @Test
    @Tag("negative")
    public void name00501m8() {
        assertCompilationFails("name00501m8.xsd");
    }

    /**
     * block is present (valid schema)
     *
     * <p>Declare an element. Set name ="Local" block="#all" type="xsd:boolean". Check that the schema is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void name00501m9() throws Exception {
        checkSignature("name00501m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void name00501m9_document() throws Exception {
        validDocument("name00501m9.xsd", "name00501m9_p.xml", "name00501m9-name00501m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void name00501m9_validationCheck() throws Exception {
        validationCheck("name00501m9.xsd", "name00501m9_p.xml");
    }
}
