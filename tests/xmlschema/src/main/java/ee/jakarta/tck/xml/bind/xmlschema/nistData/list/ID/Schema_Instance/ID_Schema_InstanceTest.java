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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.ID.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/ID/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#ID">ID</a>
 */
public class ID_Schema_InstanceTest extends MultiSchemaTestSupport {

    public ID_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.id.schema_instance");
    }

    /**
     * Type list/ID is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-ID-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-enumeration-1.xsd",
                "NISTXML-SV-IV-list-ID-enumeration-1-1.xml", "list-id-enumeration-NISTXML-SV-IV-list-ID-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-enumeration-1.xsd", "NISTXML-SV-IV-list-ID-enumeration-1-1.xml");
    }

    /**
     * Type list/ID is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-ID-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-enumeration-2.xsd",
                "NISTXML-SV-IV-list-ID-enumeration-2-1.xml", "list-id-enumeration-1-NISTXML-SV-IV-list-ID-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-enumeration-2.xsd", "NISTXML-SV-IV-list-ID-enumeration-2-1.xml");
    }

    /**
     * Type list/ID is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-ID-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-enumeration-3.xsd",
                "NISTXML-SV-IV-list-ID-enumeration-3-1.xml", "list-id-enumeration-2-NISTXML-SV-IV-list-ID-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-enumeration-3.xsd", "NISTXML-SV-IV-list-ID-enumeration-3-1.xml");
    }

    /**
     * Type list/ID is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-ID-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-enumeration-4.xsd",
                "NISTXML-SV-IV-list-ID-enumeration-4-1.xml", "list-id-enumeration-3-NISTXML-SV-IV-list-ID-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-enumeration-4.xsd", "NISTXML-SV-IV-list-ID-enumeration-4-1.xml");
    }

    /**
     * Type list/ID is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-ID-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_ID_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-enumeration-5.xsd",
                "NISTXML-SV-IV-list-ID-enumeration-5-1.xml", "list-id-enumeration-4-NISTXML-SV-IV-list-ID-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-enumeration-5.xsd", "NISTXML-SV-IV-list-ID-enumeration-5-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length() {
        assertCompiles("NISTSchema-SV-IV-list-ID-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-length-1.xsd",
                "NISTXML-SV-IV-list-ID-length-1-1.xml", "list-id-length-NISTXML-SV-IV-list-ID-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-length-1.xsd", "NISTXML-SV-IV-list-ID-length-1-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-ID-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_ID_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-length-2.xsd",
                "NISTXML-SV-IV-list-ID-length-2-1.xml", "list-id-length-1-NISTXML-SV-IV-list-ID-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-length-2.xsd", "NISTXML-SV-IV-list-ID-length-2-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-ID-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_ID_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-length-3.xsd",
                "NISTXML-SV-IV-list-ID-length-3-1.xml", "list-id-length-2-NISTXML-SV-IV-list-ID-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-length-3.xsd", "NISTXML-SV-IV-list-ID-length-3-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-ID-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_ID_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-length-4.xsd",
                "NISTXML-SV-IV-list-ID-length-4-1.xml", "list-id-length-3-NISTXML-SV-IV-list-ID-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-length-4.xsd", "NISTXML-SV-IV-list-ID-length-4-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-ID-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_ID_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-length-5.xsd",
                "NISTXML-SV-IV-list-ID-length-5-1.xml", "list-id-length-4-NISTXML-SV-IV-list-ID-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-length-5.xsd", "NISTXML-SV-IV-list-ID-length-5-1.xml");
    }

    /**
     * Type list/ID is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_5() {
        assertCompiles("NISTSchema-SV-II-list-ID-length-1.xsd");
    }

    /**
     * Type list/ID is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_6() {
        assertCompiles("NISTSchema-SV-II-list-ID-length-2.xsd");
    }

    /**
     * Type list/ID is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_7() {
        assertCompiles("NISTSchema-SV-II-list-ID-length-3.xsd");
    }

    /**
     * Type list/ID is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_8() {
        assertCompiles("NISTSchema-SV-II-list-ID-length-4.xsd");
    }

    /**
     * Type list/ID is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_length_9() {
        assertCompiles("NISTSchema-SV-II-list-ID-length-5.xsd");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-ID-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-maxLength-1.xsd",
                "NISTXML-SV-IV-list-ID-maxLength-1-1.xml", "list-id-maxlength-NISTXML-SV-IV-list-ID-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-maxLength-1.xsd", "NISTXML-SV-IV-list-ID-maxLength-1-1.xml");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-ID-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-maxLength-2.xsd",
                "NISTXML-SV-IV-list-ID-maxLength-2-1.xml", "list-id-maxlength-1-NISTXML-SV-IV-list-ID-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-maxLength-2.xsd", "NISTXML-SV-IV-list-ID-maxLength-2-1.xml");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-ID-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-maxLength-3.xsd",
                "NISTXML-SV-IV-list-ID-maxLength-3-1.xml", "list-id-maxlength-2-NISTXML-SV-IV-list-ID-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-maxLength-3.xsd", "NISTXML-SV-IV-list-ID-maxLength-3-1.xml");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-ID-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-maxLength-4.xsd",
                "NISTXML-SV-IV-list-ID-maxLength-4-1.xml", "list-id-maxlength-3-NISTXML-SV-IV-list-ID-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-maxLength-4.xsd", "NISTXML-SV-IV-list-ID-maxLength-4-1.xml");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-ID-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-maxLength-5.xsd",
                "NISTXML-SV-IV-list-ID-maxLength-5-1.xml", "list-id-maxlength-4-NISTXML-SV-IV-list-ID-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-maxLength-5.xsd", "NISTXML-SV-IV-list-ID-maxLength-5-1.xml");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-ID-maxLength-1.xsd");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-ID-maxLength-2.xsd");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-ID-maxLength-3.xsd");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-ID-maxLength-4.xsd");
    }

    /**
     * Type list/ID is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-ID-maxLength-5.xsd");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-ID-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-minLength-1.xsd",
                "NISTXML-SV-IV-list-ID-minLength-1-1.xml", "list-id-minlength-NISTXML-SV-IV-list-ID-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-minLength-1.xsd", "NISTXML-SV-IV-list-ID-minLength-1-1.xml");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-ID-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-minLength-2.xsd",
                "NISTXML-SV-IV-list-ID-minLength-2-1.xml", "list-id-minlength-1-NISTXML-SV-IV-list-ID-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-minLength-2.xsd", "NISTXML-SV-IV-list-ID-minLength-2-1.xml");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-ID-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-minLength-3.xsd",
                "NISTXML-SV-IV-list-ID-minLength-3-1.xml", "list-id-minlength-2-NISTXML-SV-IV-list-ID-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-minLength-3.xsd", "NISTXML-SV-IV-list-ID-minLength-3-1.xml");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-ID-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-minLength-4.xsd",
                "NISTXML-SV-IV-list-ID-minLength-4-1.xml", "list-id-minlength-3-NISTXML-SV-IV-list-ID-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-minLength-4.xsd", "NISTXML-SV-IV-list-ID-minLength-4-1.xml");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-ID-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-minLength-5.xsd",
                "NISTXML-SV-IV-list-ID-minLength-5-1.xml", "list-id-minlength-4-NISTXML-SV-IV-list-ID-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-minLength-5.xsd", "NISTXML-SV-IV-list-ID-minLength-5-1.xml");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-ID-minLength-1.xsd");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-ID-minLength-2.xsd");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-ID-minLength-3.xsd");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-ID-minLength-4.xsd");
    }

    /**
     * Type list/ID is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-ID-minLength-5.xsd");
    }

    /**
     * Type list/ID is restricted by facet pattern with value [\i-[:]][\c-[:]]{2} [\i-[:]][\c-[:]]{57}
     * [\i-[:]][\c-[:]]{31} [\i-[:]][\c-[:]]{5} [\i-[:]][\c-[:]]{10} [\i-[:]][\c-[:]]{47} [\i-[:]][\c-[:]]{21}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-ID-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-pattern-1.xsd",
                "NISTXML-SV-IV-list-ID-pattern-1-1.xml", "list-id-pattern-NISTXML-SV-IV-list-ID-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-pattern-1.xsd", "NISTXML-SV-IV-list-ID-pattern-1-1.xml");
    }

    /**
     * Type list/ID is restricted by facet pattern with value [\i-[:]][\c-[:]]{5} [\i-[:]][\c-[:]]{36}
     * [\i-[:]][\c-[:]]{42} [\i-[:]][\c-[:]]{37} [\i-[:]][\c-[:]]{23} [\i-[:]][\c-[:]]{20} [\i-[:]][\c-[:]]{4}
     * [\i-[:]][\c-[:]]{36}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-ID-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-pattern-2.xsd",
                "NISTXML-SV-IV-list-ID-pattern-2-1.xml", "list-id-pattern-1-NISTXML-SV-IV-list-ID-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-pattern-2.xsd", "NISTXML-SV-IV-list-ID-pattern-2-1.xml");
    }

    /**
     * Type list/ID is restricted by facet pattern with value [\i-[:]][\c-[:]]{23} [\i-[:]][\c-[:]]{17}
     * [\i-[:]][\c-[:]]{11} [\i-[:]][\c-[:]]{50} [\i-[:]][\c-[:]]{12} [\i-[:]][\c-[:]]{53} [\i-[:]][\c-[:]]{61}
     * [\i-[:]][\c-[:]]{20} [\i-[:]][\c-[:]]{25}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-ID-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-pattern-3.xsd",
                "NISTXML-SV-IV-list-ID-pattern-3-1.xml", "list-id-pattern-2-NISTXML-SV-IV-list-ID-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-pattern-3.xsd", "NISTXML-SV-IV-list-ID-pattern-3-1.xml");
    }

    /**
     * Type list/ID is restricted by facet pattern with value [\i-[:]][\c-[:]]{37} [\i-[:]][\c-[:]]{30}
     * [\i-[:]][\c-[:]]{25} [\i-[:]][\c-[:]]{3} [\i-[:]][\c-[:]]{14}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-ID-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-pattern-4.xsd",
                "NISTXML-SV-IV-list-ID-pattern-4-1.xml", "list-id-pattern-3-NISTXML-SV-IV-list-ID-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-pattern-4.xsd", "NISTXML-SV-IV-list-ID-pattern-4-1.xml");
    }

    /**
     * Type list/ID is restricted by facet pattern with value [\i-[:]][\c-[:]]{59} [\i-[:]][\c-[:]]{51}
     * [\i-[:]][\c-[:]]{49} [\i-[:]][\c-[:]]{43} [\i-[:]][\c-[:]]{28} [\i-[:]][\c-[:]]{11} [\i-[:]][\c-[:]]{28}
     * [\i-[:]][\c-[:]]{15}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-ID-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_ID_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-pattern-5.xsd",
                "NISTXML-SV-IV-list-ID-pattern-5-1.xml", "list-id-pattern-4-NISTXML-SV-IV-list-ID-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-pattern-5.xsd", "NISTXML-SV-IV-list-ID-pattern-5-1.xml");
    }

    /**
     * Type list/ID is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_ID_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-ID-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-ID-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_ID_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-ID-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-ID-whiteSpace-1-1.xml", "list-id-whitespace-NISTXML-SV-IV-list-ID-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_ID_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-ID-whiteSpace-1.xsd", "NISTXML-SV-IV-list-ID-whiteSpace-1-1.xml");
    }
}
