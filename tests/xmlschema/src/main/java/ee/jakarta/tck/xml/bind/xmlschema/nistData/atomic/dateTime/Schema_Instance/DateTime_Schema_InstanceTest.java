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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.dateTime.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/dateTime/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#dateTime">dateTime</a>
 */
public class DateTime_Schema_InstanceTest extends MultiSchemaTestSupport {

    public DateTime_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.datetime.schema_instance");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-1-1.xml", "atomic-datetime-enumeration-NISTXML-SV-IV-atomic-dateTime-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-2-1.xml", "atomic-datetime-enumeration-1-NISTXML-SV-IV-atomic-dateTime-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-3-1.xml", "atomic-datetime-enumeration-2-NISTXML-SV-IV-atomic-dateTime-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-4-1.xml", "atomic-datetime-enumeration-3-NISTXML-SV-IV-atomic-dateTime-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-5-1.xml", "atomic-datetime-enumeration-4-NISTXML-SV-IV-atomic-dateTime-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-enumeration-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-enumeration-1.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-enumeration-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-enumeration-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-enumeration-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-enumeration-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 1970-01-01T00:00:01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-1-1.xml", "atomic-datetime-maxexclusive-NISTXML-SV-IV-atomic-dateTime-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 1980-05-22T13:12:09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-2-1.xml", "atomic-datetime-maxexclusive-1-NISTXML-SV-IV-atomic-dateTime-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 1996-08-13T00:44:39.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-3-1.xml", "atomic-datetime-maxexclusive-2-NISTXML-SV-IV-atomic-dateTime-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 2018-06-17T15:34:43.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-4-1.xml", "atomic-datetime-maxexclusive-3-NISTXML-SV-IV-atomic-dateTime-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 2030-12-31T23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-5-1.xml", "atomic-datetime-maxexclusive-4-NISTXML-SV-IV-atomic-dateTime-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 1970-01-01T00:00:01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 2005-05-16T14:28:30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 1999-05-23T06:56:49.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 2025-12-09T05:41:30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxExclusive with value 2030-12-31T23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1970-01-01T00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-1-1.xml", "atomic-datetime-maxinclusive-NISTXML-SV-IV-atomic-dateTime-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1982-05-22T18:01:37.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-2-1.xml", "atomic-datetime-maxinclusive-1-NISTXML-SV-IV-atomic-dateTime-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 2003-03-09T02:00:23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-3-1.xml", "atomic-datetime-maxinclusive-2-NISTXML-SV-IV-atomic-dateTime-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1972-09-29T19:51:19.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-4-1.xml", "atomic-datetime-maxinclusive-3-NISTXML-SV-IV-atomic-dateTime-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 2030-12-31T23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-5-1.xml", "atomic-datetime-maxinclusive-4-NISTXML-SV-IV-atomic-dateTime-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1970-01-01T00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1994-02-25T03:11:05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 1979-10-05T09:19:23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 2010-06-21T08:46:41.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet maxInclusive with value 2014-02-07T21:55:18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1970-01-01T00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-1-1.xml", "atomic-datetime-minexclusive-NISTXML-SV-IV-atomic-dateTime-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1974-04-26T23:23:51.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-2-1.xml", "atomic-datetime-minexclusive-1-NISTXML-SV-IV-atomic-dateTime-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1981-06-08T06:29:37.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-3-1.xml", "atomic-datetime-minexclusive-2-NISTXML-SV-IV-atomic-dateTime-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 2001-09-04T00:13:18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-4-1.xml", "atomic-datetime-minexclusive-3-NISTXML-SV-IV-atomic-dateTime-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 2030-12-31T23:59:58.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-5-1.xml", "atomic-datetime-minexclusive-4-NISTXML-SV-IV-atomic-dateTime-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1970-01-01T00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minExclusive-1.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1972-03-14T12:38:28.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minExclusive-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 1985-09-09T17:03:02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minExclusive-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 2010-03-03T22:44:36.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minExclusive-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minExclusive with value 2030-12-31T23:59:58.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minExclusive-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 1970-01-01T00:00:00.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-1-1.xml", "atomic-datetime-mininclusive-NISTXML-SV-IV-atomic-dateTime-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 1972-10-10T11:07:03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-2-1.xml", "atomic-datetime-mininclusive-1-NISTXML-SV-IV-atomic-dateTime-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 1978-11-30T10:14:33.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-3-1.xml", "atomic-datetime-mininclusive-2-NISTXML-SV-IV-atomic-dateTime-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2006-07-21T01:32:21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-4-1.xml", "atomic-datetime-mininclusive-3-NISTXML-SV-IV-atomic-dateTime-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2030-12-31T23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-5-1.xml", "atomic-datetime-mininclusive-4-NISTXML-SV-IV-atomic-dateTime-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 1995-07-23T18:55:18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minInclusive-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2020-05-11T02:01:37.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minInclusive-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2007-02-14T09:11:44.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minInclusive-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2003-12-13T22:56:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minInclusive-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet minInclusive with value 2030-12-31T23:59:59.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-minInclusive-6.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value 19\d\d-0\d-\d8T\d8:\d5:5\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-1-1.xml", "atomic-datetime-pattern-NISTXML-SV-IV-atomic-dateTime-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-1-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d55-0\d-\d8T\d6:1\d:0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-2-1.xml", "atomic-datetime-pattern-1-NISTXML-SV-IV-atomic-dateTime-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-2-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value 19\d\d-0\d-0\dT\d5:1\d:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-3-1.xml", "atomic-datetime-pattern-2-NISTXML-SV-IV-atomic-dateTime-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-3-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d89-\d2-\d0T1\d:2\d:1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-4-1.xml", "atomic-datetime-pattern-3-NISTXML-SV-IV-atomic-dateTime-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-4-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d77-0\d-0\dT1\d:\d5:\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-5-1.xml", "atomic-datetime-pattern-4-NISTXML-SV-IV-atomic-dateTime-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-dateTime-pattern-5-1.xml");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d69-\d9-\d9T\d8:\d1:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-pattern-1.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d94-\d9-\d7T1\d:0\d:0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-pattern-2.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value 20\d\d-\d8-\d5T\d1:\d1:0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-pattern-3.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d58-\d2-2\dT0\d:1\d:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-pattern-4.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet pattern with value \d\d59-\d3-\d4T1\d:\d9:3\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-dateTime-pattern-5.xsd");
    }

    /**
     * Type atomic/dateTime is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-dateTime-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-dateTime-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_dateTime_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-dateTime-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-whiteSpace-1-1.xml", "atomic-datetime-whitespace-NISTXML-SV-IV-atomic-dateTime-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_dateTime_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-dateTime-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-dateTime-whiteSpace-1-1.xml");
    }
}
