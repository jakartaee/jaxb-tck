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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.date.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/date/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#date">date</a>
 */
public class Date_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Date_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.date.schema_instance");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-date-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-enumeration-1.xsd",
                "NISTXML-SV-IV-list-date-enumeration-1-1.xml", "list-date-enumeration-NISTXML-SV-IV-list-date-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-enumeration-1.xsd", "NISTXML-SV-IV-list-date-enumeration-1-1.xml");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-date-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-enumeration-2.xsd",
                "NISTXML-SV-IV-list-date-enumeration-2-1.xml", "list-date-enumeration-1-NISTXML-SV-IV-list-date-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-enumeration-2.xsd", "NISTXML-SV-IV-list-date-enumeration-2-1.xml");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-date-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-enumeration-3.xsd",
                "NISTXML-SV-IV-list-date-enumeration-3-1.xml", "list-date-enumeration-2-NISTXML-SV-IV-list-date-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-enumeration-3.xsd", "NISTXML-SV-IV-list-date-enumeration-3-1.xml");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-date-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-enumeration-4.xsd",
                "NISTXML-SV-IV-list-date-enumeration-4-1.xml", "list-date-enumeration-3-NISTXML-SV-IV-list-date-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-enumeration-4.xsd", "NISTXML-SV-IV-list-date-enumeration-4-1.xml");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-date-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-enumeration-5.xsd",
                "NISTXML-SV-IV-list-date-enumeration-5-1.xml", "list-date-enumeration-4-NISTXML-SV-IV-list-date-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-enumeration-5.xsd", "NISTXML-SV-IV-list-date-enumeration-5-1.xml");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-date-enumeration-1.xsd");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-date-enumeration-2.xsd");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-date-enumeration-3.xsd");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-date-enumeration-4.xsd");
    }

    /**
     * Type list/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_date_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-date-enumeration-5.xsd");
    }

    /**
     * Type list/date is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length() {
        assertCompiles("NISTSchema-SV-IV-list-date-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-length-1.xsd",
                "NISTXML-SV-IV-list-date-length-1-1.xml", "list-date-length-NISTXML-SV-IV-list-date-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-length-1.xsd", "NISTXML-SV-IV-list-date-length-1-1.xml");
    }

    /**
     * Type list/date is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-date-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_date_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-length-2.xsd",
                "NISTXML-SV-IV-list-date-length-2-1.xml", "list-date-length-1-NISTXML-SV-IV-list-date-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-length-2.xsd", "NISTXML-SV-IV-list-date-length-2-1.xml");
    }

    /**
     * Type list/date is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-date-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_date_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-length-3.xsd",
                "NISTXML-SV-IV-list-date-length-3-1.xml", "list-date-length-2-NISTXML-SV-IV-list-date-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-length-3.xsd", "NISTXML-SV-IV-list-date-length-3-1.xml");
    }

    /**
     * Type list/date is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-date-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_date_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-length-4.xsd",
                "NISTXML-SV-IV-list-date-length-4-1.xml", "list-date-length-3-NISTXML-SV-IV-list-date-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-length-4.xsd", "NISTXML-SV-IV-list-date-length-4-1.xml");
    }

    /**
     * Type list/date is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-date-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_date_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-length-5.xsd",
                "NISTXML-SV-IV-list-date-length-5-1.xml", "list-date-length-4-NISTXML-SV-IV-list-date-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-length-5.xsd", "NISTXML-SV-IV-list-date-length-5-1.xml");
    }

    /**
     * Type list/date is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_5() {
        assertCompiles("NISTSchema-SV-II-list-date-length-1.xsd");
    }

    /**
     * Type list/date is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_6() {
        assertCompiles("NISTSchema-SV-II-list-date-length-2.xsd");
    }

    /**
     * Type list/date is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_7() {
        assertCompiles("NISTSchema-SV-II-list-date-length-3.xsd");
    }

    /**
     * Type list/date is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_8() {
        assertCompiles("NISTSchema-SV-II-list-date-length-4.xsd");
    }

    /**
     * Type list/date is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_date_length_9() {
        assertCompiles("NISTSchema-SV-II-list-date-length-5.xsd");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-date-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-maxLength-1.xsd",
                "NISTXML-SV-IV-list-date-maxLength-1-1.xml", "list-date-maxlength-NISTXML-SV-IV-list-date-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-maxLength-1.xsd", "NISTXML-SV-IV-list-date-maxLength-1-1.xml");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-date-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-maxLength-2.xsd",
                "NISTXML-SV-IV-list-date-maxLength-2-1.xml", "list-date-maxlength-1-NISTXML-SV-IV-list-date-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-maxLength-2.xsd", "NISTXML-SV-IV-list-date-maxLength-2-1.xml");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-date-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-maxLength-3.xsd",
                "NISTXML-SV-IV-list-date-maxLength-3-1.xml", "list-date-maxlength-2-NISTXML-SV-IV-list-date-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-maxLength-3.xsd", "NISTXML-SV-IV-list-date-maxLength-3-1.xml");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-date-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-maxLength-4.xsd",
                "NISTXML-SV-IV-list-date-maxLength-4-1.xml", "list-date-maxlength-3-NISTXML-SV-IV-list-date-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-maxLength-4.xsd", "NISTXML-SV-IV-list-date-maxLength-4-1.xml");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-date-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-maxLength-5.xsd",
                "NISTXML-SV-IV-list-date-maxLength-5-1.xml", "list-date-maxlength-4-NISTXML-SV-IV-list-date-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-maxLength-5.xsd", "NISTXML-SV-IV-list-date-maxLength-5-1.xml");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-date-maxLength-1.xsd");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-date-maxLength-2.xsd");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-date-maxLength-3.xsd");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-date-maxLength-4.xsd");
    }

    /**
     * Type list/date is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-date-maxLength-5.xsd");
    }

    /**
     * Type list/date is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-date-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-minLength-1.xsd",
                "NISTXML-SV-IV-list-date-minLength-1-1.xml", "list-date-minlength-NISTXML-SV-IV-list-date-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-minLength-1.xsd", "NISTXML-SV-IV-list-date-minLength-1-1.xml");
    }

    /**
     * Type list/date is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-date-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-minLength-2.xsd",
                "NISTXML-SV-IV-list-date-minLength-2-1.xml", "list-date-minlength-1-NISTXML-SV-IV-list-date-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-minLength-2.xsd", "NISTXML-SV-IV-list-date-minLength-2-1.xml");
    }

    /**
     * Type list/date is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-date-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-minLength-3.xsd",
                "NISTXML-SV-IV-list-date-minLength-3-1.xml", "list-date-minlength-2-NISTXML-SV-IV-list-date-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-minLength-3.xsd", "NISTXML-SV-IV-list-date-minLength-3-1.xml");
    }

    /**
     * Type list/date is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-date-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-minLength-4.xsd",
                "NISTXML-SV-IV-list-date-minLength-4-1.xml", "list-date-minlength-3-NISTXML-SV-IV-list-date-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-minLength-4.xsd", "NISTXML-SV-IV-list-date-minLength-4-1.xml");
    }

    /**
     * Type list/date is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-date-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-minLength-5.xsd",
                "NISTXML-SV-IV-list-date-minLength-5-1.xml", "list-date-minlength-4-NISTXML-SV-IV-list-date-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-minLength-5.xsd", "NISTXML-SV-IV-list-date-minLength-5-1.xml");
    }

    /**
     * Type list/date is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-date-minLength-1.xsd");
    }

    /**
     * Type list/date is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-date-minLength-2.xsd");
    }

    /**
     * Type list/date is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-date-minLength-3.xsd");
    }

    /**
     * Type list/date is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-date-minLength-4.xsd");
    }

    /**
     * Type list/date is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_date_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-date-minLength-5.xsd");
    }

    /**
     * Type list/date is restricted by facet pattern with value 19\d\d-\d9-\d4 \d\d40-\d7-1\d 18\d\d-0\d-1\d
     * \d\d05-\d4-\d5 \d\d91-0\d-2\d \d\d84-\d7-\d6 \d\d01-\d0-\d2 19\d\d-\d2-\d7 \d\d87-0\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-date-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-pattern-1.xsd",
                "NISTXML-SV-IV-list-date-pattern-1-1.xml", "list-date-pattern-NISTXML-SV-IV-list-date-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-pattern-1.xsd", "NISTXML-SV-IV-list-date-pattern-1-1.xml");
    }

    /**
     * Type list/date is restricted by facet pattern with value \d\d56-\d1-0\d \d\d57-0\d-2\d \d\d49-1\d-\d4
     * 18\d\d-\d3-2\d 19\d\d-\d7-\d7 19\d\d-1\d-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-date-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-pattern-2.xsd",
                "NISTXML-SV-IV-list-date-pattern-2-1.xml", "list-date-pattern-1-NISTXML-SV-IV-list-date-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-pattern-2.xsd", "NISTXML-SV-IV-list-date-pattern-2-1.xml");
    }

    /**
     * Type list/date is restricted by facet pattern with value \d\d47-0\d-\d2 18\d\d-0\d-\d5 20\d\d-1\d-2\d
     * \d\d79-0\d-1\d \d\d70-\d0-0\d 18\d\d-\d6-0\d \d\d22-0\d-\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-date-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-pattern-3.xsd",
                "NISTXML-SV-IV-list-date-pattern-3-1.xml", "list-date-pattern-2-NISTXML-SV-IV-list-date-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-pattern-3.xsd", "NISTXML-SV-IV-list-date-pattern-3-1.xml");
    }

    /**
     * Type list/date is restricted by facet pattern with value 20\d\d-\d0-1\d \d\d75-\d5-2\d \d\d34-0\d-2\d
     * 19\d\d-0\d-\d4 \d\d09-0\d-\d6 19\d\d-\d3-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-date-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-pattern-4.xsd",
                "NISTXML-SV-IV-list-date-pattern-4-1.xml", "list-date-pattern-3-NISTXML-SV-IV-list-date-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-pattern-4.xsd", "NISTXML-SV-IV-list-date-pattern-4-1.xml");
    }

    /**
     * Type list/date is restricted by facet pattern with value \d\d74-\d7-\d5 17\d\d-0\d-2\d 19\d\d-\d1-\d8
     * \d\d25-\d2-1\d 19\d\d-\d8-\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-date-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-pattern-5.xsd",
                "NISTXML-SV-IV-list-date-pattern-5-1.xml", "list-date-pattern-4-NISTXML-SV-IV-list-date-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-pattern-5.xsd", "NISTXML-SV-IV-list-date-pattern-5-1.xml");
    }

    /**
     * Type list/date is restricted by facet pattern with value \d\d54-0\d-\d8 \d\d85-0\d-\d5 17\d\d-\d3-\d7
     * \d\d70-0\d-2\d 19\d\d-0\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-date-pattern-1.xsd");
    }

    /**
     * Type list/date is restricted by facet pattern with value 20\d\d-\d2-1\d \d\d48-0\d-\d2 \d\d87-\d0-\d8
     * 19\d\d-\d7-\d4 \d\d92-0\d-2\d \d\d28-\d5-2\d 17\d\d-\d1-1\d \d\d87-\d2-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-date-pattern-2.xsd");
    }

    /**
     * Type list/date is restricted by facet pattern with value 19\d\d-0\d-\d3 \d\d71-\d6-0\d 20\d\d-\d1-1\d
     * 19\d\d-\d0-2\d \d\d20-\d3-1\d 18\d\d-\d1-0\d 18\d\d-0\d-2\d \d\d20-\d7-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-date-pattern-3.xsd");
    }

    /**
     * Type list/date is restricted by facet pattern with value 20\d\d-1\d-0\d \d\d36-\d8-1\d \d\d39-\d9-\d7
     * \d\d01-\d4-\d1 18\d\d-\d1-\d9 18\d\d-0\d-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-date-pattern-4.xsd");
    }

    /**
     * Type list/date is restricted by facet pattern with value 17\d\d-0\d-2\d \d\d10-\d7-1\d 17\d\d-0\d-2\d
     * 20\d\d-\d2-0\d \d\d60-0\d-\d6 18\d\d-\d9-0\d 19\d\d-\d9-1\d \d\d52-\d5-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_date_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-date-pattern-5.xsd");
    }

    /**
     * Type list/date is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_date_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-date-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-date-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_date_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-date-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-date-whiteSpace-1-1.xml", "list-date-whitespace-NISTXML-SV-IV-list-date-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_date_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-date-whiteSpace-1.xsd", "NISTXML-SV-IV-list-date-whiteSpace-1-1.xml");
    }
}
