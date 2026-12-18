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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.double_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/double/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#double">double</a>
 */
public class Double__Schema_InstanceTest extends MultiSchemaTestSupport {

    public Double__Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.double_.schema_instance");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-double-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-enumeration-1.xsd",
                "NISTXML-SV-IV-list-double-enumeration-1-1.xml", "list-double-enumeration-NISTXML-SV-IV-list-double-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-enumeration-1.xsd",
                "NISTXML-SV-IV-list-double-enumeration-1-1.xml");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-double-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-enumeration-2.xsd",
                "NISTXML-SV-IV-list-double-enumeration-2-1.xml", "list-double-enumeration-1-NISTXML-SV-IV-list-double-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-enumeration-2.xsd",
                "NISTXML-SV-IV-list-double-enumeration-2-1.xml");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-double-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-enumeration-3.xsd",
                "NISTXML-SV-IV-list-double-enumeration-3-1.xml", "list-double-enumeration-2-NISTXML-SV-IV-list-double-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-enumeration-3.xsd",
                "NISTXML-SV-IV-list-double-enumeration-3-1.xml");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-double-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-enumeration-4.xsd",
                "NISTXML-SV-IV-list-double-enumeration-4-1.xml", "list-double-enumeration-3-NISTXML-SV-IV-list-double-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-enumeration-4.xsd",
                "NISTXML-SV-IV-list-double-enumeration-4-1.xml");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-double-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-enumeration-5.xsd",
                "NISTXML-SV-IV-list-double-enumeration-5-1.xml", "list-double-enumeration-4-NISTXML-SV-IV-list-double-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-enumeration-5.xsd",
                "NISTXML-SV-IV-list-double-enumeration-5-1.xml");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-double-enumeration-1.xsd");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-double-enumeration-2.xsd");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-double-enumeration-3.xsd");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-double-enumeration-4.xsd");
    }

    /**
     * Type list/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_double_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-double-enumeration-5.xsd");
    }

    /**
     * Type list/double is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length() {
        assertCompiles("NISTSchema-SV-IV-list-double-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-length-1.xsd",
                "NISTXML-SV-IV-list-double-length-1-1.xml", "list-double-length-NISTXML-SV-IV-list-double-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-length-1.xsd", "NISTXML-SV-IV-list-double-length-1-1.xml");
    }

    /**
     * Type list/double is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-double-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_double_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-length-2.xsd",
                "NISTXML-SV-IV-list-double-length-2-1.xml", "list-double-length-1-NISTXML-SV-IV-list-double-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-length-2.xsd", "NISTXML-SV-IV-list-double-length-2-1.xml");
    }

    /**
     * Type list/double is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-double-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_double_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-length-3.xsd",
                "NISTXML-SV-IV-list-double-length-3-1.xml", "list-double-length-2-NISTXML-SV-IV-list-double-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-length-3.xsd", "NISTXML-SV-IV-list-double-length-3-1.xml");
    }

    /**
     * Type list/double is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-double-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_double_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-length-4.xsd",
                "NISTXML-SV-IV-list-double-length-4-1.xml", "list-double-length-3-NISTXML-SV-IV-list-double-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-length-4.xsd", "NISTXML-SV-IV-list-double-length-4-1.xml");
    }

    /**
     * Type list/double is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-double-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_double_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-length-5.xsd",
                "NISTXML-SV-IV-list-double-length-5-1.xml", "list-double-length-4-NISTXML-SV-IV-list-double-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-length-5.xsd", "NISTXML-SV-IV-list-double-length-5-1.xml");
    }

    /**
     * Type list/double is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_5() {
        assertCompiles("NISTSchema-SV-II-list-double-length-1.xsd");
    }

    /**
     * Type list/double is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_6() {
        assertCompiles("NISTSchema-SV-II-list-double-length-2.xsd");
    }

    /**
     * Type list/double is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_7() {
        assertCompiles("NISTSchema-SV-II-list-double-length-3.xsd");
    }

    /**
     * Type list/double is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_8() {
        assertCompiles("NISTSchema-SV-II-list-double-length-4.xsd");
    }

    /**
     * Type list/double is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_double_length_9() {
        assertCompiles("NISTSchema-SV-II-list-double-length-5.xsd");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-double-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-maxLength-1.xsd",
                "NISTXML-SV-IV-list-double-maxLength-1-1.xml", "list-double-maxlength-NISTXML-SV-IV-list-double-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-maxLength-1.xsd", "NISTXML-SV-IV-list-double-maxLength-1-1.xml");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-double-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-maxLength-2.xsd",
                "NISTXML-SV-IV-list-double-maxLength-2-1.xml", "list-double-maxlength-1-NISTXML-SV-IV-list-double-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-maxLength-2.xsd", "NISTXML-SV-IV-list-double-maxLength-2-1.xml");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-double-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-maxLength-3.xsd",
                "NISTXML-SV-IV-list-double-maxLength-3-1.xml", "list-double-maxlength-2-NISTXML-SV-IV-list-double-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-maxLength-3.xsd", "NISTXML-SV-IV-list-double-maxLength-3-1.xml");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-double-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-maxLength-4.xsd",
                "NISTXML-SV-IV-list-double-maxLength-4-1.xml", "list-double-maxlength-3-NISTXML-SV-IV-list-double-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-maxLength-4.xsd", "NISTXML-SV-IV-list-double-maxLength-4-1.xml");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-double-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-maxLength-5.xsd",
                "NISTXML-SV-IV-list-double-maxLength-5-1.xml", "list-double-maxlength-4-NISTXML-SV-IV-list-double-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-maxLength-5.xsd", "NISTXML-SV-IV-list-double-maxLength-5-1.xml");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-double-maxLength-1.xsd");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-double-maxLength-2.xsd");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-double-maxLength-3.xsd");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-double-maxLength-4.xsd");
    }

    /**
     * Type list/double is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-double-maxLength-5.xsd");
    }

    /**
     * Type list/double is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-double-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-minLength-1.xsd",
                "NISTXML-SV-IV-list-double-minLength-1-1.xml", "list-double-minlength-NISTXML-SV-IV-list-double-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-minLength-1.xsd", "NISTXML-SV-IV-list-double-minLength-1-1.xml");
    }

    /**
     * Type list/double is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-double-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-minLength-2.xsd",
                "NISTXML-SV-IV-list-double-minLength-2-1.xml", "list-double-minlength-1-NISTXML-SV-IV-list-double-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-minLength-2.xsd", "NISTXML-SV-IV-list-double-minLength-2-1.xml");
    }

    /**
     * Type list/double is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-double-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-minLength-3.xsd",
                "NISTXML-SV-IV-list-double-minLength-3-1.xml", "list-double-minlength-2-NISTXML-SV-IV-list-double-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-minLength-3.xsd", "NISTXML-SV-IV-list-double-minLength-3-1.xml");
    }

    /**
     * Type list/double is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-double-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-minLength-4.xsd",
                "NISTXML-SV-IV-list-double-minLength-4-1.xml", "list-double-minlength-3-NISTXML-SV-IV-list-double-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-minLength-4.xsd", "NISTXML-SV-IV-list-double-minLength-4-1.xml");
    }

    /**
     * Type list/double is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-double-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-minLength-5.xsd",
                "NISTXML-SV-IV-list-double-minLength-5-1.xml", "list-double-minlength-4-NISTXML-SV-IV-list-double-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-minLength-5.xsd", "NISTXML-SV-IV-list-double-minLength-5-1.xml");
    }

    /**
     * Type list/double is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-double-minLength-1.xsd");
    }

    /**
     * Type list/double is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-double-minLength-2.xsd");
    }

    /**
     * Type list/double is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-double-minLength-3.xsd");
    }

    /**
     * Type list/double is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-double-minLength-4.xsd");
    }

    /**
     * Type list/double is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_double_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-double-minLength-5.xsd");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \.\d{4}E\-\d{2} \d{1}\.\d{6}E\-\d{1}
     * \d{1}\.\d{9}E\d{1} \d{13}E\d{2} \d{1}\.\d{16}E\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-double-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-pattern-1.xsd",
                "NISTXML-SV-IV-list-double-pattern-1-1.xml", "list-double-pattern-NISTXML-SV-IV-list-double-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-pattern-1.xsd", "NISTXML-SV-IV-list-double-pattern-1-1.xml");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \.\d{7}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{12}E\-\d{3} \d{1}\.\d{14}E\-\d{2}
     * \d{1}\.\d{16}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-double-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-pattern-2.xsd",
                "NISTXML-SV-IV-list-double-pattern-2-1.xml", "list-double-pattern-1-NISTXML-SV-IV-list-double-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-pattern-2.xsd", "NISTXML-SV-IV-list-double-pattern-2-1.xml");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{3}E\-\d{2} \d{1}\.\d{6}E\-\d{1}
     * \d{1}\.\d{9}E\d{1} \d{1}\.\d{12}E\d{2} \d{1}\.\d{16}E\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-double-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-pattern-3.xsd",
                "NISTXML-SV-IV-list-double-pattern-3-1.xml", "list-double-pattern-2-NISTXML-SV-IV-list-double-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-pattern-3.xsd", "NISTXML-SV-IV-list-double-pattern-3-1.xml");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{16}E\-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-double-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-pattern-4.xsd",
                "NISTXML-SV-IV-list-double-pattern-4-1.xml", "list-double-pattern-3-NISTXML-SV-IV-list-double-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-pattern-4.xsd", "NISTXML-SV-IV-list-double-pattern-4-1.xml");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{12}E\-\d{3} \d{1}\.\d{16}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-double-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-pattern-5.xsd",
                "NISTXML-SV-IV-list-double-pattern-5-1.xml", "list-double-pattern-4-NISTXML-SV-IV-list-double-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-pattern-5.xsd", "NISTXML-SV-IV-list-double-pattern-5-1.xml");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{3}E\-\d{2} \d{5}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{16}E\-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-double-pattern-1.xsd");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{12}E\-\d{3} \d{1}\.\d{14}E\-\d{2}
     * \d{1}\.\d{16}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-double-pattern-2.xsd");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{4}E\-\d{2} \d{1}\.\d{6}E\-\d{1}
     * \d{1}\.\d{9}E\d{1} \d{1}\.\d{12}E\d{2} \d{17}E\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-double-pattern-3.xsd");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \d{1}\.\d{16}E\-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-double-pattern-4.xsd");
    }

    /**
     * Type list/double is restricted by facet pattern with value \d{1}E\-\d{3} \d{1}\.\d{2}E\-\d{2} \d{1}\.\d{4}E\-\d{1}
     * \d{1}\.\d{6}E\d{1} \d{1}\.\d{8}E\d{2} \d{1}\.\d{10}E\d{3} \.\d{13}E\-\d{3} \d{1}\.\d{16}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_double_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-double-pattern-5.xsd");
    }

    /**
     * Type list/double is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_double_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-double-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-double-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_double_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-double-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-double-whiteSpace-1-1.xml", "list-double-whitespace-NISTXML-SV-IV-list-double-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_double_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-double-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-double-whiteSpace-1-1.xml");
    }
}
