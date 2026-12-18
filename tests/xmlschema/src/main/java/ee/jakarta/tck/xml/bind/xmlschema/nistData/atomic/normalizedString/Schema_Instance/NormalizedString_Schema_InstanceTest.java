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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.normalizedString.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/normalizedString/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#normalizedString">normalizedString</a>
 */
public class NormalizedString_Schema_InstanceTest extends MultiSchemaTestSupport {

    public NormalizedString_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.normalizedstring.schema_instance");
    }

    /**
     * Type atomic/normalizedString is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_normalizedString_enumeration() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-normalizedString-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-1-1.xml", "atomic-normalizedstring-enumeration-NISTXML-SV-IV-atomic-normalizedString-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_normalizedString_enumeration_1() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-normalizedString-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-2-1.xml", "atomic-normalizedstring-enumeration-1-NISTXML-SV-IV-atomic-normalizedString-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-2-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_normalizedString_enumeration_2() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-normalizedString-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-3-1.xml", "atomic-normalizedstring-enumeration-2-NISTXML-SV-IV-atomic-normalizedString-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-3-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_normalizedString_enumeration_3() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-normalizedString-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-4-1.xml", "atomic-normalizedstring-enumeration-3-NISTXML-SV-IV-atomic-normalizedString-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-4-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void atomic_normalizedString_enumeration_4() throws Exception {
        checkSignature("NISTSchema-SV-IV-atomic-normalizedString-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-5-1.xml", "atomic-normalizedstring-enumeration-4-NISTXML-SV-IV-atomic-normalizedString-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-enumeration-5-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-length-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-length-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-length-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-1-1.xml", "atomic-normalizedstring-length-NISTXML-SV-IV-atomic-normalizedString-length-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_length_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-length-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 625.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-length-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-length-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-length-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-2-1.xml", "atomic-normalizedstring-length-1-NISTXML-SV-IV-atomic-normalizedString-length-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_length_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-length-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-2-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 916.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-length-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-length-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-length-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-3-1.xml", "atomic-normalizedstring-length-2-NISTXML-SV-IV-atomic-normalizedString-length-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_length_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-length-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-3-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 645.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-length-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-length-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-length-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-4-1.xml", "atomic-normalizedstring-length-3-NISTXML-SV-IV-atomic-normalizedString-length-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_length_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-length-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-4-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-length-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-length-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-length-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-5-1.xml", "atomic-normalizedstring-length-4-NISTXML-SV-IV-atomic-normalizedString-length-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_length_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-length-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-length-5-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_5() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-length-1.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 359.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_6() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-length-2.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 213.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_7() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-length-3.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 683.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_8() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-length-4.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet length with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-length">rf-length</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_length_9() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-length-5.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-maxLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-maxLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-1-1.xml", "atomic-normalizedstring-maxlength-NISTXML-SV-IV-atomic-normalizedString-maxLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_maxLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-maxLength-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 861.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-maxLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-maxLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-2-1.xml", "atomic-normalizedstring-maxlength-1-NISTXML-SV-IV-atomic-normalizedString-maxLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_maxLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-maxLength-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-2-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-maxLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-maxLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-3-1.xml", "atomic-normalizedstring-maxlength-2-NISTXML-SV-IV-atomic-normalizedString-maxLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_maxLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-maxLength-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-3-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 266.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-maxLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-maxLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-4-1.xml", "atomic-normalizedstring-maxlength-3-NISTXML-SV-IV-atomic-normalizedString-maxLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_maxLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-maxLength-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-4-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-maxLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-maxLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-5-1.xml", "atomic-normalizedstring-maxlength-4-NISTXML-SV-IV-atomic-normalizedString-maxLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_maxLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-maxLength-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-maxLength-5-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-maxLength-1.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 823.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-maxLength-2.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 841.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-maxLength-3.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 374.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-maxLength-4.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet maxLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxLength">rf-maxLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_maxLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-maxLength-5.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-minLength-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-minLength-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-1-1.xml", "atomic-normalizedstring-minlength-NISTXML-SV-IV-atomic-normalizedString-minLength-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_minLength_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-minLength-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 139.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-minLength-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-minLength-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-2-1.xml", "atomic-normalizedstring-minlength-1-NISTXML-SV-IV-atomic-normalizedString-minLength-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_minLength_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-minLength-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-2-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 628.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-minLength-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-minLength-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-3-1.xml", "atomic-normalizedstring-minlength-2-NISTXML-SV-IV-atomic-normalizedString-minLength-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_minLength_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-minLength-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-3-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 74.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-minLength-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-minLength-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-4-1.xml", "atomic-normalizedstring-minlength-3-NISTXML-SV-IV-atomic-normalizedString-minLength-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_minLength_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-minLength-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-4-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-minLength-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-minLength-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-5-1.xml", "atomic-normalizedstring-minlength-4-NISTXML-SV-IV-atomic-normalizedString-minLength-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_minLength_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-minLength-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-minLength-5-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 261.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_5() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-minLength-2.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 247.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_6() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-minLength-3.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 230.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_7() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-minLength-4.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 452.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_8() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-minLength-5.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet minLength with value 1000.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minLength">rf-minLength</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_minLength_9() {
        assertCompiles("NISTSchema-SV-II-atomic-normalizedString-minLength-6.xsd");
    }

    /**
     * Type atomic/normalizedString is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){1},\s[A-Z]{2}\s18037.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-1-1.xml", "atomic-normalizedstring-pattern-NISTXML-SV-IV-atomic-normalizedString-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){2},\s[A-Z]{2}\s11352.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-2-1.xml", "atomic-normalizedstring-pattern-1-NISTXML-SV-IV-atomic-normalizedString-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-2-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){4}Street\s([A-Z][a-z]{1,20}\s){3},\s[A-Z]{2}\s12317.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-3-1.xml", "atomic-normalizedstring-pattern-2-NISTXML-SV-IV-atomic-normalizedString-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-3-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){1}Street\s([A-Z][a-z]{1,20}\s){1},\s[A-Z]{2}\s17076.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-4-1.xml", "atomic-normalizedstring-pattern-3-NISTXML-SV-IV-atomic-normalizedString-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-4-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet pattern with value
     * \d{1,5}\s([A-Z][a-z]{1,20}\s){1}Street\s([A-Z][a-z]{1,20}\s){3},\s[A-Z]{2}\s19099-1858.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-5-1.xml", "atomic-normalizedstring-pattern-4-NISTXML-SV-IV-atomic-normalizedString-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-pattern-5-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet whiteSpace with value replace.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-whiteSpace-1-1.xml", "atomic-normalizedstring-whitespace-NISTXML-SV-IV-atomic-normalizedString-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-whiteSpace-1-1.xml");
    }

    /**
     * Type atomic/normalizedString is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_whiteSpace_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-normalizedString-whiteSpace-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_normalizedString_whiteSpace_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-whiteSpace-2-1.xml", "atomic-normalizedstring-whitespace-1-NISTXML-SV-IV-atomic-normalizedString-whiteSpace-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_normalizedString_whiteSpace_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-normalizedString-whiteSpace-2.xsd",
                "NISTXML-SV-IV-atomic-normalizedString-whiteSpace-2-1.xml");
    }
}
