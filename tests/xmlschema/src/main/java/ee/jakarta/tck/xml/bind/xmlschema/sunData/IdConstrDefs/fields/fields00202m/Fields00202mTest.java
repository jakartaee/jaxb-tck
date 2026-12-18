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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.IdConstrDefs.fields.fields00202m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/IdConstrDefs/fields/fields00202m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class Fields00202mTest extends MultiSchemaTestSupport {

    public Fields00202mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.idconstrdefs.fields.fields00202m");
    }

    /**
     * values of the fields are checked for equality: string(3.0) compares with decimal(-3) (valid schema)
     *
     * <p>The equality and inequality conditions appealed to in checking these constraints apply to the value of the
     * fields selected, so that for example 3.0 and 3 would be conflicting keys if they were both number, but
     * non-conflicting if they were both strings, or one was a string and one a number. In the test the first field of
     * type string has value "3.0". The second field of type decimal has value "-3".
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void fields00202m1() throws Exception {
        checkSignature("fields00202m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void fields00202m1_document() throws Exception {
        validDocument("fields00202m1.xsd", "fields00202m1_p.xml", "fields00202m1-fields00202m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void fields00202m1_validationCheck() throws Exception {
        validationCheck("fields00202m1.xsd", "fields00202m1_p.xml");
    }

    /**
     * values of the fields are checked for equality: string(3.0) compares with decimal(3) (valid schema)
     *
     * <p>The equality and inequality conditions appealed to in checking these constraints apply to the value of the
     * fields selected, so that for example 3.0 and 3 would be conflicting keys if they were both number, but
     * non-conflicting if they were both strings, or one was a string and one a number. In the test the first field of
     * type string has value "3.0". The second field of type decimal has value "3".
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void fields00202m2() throws Exception {
        checkSignature("fields00202m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void fields00202m2_document() throws Exception {
        validDocument("fields00202m2.xsd", "fields00202m2_p.xml", "fields00202m2-fields00202m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void fields00202m2_validationCheck() throws Exception {
        validationCheck("fields00202m2.xsd", "fields00202m2_p.xml");
    }

    /**
     * values of the fields are checked for equality: string(3.0) compares with decimal(3.0) (valid schema)
     *
     * <p>The equality and inequality conditions appealed to in checking these constraints apply to the value of the
     * fields selected, so that for example 3.0 and 3 would be conflicting keys if they were both number, but
     * non-conflicting if they were both strings, or one was a string and one a number. In the test the first field of
     * type string has value "3.0". The second field of type decimal has value "3.0".
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void fields00202m3() throws Exception {
        checkSignature("fields00202m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void fields00202m3_document() throws Exception {
        validDocument("fields00202m3.xsd", "fields00202m3_p.xml", "fields00202m3-fields00202m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void fields00202m3_validationCheck() throws Exception {
        validationCheck("fields00202m3.xsd", "fields00202m3_p.xml");
    }

    /**
     * values of the fields are checked for equality: string(3.0) compares with string(3) (valid schema)
     *
     * <p>The equality and inequality conditions appealed to in checking these constraints apply to the value of the
     * fields selected, so that for example 3.0 and 3 would be conflicting keys if they were both number, but
     * non-conflicting if they were both strings, or one was a string and one a number. In the test the first field of
     * type string has value "3.0". The second field of type string has value "3".
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void fields00202m4() throws Exception {
        checkSignature("fields00202m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void fields00202m4_document() throws Exception {
        validDocument("fields00202m4.xsd", "fields00202m4_p.xml", "fields00202m4-fields00202m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void fields00202m4_validationCheck() throws Exception {
        validationCheck("fields00202m4.xsd", "fields00202m4_p.xml");
    }

    /**
     * values of the fields are checked for equality: string(3.0) compares with string(3.0) (valid schema)
     *
     * <p>The equality and inequality conditions appealed to in checking these constraints apply to the value of the
     * fields selected, so that for example 3.0 and 3 would be conflicting keys if they were both number, but
     * non-conflicting if they were both strings, or one was a string and one a number. In the test the first field of
     * type string has value "3.0". The second field of type string has value "3.0".
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void fields00202m5() throws Exception {
        checkSignature("fields00202m5.xsd");
    }
}
