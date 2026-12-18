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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.unsignedShort.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/unsignedShort/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#unsignedShort">unsignedShort</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedshort.schema_instance");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-1-1.xml", "atomic-unsignedshort-enumeration-NISTXML-SV-IV-atomic-unsignedShort-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-1-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-2-1.xml", "atomic-unsignedshort-enumeration-1-NISTXML-SV-IV-atomic-unsignedShort-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-2-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-3-1.xml", "atomic-unsignedshort-enumeration-2-NISTXML-SV-IV-atomic-unsignedShort-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-3-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-4-1.xml", "atomic-unsignedshort-enumeration-3-NISTXML-SV-IV-atomic-unsignedShort-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-4-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-5-1.xml", "atomic-unsignedshort-enumeration-4-NISTXML-SV-IV-atomic-unsignedShort-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-enumeration-5-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-enumeration-1.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-enumeration-2.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-enumeration-3.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-enumeration-4.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-enumeration-5.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-fractionDigits-1-1.xml", "atomic-unsignedshort-fractiondigits-NISTXML-SV-IV-atomic-unsignedShort-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-1-1.xml", "atomic-unsignedshort-maxexclusive-NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 8410.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-2-1.xml", "atomic-unsignedshort-maxexclusive-1-NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 64347.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-3-1.xml", "atomic-unsignedshort-maxexclusive-2-NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 43532.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-4-1.xml", "atomic-unsignedshort-maxexclusive-3-NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 65535.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-5-1.xml", "atomic-unsignedshort-maxexclusive-4-NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 51084.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 24084.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 33466.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxExclusive with value 65535.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-1-1.xml", "atomic-unsignedshort-maxinclusive-NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 48200.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-2-1.xml", "atomic-unsignedshort-maxinclusive-1-NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 21008.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-3-1.xml", "atomic-unsignedshort-maxinclusive-2-NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 56477.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-4-1.xml", "atomic-unsignedshort-maxinclusive-3-NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 65535.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-5-1.xml", "atomic-unsignedshort-maxinclusive-4-NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 48934.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 2825.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 65125.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet maxInclusive with value 10406.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedShort-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-1-1.xml", "atomic-unsignedshort-minexclusive-NISTXML-SV-IV-atomic-unsignedShort-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet minExclusive with value 40528.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-2-1.xml", "atomic-unsignedshort-minexclusive-1-NISTXML-SV-IV-atomic-unsignedShort-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet minExclusive with value 42506.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-3-1.xml", "atomic-unsignedshort-minexclusive-2-NISTXML-SV-IV-atomic-unsignedShort-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedShort is restricted by facet minExclusive with value 909.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedShort-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedShort_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-4-1.xml", "atomic-unsignedshort-minexclusive-3-NISTXML-SV-IV-atomic-unsignedShort-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedShort_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedShort-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedShort-minExclusive-4-1.xml");
    }
}
