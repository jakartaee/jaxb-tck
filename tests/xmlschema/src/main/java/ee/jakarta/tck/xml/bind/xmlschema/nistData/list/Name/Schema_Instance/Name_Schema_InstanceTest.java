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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.Name.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/Name/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#Name">Name</a>
 */
public class Name_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Name_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.name.schema_instance");
    }

    /**
     * Type list/Name is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-Name-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-enumeration-1.xsd",
                "NISTXML-SV-IV-list-Name-enumeration-1-1.xml", "list-name-enumeration-NISTXML-SV-IV-list-Name-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-enumeration-1.xsd", "NISTXML-SV-IV-list-Name-enumeration-1-1.xml");
    }

    /**
     * Type list/Name is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-Name-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-enumeration-2.xsd",
                "NISTXML-SV-IV-list-Name-enumeration-2-1.xml", "list-name-enumeration-1-NISTXML-SV-IV-list-Name-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-enumeration-2.xsd", "NISTXML-SV-IV-list-Name-enumeration-2-1.xml");
    }

    /**
     * Type list/Name is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-Name-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-enumeration-3.xsd",
                "NISTXML-SV-IV-list-Name-enumeration-3-1.xml", "list-name-enumeration-2-NISTXML-SV-IV-list-Name-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-enumeration-3.xsd", "NISTXML-SV-IV-list-Name-enumeration-3-1.xml");
    }

    /**
     * Type list/Name is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-Name-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-enumeration-4.xsd",
                "NISTXML-SV-IV-list-Name-enumeration-4-1.xml", "list-name-enumeration-3-NISTXML-SV-IV-list-Name-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-enumeration-4.xsd", "NISTXML-SV-IV-list-Name-enumeration-4-1.xml");
    }

    /**
     * Type list/Name is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-Name-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_Name_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-enumeration-5.xsd",
                "NISTXML-SV-IV-list-Name-enumeration-5-1.xml", "list-name-enumeration-4-NISTXML-SV-IV-list-Name-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-enumeration-5.xsd", "NISTXML-SV-IV-list-Name-enumeration-5-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length() {
        assertCompiles("NISTSchema-SV-IV-list-Name-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-length-1.xsd",
                "NISTXML-SV-IV-list-Name-length-1-1.xml", "list-name-length-NISTXML-SV-IV-list-Name-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-length-1.xsd", "NISTXML-SV-IV-list-Name-length-1-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-Name-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_Name_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-length-2.xsd",
                "NISTXML-SV-IV-list-Name-length-2-1.xml", "list-name-length-1-NISTXML-SV-IV-list-Name-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-length-2.xsd", "NISTXML-SV-IV-list-Name-length-2-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-Name-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_Name_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-length-3.xsd",
                "NISTXML-SV-IV-list-Name-length-3-1.xml", "list-name-length-2-NISTXML-SV-IV-list-Name-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-length-3.xsd", "NISTXML-SV-IV-list-Name-length-3-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-Name-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_Name_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-length-4.xsd",
                "NISTXML-SV-IV-list-Name-length-4-1.xml", "list-name-length-3-NISTXML-SV-IV-list-Name-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-length-4.xsd", "NISTXML-SV-IV-list-Name-length-4-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-Name-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_Name_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-length-5.xsd",
                "NISTXML-SV-IV-list-Name-length-5-1.xml", "list-name-length-4-NISTXML-SV-IV-list-Name-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-length-5.xsd", "NISTXML-SV-IV-list-Name-length-5-1.xml");
    }

    /**
     * Type list/Name is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_5() {
        assertCompiles("NISTSchema-SV-II-list-Name-length-1.xsd");
    }

    /**
     * Type list/Name is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_6() {
        assertCompiles("NISTSchema-SV-II-list-Name-length-2.xsd");
    }

    /**
     * Type list/Name is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_7() {
        assertCompiles("NISTSchema-SV-II-list-Name-length-3.xsd");
    }

    /**
     * Type list/Name is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_8() {
        assertCompiles("NISTSchema-SV-II-list-Name-length-4.xsd");
    }

    /**
     * Type list/Name is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_length_9() {
        assertCompiles("NISTSchema-SV-II-list-Name-length-5.xsd");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-Name-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-maxLength-1.xsd",
                "NISTXML-SV-IV-list-Name-maxLength-1-1.xml", "list-name-maxlength-NISTXML-SV-IV-list-Name-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-maxLength-1.xsd", "NISTXML-SV-IV-list-Name-maxLength-1-1.xml");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-Name-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-maxLength-2.xsd",
                "NISTXML-SV-IV-list-Name-maxLength-2-1.xml", "list-name-maxlength-1-NISTXML-SV-IV-list-Name-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-maxLength-2.xsd", "NISTXML-SV-IV-list-Name-maxLength-2-1.xml");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-Name-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-maxLength-3.xsd",
                "NISTXML-SV-IV-list-Name-maxLength-3-1.xml", "list-name-maxlength-2-NISTXML-SV-IV-list-Name-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-maxLength-3.xsd", "NISTXML-SV-IV-list-Name-maxLength-3-1.xml");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-Name-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-maxLength-4.xsd",
                "NISTXML-SV-IV-list-Name-maxLength-4-1.xml", "list-name-maxlength-3-NISTXML-SV-IV-list-Name-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-maxLength-4.xsd", "NISTXML-SV-IV-list-Name-maxLength-4-1.xml");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-Name-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-maxLength-5.xsd",
                "NISTXML-SV-IV-list-Name-maxLength-5-1.xml", "list-name-maxlength-4-NISTXML-SV-IV-list-Name-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-maxLength-5.xsd", "NISTXML-SV-IV-list-Name-maxLength-5-1.xml");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-Name-maxLength-1.xsd");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-Name-maxLength-2.xsd");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-Name-maxLength-3.xsd");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-Name-maxLength-4.xsd");
    }

    /**
     * Type list/Name is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-Name-maxLength-5.xsd");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-Name-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-minLength-1.xsd",
                "NISTXML-SV-IV-list-Name-minLength-1-1.xml", "list-name-minlength-NISTXML-SV-IV-list-Name-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-minLength-1.xsd", "NISTXML-SV-IV-list-Name-minLength-1-1.xml");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-Name-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-minLength-2.xsd",
                "NISTXML-SV-IV-list-Name-minLength-2-1.xml", "list-name-minlength-1-NISTXML-SV-IV-list-Name-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-minLength-2.xsd", "NISTXML-SV-IV-list-Name-minLength-2-1.xml");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-Name-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-minLength-3.xsd",
                "NISTXML-SV-IV-list-Name-minLength-3-1.xml", "list-name-minlength-2-NISTXML-SV-IV-list-Name-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-minLength-3.xsd", "NISTXML-SV-IV-list-Name-minLength-3-1.xml");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-Name-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-minLength-4.xsd",
                "NISTXML-SV-IV-list-Name-minLength-4-1.xml", "list-name-minlength-3-NISTXML-SV-IV-list-Name-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-minLength-4.xsd", "NISTXML-SV-IV-list-Name-minLength-4-1.xml");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-Name-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-minLength-5.xsd",
                "NISTXML-SV-IV-list-Name-minLength-5-1.xml", "list-name-minlength-4-NISTXML-SV-IV-list-Name-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-minLength-5.xsd", "NISTXML-SV-IV-list-Name-minLength-5-1.xml");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-Name-minLength-1.xsd");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-Name-minLength-2.xsd");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-Name-minLength-3.xsd");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-Name-minLength-4.xsd");
    }

    /**
     * Type list/Name is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-Name-minLength-5.xsd");
    }

    /**
     * Type list/Name is restricted by facet pattern with value \i\c{48} \i\c{47} \i\c{13} \i\c{4} \i\c{46} \i\c{37}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-Name-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-pattern-1.xsd",
                "NISTXML-SV-IV-list-Name-pattern-1-1.xml", "list-name-pattern-NISTXML-SV-IV-list-Name-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-pattern-1.xsd", "NISTXML-SV-IV-list-Name-pattern-1-1.xml");
    }

    /**
     * Type list/Name is restricted by facet pattern with value \i\c{33} \i\c{52} \i\c{56} \i\c{6} \i\c{22}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-Name-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-pattern-2.xsd",
                "NISTXML-SV-IV-list-Name-pattern-2-1.xml", "list-name-pattern-1-NISTXML-SV-IV-list-Name-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-pattern-2.xsd", "NISTXML-SV-IV-list-Name-pattern-2-1.xml");
    }

    /**
     * Type list/Name is restricted by facet pattern with value \i\c{24} \i\c{23} \i\c{57} \i\c{50} \i\c{52} \i\c{35}
     * \i\c{28}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-Name-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-pattern-3.xsd",
                "NISTXML-SV-IV-list-Name-pattern-3-1.xml", "list-name-pattern-2-NISTXML-SV-IV-list-Name-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-pattern-3.xsd", "NISTXML-SV-IV-list-Name-pattern-3-1.xml");
    }

    /**
     * Type list/Name is restricted by facet pattern with value \i\c{19} \i\c{63} \i\c{18} \i\c{40} \i\c{12} \i\c{58}
     * \i\c{47} \i\c{54} \i\c{15}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-Name-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-pattern-4.xsd",
                "NISTXML-SV-IV-list-Name-pattern-4-1.xml", "list-name-pattern-3-NISTXML-SV-IV-list-Name-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-pattern-4.xsd", "NISTXML-SV-IV-list-Name-pattern-4-1.xml");
    }

    /**
     * Type list/Name is restricted by facet pattern with value \i\c{21} \i\c{22} \i\c{35} \i\c{25} \i\c{26} \i\c{12}
     * \i\c{48} \i\c{33} \i\c{44} \i\c{57}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-Name-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_Name_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-pattern-5.xsd",
                "NISTXML-SV-IV-list-Name-pattern-5-1.xml", "list-name-pattern-4-NISTXML-SV-IV-list-Name-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-pattern-5.xsd", "NISTXML-SV-IV-list-Name-pattern-5-1.xml");
    }

    /**
     * Type list/Name is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_Name_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-Name-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-Name-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_Name_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-Name-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-Name-whiteSpace-1-1.xml", "list-name-whitespace-NISTXML-SV-IV-list-Name-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_Name_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-Name-whiteSpace-1.xsd", "NISTXML-SV-IV-list-Name-whiteSpace-1-1.xml");
    }
}
