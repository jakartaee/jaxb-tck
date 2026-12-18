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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.gMonthDay.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/gMonthDay/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gMonthDay">gMonthDay</a>
 */
public class GMonthDay_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GMonthDay_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.gmonthday.schema_instance");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-1-1.xml", "list-gmonthday-enumeration-NISTXML-SV-IV-list-gMonthDay-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-1-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-2-1.xml", "list-gmonthday-enumeration-1-NISTXML-SV-IV-list-gMonthDay-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-2-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-3-1.xml", "list-gmonthday-enumeration-2-NISTXML-SV-IV-list-gMonthDay-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-3-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-4-1.xml", "list-gmonthday-enumeration-3-NISTXML-SV-IV-list-gMonthDay-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-4-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-5-1.xml", "list-gmonthday-enumeration-4-NISTXML-SV-IV-list-gMonthDay-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-enumeration-5-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-enumeration-1.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-enumeration-2.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-enumeration-3.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-enumeration-4.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-enumeration-5.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-length-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-length-1-1.xml", "list-gmonthday-length-NISTXML-SV-IV-list-gMonthDay-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-length-1.xsd", "NISTXML-SV-IV-list-gMonthDay-length-1-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-length-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-length-2-1.xml", "list-gmonthday-length-1-NISTXML-SV-IV-list-gMonthDay-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-length-2.xsd", "NISTXML-SV-IV-list-gMonthDay-length-2-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-length-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-length-3-1.xml", "list-gmonthday-length-2-NISTXML-SV-IV-list-gMonthDay-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-length-3.xsd", "NISTXML-SV-IV-list-gMonthDay-length-3-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-length-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-length-4-1.xml", "list-gmonthday-length-3-NISTXML-SV-IV-list-gMonthDay-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-length-4.xsd", "NISTXML-SV-IV-list-gMonthDay-length-4-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-length-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-length-5-1.xml", "list-gmonthday-length-4-NISTXML-SV-IV-list-gMonthDay-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-length-5.xsd", "NISTXML-SV-IV-list-gMonthDay-length-5-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-length-1.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-length-2.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-length-3.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-length-4.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_length_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-length-5.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-1-1.xml", "list-gmonthday-maxlength-NISTXML-SV-IV-list-gMonthDay-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-1-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-2-1.xml", "list-gmonthday-maxlength-1-NISTXML-SV-IV-list-gMonthDay-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-2-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-3-1.xml", "list-gmonthday-maxlength-2-NISTXML-SV-IV-list-gMonthDay-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-3-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-4-1.xml", "list-gmonthday-maxlength-3-NISTXML-SV-IV-list-gMonthDay-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-4-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-5-1.xml", "list-gmonthday-maxlength-4-NISTXML-SV-IV-list-gMonthDay-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-maxLength-5-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-maxLength-1.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-maxLength-2.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-maxLength-3.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-maxLength-4.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-maxLength-5.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-minLength-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-1-1.xml", "list-gmonthday-minlength-NISTXML-SV-IV-list-gMonthDay-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-minLength-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-1-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-minLength-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-2-1.xml", "list-gmonthday-minlength-1-NISTXML-SV-IV-list-gMonthDay-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-minLength-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-2-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-minLength-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-3-1.xml", "list-gmonthday-minlength-2-NISTXML-SV-IV-list-gMonthDay-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-minLength-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-3-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-minLength-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-4-1.xml", "list-gmonthday-minlength-3-NISTXML-SV-IV-list-gMonthDay-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-minLength-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-4-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-minLength-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-5-1.xml", "list-gmonthday-minlength-4-NISTXML-SV-IV-list-gMonthDay-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-minLength-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-minLength-5-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-minLength-1.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-minLength-2.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-minLength-3.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-minLength-4.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-minLength-5.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --\d1-\d8 --0\d-\d9 --\d2-\d7 --0\d-\d6 --\d0-\d0
     * --0\d-1\d --0\d-\d3 --\d2-\d2 --1\d-\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-pattern-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-1-1.xml", "list-gmonthday-pattern-NISTXML-SV-IV-list-gMonthDay-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-pattern-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-1-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --\d5-\d2 --\d4-\d4 --0\d-\d3 --\d7-\d6 --\d5-0\d
     * --0\d-0\d --0\d-1\d --\d8-\d6 --0\d-\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-pattern-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-2-1.xml", "list-gmonthday-pattern-1-NISTXML-SV-IV-list-gMonthDay-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-pattern-2.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-2-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --\d5-1\d --\d3-2\d --\d4-2\d --0\d-\d2 --\d1-\d3
     * --\d7-0\d --1\d-\d9 --\d3-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-pattern-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-3-1.xml", "list-gmonthday-pattern-2-NISTXML-SV-IV-list-gMonthDay-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-pattern-3.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-3-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --\d7-\d5 --0\d-\d2 --0\d-2\d --0\d-\d3 --\d1-\d0
     * --0\d-\d6 --\d6-0\d --1\d-1\d --\d1-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-pattern-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-4-1.xml", "list-gmonthday-pattern-3-NISTXML-SV-IV-list-gMonthDay-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-pattern-4.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-4-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --0\d-1\d --\d3-1\d --0\d-\d3 --\d5-\d7 --\d2-2\d
     * --0\d-0\d --0\d-1\d --\d1-\d9 --0\d-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-pattern-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-5-1.xml", "list-gmonthday-pattern-4-NISTXML-SV-IV-list-gMonthDay-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-pattern-5.xsd",
                "NISTXML-SV-IV-list-gMonthDay-pattern-5-1.xml");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --1\d-0\d --\d9-1\d --\d3-1\d --0\d-1\d --1\d-0\d
     * --0\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-pattern-1.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --0\d-\d6 --\d3-\d2 --\d9-\d7 --\d2-\d7 --0\d-\d1
     * --0\d-1\d --0\d-\d5 --0\d-0\d --\d9-\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-pattern-2.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --\d2-0\d --0\d-1\d --1\d-0\d --\d4-\d4 --\d7-\d9
     * --0\d-\d9 --0\d-\d3 --0\d-\d4 --\d3-2\d --0\d-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-pattern-3.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --0\d-\d0 --\d5-\d2 --0\d-0\d --\d7-\d2 --\d7-\d3
     * --\d1-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-pattern-4.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet pattern with value --0\d-\d3 --0\d-2\d --\d3-0\d --\d6-1\d --\d3-2\d
     * --1\d-0\d --0\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonthDay-pattern-5.xsd");
    }

    /**
     * Type list/gMonthDay is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-gMonthDay-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonthDay-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonthDay_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonthDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-whiteSpace-1-1.xml", "list-gmonthday-whitespace-NISTXML-SV-IV-list-gMonthDay-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonthDay_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonthDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gMonthDay-whiteSpace-1-1.xml");
    }
}
