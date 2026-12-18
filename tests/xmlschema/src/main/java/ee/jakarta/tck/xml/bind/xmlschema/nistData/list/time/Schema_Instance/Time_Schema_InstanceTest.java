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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.time.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/time/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#time">time</a>
 */
public class Time_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Time_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.time.schema_instance");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-time-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-enumeration-1.xsd",
                "NISTXML-SV-IV-list-time-enumeration-1-1.xml", "list-time-enumeration-NISTXML-SV-IV-list-time-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-enumeration-1.xsd", "NISTXML-SV-IV-list-time-enumeration-1-1.xml");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-time-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-enumeration-2.xsd",
                "NISTXML-SV-IV-list-time-enumeration-2-1.xml", "list-time-enumeration-1-NISTXML-SV-IV-list-time-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-enumeration-2.xsd", "NISTXML-SV-IV-list-time-enumeration-2-1.xml");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-time-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-enumeration-3.xsd",
                "NISTXML-SV-IV-list-time-enumeration-3-1.xml", "list-time-enumeration-2-NISTXML-SV-IV-list-time-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-enumeration-3.xsd", "NISTXML-SV-IV-list-time-enumeration-3-1.xml");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-time-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-enumeration-4.xsd",
                "NISTXML-SV-IV-list-time-enumeration-4-1.xml", "list-time-enumeration-3-NISTXML-SV-IV-list-time-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-enumeration-4.xsd", "NISTXML-SV-IV-list-time-enumeration-4-1.xml");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-time-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-enumeration-5.xsd",
                "NISTXML-SV-IV-list-time-enumeration-5-1.xml", "list-time-enumeration-4-NISTXML-SV-IV-list-time-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-enumeration-5.xsd", "NISTXML-SV-IV-list-time-enumeration-5-1.xml");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-time-enumeration-1.xsd");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-time-enumeration-2.xsd");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-time-enumeration-3.xsd");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-time-enumeration-4.xsd");
    }

    /**
     * Type list/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_time_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-time-enumeration-5.xsd");
    }

    /**
     * Type list/time is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length() {
        assertCompiles("NISTSchema-SV-IV-list-time-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-length-1.xsd",
                "NISTXML-SV-IV-list-time-length-1-1.xml", "list-time-length-NISTXML-SV-IV-list-time-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-length-1.xsd", "NISTXML-SV-IV-list-time-length-1-1.xml");
    }

    /**
     * Type list/time is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-time-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_time_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-length-2.xsd",
                "NISTXML-SV-IV-list-time-length-2-1.xml", "list-time-length-1-NISTXML-SV-IV-list-time-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-length-2.xsd", "NISTXML-SV-IV-list-time-length-2-1.xml");
    }

    /**
     * Type list/time is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-time-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_time_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-length-3.xsd",
                "NISTXML-SV-IV-list-time-length-3-1.xml", "list-time-length-2-NISTXML-SV-IV-list-time-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-length-3.xsd", "NISTXML-SV-IV-list-time-length-3-1.xml");
    }

    /**
     * Type list/time is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-time-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_time_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-length-4.xsd",
                "NISTXML-SV-IV-list-time-length-4-1.xml", "list-time-length-3-NISTXML-SV-IV-list-time-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-length-4.xsd", "NISTXML-SV-IV-list-time-length-4-1.xml");
    }

    /**
     * Type list/time is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-time-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_time_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-length-5.xsd",
                "NISTXML-SV-IV-list-time-length-5-1.xml", "list-time-length-4-NISTXML-SV-IV-list-time-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-length-5.xsd", "NISTXML-SV-IV-list-time-length-5-1.xml");
    }

    /**
     * Type list/time is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_5() {
        assertCompiles("NISTSchema-SV-II-list-time-length-1.xsd");
    }

    /**
     * Type list/time is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_6() {
        assertCompiles("NISTSchema-SV-II-list-time-length-2.xsd");
    }

    /**
     * Type list/time is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_7() {
        assertCompiles("NISTSchema-SV-II-list-time-length-3.xsd");
    }

    /**
     * Type list/time is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_8() {
        assertCompiles("NISTSchema-SV-II-list-time-length-4.xsd");
    }

    /**
     * Type list/time is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_time_length_9() {
        assertCompiles("NISTSchema-SV-II-list-time-length-5.xsd");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-time-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-maxLength-1.xsd",
                "NISTXML-SV-IV-list-time-maxLength-1-1.xml", "list-time-maxlength-NISTXML-SV-IV-list-time-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-maxLength-1.xsd", "NISTXML-SV-IV-list-time-maxLength-1-1.xml");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-time-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-maxLength-2.xsd",
                "NISTXML-SV-IV-list-time-maxLength-2-1.xml", "list-time-maxlength-1-NISTXML-SV-IV-list-time-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-maxLength-2.xsd", "NISTXML-SV-IV-list-time-maxLength-2-1.xml");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-time-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-maxLength-3.xsd",
                "NISTXML-SV-IV-list-time-maxLength-3-1.xml", "list-time-maxlength-2-NISTXML-SV-IV-list-time-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-maxLength-3.xsd", "NISTXML-SV-IV-list-time-maxLength-3-1.xml");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-time-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-maxLength-4.xsd",
                "NISTXML-SV-IV-list-time-maxLength-4-1.xml", "list-time-maxlength-3-NISTXML-SV-IV-list-time-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-maxLength-4.xsd", "NISTXML-SV-IV-list-time-maxLength-4-1.xml");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-time-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-maxLength-5.xsd",
                "NISTXML-SV-IV-list-time-maxLength-5-1.xml", "list-time-maxlength-4-NISTXML-SV-IV-list-time-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-maxLength-5.xsd", "NISTXML-SV-IV-list-time-maxLength-5-1.xml");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-time-maxLength-1.xsd");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-time-maxLength-2.xsd");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-time-maxLength-3.xsd");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-time-maxLength-4.xsd");
    }

    /**
     * Type list/time is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-time-maxLength-5.xsd");
    }

    /**
     * Type list/time is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-time-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-minLength-1.xsd",
                "NISTXML-SV-IV-list-time-minLength-1-1.xml", "list-time-minlength-NISTXML-SV-IV-list-time-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-minLength-1.xsd", "NISTXML-SV-IV-list-time-minLength-1-1.xml");
    }

    /**
     * Type list/time is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-time-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-minLength-2.xsd",
                "NISTXML-SV-IV-list-time-minLength-2-1.xml", "list-time-minlength-1-NISTXML-SV-IV-list-time-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-minLength-2.xsd", "NISTXML-SV-IV-list-time-minLength-2-1.xml");
    }

    /**
     * Type list/time is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-time-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-minLength-3.xsd",
                "NISTXML-SV-IV-list-time-minLength-3-1.xml", "list-time-minlength-2-NISTXML-SV-IV-list-time-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-minLength-3.xsd", "NISTXML-SV-IV-list-time-minLength-3-1.xml");
    }

    /**
     * Type list/time is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-time-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-minLength-4.xsd",
                "NISTXML-SV-IV-list-time-minLength-4-1.xml", "list-time-minlength-3-NISTXML-SV-IV-list-time-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-minLength-4.xsd", "NISTXML-SV-IV-list-time-minLength-4-1.xml");
    }

    /**
     * Type list/time is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-time-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-minLength-5.xsd",
                "NISTXML-SV-IV-list-time-minLength-5-1.xml", "list-time-minlength-4-NISTXML-SV-IV-list-time-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-minLength-5.xsd", "NISTXML-SV-IV-list-time-minLength-5-1.xml");
    }

    /**
     * Type list/time is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-time-minLength-1.xsd");
    }

    /**
     * Type list/time is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-time-minLength-2.xsd");
    }

    /**
     * Type list/time is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-time-minLength-3.xsd");
    }

    /**
     * Type list/time is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-time-minLength-4.xsd");
    }

    /**
     * Type list/time is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_time_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-time-minLength-5.xsd");
    }

    /**
     * Type list/time is restricted by facet pattern with value 1\d:\d3:\d2 \d2:0\d:4\d \d5:\d1:\d8 \d7:0\d:0\d
     * 0\d:1\d:5\d \d4:0\d:\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-time-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-pattern-1.xsd",
                "NISTXML-SV-IV-list-time-pattern-1-1.xml", "list-time-pattern-NISTXML-SV-IV-list-time-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-pattern-1.xsd", "NISTXML-SV-IV-list-time-pattern-1-1.xml");
    }

    /**
     * Type list/time is restricted by facet pattern with value 0\d:3\d:\d1 1\d:1\d:1\d \d5:\d6:5\d 0\d:\d2:0\d
     * \d7:4\d:0\d 1\d:2\d:5\d 0\d:\d4:5\d \d6:\d4:1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-time-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-pattern-2.xsd",
                "NISTXML-SV-IV-list-time-pattern-2-1.xml", "list-time-pattern-1-NISTXML-SV-IV-list-time-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-pattern-2.xsd", "NISTXML-SV-IV-list-time-pattern-2-1.xml");
    }

    /**
     * Type list/time is restricted by facet pattern with value \d4:4\d:\d8 \d4:2\d:2\d 0\d:4\d:3\d \d3:\d4:1\d
     * 1\d:\d8:5\d \d2:\d3:4\d \d3:0\d:\d6 \d6:4\d:\d6 \d8:\d2:2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-time-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-pattern-3.xsd",
                "NISTXML-SV-IV-list-time-pattern-3-1.xml", "list-time-pattern-2-NISTXML-SV-IV-list-time-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-pattern-3.xsd", "NISTXML-SV-IV-list-time-pattern-3-1.xml");
    }

    /**
     * Type list/time is restricted by facet pattern with value \d8:0\d:0\d 0\d:2\d:2\d \d0:\d8:2\d 0\d:0\d:\d6
     * \d1:\d0:\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-time-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-pattern-4.xsd",
                "NISTXML-SV-IV-list-time-pattern-4-1.xml", "list-time-pattern-3-NISTXML-SV-IV-list-time-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-pattern-4.xsd", "NISTXML-SV-IV-list-time-pattern-4-1.xml");
    }

    /**
     * Type list/time is restricted by facet pattern with value \d2:\d8:3\d 1\d:\d7:\d5 1\d:\d4:0\d \d3:\d9:4\d
     * \d4:4\d:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-time-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-pattern-5.xsd",
                "NISTXML-SV-IV-list-time-pattern-5-1.xml", "list-time-pattern-4-NISTXML-SV-IV-list-time-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-pattern-5.xsd", "NISTXML-SV-IV-list-time-pattern-5-1.xml");
    }

    /**
     * Type list/time is restricted by facet pattern with value \d1:\d5:2\d \d5:\d7:\d6 \d4:\d4:\d1 \d1:\d7:\d3
     * 0\d:0\d:1\d 0\d:\d7:\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-time-pattern-1.xsd");
    }

    /**
     * Type list/time is restricted by facet pattern with value 0\d:\d9:\d7 1\d:\d6:0\d 0\d:\d4:0\d 0\d:4\d:2\d
     * 0\d:\d2:\d1 \d0:\d8:1\d \d5:0\d:5\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-time-pattern-2.xsd");
    }

    /**
     * Type list/time is restricted by facet pattern with value 0\d:3\d:\d1 \d0:4\d:4\d \d5:3\d:\d0 \d6:\d2:\d7
     * \d7:\d8:\d2 1\d:5\d:0\d 1\d:\d8:5\d \d6:2\d:\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-time-pattern-3.xsd");
    }

    /**
     * Type list/time is restricted by facet pattern with value 0\d:\d1:\d9 \d2:\d0:3\d 0\d:\d8:0\d \d0:4\d:4\d
     * \d7:\d6:\d3 0\d:\d1:2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-time-pattern-4.xsd");
    }

    /**
     * Type list/time is restricted by facet pattern with value 1\d:\d5:\d5 \d1:5\d:5\d \d3:4\d:2\d \d2:\d3:\d4
     * 1\d:\d0:3\d 0\d:5\d:1\d 1\d:4\d:\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_time_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-time-pattern-5.xsd");
    }

    /**
     * Type list/time is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_time_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-time-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-time-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_time_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-time-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-time-whiteSpace-1-1.xml", "list-time-whitespace-NISTXML-SV-IV-list-time-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_time_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-time-whiteSpace-1.xsd", "NISTXML-SV-IV-list-time-whiteSpace-1-1.xml");
    }
}
