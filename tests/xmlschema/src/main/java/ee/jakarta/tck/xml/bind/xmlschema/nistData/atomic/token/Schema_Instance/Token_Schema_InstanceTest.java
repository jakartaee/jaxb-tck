/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.token.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/token/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#token">token</a>
 */
public class Token_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Token_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.token.schema_instance");
    }

    /**
     * Type atomic/token is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_token_enumeration() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-token-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-1-1.xml", "atomic-token-enumeration-NISTXML-SV-IV-atomic-token-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-1-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_token_enumeration_1() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-token-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-2-1.xml", "atomic-token-enumeration-1-NISTXML-SV-IV-atomic-token-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-2-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_token_enumeration_2() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-token-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-3-1.xml", "atomic-token-enumeration-2-NISTXML-SV-IV-atomic-token-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-3-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_token_enumeration_3() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-token-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-4-1.xml", "atomic-token-enumeration-3-NISTXML-SV-IV-atomic-token-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-4-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_token_enumeration_4() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-token-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-5-1.xml", "atomic-token-enumeration-4-NISTXML-SV-IV-atomic-token-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-token-enumeration-5-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-length-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-length-1.xsd",
                "NISTXML-SV-IV-atomic-token-length-1-1.xml", "atomic-token-length-NISTXML-SV-IV-atomic-token-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-length-1.xsd", "NISTXML-SV-IV-atomic-token-length-1-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-length-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-length-2.xsd",
                "NISTXML-SV-IV-atomic-token-length-2-1.xml", "atomic-token-length-1-NISTXML-SV-IV-atomic-token-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-length-2.xsd", "NISTXML-SV-IV-atomic-token-length-2-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 662.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-length-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-length-3.xsd",
                "NISTXML-SV-IV-atomic-token-length-3-1.xml", "atomic-token-length-2-NISTXML-SV-IV-atomic-token-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-length-3.xsd", "NISTXML-SV-IV-atomic-token-length-3-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 979.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-length-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-length-4.xsd",
                "NISTXML-SV-IV-atomic-token-length-4-1.xml", "atomic-token-length-3-NISTXML-SV-IV-atomic-token-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-length-4.xsd", "NISTXML-SV-IV-atomic-token-length-4-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-length-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-length-5.xsd",
                "NISTXML-SV-IV-atomic-token-length-5-1.xml", "atomic-token-length-4-NISTXML-SV-IV-atomic-token-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-length-5.xsd", "NISTXML-SV-IV-atomic-token-length-5-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet length with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_5() {
        assertCompiles("NISTSchema-SV-II-atomic-token-length-1.xsd");
    }

    /**
     * Type atomic/token is restricted by facet length with value 370.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_6() {
        assertCompiles("NISTSchema-SV-II-atomic-token-length-2.xsd");
    }

    /**
     * Type atomic/token is restricted by facet length with value 780.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_7() {
        assertCompiles("NISTSchema-SV-II-atomic-token-length-3.xsd");
    }

    /**
     * Type atomic/token is restricted by facet length with value 645.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_8() {
        assertCompiles("NISTSchema-SV-II-atomic-token-length-4.xsd");
    }

    /**
     * Type atomic/token is restricted by facet length with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_length_9() {
        assertCompiles("NISTSchema-SV-II-atomic-token-length-5.xsd");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-1-1.xml", "atomic-token-maxlength-NISTXML-SV-IV-atomic-token-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-1-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 919.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-2-1.xml", "atomic-token-maxlength-1-NISTXML-SV-IV-atomic-token-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-2-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 834.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-3-1.xml", "atomic-token-maxlength-2-NISTXML-SV-IV-atomic-token-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-3-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 670.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-4-1.xml", "atomic-token-maxlength-3-NISTXML-SV-IV-atomic-token-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-4-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-5-1.xml", "atomic-token-maxlength-4-NISTXML-SV-IV-atomic-token-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-token-maxLength-5-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-token-maxLength-1.xsd");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 576.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-token-maxLength-2.xsd");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 664.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-token-maxLength-3.xsd");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 720.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-token-maxLength-4.xsd");
    }

    /**
     * Type atomic/token is restricted by facet maxLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-token-maxLength-5.xsd");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-1-1.xml", "atomic-token-minlength-NISTXML-SV-IV-atomic-token-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-1-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 305.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-2-1.xml", "atomic-token-minlength-1-NISTXML-SV-IV-atomic-token-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-2-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 39.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-3-1.xml", "atomic-token-minlength-2-NISTXML-SV-IV-atomic-token-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-3-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 202.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-4-1.xml", "atomic-token-minlength-3-NISTXML-SV-IV-atomic-token-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-4-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-5-1.xml", "atomic-token-minlength-4-NISTXML-SV-IV-atomic-token-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-token-minLength-5-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 211.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-token-minLength-2.xsd");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 735.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-token-minLength-3.xsd");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 360.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-token-minLength-4.xsd");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 297.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-token-minLength-5.xsd");
    }

    /**
     * Type atomic/token is restricted by facet minLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_minLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-token-minLength-6.xsd");
    }

    /**
     * Type atomic/token is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){2},\s[A-Z]{2}\s15464.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-token-pattern-1-1.xml", "atomic-token-pattern-NISTXML-SV-IV-atomic-token-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-pattern-1.xsd", "NISTXML-SV-IV-atomic-token-pattern-1-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){3},\s[A-Z]{2}\s19851-1515.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-token-pattern-2-1.xml", "atomic-token-pattern-1-NISTXML-SV-IV-atomic-token-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-pattern-2.xsd", "NISTXML-SV-IV-atomic-token-pattern-2-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){3},\s[A-Z]{2}\s13653.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-token-pattern-3-1.xml", "atomic-token-pattern-2-NISTXML-SV-IV-atomic-token-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-pattern-3.xsd", "NISTXML-SV-IV-atomic-token-pattern-3-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){3}Street\s([A-Z][a-z]{1,20}\s){2},\s[A-Z]{2}\s13573.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-token-pattern-4-1.xml", "atomic-token-pattern-3-NISTXML-SV-IV-atomic-token-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-pattern-4.xsd", "NISTXML-SV-IV-atomic-token-pattern-4-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){2}Street\s([A-Z][a-z]{1,20}\s){2},\s[A-Z]{2}\s13926-1478.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-token-pattern-5-1.xml", "atomic-token-pattern-4-NISTXML-SV-IV-atomic-token-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-pattern-5.xsd", "NISTXML-SV-IV-atomic-token-pattern-5-1.xml");
    }

    /**
     * Type atomic/token is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_token_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-token-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-token-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_token_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-token-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-token-whiteSpace-1-1.xml", "atomic-token-whitespace-NISTXML-SV-IV-atomic-token-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_token_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-token-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-token-whiteSpace-1-1.xml");
    }
}
