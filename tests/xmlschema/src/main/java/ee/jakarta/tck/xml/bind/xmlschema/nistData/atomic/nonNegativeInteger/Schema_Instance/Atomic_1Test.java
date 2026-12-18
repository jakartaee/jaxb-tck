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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.nonNegativeInteger.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/nonNegativeInteger/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#nonNegativeInteger">nonNegativeInteger</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.nonnegativeinteger.schema_instance");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-1-1.xml", "atomic-nonnegativeinteger-enumeration-NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-2-1.xml", "atomic-nonnegativeinteger-enumeration-1-NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-3-1.xml", "atomic-nonnegativeinteger-enumeration-2-NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-4-1.xml", "atomic-nonnegativeinteger-enumeration-3-NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-5-1.xml", "atomic-nonnegativeinteger-enumeration-4-NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-enumeration-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-enumeration-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-enumeration-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-enumeration-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-enumeration-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-enumeration-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-fractionDigits-1-1.xml", "atomic-nonnegativeinteger-fractiondigits-NISTXML-SV-IV-atomic-nonNegativeInteger-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-1-1.xml", "atomic-nonnegativeinteger-maxexclusive-NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 671945496538646879.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-2-1.xml", "atomic-nonnegativeinteger-maxexclusive-1-NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 278524439385076983.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-3-1.xml", "atomic-nonnegativeinteger-maxexclusive-2-NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 486042717509224675.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-4-1.xml", "atomic-nonnegativeinteger-maxexclusive-3-NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-5-1.xml", "atomic-nonnegativeinteger-maxexclusive-4-NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 342271279747271451.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 588497386592158222.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 939225066502577531.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-1-1.xml", "atomic-nonnegativeinteger-maxinclusive-NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 495229311196364818.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-2-1.xml", "atomic-nonnegativeinteger-maxinclusive-1-NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 154173639038036491.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-3-1.xml", "atomic-nonnegativeinteger-maxinclusive-2-NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 467117575036009479.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-4-1.xml", "atomic-nonnegativeinteger-maxinclusive-3-NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-5-1.xml", "atomic-nonnegativeinteger-maxinclusive-4-NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 297689380360350197.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 303742718992286664.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 378879032113847990.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet maxInclusive with value 5840324392176410.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-1-1.xml", "atomic-nonnegativeinteger-minexclusive-NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 279497457259986536.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-2-1.xml", "atomic-nonnegativeinteger-minexclusive-1-NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 12032691129748584.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-3-1.xml", "atomic-nonnegativeinteger-minexclusive-2-NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 656186311861347125.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-4-1.xml", "atomic-nonnegativeinteger-minexclusive-3-NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-4-1.xml");
    }
}
