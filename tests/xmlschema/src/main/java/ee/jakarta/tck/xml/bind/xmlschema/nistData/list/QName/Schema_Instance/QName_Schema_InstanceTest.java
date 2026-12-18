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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.QName.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/QName/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#QName">QName</a>
 */
public class QName_Schema_InstanceTest extends MultiSchemaTestSupport {

    public QName_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.qname.schema_instance");
    }

    /**
     * Type list/QName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-QName-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-enumeration-1.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-1-1.xml", "list-qname-enumeration-NISTXML-SV-IV-list-QName-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-enumeration-1.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-1-1.xml");
    }

    /**
     * Type list/QName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-QName-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-enumeration-2.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-2-1.xml", "list-qname-enumeration-1-NISTXML-SV-IV-list-QName-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-enumeration-2.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-2-1.xml");
    }

    /**
     * Type list/QName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-QName-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-enumeration-3.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-3-1.xml", "list-qname-enumeration-2-NISTXML-SV-IV-list-QName-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-enumeration-3.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-3-1.xml");
    }

    /**
     * Type list/QName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-QName-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-enumeration-4.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-4-1.xml", "list-qname-enumeration-3-NISTXML-SV-IV-list-QName-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-enumeration-4.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-4-1.xml");
    }

    /**
     * Type list/QName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-QName-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_QName_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-enumeration-5.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-5-1.xml", "list-qname-enumeration-4-NISTXML-SV-IV-list-QName-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-enumeration-5.xsd",
                "NISTXML-SV-IV-list-QName-enumeration-5-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length() {
        assertCompiles("NISTSchema-SV-IV-list-QName-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-length-1.xsd",
                "NISTXML-SV-IV-list-QName-length-1-1.xml", "list-qname-length-NISTXML-SV-IV-list-QName-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-length-1.xsd", "NISTXML-SV-IV-list-QName-length-1-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-QName-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_QName_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-length-2.xsd",
                "NISTXML-SV-IV-list-QName-length-2-1.xml", "list-qname-length-1-NISTXML-SV-IV-list-QName-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-length-2.xsd", "NISTXML-SV-IV-list-QName-length-2-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-QName-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_QName_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-length-3.xsd",
                "NISTXML-SV-IV-list-QName-length-3-1.xml", "list-qname-length-2-NISTXML-SV-IV-list-QName-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-length-3.xsd", "NISTXML-SV-IV-list-QName-length-3-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-QName-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_QName_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-length-4.xsd",
                "NISTXML-SV-IV-list-QName-length-4-1.xml", "list-qname-length-3-NISTXML-SV-IV-list-QName-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-length-4.xsd", "NISTXML-SV-IV-list-QName-length-4-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-QName-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_QName_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-length-5.xsd",
                "NISTXML-SV-IV-list-QName-length-5-1.xml", "list-qname-length-4-NISTXML-SV-IV-list-QName-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-length-5.xsd", "NISTXML-SV-IV-list-QName-length-5-1.xml");
    }

    /**
     * Type list/QName is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_5() {
        assertCompiles("NISTSchema-SV-II-list-QName-length-1.xsd");
    }

    /**
     * Type list/QName is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_6() {
        assertCompiles("NISTSchema-SV-II-list-QName-length-2.xsd");
    }

    /**
     * Type list/QName is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_7() {
        assertCompiles("NISTSchema-SV-II-list-QName-length-3.xsd");
    }

    /**
     * Type list/QName is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_8() {
        assertCompiles("NISTSchema-SV-II-list-QName-length-4.xsd");
    }

    /**
     * Type list/QName is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_length_9() {
        assertCompiles("NISTSchema-SV-II-list-QName-length-5.xsd");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-QName-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-maxLength-1.xsd",
                "NISTXML-SV-IV-list-QName-maxLength-1-1.xml", "list-qname-maxlength-NISTXML-SV-IV-list-QName-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-maxLength-1.xsd", "NISTXML-SV-IV-list-QName-maxLength-1-1.xml");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-QName-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-maxLength-2.xsd",
                "NISTXML-SV-IV-list-QName-maxLength-2-1.xml", "list-qname-maxlength-1-NISTXML-SV-IV-list-QName-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-maxLength-2.xsd", "NISTXML-SV-IV-list-QName-maxLength-2-1.xml");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-QName-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-maxLength-3.xsd",
                "NISTXML-SV-IV-list-QName-maxLength-3-1.xml", "list-qname-maxlength-2-NISTXML-SV-IV-list-QName-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-maxLength-3.xsd", "NISTXML-SV-IV-list-QName-maxLength-3-1.xml");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-QName-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-maxLength-4.xsd",
                "NISTXML-SV-IV-list-QName-maxLength-4-1.xml", "list-qname-maxlength-3-NISTXML-SV-IV-list-QName-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-maxLength-4.xsd", "NISTXML-SV-IV-list-QName-maxLength-4-1.xml");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-QName-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-maxLength-5.xsd",
                "NISTXML-SV-IV-list-QName-maxLength-5-1.xml", "list-qname-maxlength-4-NISTXML-SV-IV-list-QName-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-maxLength-5.xsd", "NISTXML-SV-IV-list-QName-maxLength-5-1.xml");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-list-QName-maxLength-1.xsd");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-list-QName-maxLength-2.xsd");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-list-QName-maxLength-3.xsd");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-list-QName-maxLength-4.xsd");
    }

    /**
     * Type list/QName is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-list-QName-maxLength-5.xsd");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-QName-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-minLength-1.xsd",
                "NISTXML-SV-IV-list-QName-minLength-1-1.xml", "list-qname-minlength-NISTXML-SV-IV-list-QName-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-minLength-1.xsd", "NISTXML-SV-IV-list-QName-minLength-1-1.xml");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-QName-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-minLength-2.xsd",
                "NISTXML-SV-IV-list-QName-minLength-2-1.xml", "list-qname-minlength-1-NISTXML-SV-IV-list-QName-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-minLength-2.xsd", "NISTXML-SV-IV-list-QName-minLength-2-1.xml");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-QName-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-minLength-3.xsd",
                "NISTXML-SV-IV-list-QName-minLength-3-1.xml", "list-qname-minlength-2-NISTXML-SV-IV-list-QName-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-minLength-3.xsd", "NISTXML-SV-IV-list-QName-minLength-3-1.xml");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-QName-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-minLength-4.xsd",
                "NISTXML-SV-IV-list-QName-minLength-4-1.xml", "list-qname-minlength-3-NISTXML-SV-IV-list-QName-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-minLength-4.xsd", "NISTXML-SV-IV-list-QName-minLength-4-1.xml");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-QName-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-minLength-5.xsd",
                "NISTXML-SV-IV-list-QName-minLength-5-1.xml", "list-qname-minlength-4-NISTXML-SV-IV-list-QName-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-minLength-5.xsd", "NISTXML-SV-IV-list-QName-minLength-5-1.xml");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_5() {
        assertCompiles("NISTSchema-SV-II-list-QName-minLength-1.xsd");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_6() {
        assertCompiles("NISTSchema-SV-II-list-QName-minLength-2.xsd");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_7() {
        assertCompiles("NISTSchema-SV-II-list-QName-minLength-3.xsd");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_8() {
        assertCompiles("NISTSchema-SV-II-list-QName-minLength-4.xsd");
    }

    /**
     * Type list/QName is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_minLength_9() {
        assertCompiles("NISTSchema-SV-II-list-QName-minLength-5.xsd");
    }

    /**
     * Type list/QName is restricted by facet pattern with value ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{45}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{60} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{30}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{46} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{37}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{55} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{54}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-QName-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-pattern-1.xsd",
                "NISTXML-SV-IV-list-QName-pattern-1-1.xml", "list-qname-pattern-NISTXML-SV-IV-list-QName-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-pattern-1.xsd", "NISTXML-SV-IV-list-QName-pattern-1-1.xml");
    }

    /**
     * Type list/QName is restricted by facet pattern with value ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{47}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{11} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{35}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{11} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{43}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{32} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{22}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{21} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{46}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{33}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-QName-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-pattern-2.xsd",
                "NISTXML-SV-IV-list-QName-pattern-2-1.xml", "list-qname-pattern-1-NISTXML-SV-IV-list-QName-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-pattern-2.xsd", "NISTXML-SV-IV-list-QName-pattern-2-1.xml");
    }

    /**
     * Type list/QName is restricted by facet pattern with value ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{55}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{21} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{18}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{41} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-QName-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-pattern-3.xsd",
                "NISTXML-SV-IV-list-QName-pattern-3-1.xml", "list-qname-pattern-2-NISTXML-SV-IV-list-QName-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-pattern-3.xsd", "NISTXML-SV-IV-list-QName-pattern-3-1.xml");
    }

    /**
     * Type list/QName is restricted by facet pattern with value ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{9}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{35} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{50}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{15} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{27}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{18} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{26}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-QName-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-pattern-4.xsd",
                "NISTXML-SV-IV-list-QName-pattern-4-1.xml", "list-qname-pattern-3-NISTXML-SV-IV-list-QName-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-pattern-4.xsd", "NISTXML-SV-IV-list-QName-pattern-4-1.xml");
    }

    /**
     * Type list/QName is restricted by facet pattern with value ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{29}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{34} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{49}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{37} ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{21}
     * ([\i-[:]][\c-[:]]*:)?[\i-[:]][\c-[:]]{14}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-QName-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_QName_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-pattern-5.xsd",
                "NISTXML-SV-IV-list-QName-pattern-5-1.xml", "list-qname-pattern-4-NISTXML-SV-IV-list-QName-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-pattern-5.xsd", "NISTXML-SV-IV-list-QName-pattern-5-1.xml");
    }

    /**
     * Type list/QName is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_QName_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-QName-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-QName-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_QName_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-QName-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-QName-whiteSpace-1-1.xml", "list-qname-whitespace-NISTXML-SV-IV-list-QName-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_QName_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-QName-whiteSpace-1.xsd", "NISTXML-SV-IV-list-QName-whiteSpace-1-1.xml");
    }
}
