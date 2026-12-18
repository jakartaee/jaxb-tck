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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.gYear.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/gYear/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gYear">gYear</a>
 */
public class GYear_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GYear_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.gyear.schema_instance");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-1-1.xml", "list-gyear-enumeration-NISTXML-SV-IV-list-gYear-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-enumeration-1.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-1-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-2-1.xml", "list-gyear-enumeration-1-NISTXML-SV-IV-list-gYear-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-enumeration-2.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-2-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-3-1.xml", "list-gyear-enumeration-2-NISTXML-SV-IV-list-gYear-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-enumeration-3.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-3-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-4-1.xml", "list-gyear-enumeration-3-NISTXML-SV-IV-list-gYear-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-enumeration-4.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-4-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-5-1.xml", "list-gyear-enumeration-4-NISTXML-SV-IV-list-gYear-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-enumeration-5.xsd",
                "NISTXML-SV-IV-list-gYear-enumeration-5-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-list-gYear-enumeration-1.xsd");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-list-gYear-enumeration-2.xsd");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-list-gYear-enumeration-3.xsd");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-list-gYear-enumeration-4.xsd");
    }

    /**
     * Type list/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-list-gYear-enumeration-5.xsd");
    }

    /**
     * Type list/gYear is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-length-1.xsd",
                "NISTXML-SV-IV-list-gYear-length-1-1.xml", "list-gyear-length-NISTXML-SV-IV-list-gYear-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-length-1.xsd", "NISTXML-SV-IV-list-gYear-length-1-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-length-2.xsd",
                "NISTXML-SV-IV-list-gYear-length-2-1.xml", "list-gyear-length-1-NISTXML-SV-IV-list-gYear-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-length-2.xsd", "NISTXML-SV-IV-list-gYear-length-2-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-length-3.xsd",
                "NISTXML-SV-IV-list-gYear-length-3-1.xml", "list-gyear-length-2-NISTXML-SV-IV-list-gYear-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-length-3.xsd", "NISTXML-SV-IV-list-gYear-length-3-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-length-4.xsd",
                "NISTXML-SV-IV-list-gYear-length-4-1.xml", "list-gyear-length-3-NISTXML-SV-IV-list-gYear-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-length-4.xsd", "NISTXML-SV-IV-list-gYear-length-4-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-length-5.xsd",
                "NISTXML-SV-IV-list-gYear-length-5-1.xml", "list-gyear-length-4-NISTXML-SV-IV-list-gYear-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-length-5.xsd", "NISTXML-SV-IV-list-gYear-length-5-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_5() {
        assertCompiles("NISTSchema-SV-II-list-gYear-length-1.xsd");
    }

    /**
     * Type list/gYear is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_6() {
        assertCompiles("NISTSchema-SV-II-list-gYear-length-2.xsd");
    }

    /**
     * Type list/gYear is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_7() {
        assertCompiles("NISTSchema-SV-II-list-gYear-length-3.xsd");
    }

    /**
     * Type list/gYear is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_8() {
        assertCompiles("NISTSchema-SV-II-list-gYear-length-4.xsd");
    }

    /**
     * Type list/gYear is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_length_9() {
        assertCompiles("NISTSchema-SV-II-list-gYear-length-5.xsd");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-maxLength-1.xsd",
                "NISTXML-SV-IV-list-gYear-maxLength-1-1.xml", "list-gyear-maxlength-NISTXML-SV-IV-list-gYear-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-maxLength-1.xsd", "NISTXML-SV-IV-list-gYear-maxLength-1-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-maxLength-2.xsd",
                "NISTXML-SV-IV-list-gYear-maxLength-2-1.xml", "list-gyear-maxlength-1-NISTXML-SV-IV-list-gYear-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-maxLength-2.xsd", "NISTXML-SV-IV-list-gYear-maxLength-2-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-maxLength-3.xsd",
                "NISTXML-SV-IV-list-gYear-maxLength-3-1.xml", "list-gyear-maxlength-2-NISTXML-SV-IV-list-gYear-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-maxLength-3.xsd", "NISTXML-SV-IV-list-gYear-maxLength-3-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-maxLength-4.xsd",
                "NISTXML-SV-IV-list-gYear-maxLength-4-1.xml", "list-gyear-maxlength-3-NISTXML-SV-IV-list-gYear-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-maxLength-4.xsd", "NISTXML-SV-IV-list-gYear-maxLength-4-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-maxLength-5.xsd",
                "NISTXML-SV-IV-list-gYear-maxLength-5-1.xml", "list-gyear-maxlength-4-NISTXML-SV-IV-list-gYear-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-maxLength-5.xsd", "NISTXML-SV-IV-list-gYear-maxLength-5-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gYear-maxLength-1.xsd");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gYear-maxLength-2.xsd");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gYear-maxLength-3.xsd");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gYear-maxLength-4.xsd");
    }

    /**
     * Type list/gYear is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gYear-maxLength-5.xsd");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-minLength-1.xsd",
                "NISTXML-SV-IV-list-gYear-minLength-1-1.xml", "list-gyear-minlength-NISTXML-SV-IV-list-gYear-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-minLength-1.xsd", "NISTXML-SV-IV-list-gYear-minLength-1-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-minLength-2.xsd",
                "NISTXML-SV-IV-list-gYear-minLength-2-1.xml", "list-gyear-minlength-1-NISTXML-SV-IV-list-gYear-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-minLength-2.xsd", "NISTXML-SV-IV-list-gYear-minLength-2-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-minLength-3.xsd",
                "NISTXML-SV-IV-list-gYear-minLength-3-1.xml", "list-gyear-minlength-2-NISTXML-SV-IV-list-gYear-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-minLength-3.xsd", "NISTXML-SV-IV-list-gYear-minLength-3-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-minLength-4.xsd",
                "NISTXML-SV-IV-list-gYear-minLength-4-1.xml", "list-gyear-minlength-3-NISTXML-SV-IV-list-gYear-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-minLength-4.xsd", "NISTXML-SV-IV-list-gYear-minLength-4-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-minLength-5.xsd",
                "NISTXML-SV-IV-list-gYear-minLength-5-1.xml", "list-gyear-minlength-4-NISTXML-SV-IV-list-gYear-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-minLength-5.xsd", "NISTXML-SV-IV-list-gYear-minLength-5-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-gYear-minLength-1.xsd");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-gYear-minLength-2.xsd");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-gYear-minLength-3.xsd");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-gYear-minLength-4.xsd");
    }

    /**
     * Type list/gYear is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-gYear-minLength-5.xsd");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value \d\d81 \d\d41 18\d\d \d\d64 19\d\d \d\d72 \d\d38 \d\d27.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-pattern-1.xsd",
                "NISTXML-SV-IV-list-gYear-pattern-1-1.xml", "list-gyear-pattern-NISTXML-SV-IV-list-gYear-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-pattern-1.xsd", "NISTXML-SV-IV-list-gYear-pattern-1-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value 17\d\d 19\d\d \d\d67 \d\d26 \d\d58 \d\d06 \d\d09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-pattern-2.xsd",
                "NISTXML-SV-IV-list-gYear-pattern-2-1.xml", "list-gyear-pattern-1-NISTXML-SV-IV-list-gYear-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-pattern-2.xsd", "NISTXML-SV-IV-list-gYear-pattern-2-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value \d\d93 \d\d27 18\d\d \d\d15 19\d\d \d\d57 18\d\d 19\d\d
     * \d\d57.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-pattern-3.xsd",
                "NISTXML-SV-IV-list-gYear-pattern-3-1.xml", "list-gyear-pattern-2-NISTXML-SV-IV-list-gYear-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-pattern-3.xsd", "NISTXML-SV-IV-list-gYear-pattern-3-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value 19\d\d \d\d48 \d\d53 18\d\d \d\d43 19\d\d \d\d10 \d\d46.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-pattern-4.xsd",
                "NISTXML-SV-IV-list-gYear-pattern-4-1.xml", "list-gyear-pattern-3-NISTXML-SV-IV-list-gYear-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-pattern-4.xsd", "NISTXML-SV-IV-list-gYear-pattern-4-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value 18\d\d \d\d52 \d\d14 20\d\d \d\d14 \d\d43 \d\d70 19\d\d
     * \d\d36.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-pattern-5.xsd",
                "NISTXML-SV-IV-list-gYear-pattern-5-1.xml", "list-gyear-pattern-4-NISTXML-SV-IV-list-gYear-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-pattern-5.xsd", "NISTXML-SV-IV-list-gYear-pattern-5-1.xml");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value \d\d73 \d\d08 18\d\d \d\d59 \d\d85 \d\d38.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_5() {
        assertCompiles("NISTSchema-SV-II-list-gYear-pattern-1.xsd");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value 19\d\d 18\d\d \d\d67 \d\d78 \d\d96 \d\d21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_6() {
        assertCompiles("NISTSchema-SV-II-list-gYear-pattern-2.xsd");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value \d\d26 \d\d57 17\d\d 20\d\d 18\d\d \d\d36 19\d\d 19\d\d
     * \d\d31 17\d\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_7() {
        assertCompiles("NISTSchema-SV-II-list-gYear-pattern-3.xsd");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value \d\d92 \d\d96 \d\d29 \d\d13 18\d\d 19\d\d \d\d05 \d\d44
     * 19\d\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_8() {
        assertCompiles("NISTSchema-SV-II-list-gYear-pattern-4.xsd");
    }

    /**
     * Type list/gYear is restricted by facet pattern with value 18\d\d 19\d\d 18\d\d \d\d18 \d\d12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_pattern_9() {
        assertCompiles("NISTSchema-SV-II-list-gYear-pattern-5.xsd");
    }

    /**
     * Type list/gYear is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_gYear_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-gYear-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-gYear-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_gYear_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-gYear-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-gYear-whiteSpace-1-1.xml", "list-gyear-whitespace-NISTXML-SV-IV-list-gYear-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_gYear_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-gYear-whiteSpace-1.xsd", "NISTXML-SV-IV-list-gYear-whiteSpace-1-1.xml");
    }
}
