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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.unsignedLong.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/unsignedLong/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#unsignedLong">unsignedLong</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedlong.schema_instance");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-1-1.xml", "atomic-unsignedlong-enumeration-NISTXML-SV-IV-atomic-unsignedLong-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-1-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-2-1.xml", "atomic-unsignedlong-enumeration-1-NISTXML-SV-IV-atomic-unsignedLong-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-2-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-3-1.xml", "atomic-unsignedlong-enumeration-2-NISTXML-SV-IV-atomic-unsignedLong-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-3-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-4-1.xml", "atomic-unsignedlong-enumeration-3-NISTXML-SV-IV-atomic-unsignedLong-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-4-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-5-1.xml", "atomic-unsignedlong-enumeration-4-NISTXML-SV-IV-atomic-unsignedLong-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-enumeration-5-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-enumeration-1.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-enumeration-2.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-enumeration-3.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-enumeration-4.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-enumeration-5.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-fractionDigits-1-1.xml", "atomic-unsignedlong-fractiondigits-NISTXML-SV-IV-atomic-unsignedLong-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-1-1.xml", "atomic-unsignedlong-maxexclusive-NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 621144438259934594.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-2-1.xml", "atomic-unsignedlong-maxexclusive-1-NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 114762413382550444.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-3-1.xml", "atomic-unsignedlong-maxexclusive-2-NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 146493734340271798.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-4-1.xml", "atomic-unsignedlong-maxexclusive-3-NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-5-1.xml", "atomic-unsignedlong-maxexclusive-4-NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 237922228245894263.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 94265169216393830.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 438210007279301816.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxExclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-1-1.xml", "atomic-unsignedlong-maxinclusive-NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 183206970010490244.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-2-1.xml", "atomic-unsignedlong-maxinclusive-1-NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 126060676543225391.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-3-1.xml", "atomic-unsignedlong-maxinclusive-2-NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 501388613203794019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-4-1.xml", "atomic-unsignedlong-maxinclusive-3-NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-5-1.xml", "atomic-unsignedlong-maxinclusive-4-NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 658823762719767058.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 716865919719541721.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 456868453150915620.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet maxInclusive with value 988150031519812287.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedLong-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-1-1.xml", "atomic-unsignedlong-minexclusive-NISTXML-SV-IV-atomic-unsignedLong-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet minExclusive with value 853655586043630230.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-2-1.xml", "atomic-unsignedlong-minexclusive-1-NISTXML-SV-IV-atomic-unsignedLong-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet minExclusive with value 278671410676320174.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-3-1.xml", "atomic-unsignedlong-minexclusive-2-NISTXML-SV-IV-atomic-unsignedLong-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedLong is restricted by facet minExclusive with value 595843373185442780.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedLong-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedLong_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-4-1.xml", "atomic-unsignedlong-minexclusive-3-NISTXML-SV-IV-atomic-unsignedLong-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedLong_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedLong-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedLong-minExclusive-4-1.xml");
    }
}
