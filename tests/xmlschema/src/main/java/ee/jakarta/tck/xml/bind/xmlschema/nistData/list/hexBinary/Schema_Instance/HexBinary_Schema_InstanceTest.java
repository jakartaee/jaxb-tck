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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.hexBinary.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/hexBinary/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#hexBinary">hexBinary</a>
 */
public class HexBinary_Schema_InstanceTest extends MultiSchemaTestSupport {

    public HexBinary_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.hexbinary.schema_instance");
    }

    /**
     * Type list/hexBinary is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-enumeration-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-1-1.xml", "list-hexbinary-enumeration-NISTXML-SV-IV-list-hexBinary-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-enumeration-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-1-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-enumeration-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-2-1.xml", "list-hexbinary-enumeration-1-NISTXML-SV-IV-list-hexBinary-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-enumeration-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-2-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-enumeration-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-3-1.xml", "list-hexbinary-enumeration-2-NISTXML-SV-IV-list-hexBinary-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-enumeration-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-3-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-enumeration-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-4-1.xml", "list-hexbinary-enumeration-3-NISTXML-SV-IV-list-hexBinary-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-enumeration-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-4-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-enumeration-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-5-1.xml", "list-hexbinary-enumeration-4-NISTXML-SV-IV-list-hexBinary-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-enumeration-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-enumeration-5-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-length-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-length-1-1.xml", "list-hexbinary-length-NISTXML-SV-IV-list-hexBinary-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-length-1.xsd", "NISTXML-SV-IV-list-hexBinary-length-1-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-length-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-length-2-1.xml", "list-hexbinary-length-1-NISTXML-SV-IV-list-hexBinary-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-length-2.xsd", "NISTXML-SV-IV-list-hexBinary-length-2-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-length-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-length-3-1.xml", "list-hexbinary-length-2-NISTXML-SV-IV-list-hexBinary-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-length-3.xsd", "NISTXML-SV-IV-list-hexBinary-length-3-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-length-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-length-4-1.xml", "list-hexbinary-length-3-NISTXML-SV-IV-list-hexBinary-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-length-4.xsd", "NISTXML-SV-IV-list-hexBinary-length-4-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-length-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-length-5-1.xml", "list-hexbinary-length-4-NISTXML-SV-IV-list-hexBinary-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-length-5.xsd", "NISTXML-SV-IV-list-hexBinary-length-5-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-maxLength-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-1-1.xml", "list-hexbinary-maxlength-NISTXML-SV-IV-list-hexBinary-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-maxLength-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-1-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-maxLength-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-2-1.xml", "list-hexbinary-maxlength-1-NISTXML-SV-IV-list-hexBinary-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-maxLength-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-2-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-maxLength-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-3-1.xml", "list-hexbinary-maxlength-2-NISTXML-SV-IV-list-hexBinary-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-maxLength-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-3-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-maxLength-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-4-1.xml", "list-hexbinary-maxlength-3-NISTXML-SV-IV-list-hexBinary-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-maxLength-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-4-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-maxLength-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-5-1.xml", "list-hexbinary-maxlength-4-NISTXML-SV-IV-list-hexBinary-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-maxLength-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-maxLength-5-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-minLength-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-1-1.xml", "list-hexbinary-minlength-NISTXML-SV-IV-list-hexBinary-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-minLength-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-1-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-minLength-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-2-1.xml", "list-hexbinary-minlength-1-NISTXML-SV-IV-list-hexBinary-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-minLength-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-2-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-minLength-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-3-1.xml", "list-hexbinary-minlength-2-NISTXML-SV-IV-list-hexBinary-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-minLength-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-3-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-minLength-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-4-1.xml", "list-hexbinary-minlength-3-NISTXML-SV-IV-list-hexBinary-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-minLength-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-4-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-minLength-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-5-1.xml", "list-hexbinary-minlength-4-NISTXML-SV-IV-list-hexBinary-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-minLength-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-minLength-5-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet pattern with value [0-9A-F]{22} [0-9A-F]{70} [0-9A-F]{66} [0-9A-F]{2}
     * [0-9A-F]{30} [0-9A-F]{38}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-pattern-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-1-1.xml", "list-hexbinary-pattern-NISTXML-SV-IV-list-hexBinary-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-pattern-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-1-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet pattern with value [0-9A-F]{2} [0-9A-F]{2} [0-9A-F]{8} [0-9A-F]{62}
     * [0-9A-F]{40} [0-9A-F]{34} [0-9A-F]{72} [0-9A-F]{10} [0-9A-F]{34} [0-9A-F]{12}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-pattern-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-2-1.xml", "list-hexbinary-pattern-1-NISTXML-SV-IV-list-hexBinary-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-pattern-2.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-2-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet pattern with value [0-9A-F]{42} [0-9A-F]{32} [0-9A-F]{2} [0-9A-F]{34}
     * [0-9A-F]{68}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-pattern-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-3-1.xml", "list-hexbinary-pattern-2-NISTXML-SV-IV-list-hexBinary-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-pattern-3.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-3-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet pattern with value [0-9A-F]{58} [0-9A-F]{62} [0-9A-F]{50} [0-9A-F]{42}
     * [0-9A-F]{18} [0-9A-F]{64} [0-9A-F]{54} [0-9A-F]{20} [0-9A-F]{32} [0-9A-F]{12}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-pattern-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-4-1.xml", "list-hexbinary-pattern-3-NISTXML-SV-IV-list-hexBinary-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-pattern-4.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-4-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet pattern with value [0-9A-F]{30} [0-9A-F]{2} [0-9A-F]{18} [0-9A-F]{32}
     * [0-9A-F]{52} [0-9A-F]{30} [0-9A-F]{30}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-pattern-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-5-1.xml", "list-hexbinary-pattern-4-NISTXML-SV-IV-list-hexBinary-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-pattern-5.xsd",
                "NISTXML-SV-IV-list-hexBinary-pattern-5-1.xml");
    }

    /**
     * Type list/hexBinary is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-hexBinary-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-hexBinary-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_hexBinary_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-hexBinary-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-whiteSpace-1-1.xml", "list-hexbinary-whitespace-NISTXML-SV-IV-list-hexBinary-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_hexBinary_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-hexBinary-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-hexBinary-whiteSpace-1-1.xml");
    }
}
