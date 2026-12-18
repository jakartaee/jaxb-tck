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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.time.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/time/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#time">time</a>
 */
public class Time_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Time_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.time.schema_instance");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-1-1.xml", "atomic-time-enumeration-NISTXML-SV-IV-atomic-time-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-2-1.xml", "atomic-time-enumeration-1-NISTXML-SV-IV-atomic-time-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-3-1.xml", "atomic-time-enumeration-2-NISTXML-SV-IV-atomic-time-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-4-1.xml", "atomic-time-enumeration-3-NISTXML-SV-IV-atomic-time-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-5-1.xml", "atomic-time-enumeration-4-NISTXML-SV-IV-atomic-time-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-time-enumeration-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-enumeration-1.xsd");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-enumeration-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-enumeration-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-enumeration-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-enumeration-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 00:00:01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-1-1.xml", "atomic-time-maxexclusive-NISTXML-SV-IV-atomic-time-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 08:19:11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-2-1.xml", "atomic-time-maxexclusive-1-NISTXML-SV-IV-atomic-time-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 23:35:02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-3-1.xml", "atomic-time-maxexclusive-2-NISTXML-SV-IV-atomic-time-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 12:25:37.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-4-1.xml", "atomic-time-maxexclusive-3-NISTXML-SV-IV-atomic-time-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-5-1.xml", "atomic-time-maxexclusive-4-NISTXML-SV-IV-atomic-time-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 00:00:01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 22:37:46.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 08:48:12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 10:24:23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxExclusive with value 23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-1-1.xml", "atomic-time-maxinclusive-NISTXML-SV-IV-atomic-time-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 13:46:08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-2-1.xml", "atomic-time-maxinclusive-1-NISTXML-SV-IV-atomic-time-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 05:07:34.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-3-1.xml", "atomic-time-maxinclusive-2-NISTXML-SV-IV-atomic-time-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 18:06:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-4-1.xml", "atomic-time-maxinclusive-3-NISTXML-SV-IV-atomic-time-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-5-1.xml", "atomic-time-maxinclusive-4-NISTXML-SV-IV-atomic-time-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 18:28:53.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 13:09:12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 13:51:43.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet maxInclusive with value 02:55:06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-1-1.xml", "atomic-time-minexclusive-NISTXML-SV-IV-atomic-time-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 02:57:29.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-2-1.xml", "atomic-time-minexclusive-1-NISTXML-SV-IV-atomic-time-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 13:38:10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-3-1.xml", "atomic-time-minexclusive-2-NISTXML-SV-IV-atomic-time-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 18:16:28.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-4-1.xml", "atomic-time-minexclusive-3-NISTXML-SV-IV-atomic-time-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 23:59:58.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-5-1.xml", "atomic-time-minexclusive-4-NISTXML-SV-IV-atomic-time-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minExclusive-1.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 00:09:21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minExclusive-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 10:11:47.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minExclusive-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 13:55:42.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minExclusive-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minExclusive with value 23:59:58.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minExclusive-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-1-1.xml", "atomic-time-mininclusive-NISTXML-SV-IV-atomic-time-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 21:11:44.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-2-1.xml", "atomic-time-mininclusive-1-NISTXML-SV-IV-atomic-time-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 01:03:08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-3-1.xml", "atomic-time-mininclusive-2-NISTXML-SV-IV-atomic-time-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 19:31:35.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-4-1.xml", "atomic-time-mininclusive-3-NISTXML-SV-IV-atomic-time-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-5-1.xml", "atomic-time-mininclusive-4-NISTXML-SV-IV-atomic-time-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-time-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 02:50:21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minInclusive-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 06:43:33.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minInclusive-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 11:03:36.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minInclusive-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 09:12:46.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minInclusive-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet minInclusive with value 23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-minInclusive-6.xsd");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value \d9:\d2:5\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-time-pattern-1-1.xml", "atomic-time-pattern-NISTXML-SV-IV-atomic-time-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-pattern-1.xsd", "NISTXML-SV-IV-atomic-time-pattern-1-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value \d6:\d9:\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-time-pattern-2-1.xml", "atomic-time-pattern-1-NISTXML-SV-IV-atomic-time-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-pattern-2.xsd", "NISTXML-SV-IV-atomic-time-pattern-2-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value 1\d:3\d:\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-time-pattern-3-1.xml", "atomic-time-pattern-2-NISTXML-SV-IV-atomic-time-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-pattern-3.xsd", "NISTXML-SV-IV-atomic-time-pattern-3-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value \d8:\d4:\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-time-pattern-4-1.xml", "atomic-time-pattern-3-NISTXML-SV-IV-atomic-time-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-pattern-4.xsd", "NISTXML-SV-IV-atomic-time-pattern-4-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value \d0:3\d:2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-time-pattern-5-1.xml", "atomic-time-pattern-4-NISTXML-SV-IV-atomic-time-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-pattern-5.xsd", "NISTXML-SV-IV-atomic-time-pattern-5-1.xml");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value 1\d:2\d:\d4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-time-pattern-1.xsd");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value 1\d:0\d:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-time-pattern-2.xsd");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value 0\d:1\d:\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-time-pattern-3.xsd");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value 0\d:4\d:\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-time-pattern-4.xsd");
    }

    /**
     * Type atomic/time is restricted by facet pattern with value \d0:\d6:\d7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-time-pattern-5.xsd");
    }

    /**
     * Type atomic/time is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_time_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-time-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-time-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_time_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-time-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-time-whiteSpace-1-1.xml", "atomic-time-whitespace-NISTXML-SV-IV-atomic-time-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_time_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-time-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-time-whiteSpace-1-1.xml");
    }
}
