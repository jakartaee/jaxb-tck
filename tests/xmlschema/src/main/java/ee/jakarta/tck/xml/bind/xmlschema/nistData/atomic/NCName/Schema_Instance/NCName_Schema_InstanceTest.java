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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.NCName.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/NCName/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#NCName">NCName</a>
 */
public class NCName_Schema_InstanceTest extends MultiSchemaTestSupport {

    public NCName_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.ncname.schema_instance");
    }

    /**
     * Type atomic/NCName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_NCName_enumeration() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-NCName-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-1-1.xml", "atomic-ncname-enumeration-NISTXML-SV-IV-atomic-NCName-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-1-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_NCName_enumeration_1() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-NCName-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-2-1.xml", "atomic-ncname-enumeration-1-NISTXML-SV-IV-atomic-NCName-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-2-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_NCName_enumeration_2() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-NCName-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-3-1.xml", "atomic-ncname-enumeration-2-NISTXML-SV-IV-atomic-NCName-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-3-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_NCName_enumeration_3() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-NCName-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-4-1.xml", "atomic-ncname-enumeration-3-NISTXML-SV-IV-atomic-NCName-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-4-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_NCName_enumeration_4() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-NCName-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-5-1.xml", "atomic-ncname-enumeration-4-NISTXML-SV-IV-atomic-NCName-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-enumeration-5-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-length-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-length-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-length-1-1.xml", "atomic-ncname-length-NISTXML-SV-IV-atomic-NCName-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-length-1.xsd", "NISTXML-SV-IV-atomic-NCName-length-1-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 61.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-length-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-length-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-length-2-1.xml", "atomic-ncname-length-1-NISTXML-SV-IV-atomic-NCName-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-length-2.xsd", "NISTXML-SV-IV-atomic-NCName-length-2-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 53.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-length-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-length-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-length-3-1.xml", "atomic-ncname-length-2-NISTXML-SV-IV-atomic-NCName-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-length-3.xsd", "NISTXML-SV-IV-atomic-NCName-length-3-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 61.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-length-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-length-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-length-4-1.xml", "atomic-ncname-length-3-NISTXML-SV-IV-atomic-NCName-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-length-4.xsd", "NISTXML-SV-IV-atomic-NCName-length-4-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-length-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-length-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-length-5-1.xml", "atomic-ncname-length-4-NISTXML-SV-IV-atomic-NCName-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-length-5.xsd", "NISTXML-SV-IV-atomic-NCName-length-5-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_5() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-length-1.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 48.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_6() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-length-2.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_7() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-length-3.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 52.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_8() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-length-4.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet length with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_length_9() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-length-5.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-1-1.xml", "atomic-ncname-maxlength-NISTXML-SV-IV-atomic-NCName-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-1-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 48.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-2-1.xml", "atomic-ncname-maxlength-1-NISTXML-SV-IV-atomic-NCName-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-2-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-3-1.xml", "atomic-ncname-maxlength-2-NISTXML-SV-IV-atomic-NCName-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-3-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 37.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-4-1.xml", "atomic-ncname-maxlength-3-NISTXML-SV-IV-atomic-NCName-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-4-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-5-1.xml", "atomic-ncname-maxlength-4-NISTXML-SV-IV-atomic-NCName-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-maxLength-5-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-maxLength-1.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 24.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-maxLength-2.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 56.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-maxLength-3.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 20.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-maxLength-4.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet maxLength with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-maxLength-5.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-1-1.xml", "atomic-ncname-minlength-NISTXML-SV-IV-atomic-NCName-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-1-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 47.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-2-1.xml", "atomic-ncname-minlength-1-NISTXML-SV-IV-atomic-NCName-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-2-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 32.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-3-1.xml", "atomic-ncname-minlength-2-NISTXML-SV-IV-atomic-NCName-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-3-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 60.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-4-1.xml", "atomic-ncname-minlength-3-NISTXML-SV-IV-atomic-NCName-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-4-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-5-1.xml", "atomic-ncname-minlength-4-NISTXML-SV-IV-atomic-NCName-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-minLength-5-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-minLength-2.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 35.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-minLength-3.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 58.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-minLength-4.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 53.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-minLength-5.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet minLength with value 64.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_minLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-NCName-minLength-6.xsd");
    }

    /**
     * Type atomic/NCName is restricted by facet pattern with value [\i-[:]][\c-[:]]{16}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-pattern-1-1.xml", "atomic-ncname-pattern-NISTXML-SV-IV-atomic-NCName-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-pattern-1.xsd", "NISTXML-SV-IV-atomic-NCName-pattern-1-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet pattern with value [\i-[:]][\c-[:]]{40}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-NCName-pattern-2-1.xml", "atomic-ncname-pattern-1-NISTXML-SV-IV-atomic-NCName-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-pattern-2.xsd", "NISTXML-SV-IV-atomic-NCName-pattern-2-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet pattern with value [\i-[:]][\c-[:]]{27}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-NCName-pattern-3-1.xml", "atomic-ncname-pattern-2-NISTXML-SV-IV-atomic-NCName-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-pattern-3.xsd", "NISTXML-SV-IV-atomic-NCName-pattern-3-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet pattern with value [\i-[:]][\c-[:]]{12}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-NCName-pattern-4-1.xml", "atomic-ncname-pattern-3-NISTXML-SV-IV-atomic-NCName-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-pattern-4.xsd", "NISTXML-SV-IV-atomic-NCName-pattern-4-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet pattern with value [\i-[:]][\c-[:]]{63}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-NCName-pattern-5-1.xml", "atomic-ncname-pattern-4-NISTXML-SV-IV-atomic-NCName-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-pattern-5.xsd", "NISTXML-SV-IV-atomic-NCName-pattern-5-1.xml");
    }

    /**
     * Type atomic/NCName is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-NCName-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-NCName-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_NCName_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-NCName-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-whiteSpace-1-1.xml", "atomic-ncname-whitespace-NISTXML-SV-IV-atomic-NCName-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_NCName_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-NCName-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-NCName-whiteSpace-1-1.xml");
    }
}
