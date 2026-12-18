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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.gYearMonth.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/gYearMonth/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gYearMonth">gYearMonth</a>
 */
public class GYearMonth_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GYearMonth_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.gyearmonth.schema_instance");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-1-1.xml", "list-gyearmonth-enumeration-NISTXML-SV-IV-list-gYearMonth-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-1-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-2-1.xml", "list-gyearmonth-enumeration-1-NISTXML-SV-IV-list-gYearMonth-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-2-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-3-1.xml", "list-gyearmonth-enumeration-2-NISTXML-SV-IV-list-gYearMonth-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-3-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-4-1.xml", "list-gyearmonth-enumeration-3-NISTXML-SV-IV-list-gYearMonth-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-4-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-5-1.xml", "list-gyearmonth-enumeration-4-NISTXML-SV-IV-list-gYearMonth-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-enumeration-5-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-length-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-1-1.xml", "list-gyearmonth-length-NISTXML-SV-IV-list-gYearMonth-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-length-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-1-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-length-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-2-1.xml", "list-gyearmonth-length-1-NISTXML-SV-IV-list-gYearMonth-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-length-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-2-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-length-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-3-1.xml", "list-gyearmonth-length-2-NISTXML-SV-IV-list-gYearMonth-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-length-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-3-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-length-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-4-1.xml", "list-gyearmonth-length-3-NISTXML-SV-IV-list-gYearMonth-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-length-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-4-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-length-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-5-1.xml", "list-gyearmonth-length-4-NISTXML-SV-IV-list-gYearMonth-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-length-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-length-5-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_5() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-length-1.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_6() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-length-2.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_7() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-length-3.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_8() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-length-4.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_length_9() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-length-5.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-1-1.xml", "list-gyearmonth-maxlength-NISTXML-SV-IV-list-gYearMonth-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-1-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-2-1.xml", "list-gyearmonth-maxlength-1-NISTXML-SV-IV-list-gYearMonth-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-2-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-3-1.xml", "list-gyearmonth-maxlength-2-NISTXML-SV-IV-list-gYearMonth-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-3-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-4-1.xml", "list-gyearmonth-maxlength-3-NISTXML-SV-IV-list-gYearMonth-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-4-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-5-1.xml", "list-gyearmonth-maxlength-4-NISTXML-SV-IV-list-gYearMonth-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-maxLength-5-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-maxLength-1.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-maxLength-2.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-maxLength-3.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-maxLength-4.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-maxLength-5.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-minLength-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-1-1.xml", "list-gyearmonth-minlength-NISTXML-SV-IV-list-gYearMonth-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-minLength-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-1-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-minLength-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-2-1.xml", "list-gyearmonth-minlength-1-NISTXML-SV-IV-list-gYearMonth-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-minLength-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-2-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-minLength-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-3-1.xml", "list-gyearmonth-minlength-2-NISTXML-SV-IV-list-gYearMonth-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-minLength-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-3-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-minLength-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-4-1.xml", "list-gyearmonth-minlength-3-NISTXML-SV-IV-list-gYearMonth-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-minLength-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-4-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-minLength-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-5-1.xml", "list-gyearmonth-minlength-4-NISTXML-SV-IV-list-gYearMonth-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-minLength-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-minLength-5-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-minLength-1.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-minLength-2.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-minLength-3.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-minLength-4.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-minLength-5.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 18\d\d-0\d \d\d92-\d2 \d\d99-0\d \d\d49-\d4
     * 19\d\d-\d1 \d\d74-0\d 18\d\d-\d5 19\d\d-1\d \d\d68-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-1-1.xml", "list-gyearmonth-pattern-NISTXML-SV-IV-list-gYearMonth-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-1-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 17\d\d-\d8 19\d\d-1\d 20\d\d-0\d 17\d\d-0\d
     * \d\d42-\d7 \d\d81-1\d 18\d\d-\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-2-1.xml", "list-gyearmonth-pattern-1-NISTXML-SV-IV-list-gYearMonth-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-2-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value \d\d74-0\d 18\d\d-\d8 \d\d80-1\d 20\d\d-\d2
     * \d\d08-0\d 19\d\d-0\d \d\d12-\d1 \d\d25-\d6 \d\d19-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-3-1.xml", "list-gyearmonth-pattern-2-NISTXML-SV-IV-list-gYearMonth-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-3-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value \d\d93-\d3 19\d\d-0\d \d\d33-\d3 18\d\d-\d1
     * \d\d34-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-4-1.xml", "list-gyearmonth-pattern-3-NISTXML-SV-IV-list-gYearMonth-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-4-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 19\d\d-1\d \d\d06-\d9 17\d\d-0\d \d\d20-\d1
     * \d\d77-0\d \d\d19-\d3 17\d\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-5-1.xml", "list-gyearmonth-pattern-4-NISTXML-SV-IV-list-gYearMonth-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-list-gYearMonth-pattern-5-1.xml");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 17\d\d-\d6 19\d\d-\d4 20\d\d-\d1 \d\d52-\d0
     * 17\d\d-\d0 19\d\d-1\d \d\d81-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-pattern-1.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 18\d\d-\d0 20\d\d-0\d 19\d\d-0\d 18\d\d-\d6
     * 17\d\d-0\d \d\d66-0\d 20\d\d-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-pattern-2.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value \d\d78-0\d 20\d\d-\d3 \d\d56-0\d 19\d\d-0\d
     * 19\d\d-0\d \d\d36-1\d \d\d17-\d0 20\d\d-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-pattern-3.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value \d\d42-\d7 19\d\d-\d3 18\d\d-0\d \d\d02-0\d
     * \d\d02-\d2 19\d\d-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-pattern-4.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet pattern with value 18\d\d-\d9 17\d\d-\d2 18\d\d-\d3 18\d\d-1\d
     * \d\d99-0\d 18\d\d-\d8 \d\d10-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-gYearMonth-pattern-5.xsd");
    }

    /**
     * Type list/gYearMonth is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-gYearMonth-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYearMonth-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYearMonth_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYearMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-whiteSpace-1-1.xml", "list-gyearmonth-whitespace-NISTXML-SV-IV-list-gYearMonth-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYearMonth_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYearMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gYearMonth-whiteSpace-1-1.xml");
    }
}
