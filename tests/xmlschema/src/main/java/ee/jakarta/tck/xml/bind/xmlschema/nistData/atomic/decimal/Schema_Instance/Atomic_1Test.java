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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.decimal.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/decimal/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#decimal">decimal</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.decimal.schema_instance");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-1-1.xml", "atomic-decimal-enumeration-NISTXML-SV-IV-atomic-decimal-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-2-1.xml", "atomic-decimal-enumeration-1-NISTXML-SV-IV-atomic-decimal-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-3-1.xml", "atomic-decimal-enumeration-2-NISTXML-SV-IV-atomic-decimal-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-4-1.xml", "atomic-decimal-enumeration-3-NISTXML-SV-IV-atomic-decimal-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-5-1.xml", "atomic-decimal-enumeration-4-NISTXML-SV-IV-atomic-decimal-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-enumeration-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-enumeration-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-enumeration-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-enumeration-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-enumeration-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-enumeration-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-1-1.xml", "atomic-decimal-fractiondigits-NISTXML-SV-IV-atomic-decimal-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-fractionDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-fractionDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-fractionDigits-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-2-1.xml", "atomic-decimal-fractiondigits-1-NISTXML-SV-IV-atomic-decimal-fractionDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_fractionDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-fractionDigits-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-fractionDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-fractionDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-fractionDigits-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-3-1.xml", "atomic-decimal-fractiondigits-2-NISTXML-SV-IV-atomic-decimal-fractionDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_fractionDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-fractionDigits-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-fractionDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-fractionDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-fractionDigits-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-4-1.xml", "atomic-decimal-fractiondigits-3-NISTXML-SV-IV-atomic-decimal-fractionDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_fractionDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-fractionDigits-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-fractionDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-fractionDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-fractionDigits-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-5-1.xml", "atomic-decimal-fractiondigits-4-NISTXML-SV-IV-atomic-decimal-fractionDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_fractionDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-fractionDigits-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-fractionDigits-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-fractionDigits-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-fractionDigits-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-fractionDigits-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-fractionDigits-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet fractionDigits with value 12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_fractionDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-fractionDigits-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-1-1.xml", "atomic-decimal-maxexclusive-NISTXML-SV-IV-atomic-decimal-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value 78119693427168402.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-2-1.xml", "atomic-decimal-maxexclusive-1-NISTXML-SV-IV-atomic-decimal-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value 171942968603657986.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-3-1.xml", "atomic-decimal-maxexclusive-2-NISTXML-SV-IV-atomic-decimal-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -214771926190724381.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-4-1.xml", "atomic-decimal-maxexclusive-3-NISTXML-SV-IV-atomic-decimal-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-5-1.xml", "atomic-decimal-maxexclusive-4-NISTXML-SV-IV-atomic-decimal-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -407946586294197554.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -663400175032719417.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value -491326681056714730.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-1-1.xml", "atomic-decimal-maxinclusive-NISTXML-SV-IV-atomic-decimal-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value 625897845365533055.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-2-1.xml", "atomic-decimal-maxinclusive-1-NISTXML-SV-IV-atomic-decimal-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -888403528420030673.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-3-1.xml", "atomic-decimal-maxinclusive-2-NISTXML-SV-IV-atomic-decimal-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -95776055693671313.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-4-1.xml", "atomic-decimal-maxinclusive-3-NISTXML-SV-IV-atomic-decimal-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-5-1.xml", "atomic-decimal-maxinclusive-4-NISTXML-SV-IV-atomic-decimal-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value 334974685437745555.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -873150926158042127.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value -276828978495828214.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet maxInclusive with value 187840545667389724.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-1-1.xml", "atomic-decimal-minexclusive-NISTXML-SV-IV-atomic-decimal-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-1-1.xml");
    }
}
