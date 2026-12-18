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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.unsignedByte.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/unsignedByte/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#unsignedByte">unsignedByte</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedbyte.schema_instance");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-1-1.xml", "atomic-unsignedbyte-enumeration-NISTXML-SV-IV-atomic-unsignedByte-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-2-1.xml", "atomic-unsignedbyte-enumeration-1-NISTXML-SV-IV-atomic-unsignedByte-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-3-1.xml", "atomic-unsignedbyte-enumeration-2-NISTXML-SV-IV-atomic-unsignedByte-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-4-1.xml", "atomic-unsignedbyte-enumeration-3-NISTXML-SV-IV-atomic-unsignedByte-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-5-1.xml", "atomic-unsignedbyte-enumeration-4-NISTXML-SV-IV-atomic-unsignedByte-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-enumeration-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-enumeration-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-enumeration-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-enumeration-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-enumeration-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-enumeration-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-fractionDigits-1-1.xml", "atomic-unsignedbyte-fractiondigits-NISTXML-SV-IV-atomic-unsignedByte-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-1-1.xml", "atomic-unsignedbyte-maxexclusive-NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 162.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-2-1.xml", "atomic-unsignedbyte-maxexclusive-1-NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-3-1.xml", "atomic-unsignedbyte-maxexclusive-2-NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-4-1.xml", "atomic-unsignedbyte-maxexclusive-3-NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 255.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-5-1.xml", "atomic-unsignedbyte-maxexclusive-4-NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 122.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 136.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 113.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxExclusive with value 255.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-1-1.xml", "atomic-unsignedbyte-maxinclusive-NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 232.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-2-1.xml", "atomic-unsignedbyte-maxinclusive-1-NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 104.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-3-1.xml", "atomic-unsignedbyte-maxinclusive-2-NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 217.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-4-1.xml", "atomic-unsignedbyte-maxinclusive-3-NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 255.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-5-1.xml", "atomic-unsignedbyte-maxinclusive-4-NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 68.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 195.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 39.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet maxInclusive with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-1-1.xml", "atomic-unsignedbyte-minexclusive-NISTXML-SV-IV-atomic-unsignedByte-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 172.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-2-1.xml", "atomic-unsignedbyte-minexclusive-1-NISTXML-SV-IV-atomic-unsignedByte-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-2-1.xml");
    }
}
