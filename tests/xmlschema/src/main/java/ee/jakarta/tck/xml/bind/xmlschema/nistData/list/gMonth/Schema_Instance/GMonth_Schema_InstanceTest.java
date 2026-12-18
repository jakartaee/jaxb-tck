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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.gMonth.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/gMonth/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gMonth">gMonth</a>
 */
public class GMonth_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GMonth_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.gmonth.schema_instance");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-1-1.xml", "list-gmonth-enumeration-NISTXML-SV-IV-list-gMonth-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-1-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-2-1.xml", "list-gmonth-enumeration-1-NISTXML-SV-IV-list-gMonth-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-2-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-3-1.xml", "list-gmonth-enumeration-2-NISTXML-SV-IV-list-gMonth-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-3-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-4-1.xml", "list-gmonth-enumeration-3-NISTXML-SV-IV-list-gMonth-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-4-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-5-1.xml", "list-gmonth-enumeration-4-NISTXML-SV-IV-list-gMonth-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gMonth-enumeration-5-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-enumeration-1.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-enumeration-2.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-enumeration-3.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-enumeration-4.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-enumeration-5.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-length-1.xsd",
                "NISTXML-SV-IV-list-gMonth-length-1-1.xml", "list-gmonth-length-NISTXML-SV-IV-list-gMonth-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-length-1.xsd", "NISTXML-SV-IV-list-gMonth-length-1-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-length-2.xsd",
                "NISTXML-SV-IV-list-gMonth-length-2-1.xml", "list-gmonth-length-1-NISTXML-SV-IV-list-gMonth-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-length-2.xsd", "NISTXML-SV-IV-list-gMonth-length-2-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-length-3.xsd",
                "NISTXML-SV-IV-list-gMonth-length-3-1.xml", "list-gmonth-length-2-NISTXML-SV-IV-list-gMonth-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-length-3.xsd", "NISTXML-SV-IV-list-gMonth-length-3-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-length-4.xsd",
                "NISTXML-SV-IV-list-gMonth-length-4-1.xml", "list-gmonth-length-3-NISTXML-SV-IV-list-gMonth-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-length-4.xsd", "NISTXML-SV-IV-list-gMonth-length-4-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-length-5.xsd",
                "NISTXML-SV-IV-list-gMonth-length-5-1.xml", "list-gmonth-length-4-NISTXML-SV-IV-list-gMonth-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-length-5.xsd", "NISTXML-SV-IV-list-gMonth-length-5-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-length-1.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-length-2.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-length-3.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-length-4.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_length_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-length-5.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gMonth-maxLength-1-1.xml", "list-gmonth-maxlength-NISTXML-SV-IV-list-gMonth-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-maxLength-1.xsd", "NISTXML-SV-IV-list-gMonth-maxLength-1-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gMonth-maxLength-2-1.xml", "list-gmonth-maxlength-1-NISTXML-SV-IV-list-gMonth-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-maxLength-2.xsd", "NISTXML-SV-IV-list-gMonth-maxLength-2-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gMonth-maxLength-3-1.xml", "list-gmonth-maxlength-2-NISTXML-SV-IV-list-gMonth-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-maxLength-3.xsd", "NISTXML-SV-IV-list-gMonth-maxLength-3-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gMonth-maxLength-4-1.xml", "list-gmonth-maxlength-3-NISTXML-SV-IV-list-gMonth-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-maxLength-4.xsd", "NISTXML-SV-IV-list-gMonth-maxLength-4-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gMonth-maxLength-5-1.xml", "list-gmonth-maxlength-4-NISTXML-SV-IV-list-gMonth-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-maxLength-5.xsd", "NISTXML-SV-IV-list-gMonth-maxLength-5-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-maxLength-1.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-maxLength-2.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-maxLength-3.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-maxLength-4.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-maxLength-5.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-minLength-1.xsd",
                "NISTXML-SV-IV-list-gMonth-minLength-1-1.xml", "list-gmonth-minlength-NISTXML-SV-IV-list-gMonth-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-minLength-1.xsd", "NISTXML-SV-IV-list-gMonth-minLength-1-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-minLength-2.xsd",
                "NISTXML-SV-IV-list-gMonth-minLength-2-1.xml", "list-gmonth-minlength-1-NISTXML-SV-IV-list-gMonth-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-minLength-2.xsd", "NISTXML-SV-IV-list-gMonth-minLength-2-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-minLength-3.xsd",
                "NISTXML-SV-IV-list-gMonth-minLength-3-1.xml", "list-gmonth-minlength-2-NISTXML-SV-IV-list-gMonth-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-minLength-3.xsd", "NISTXML-SV-IV-list-gMonth-minLength-3-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-minLength-4.xsd",
                "NISTXML-SV-IV-list-gMonth-minLength-4-1.xml", "list-gmonth-minlength-3-NISTXML-SV-IV-list-gMonth-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-minLength-4.xsd", "NISTXML-SV-IV-list-gMonth-minLength-4-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-minLength-5.xsd",
                "NISTXML-SV-IV-list-gMonth-minLength-5-1.xml", "list-gmonth-minlength-4-NISTXML-SV-IV-list-gMonth-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-minLength-5.xsd", "NISTXML-SV-IV-list-gMonth-minLength-5-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-minLength-1.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-minLength-2.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-minLength-3.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-minLength-4.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-minLength-5.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --\d9 --\d4 --\d0 --0\d --\d3 --\d8 --0\d --\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-pattern-1.xsd",
                "NISTXML-SV-IV-list-gMonth-pattern-1-1.xml", "list-gmonth-pattern-NISTXML-SV-IV-list-gMonth-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-pattern-1.xsd", "NISTXML-SV-IV-list-gMonth-pattern-1-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --1\d --1\d --1\d --1\d --0\d --\d3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-pattern-2.xsd",
                "NISTXML-SV-IV-list-gMonth-pattern-2-1.xml", "list-gmonth-pattern-1-NISTXML-SV-IV-list-gMonth-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-pattern-2.xsd", "NISTXML-SV-IV-list-gMonth-pattern-2-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --1\d --0\d --1\d --0\d --0\d --0\d --\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-pattern-3.xsd",
                "NISTXML-SV-IV-list-gMonth-pattern-3-1.xml", "list-gmonth-pattern-2-NISTXML-SV-IV-list-gMonth-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-pattern-3.xsd", "NISTXML-SV-IV-list-gMonth-pattern-3-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --\d1 --\d0 --\d1 --0\d --\d9 --\d2 --\d1 --\d3 --1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-pattern-4.xsd",
                "NISTXML-SV-IV-list-gMonth-pattern-4-1.xml", "list-gmonth-pattern-3-NISTXML-SV-IV-list-gMonth-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-pattern-4.xsd", "NISTXML-SV-IV-list-gMonth-pattern-4-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --1\d --0\d --1\d --\d8 --\d8 --\d7 --0\d --\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-pattern-5.xsd",
                "NISTXML-SV-IV-list-gMonth-pattern-5-1.xml", "list-gmonth-pattern-4-NISTXML-SV-IV-list-gMonth-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-pattern-5.xsd", "NISTXML-SV-IV-list-gMonth-pattern-5-1.xml");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --\d0 --1\d --0\d --0\d --1\d --\d7 --1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-pattern-1.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --\d1 --\d8 --\d8 --\d2 --0\d --0\d --\d4 --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-pattern-2.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --0\d --0\d --\d8 --\d6 --0\d --1\d --\d7 --0\d --\d6
     * --\d0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-pattern-3.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --0\d --0\d --0\d --0\d --\d1 --0\d --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-pattern-4.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet pattern with value --\d9 --0\d --\d7 --0\d --\d6 --\d8 --0\d --\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-gMonth-pattern-5.xsd");
    }

    /**
     * Type list/gMonth is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_gMonth_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-gMonth-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gMonth-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_gMonth_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gMonth-whiteSpace-1-1.xml", "list-gmonth-whitespace-NISTXML-SV-IV-list-gMonth-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gMonth_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gMonth-whiteSpace-1-1.xml");
    }
}
