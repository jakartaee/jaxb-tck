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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.list.boolean_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/list/boolean/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#list-datatypes">list-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#boolean">boolean</a>
 */
public class Boolean__Schema_InstanceTest extends MultiSchemaTestSupport {

    public Boolean__Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.list.boolean_.schema_instance");
    }

    /**
     * Type list/boolean is restricted by facet length with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_length() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-length-1-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-length-1.xsd",
                "NISTXML-SV-IV-list-boolean-length-1-1.xml", "list-boolean-length-NISTXML-SV-IV-list-boolean-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-length-1.xsd", "NISTXML-SV-IV-list-boolean-length-1-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet length with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_1() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-length-2-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-length-2.xsd",
                "NISTXML-SV-IV-list-boolean-length-2-1.xml", "list-boolean-length-1-NISTXML-SV-IV-list-boolean-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-length-2.xsd", "NISTXML-SV-IV-list-boolean-length-2-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet length with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_2() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-length-3-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-length-3.xsd",
                "NISTXML-SV-IV-list-boolean-length-3-1.xml", "list-boolean-length-2-NISTXML-SV-IV-list-boolean-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-length-3.xsd", "NISTXML-SV-IV-list-boolean-length-3-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet length with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_3() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-length-4-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-length-4.xsd",
                "NISTXML-SV-IV-list-boolean-length-4-1.xml", "list-boolean-length-3-NISTXML-SV-IV-list-boolean-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-length-4.xsd", "NISTXML-SV-IV-list-boolean-length-4-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet length with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_4() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-length-5-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-length-5.xsd",
                "NISTXML-SV-IV-list-boolean-length-5-1.xml", "list-boolean-length-4-NISTXML-SV-IV-list-boolean-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-length-5.xsd", "NISTXML-SV-IV-list-boolean-length-5-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet maxLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-maxLength-1.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-1-1.xml", "list-boolean-maxlength-NISTXML-SV-IV-list-boolean-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-maxLength-1.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-1-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet maxLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-maxLength-2.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-2-1.xml", "list-boolean-maxlength-1-NISTXML-SV-IV-list-boolean-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-maxLength-2.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-2-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet maxLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-maxLength-3.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-3-1.xml", "list-boolean-maxlength-2-NISTXML-SV-IV-list-boolean-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-maxLength-3.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-3-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet maxLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-maxLength-4.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-4-1.xml", "list-boolean-maxlength-3-NISTXML-SV-IV-list-boolean-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-maxLength-4.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-4-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet maxLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-maxLength-5.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-5-1.xml", "list-boolean-maxlength-4-NISTXML-SV-IV-list-boolean-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-maxLength-5.xsd",
                "NISTXML-SV-IV-list-boolean-maxLength-5-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet minLength with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-minLength-1.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-1-1.xml", "list-boolean-minlength-NISTXML-SV-IV-list-boolean-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-minLength-1.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-1-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet minLength with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-minLength-2.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-2-1.xml", "list-boolean-minlength-1-NISTXML-SV-IV-list-boolean-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-minLength-2.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-2-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet minLength with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-minLength-3.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-3-1.xml", "list-boolean-minlength-2-NISTXML-SV-IV-list-boolean-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-minLength-3.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-3-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet minLength with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-minLength-4.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-4-1.xml", "list-boolean-minlength-3-NISTXML-SV-IV-list-boolean-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-minLength-4.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-4-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet minLength with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-minLength-5.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-5-1.xml", "list-boolean-minlength-4-NISTXML-SV-IV-list-boolean-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-minLength-5.xsd",
                "NISTXML-SV-IV-list-boolean-minLength-5-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet pattern with value true [0]{1} [0]{1} false [1]{1} false.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-pattern-1.xsd",
                "NISTXML-SV-IV-list-boolean-pattern-1-1.xml", "list-boolean-pattern-NISTXML-SV-IV-list-boolean-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-pattern-1.xsd", "NISTXML-SV-IV-list-boolean-pattern-1-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet pattern with value [1]{1} true [1]{1} false [1]{1} false.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-pattern-2.xsd",
                "NISTXML-SV-IV-list-boolean-pattern-2-1.xml", "list-boolean-pattern-1-NISTXML-SV-IV-list-boolean-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-pattern-2.xsd", "NISTXML-SV-IV-list-boolean-pattern-2-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet pattern with value [1]{1} false [1]{1} true [1]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-pattern-3.xsd",
                "NISTXML-SV-IV-list-boolean-pattern-3-1.xml", "list-boolean-pattern-2-NISTXML-SV-IV-list-boolean-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-pattern-3.xsd", "NISTXML-SV-IV-list-boolean-pattern-3-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet pattern with value [1]{1} false [0]{1} true true [0]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-pattern-4.xsd",
                "NISTXML-SV-IV-list-boolean-pattern-4-1.xml", "list-boolean-pattern-3-NISTXML-SV-IV-list-boolean-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-pattern-4.xsd", "NISTXML-SV-IV-list-boolean-pattern-4-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet pattern with value [1]{1} [1]{1} false [1]{1} false [1]{1} false false
     * [0]{1} [1]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-pattern-5.xsd",
                "NISTXML-SV-IV-list-boolean-pattern-5-1.xml", "list-boolean-pattern-4-NISTXML-SV-IV-list-boolean-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-pattern-5.xsd", "NISTXML-SV-IV-list-boolean-pattern-5-1.xml");
    }

    /**
     * Type list/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void list_boolean_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-list-boolean-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-list-boolean-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void list_boolean_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-list-boolean-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-boolean-whiteSpace-1-1.xml", "list-boolean-whitespace-NISTXML-SV-IV-list-boolean-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void list_boolean_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-list-boolean-whiteSpace-1.xsd",
                "NISTXML-SV-IV-list-boolean-whiteSpace-1-1.xml");
    }
}
