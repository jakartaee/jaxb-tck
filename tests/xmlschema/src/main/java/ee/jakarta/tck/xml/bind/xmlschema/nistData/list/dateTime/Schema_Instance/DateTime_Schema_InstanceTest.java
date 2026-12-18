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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.dateTime.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/dateTime/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#dateTime">dateTime</a>
 */
public class DateTime_Schema_InstanceTest extends MultiSchemaTestSupport {

    public DateTime_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.datetime.schema_instance");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-enumeration-1.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-1-1.xml", "list-datetime-enumeration-NISTXML-SV-IV-list-dateTime-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-enumeration-1.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-1-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-enumeration-2.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-2-1.xml", "list-datetime-enumeration-1-NISTXML-SV-IV-list-dateTime-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-enumeration-2.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-2-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-enumeration-3.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-3-1.xml", "list-datetime-enumeration-2-NISTXML-SV-IV-list-dateTime-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-enumeration-3.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-3-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-enumeration-4.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-4-1.xml", "list-datetime-enumeration-3-NISTXML-SV-IV-list-dateTime-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-enumeration-4.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-4-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-enumeration-5.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-5-1.xml", "list-datetime-enumeration-4-NISTXML-SV-IV-list-dateTime-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-enumeration-5.xsd",
                "NISTXML-SV-IV-list-dateTime-enumeration-5-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-enumeration-1.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-enumeration-2.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-enumeration-3.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-enumeration-4.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-enumeration-5.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-length-1.xsd",
                "NISTXML-SV-IV-list-dateTime-length-1-1.xml", "list-datetime-length-NISTXML-SV-IV-list-dateTime-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-length-1.xsd", "NISTXML-SV-IV-list-dateTime-length-1-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-length-2.xsd",
                "NISTXML-SV-IV-list-dateTime-length-2-1.xml", "list-datetime-length-1-NISTXML-SV-IV-list-dateTime-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-length-2.xsd", "NISTXML-SV-IV-list-dateTime-length-2-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-length-3.xsd",
                "NISTXML-SV-IV-list-dateTime-length-3-1.xml", "list-datetime-length-2-NISTXML-SV-IV-list-dateTime-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-length-3.xsd", "NISTXML-SV-IV-list-dateTime-length-3-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-length-4.xsd",
                "NISTXML-SV-IV-list-dateTime-length-4-1.xml", "list-datetime-length-3-NISTXML-SV-IV-list-dateTime-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-length-4.xsd", "NISTXML-SV-IV-list-dateTime-length-4-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-length-5.xsd",
                "NISTXML-SV-IV-list-dateTime-length-5-1.xml", "list-datetime-length-4-NISTXML-SV-IV-list-dateTime-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-length-5.xsd", "NISTXML-SV-IV-list-dateTime-length-5-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_5() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-length-1.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_6() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-length-2.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_7() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-length-3.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_8() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-length-4.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_length_9() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-length-5.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-maxLength-1.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-1-1.xml", "list-datetime-maxlength-NISTXML-SV-IV-list-dateTime-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-maxLength-1.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-1-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-maxLength-2.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-2-1.xml", "list-datetime-maxlength-1-NISTXML-SV-IV-list-dateTime-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-maxLength-2.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-2-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-maxLength-3.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-3-1.xml", "list-datetime-maxlength-2-NISTXML-SV-IV-list-dateTime-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-maxLength-3.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-3-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-maxLength-4.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-4-1.xml", "list-datetime-maxlength-3-NISTXML-SV-IV-list-dateTime-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-maxLength-4.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-4-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-maxLength-5.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-5-1.xml", "list-datetime-maxlength-4-NISTXML-SV-IV-list-dateTime-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-maxLength-5.xsd",
                "NISTXML-SV-IV-list-dateTime-maxLength-5-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-maxLength-1.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-maxLength-2.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-maxLength-3.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-maxLength-4.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-maxLength-5.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-minLength-1.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-1-1.xml", "list-datetime-minlength-NISTXML-SV-IV-list-dateTime-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-minLength-1.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-1-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-minLength-2.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-2-1.xml", "list-datetime-minlength-1-NISTXML-SV-IV-list-dateTime-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-minLength-2.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-2-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-minLength-3.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-3-1.xml", "list-datetime-minlength-2-NISTXML-SV-IV-list-dateTime-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-minLength-3.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-3-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-minLength-4.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-4-1.xml", "list-datetime-minlength-3-NISTXML-SV-IV-list-dateTime-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-minLength-4.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-4-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-minLength-5.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-5-1.xml", "list-datetime-minlength-4-NISTXML-SV-IV-list-dateTime-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-minLength-5.xsd",
                "NISTXML-SV-IV-list-dateTime-minLength-5-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-minLength-1.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-minLength-2.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-minLength-3.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-minLength-4.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-minLength-5.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value \d\d38-\d2-\d5T\d7:\d4:3\d \d\d33-\d5-1\dT\d6:5\d:1\d
     * 18\d\d-\d6-1\dT\d1:\d2:0\d 18\d\d-\d5-1\dT\d4:0\d:5\d \d\d31-\d1-0\dT\d6:5\d:\d9 \d\d49-0\d-1\dT0\d:\d9:4\d
     * \d\d67-0\d-0\dT0\d:\d5:\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-pattern-1.xsd",
                "NISTXML-SV-IV-list-dateTime-pattern-1-1.xml", "list-datetime-pattern-NISTXML-SV-IV-list-dateTime-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-pattern-1.xsd", "NISTXML-SV-IV-list-dateTime-pattern-1-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value \d\d67-0\d-0\dT1\d:2\d:0\d 18\d\d-\d6-\d8T0\d:\d9:2\d
     * 19\d\d-\d2-\d6T0\d:0\d:\d8 \d\d09-1\d-\d2T1\d:\d7:3\d 19\d\d-\d6-1\dT\d7:5\d:\d1 \d\d43-0\d-\d6T1\d:2\d:\d8
     * 18\d\d-0\d-\d7T\d2:4\d:\d3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-pattern-2.xsd",
                "NISTXML-SV-IV-list-dateTime-pattern-2-1.xml", "list-datetime-pattern-1-NISTXML-SV-IV-list-dateTime-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-pattern-2.xsd", "NISTXML-SV-IV-list-dateTime-pattern-2-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 17\d\d-\d0-\d1T\d4:1\d:1\d 19\d\d-0\d-0\dT1\d:2\d:4\d
     * \d\d91-0\d-0\dT1\d:3\d:3\d \d\d31-0\d-\d7T\d2:\d4:\d5 20\d\d-\d4-0\dT0\d:\d3:1\d \d\d29-\d7-2\dT1\d:4\d:\d6
     * \d\d24-\d7-\d5T0\d:4\d:\d1 \d\d38-\d6-\d5T\d7:4\d:\d2 19\d\d-0\d-\d2T0\d:\d9:1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-pattern-3.xsd",
                "NISTXML-SV-IV-list-dateTime-pattern-3-1.xml", "list-datetime-pattern-2-NISTXML-SV-IV-list-dateTime-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-pattern-3.xsd", "NISTXML-SV-IV-list-dateTime-pattern-3-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 18\d\d-\d7-\d4T\d5:4\d:4\d 20\d\d-\d1-\d0T1\d:\d2:3\d
     * 19\d\d-\d0-\d2T\d2:1\d:\d8 \d\d48-\d5-\d0T\d9:\d4:3\d 17\d\d-\d5-0\dT0\d:\d5:3\d \d\d68-1\d-1\dT\d2:1\d:4\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-pattern-4.xsd",
                "NISTXML-SV-IV-list-dateTime-pattern-4-1.xml", "list-datetime-pattern-3-NISTXML-SV-IV-list-dateTime-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-pattern-4.xsd", "NISTXML-SV-IV-list-dateTime-pattern-4-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value \d\d84-0\d-2\dT0\d:\d1:\d1 \d\d85-0\d-0\dT1\d:\d4:2\d
     * 20\d\d-\d1-2\dT\d5:0\d:\d2 \d\d12-0\d-\d7T\d0:3\d:\d2 \d\d82-0\d-\d9T1\d:0\d:\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-pattern-5.xsd",
                "NISTXML-SV-IV-list-dateTime-pattern-5-1.xml", "list-datetime-pattern-4-NISTXML-SV-IV-list-dateTime-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-pattern-5.xsd", "NISTXML-SV-IV-list-dateTime-pattern-5-1.xml");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 19\d\d-\d0-1\dT\d9:2\d:4\d 20\d\d-\d0-\d5T\d8:1\d:\d7
     * 18\d\d-1\d-0\dT\d4:\d3:4\d \d\d62-0\d-\d3T\d1:1\d:\d7 \d\d36-0\d-\d9T\d2:\d3:1\d 17\d\d-\d9-0\dT0\d:0\d:\d0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-pattern-1.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value \d\d52-\d1-0\dT\d5:\d4:\d3 \d\d95-\d3-1\dT\d3:1\d:\d3
     * 17\d\d-\d2-\d9T1\d:\d9:5\d 17\d\d-1\d-\d1T1\d:\d2:\d4 17\d\d-\d1-2\dT\d1:\d4:2\d 18\d\d-0\d-\d4T\d4:3\d:0\d
     * \d\d16-\d1-2\dT1\d:\d5:\d7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-pattern-2.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 20\d\d-\d0-2\dT\d9:5\d:\d9 \d\d34-\d4-2\dT0\d:2\d:1\d
     * 18\d\d-\d0-\d1T1\d:0\d:\d3 \d\d10-0\d-2\dT1\d:1\d:4\d 18\d\d-\d3-0\dT1\d:\d8:\d2 17\d\d-\d4-1\dT1\d:3\d:0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-pattern-3.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 19\d\d-1\d-1\dT1\d:\d8:4\d 17\d\d-\d0-0\dT\d7:\d7:2\d
     * 17\d\d-\d6-\d2T1\d:\d2:\d1 \d\d90-\d5-\d8T1\d:\d0:\d3 18\d\d-\d0-2\dT0\d:3\d:2\d \d\d66-0\d-\d0T\d1:2\d:4\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-pattern-4.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet pattern with value 19\d\d-\d4-2\dT\d7:\d0:\d8 \d\d28-\d5-1\dT1\d:2\d:\d1
     * \d\d84-\d6-2\dT\d1:\d8:\d3 17\d\d-\d1-2\dT\d7:\d2:\d1 \d\d12-0\d-\d9T\d5:0\d:4\d \d\d51-\d7-\d6T\d9:1\d:\d5
     * \d\d23-\d2-0\dT\d9:1\d:\d4 18\d\d-0\d-\d4T\d5:\d8:3\d \d\d37-\d5-2\dT\d5:5\d:\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-dateTime-pattern-5.xsd");
    }

    /**
     * Type list/dateTime is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_dateTime_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-dateTime-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-dateTime-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_dateTime_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-dateTime-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-dateTime-whiteSpace-1-1.xml", "list-datetime-whitespace-NISTXML-SV-IV-list-dateTime-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_dateTime_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-dateTime-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-dateTime-whiteSpace-1-1.xml");
    }
}
