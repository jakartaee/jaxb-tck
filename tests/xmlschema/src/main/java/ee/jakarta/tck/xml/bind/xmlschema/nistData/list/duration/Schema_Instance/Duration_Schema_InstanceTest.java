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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.duration.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/duration/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#duration">duration</a>
 */
public class Duration_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Duration_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.duration.schema_instance");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-duration-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-enumeration-1.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-1-1.xml", "list-duration-enumeration-NISTXML-SV-IV-list-duration-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-enumeration-1.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-1-1.xml");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-duration-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-enumeration-2.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-2-1.xml", "list-duration-enumeration-1-NISTXML-SV-IV-list-duration-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-enumeration-2.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-2-1.xml");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-duration-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-enumeration-3.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-3-1.xml", "list-duration-enumeration-2-NISTXML-SV-IV-list-duration-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-enumeration-3.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-3-1.xml");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-duration-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-enumeration-4.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-4-1.xml", "list-duration-enumeration-3-NISTXML-SV-IV-list-duration-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-enumeration-4.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-4-1.xml");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-duration-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-enumeration-5.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-5-1.xml", "list-duration-enumeration-4-NISTXML-SV-IV-list-duration-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-enumeration-5.xsd",
                "NISTXML-SV-IV-list-duration-enumeration-5-1.xml");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-duration-enumeration-1.xsd");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-duration-enumeration-2.xsd");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-duration-enumeration-3.xsd");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-duration-enumeration-4.xsd");
    }

    /**
     * Type list/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-duration-enumeration-5.xsd");
    }

    /**
     * Type list/duration is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length() {
        assertCompiles("NISTSchema-SV-IV-list-duration-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-length-1.xsd",
                "NISTXML-SV-IV-list-duration-length-1-1.xml", "list-duration-length-NISTXML-SV-IV-list-duration-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-length-1.xsd", "NISTXML-SV-IV-list-duration-length-1-1.xml");
    }

    /**
     * Type list/duration is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-duration-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_duration_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-length-2.xsd",
                "NISTXML-SV-IV-list-duration-length-2-1.xml", "list-duration-length-1-NISTXML-SV-IV-list-duration-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-length-2.xsd", "NISTXML-SV-IV-list-duration-length-2-1.xml");
    }

    /**
     * Type list/duration is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-duration-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_duration_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-length-3.xsd",
                "NISTXML-SV-IV-list-duration-length-3-1.xml", "list-duration-length-2-NISTXML-SV-IV-list-duration-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-length-3.xsd", "NISTXML-SV-IV-list-duration-length-3-1.xml");
    }

    /**
     * Type list/duration is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-duration-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_duration_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-length-4.xsd",
                "NISTXML-SV-IV-list-duration-length-4-1.xml", "list-duration-length-3-NISTXML-SV-IV-list-duration-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-length-4.xsd", "NISTXML-SV-IV-list-duration-length-4-1.xml");
    }

    /**
     * Type list/duration is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-duration-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_duration_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-length-5.xsd",
                "NISTXML-SV-IV-list-duration-length-5-1.xml", "list-duration-length-4-NISTXML-SV-IV-list-duration-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-length-5.xsd", "NISTXML-SV-IV-list-duration-length-5-1.xml");
    }

    /**
     * Type list/duration is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_5() {
        assertCompiles("NISTSchema-SV-II-list-duration-length-1.xsd");
    }

    /**
     * Type list/duration is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_6() {
        assertCompiles("NISTSchema-SV-II-list-duration-length-2.xsd");
    }

    /**
     * Type list/duration is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_7() {
        assertCompiles("NISTSchema-SV-II-list-duration-length-3.xsd");
    }

    /**
     * Type list/duration is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_8() {
        assertCompiles("NISTSchema-SV-II-list-duration-length-4.xsd");
    }

    /**
     * Type list/duration is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_length_9() {
        assertCompiles("NISTSchema-SV-II-list-duration-length-5.xsd");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-duration-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-maxLength-1.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-1-1.xml", "list-duration-maxlength-NISTXML-SV-IV-list-duration-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-maxLength-1.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-1-1.xml");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-duration-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-maxLength-2.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-2-1.xml", "list-duration-maxlength-1-NISTXML-SV-IV-list-duration-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-maxLength-2.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-2-1.xml");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-duration-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-maxLength-3.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-3-1.xml", "list-duration-maxlength-2-NISTXML-SV-IV-list-duration-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-maxLength-3.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-3-1.xml");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-duration-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-maxLength-4.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-4-1.xml", "list-duration-maxlength-3-NISTXML-SV-IV-list-duration-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-maxLength-4.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-4-1.xml");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-duration-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-maxLength-5.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-5-1.xml", "list-duration-maxlength-4-NISTXML-SV-IV-list-duration-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-maxLength-5.xsd",
                "NISTXML-SV-IV-list-duration-maxLength-5-1.xml");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-duration-maxLength-1.xsd");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-duration-maxLength-2.xsd");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-duration-maxLength-3.xsd");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-duration-maxLength-4.xsd");
    }

    /**
     * Type list/duration is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-duration-maxLength-5.xsd");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-duration-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-minLength-1.xsd",
                "NISTXML-SV-IV-list-duration-minLength-1-1.xml", "list-duration-minlength-NISTXML-SV-IV-list-duration-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-minLength-1.xsd",
                "NISTXML-SV-IV-list-duration-minLength-1-1.xml");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-duration-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-minLength-2.xsd",
                "NISTXML-SV-IV-list-duration-minLength-2-1.xml", "list-duration-minlength-1-NISTXML-SV-IV-list-duration-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-minLength-2.xsd",
                "NISTXML-SV-IV-list-duration-minLength-2-1.xml");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-duration-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-minLength-3.xsd",
                "NISTXML-SV-IV-list-duration-minLength-3-1.xml", "list-duration-minlength-2-NISTXML-SV-IV-list-duration-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-minLength-3.xsd",
                "NISTXML-SV-IV-list-duration-minLength-3-1.xml");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-duration-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-minLength-4.xsd",
                "NISTXML-SV-IV-list-duration-minLength-4-1.xml", "list-duration-minlength-3-NISTXML-SV-IV-list-duration-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-minLength-4.xsd",
                "NISTXML-SV-IV-list-duration-minLength-4-1.xml");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-duration-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-minLength-5.xsd",
                "NISTXML-SV-IV-list-duration-minLength-5-1.xml", "list-duration-minlength-4-NISTXML-SV-IV-list-duration-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-minLength-5.xsd",
                "NISTXML-SV-IV-list-duration-minLength-5-1.xml");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-duration-minLength-1.xsd");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-duration-minLength-2.xsd");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-duration-minLength-3.xsd");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-duration-minLength-4.xsd");
    }

    /**
     * Type list/duration is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-duration-minLength-5.xsd");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d75Y\d3M\d9DT0\dH\d2M3\dS
     * P19\d\dY0\dM1\dDT0\dH1\dM\d1S P19\d\dY\d3M2\dDT\d4H\d7M\d7S P\d\d86Y\d9M\d5DT\d6H4\dM\d9S
     * P19\d\dY\d2M\d2DT\d9H3\dM0\dS P\d\d90Y0\dM2\dDT\d7H2\dM0\dS P\d\d94Y\d0M1\dDT0\dH1\dM4\dS
     * P\d\d71Y0\dM\d1DT\d3H\d7M4\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-duration-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-pattern-1.xsd",
                "NISTXML-SV-IV-list-duration-pattern-1-1.xml", "list-duration-pattern-NISTXML-SV-IV-list-duration-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-pattern-1.xsd", "NISTXML-SV-IV-list-duration-pattern-1-1.xml");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P19\d\dY\d7M\d5DT1\dH\d1M\d8S
     * P20\d\dY0\dM0\dDT\d9H\d9M\d7S P19\d\dY0\dM0\dDT\d0H5\dM0\dS P18\d\dY\d1M\d8DT\d9H1\dM\d5S
     * P19\d\dY0\dM2\dDT\d6H2\dM\d5S P\d\d75Y1\dM0\dDT1\dH\d8M\d5S P17\d\dY\d5M0\dDT\d4H2\dM\d5S
     * P19\d\dY1\dM1\dDT\d8H\d4M3\dS P\d\d93Y0\dM1\dDT1\dH\d9M\d1S P18\d\dY0\dM0\dDT\d4H\d3M\d1S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-duration-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-pattern-2.xsd",
                "NISTXML-SV-IV-list-duration-pattern-2-1.xml", "list-duration-pattern-1-NISTXML-SV-IV-list-duration-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-pattern-2.xsd", "NISTXML-SV-IV-list-duration-pattern-2-1.xml");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P18\d\dY1\dM\d0DT0\dH\d1M3\dS
     * P\d\d87Y0\dM0\dDT\d3H4\dM\d7S P\d\d19Y0\dM\d6DT\d6H3\dM1\dS P19\d\dY\d5M0\dDT\d0H\d5M\d5S
     * P19\d\dY1\dM\d3DT\d4H5\dM3\dS P\d\d22Y0\dM\d9DT1\dH2\dM\d1S P\d\d66Y\d2M\d1DT1\dH3\dM2\dS
     * P\d\d20Y\d6M0\dDT\d5H1\dM\d7S P17\d\dY\d1M\d4DT1\dH\d3M\d4S P19\d\dY0\dM1\dDT0\dH4\dM4\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-duration-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-pattern-3.xsd",
                "NISTXML-SV-IV-list-duration-pattern-3-1.xml", "list-duration-pattern-2-NISTXML-SV-IV-list-duration-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-pattern-3.xsd", "NISTXML-SV-IV-list-duration-pattern-3-1.xml");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d34Y0\dM\d7DT1\dH3\dM\d3S
     * P18\d\dY0\dM1\dDT\d2H1\dM0\dS P18\d\dY1\dM\d3DT\d6H\d7M4\dS P17\d\dY1\dM\d0DT\d8H\d5M\d0S
     * P\d\d55Y0\dM\d5DT1\dH\d4M1\dS P\d\d22Y\d3M1\dDT1\dH1\dM\d3S P\d\d14Y1\dM\d9DT\d8H5\dM1\dS
     * P\d\d44Y0\dM\d3DT0\dH\d1M\d1S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-duration-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-pattern-4.xsd",
                "NISTXML-SV-IV-list-duration-pattern-4-1.xml", "list-duration-pattern-3-NISTXML-SV-IV-list-duration-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-pattern-4.xsd", "NISTXML-SV-IV-list-duration-pattern-4-1.xml");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P17\d\dY\d4M\d9DT\d4H\d0M\d8S
     * P\d\d77Y\d0M\d1DT\d8H2\dM\d4S P17\d\dY0\dM1\dDT\d1H5\dM\d6S P\d\d90Y0\dM\d6DT\d1H5\dM5\dS
     * P19\d\dY\d8M2\dDT\d4H\d6M1\dS P20\d\dY0\dM0\dDT1\dH\d5M\d3S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-duration-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-pattern-5.xsd",
                "NISTXML-SV-IV-list-duration-pattern-5-1.xml", "list-duration-pattern-4-NISTXML-SV-IV-list-duration-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-pattern-5.xsd", "NISTXML-SV-IV-list-duration-pattern-5-1.xml");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d49Y\d0M\d3DT\d1H1\dM\d0S
     * P\d\d88Y\d9M\d4DT1\dH\d1M\d5S P\d\d31Y0\dM\d4DT\d3H\d4M\d1S P19\d\dY0\dM1\dDT1\dH\d8M\d7S
     * P\d\d22Y\d6M1\dDT\d9H3\dM3\dS P\d\d26Y0\dM\d3DT\d5H\d6M4\dS P20\d\dY1\dM1\dDT1\dH\d0M5\dS
     * P\d\d05Y\d2M\d6DT1\dH3\dM3\dS P19\d\dY\d9M0\dDT\d8H4\dM\d7S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-duration-pattern-1.xsd");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d52Y\d2M\d7DT\d2H5\dM5\dS
     * P19\d\dY\d9M0\dDT1\dH\d3M0\dS P\d\d47Y1\dM1\dDT\d6H3\dM\d7S P17\d\dY\d2M1\dDT1\dH\d4M2\dS
     * P\d\d37Y0\dM\d8DT1\dH3\dM5\dS P19\d\dY\d2M\d3DT\d0H\d7M\d0S P\d\d68Y\d0M\d6DT\d3H1\dM0\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-duration-pattern-2.xsd");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P20\d\dY0\dM0\dDT\d3H5\dM5\dS
     * P\d\d42Y0\dM2\dDT\d9H\d7M\d1S P\d\d24Y0\dM\d2DT1\dH2\dM4\dS P\d\d26Y0\dM\d0DT1\dH\d6M\d7S
     * P19\d\dY\d2M2\dDT0\dH4\dM0\dS P\d\d96Y\d0M0\dDT0\dH4\dM\d4S P\d\d38Y\d7M0\dDT0\dH\d3M\d1S
     * P\d\d28Y\d7M2\dDT1\dH3\dM4\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-duration-pattern-3.xsd");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d84Y\d5M2\dDT\d4H\d5M3\dS
     * P19\d\dY\d4M1\dDT\d9H\d3M4\dS P19\d\dY0\dM\d1DT\d2H1\dM3\dS P\d\d09Y0\dM\d2DT\d2H\d5M\d6S
     * P\d\d89Y\d1M\d1DT\d8H\d7M4\dS P19\d\dY0\dM2\dDT1\dH4\dM\d4S P\d\d22Y1\dM\d7DT\d2H\d3M\d7S
     * P\d\d47Y\d9M\d6DT\d1H\d1M5\dS P17\d\dY0\dM\d0DT0\dH1\dM\d3S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-duration-pattern-4.xsd");
    }

    /**
     * Type list/duration is restricted by facet pattern with value P\d\d03Y0\dM\d9DT\d6H\d9M\d3S
     * P\d\d33Y\d3M\d9DT\d2H\d8M\d8S P19\d\dY0\dM\d8DT1\dH\d1M4\dS P\d\d66Y1\dM1\dDT\d8H2\dM4\dS
     * P\d\d20Y0\dM\d8DT\d4H4\dM0\dS P\d\d44Y1\dM\d2DT0\dH1\dM\d6S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-duration-pattern-5.xsd");
    }

    /**
     * Type list/duration is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_duration_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-duration-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-duration-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_duration_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-duration-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-duration-whiteSpace-1-1.xml", "list-duration-whitespace-NISTXML-SV-IV-list-duration-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_duration_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-duration-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-duration-whiteSpace-1-1.xml");
    }
}
