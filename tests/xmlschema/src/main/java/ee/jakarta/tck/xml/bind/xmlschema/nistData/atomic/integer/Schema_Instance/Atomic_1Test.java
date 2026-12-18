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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.integer.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/integer/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#integer">integer</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.integer.schema_instance");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-1-1.xml", "atomic-integer-enumeration-NISTXML-SV-IV-atomic-integer-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-1-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-2-1.xml", "atomic-integer-enumeration-1-NISTXML-SV-IV-atomic-integer-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-2-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-3-1.xml", "atomic-integer-enumeration-2-NISTXML-SV-IV-atomic-integer-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-3-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-4-1.xml", "atomic-integer-enumeration-3-NISTXML-SV-IV-atomic-integer-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-4-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-5-1.xml", "atomic-integer-enumeration-4-NISTXML-SV-IV-atomic-integer-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-integer-enumeration-5-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-enumeration-1.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-enumeration-2.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-enumeration-3.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-enumeration-4.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-enumeration-5.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-integer-fractionDigits-1-1.xml", "atomic-integer-fractiondigits-NISTXML-SV-IV-atomic-integer-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-integer-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-1-1.xml", "atomic-integer-maxexclusive-NISTXML-SV-IV-atomic-integer-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -863230876206589446.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-2-1.xml", "atomic-integer-maxexclusive-1-NISTXML-SV-IV-atomic-integer-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value 549869808681548999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-3-1.xml", "atomic-integer-maxexclusive-2-NISTXML-SV-IV-atomic-integer-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -839533034801862807.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-4-1.xml", "atomic-integer-maxexclusive-3-NISTXML-SV-IV-atomic-integer-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-5-1.xml", "atomic-integer-maxexclusive-4-NISTXML-SV-IV-atomic-integer-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-integer-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -740625800233241758.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -587018553452636869.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value -343370478631694008.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-1-1.xml", "atomic-integer-maxinclusive-NISTXML-SV-IV-atomic-integer-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 828008406281169228.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-2-1.xml", "atomic-integer-maxinclusive-1-NISTXML-SV-IV-atomic-integer-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 705179181121327491.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-3-1.xml", "atomic-integer-maxinclusive-2-NISTXML-SV-IV-atomic-integer-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value -2761698266856349.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-4-1.xml", "atomic-integer-maxinclusive-3-NISTXML-SV-IV-atomic-integer-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-5-1.xml", "atomic-integer-maxinclusive-4-NISTXML-SV-IV-atomic-integer-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-integer-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 579644983036442961.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 879158057178991646.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 514914181641328960.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet maxInclusive with value 987717400733315819.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-integer-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/integer is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-1-1.xml", "atomic-integer-minexclusive-NISTXML-SV-IV-atomic-integer-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet minExclusive with value 511594901568435787.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-2-1.xml", "atomic-integer-minexclusive-1-NISTXML-SV-IV-atomic-integer-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet minExclusive with value 389578809107570477.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-3-1.xml", "atomic-integer-minexclusive-2-NISTXML-SV-IV-atomic-integer-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/integer is restricted by facet minExclusive with value 470740450062970382.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-integer-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-integer-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_integer_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-integer-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-4-1.xml", "atomic-integer-minexclusive-3-NISTXML-SV-IV-atomic-integer-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_integer_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-integer-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-integer-minExclusive-4-1.xml");
    }
}
