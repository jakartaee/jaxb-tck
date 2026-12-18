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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.int_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/int/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#int">int</a>
 */
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.int_.schema_instance");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-1-1.xml", "atomic-int-enumeration-NISTXML-SV-IV-atomic-int-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-1-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-2-1.xml", "atomic-int-enumeration-1-NISTXML-SV-IV-atomic-int-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-2-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-3-1.xml", "atomic-int-enumeration-2-NISTXML-SV-IV-atomic-int-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-3-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-4-1.xml", "atomic-int-enumeration-3-NISTXML-SV-IV-atomic-int-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-4-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-5-1.xml", "atomic-int-enumeration-4-NISTXML-SV-IV-atomic-int-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-int-enumeration-5-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-int-enumeration-1.xsd");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-int-enumeration-2.xsd");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-int-enumeration-3.xsd");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-int-enumeration-4.xsd");
    }

    /**
     * Type atomic/int is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-int-enumeration-5.xsd");
    }

    /**
     * Type atomic/int is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-int-fractionDigits-1-1.xml", "atomic-int-fractiondigits-NISTXML-SV-IV-atomic-int-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-int-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -2147483647.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-1-1.xml", "atomic-int-maxexclusive-NISTXML-SV-IV-atomic-int-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -1810120723.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-2-1.xml", "atomic-int-maxexclusive-1-NISTXML-SV-IV-atomic-int-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value 1403226675.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-3-1.xml", "atomic-int-maxexclusive-2-NISTXML-SV-IV-atomic-int-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -1338447688.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-4-1.xml", "atomic-int-maxexclusive-3-NISTXML-SV-IV-atomic-int-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value 2147483647.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-5-1.xml", "atomic-int-maxexclusive-4-NISTXML-SV-IV-atomic-int-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-int-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -2147483647.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -1862034354.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value -1564577088.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value 1028669252.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxExclusive with value 2147483647.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value -2147483648.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-1-1.xml", "atomic-int-maxinclusive-NISTXML-SV-IV-atomic-int-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value -1910754291.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-2-1.xml", "atomic-int-maxinclusive-1-NISTXML-SV-IV-atomic-int-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value 1033309964.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-3-1.xml", "atomic-int-maxinclusive-2-NISTXML-SV-IV-atomic-int-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value 348085051.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-4-1.xml", "atomic-int-maxinclusive-3-NISTXML-SV-IV-atomic-int-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value 2147483647.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-5-1.xml", "atomic-int-maxinclusive-4-NISTXML-SV-IV-atomic-int-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-int-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value -2147483648.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value 107981828.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value -1631590701.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value -396617149.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/int is restricted by facet maxInclusive with value 1617521685.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-int-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/int is restricted by facet minExclusive with value -2147483648.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-1-1.xml", "atomic-int-minexclusive-NISTXML-SV-IV-atomic-int-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet minExclusive with value -1627498592.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-2-1.xml", "atomic-int-minexclusive-1-NISTXML-SV-IV-atomic-int-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet minExclusive with value 410341384.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-3-1.xml", "atomic-int-minexclusive-2-NISTXML-SV-IV-atomic-int-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/int is restricted by facet minExclusive with value 272279129.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-int-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-int-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_int_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-int-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-4-1.xml", "atomic-int-minexclusive-3-NISTXML-SV-IV-atomic-int-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_int_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-int-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-int-minExclusive-4-1.xml");
    }
}
