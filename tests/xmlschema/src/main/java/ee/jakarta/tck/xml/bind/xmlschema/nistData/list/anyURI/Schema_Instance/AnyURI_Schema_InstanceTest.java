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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.anyURI.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/anyURI/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#anyURI">anyURI</a>
 */
public class AnyURI_Schema_InstanceTest extends MultiSchemaTestSupport {

    public AnyURI_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.anyuri.schema_instance");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-enumeration-1.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-1-1.xml", "list-anyuri-enumeration-NISTXML-SV-IV-list-anyURI-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-enumeration-1.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-1-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-enumeration-2.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-2-1.xml", "list-anyuri-enumeration-1-NISTXML-SV-IV-list-anyURI-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-enumeration-2.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-2-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-enumeration-3.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-3-1.xml", "list-anyuri-enumeration-2-NISTXML-SV-IV-list-anyURI-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-enumeration-3.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-3-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-enumeration-4.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-4-1.xml", "list-anyuri-enumeration-3-NISTXML-SV-IV-list-anyURI-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-enumeration-4.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-4-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-enumeration-5.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-5-1.xml", "list-anyuri-enumeration-4-NISTXML-SV-IV-list-anyURI-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-enumeration-5.xsd",
                "NISTXML-SV-IV-list-anyURI-enumeration-5-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-enumeration-1.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-enumeration-2.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-enumeration-3.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-enumeration-4.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-enumeration-5.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-length-1.xsd",
                "NISTXML-SV-IV-list-anyURI-length-1-1.xml", "list-anyuri-length-NISTXML-SV-IV-list-anyURI-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-length-1.xsd", "NISTXML-SV-IV-list-anyURI-length-1-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-length-2.xsd",
                "NISTXML-SV-IV-list-anyURI-length-2-1.xml", "list-anyuri-length-1-NISTXML-SV-IV-list-anyURI-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-length-2.xsd", "NISTXML-SV-IV-list-anyURI-length-2-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-length-3.xsd",
                "NISTXML-SV-IV-list-anyURI-length-3-1.xml", "list-anyuri-length-2-NISTXML-SV-IV-list-anyURI-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-length-3.xsd", "NISTXML-SV-IV-list-anyURI-length-3-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-length-4.xsd",
                "NISTXML-SV-IV-list-anyURI-length-4-1.xml", "list-anyuri-length-3-NISTXML-SV-IV-list-anyURI-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-length-4.xsd", "NISTXML-SV-IV-list-anyURI-length-4-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-length-5.xsd",
                "NISTXML-SV-IV-list-anyURI-length-5-1.xml", "list-anyuri-length-4-NISTXML-SV-IV-list-anyURI-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-length-5.xsd", "NISTXML-SV-IV-list-anyURI-length-5-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_5() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-length-1.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_6() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-length-2.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_7() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-length-3.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_8() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-length-4.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_length_9() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-length-5.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-maxLength-1.xsd",
                "NISTXML-SV-IV-list-anyURI-maxLength-1-1.xml", "list-anyuri-maxlength-NISTXML-SV-IV-list-anyURI-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-maxLength-1.xsd", "NISTXML-SV-IV-list-anyURI-maxLength-1-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-maxLength-2.xsd",
                "NISTXML-SV-IV-list-anyURI-maxLength-2-1.xml", "list-anyuri-maxlength-1-NISTXML-SV-IV-list-anyURI-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-maxLength-2.xsd", "NISTXML-SV-IV-list-anyURI-maxLength-2-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-maxLength-3.xsd",
                "NISTXML-SV-IV-list-anyURI-maxLength-3-1.xml", "list-anyuri-maxlength-2-NISTXML-SV-IV-list-anyURI-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-maxLength-3.xsd", "NISTXML-SV-IV-list-anyURI-maxLength-3-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-maxLength-4.xsd",
                "NISTXML-SV-IV-list-anyURI-maxLength-4-1.xml", "list-anyuri-maxlength-3-NISTXML-SV-IV-list-anyURI-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-maxLength-4.xsd", "NISTXML-SV-IV-list-anyURI-maxLength-4-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-maxLength-5.xsd",
                "NISTXML-SV-IV-list-anyURI-maxLength-5-1.xml", "list-anyuri-maxlength-4-NISTXML-SV-IV-list-anyURI-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-maxLength-5.xsd", "NISTXML-SV-IV-list-anyURI-maxLength-5-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-maxLength-1.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-maxLength-2.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-maxLength-3.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-maxLength-4.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-maxLength-5.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-minLength-1.xsd",
                "NISTXML-SV-IV-list-anyURI-minLength-1-1.xml", "list-anyuri-minlength-NISTXML-SV-IV-list-anyURI-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-minLength-1.xsd", "NISTXML-SV-IV-list-anyURI-minLength-1-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-minLength-2.xsd",
                "NISTXML-SV-IV-list-anyURI-minLength-2-1.xml", "list-anyuri-minlength-1-NISTXML-SV-IV-list-anyURI-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-minLength-2.xsd", "NISTXML-SV-IV-list-anyURI-minLength-2-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-minLength-3.xsd",
                "NISTXML-SV-IV-list-anyURI-minLength-3-1.xml", "list-anyuri-minlength-2-NISTXML-SV-IV-list-anyURI-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-minLength-3.xsd", "NISTXML-SV-IV-list-anyURI-minLength-3-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-minLength-4.xsd",
                "NISTXML-SV-IV-list-anyURI-minLength-4-1.xml", "list-anyuri-minlength-3-NISTXML-SV-IV-list-anyURI-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-minLength-4.xsd", "NISTXML-SV-IV-list-anyURI-minLength-4-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-minLength-5.xsd",
                "NISTXML-SV-IV-list-anyURI-minLength-5-1.xml", "list-anyuri-minlength-4-NISTXML-SV-IV-list-anyURI-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-minLength-5.xsd", "NISTXML-SV-IV-list-anyURI-minLength-5-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-minLength-1.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-minLength-2.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-minLength-3.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-minLength-4.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-minLength-5.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,7}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,7}\.){1,3}\c{3} \c{3,6}://(\c{1,9}\.){1,2}\c{3} \c{3,6}://(\c{1,8}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,6}\.){1,2}\c{3} \c{3,6}://(\c{1,8}\.){1,2}\c{3} \c{3,6}://(\c{1,7}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,6}\.){1,2}\c{3} \c{3,6}://(\c{1,8}\.){1,4}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-pattern-1.xsd",
                "NISTXML-SV-IV-list-anyURI-pattern-1-1.xml", "list-anyuri-pattern-NISTXML-SV-IV-list-anyURI-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-pattern-1.xsd", "NISTXML-SV-IV-list-anyURI-pattern-1-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,10}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,4}\.){1,2}\c{3} \c{3,6}://(\c{1,6}\.){1,3}\c{3} \c{3,6}://(\c{1,4}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,5}\.){1,4}\c{3} \c{3,6}://(\c{1,6}\.){1,5}\c{3} \c{3,6}://(\c{1,3}\.){1,2}\c{3}
     * \c{3,6}://(\c{1,8}\.){1,5}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-pattern-2.xsd",
                "NISTXML-SV-IV-list-anyURI-pattern-2-1.xml", "list-anyuri-pattern-1-NISTXML-SV-IV-list-anyURI-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-pattern-2.xsd", "NISTXML-SV-IV-list-anyURI-pattern-2-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,9}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,7}\.){1,4}\c{3} \c{3,6}://(\c{1,7}\.){1,5}\c{3} \c{3,6}://(\c{1,7}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,10}\.){1,4}\c{3} \c{3,6}://(\c{1,10}\.){1,5}\c{3} \c{3,6}://(\c{1,10}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,5}\.){1,2}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-pattern-3.xsd",
                "NISTXML-SV-IV-list-anyURI-pattern-3-1.xml", "list-anyuri-pattern-2-NISTXML-SV-IV-list-anyURI-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-pattern-3.xsd", "NISTXML-SV-IV-list-anyURI-pattern-3-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,7}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,3}\.){1,3}\c{3} \c{3,6}://(\c{1,5}\.){1,4}\c{3} \c{3,6}://(\c{1,10}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,8}\.){1,4}\c{3} \c{3,6}://(\c{1,5}\.){1,3}\c{3} \c{3,6}://(\c{1,3}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,4}\.){1,3}\c{3} \c{3,6}://(\c{1,9}\.){1,3}\c{3} \c{3,6}://(\c{1,9}\.){1,4}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-pattern-4.xsd",
                "NISTXML-SV-IV-list-anyURI-pattern-4-1.xml", "list-anyuri-pattern-3-NISTXML-SV-IV-list-anyURI-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-pattern-4.xsd", "NISTXML-SV-IV-list-anyURI-pattern-4-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,9}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,8}\.){1,3}\c{3} \c{3,6}://(\c{1,4}\.){1,3}\c{3} \c{3,6}://(\c{1,4}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,4}\.){1,4}\c{3} \c{3,6}://(\c{1,7}\.){1,5}\c{3} \c{3,6}://(\c{1,8}\.){1,5}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-pattern-5.xsd",
                "NISTXML-SV-IV-list-anyURI-pattern-5-1.xml", "list-anyuri-pattern-4-NISTXML-SV-IV-list-anyURI-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-pattern-5.xsd", "NISTXML-SV-IV-list-anyURI-pattern-5-1.xml");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,10}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,10}\.){1,3}\c{3} \c{3,6}://(\c{1,9}\.){1,3}\c{3} \c{3,6}://(\c{1,8}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,9}\.){1,3}\c{3} \c{3,6}://(\c{1,9}\.){1,4}\c{3} \c{3,6}://(\c{1,4}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,6}\.){1,3}\c{3} \c{3,6}://(\c{1,3}\.){1,4}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-pattern-1.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,9}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,4}\.){1,2}\c{3} \c{3,6}://(\c{1,11}\.){1,3}\c{3} \c{3,6}://(\c{1,8}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,11}\.){1,3}\c{3} \c{3,6}://(\c{1,10}\.){1,4}\c{3} \c{3,6}://(\c{1,9}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,7}\.){1,5}\c{3} \c{3,6}://(\c{1,5}\.){1,4}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-pattern-2.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,9}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,5}\.){1,3}\c{3} \c{3,6}://(\c{1,6}\.){1,3}\c{3} \c{3,6}://(\c{1,8}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,3}\.){1,5}\c{3} \c{3,6}://(\c{1,7}\.){1,2}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-pattern-3.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,10}\.){1,5}\c{3}
     * \c{3,6}://(\c{1,7}\.){1,4}\c{3} \c{3,6}://(\c{1,3}\.){1,2}\c{3} \c{3,6}://(\c{1,6}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,7}\.){1,2}\c{3} \c{3,6}://(\c{1,4}\.){1,2}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-pattern-4.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet pattern with value \c{3,6}://(\c{1,8}\.){1,2}\c{3}
     * \c{3,6}://(\c{1,8}\.){1,5}\c{3} \c{3,6}://(\c{1,6}\.){1,2}\c{3} \c{3,6}://(\c{1,10}\.){1,4}\c{3}
     * \c{3,6}://(\c{1,8}\.){1,3}\c{3} \c{3,6}://(\c{1,4}\.){1,4}\c{3} \c{3,6}://(\c{1,7}\.){1,3}\c{3}
     * \c{3,6}://(\c{1,4}\.){1,5}\c{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-anyURI-pattern-5.xsd");
    }

    /**
     * Type list/anyURI is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_anyURI_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-anyURI-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-anyURI-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_anyURI_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-anyURI-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-anyURI-whiteSpace-1-1.xml", "list-anyuri-whitespace-NISTXML-SV-IV-list-anyURI-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_anyURI_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-anyURI-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-anyURI-whiteSpace-1-1.xml");
    }
}
