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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.date.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/date/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#date">date</a>
 */
public class Date_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Date_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.date.schema_instance");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-1-1.xml", "atomic-date-enumeration-NISTXML-SV-IV-atomic-date-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-2-1.xml", "atomic-date-enumeration-1-NISTXML-SV-IV-atomic-date-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-3-1.xml", "atomic-date-enumeration-2-NISTXML-SV-IV-atomic-date-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-4-1.xml", "atomic-date-enumeration-3-NISTXML-SV-IV-atomic-date-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-5-1.xml", "atomic-date-enumeration-4-NISTXML-SV-IV-atomic-date-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-date-enumeration-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-enumeration-1.xsd");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-enumeration-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-enumeration-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-enumeration-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-enumeration-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 1970-01-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-1-1.xml", "atomic-date-maxexclusive-NISTXML-SV-IV-atomic-date-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2016-09-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-2-1.xml", "atomic-date-maxexclusive-1-NISTXML-SV-IV-atomic-date-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 1990-01-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-3-1.xml", "atomic-date-maxexclusive-2-NISTXML-SV-IV-atomic-date-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2027-10-13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-4-1.xml", "atomic-date-maxexclusive-3-NISTXML-SV-IV-atomic-date-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2030-12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-5-1.xml", "atomic-date-maxexclusive-4-NISTXML-SV-IV-atomic-date-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 1970-01-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2003-05-06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2011-10-16.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2012-11-19.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxExclusive with value 2030-12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 1970-01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-1-1.xml", "atomic-date-maxinclusive-NISTXML-SV-IV-atomic-date-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 2029-09-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-2-1.xml", "atomic-date-maxinclusive-1-NISTXML-SV-IV-atomic-date-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 2020-12-27.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-3-1.xml", "atomic-date-maxinclusive-2-NISTXML-SV-IV-atomic-date-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 1971-01-23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-4-1.xml", "atomic-date-maxinclusive-3-NISTXML-SV-IV-atomic-date-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 2030-12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-5-1.xml", "atomic-date-maxinclusive-4-NISTXML-SV-IV-atomic-date-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 1970-01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 1995-12-15.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 2020-08-23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 2013-11-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet maxInclusive with value 1985-01-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 1970-01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-1-1.xml", "atomic-date-minexclusive-NISTXML-SV-IV-atomic-date-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2027-03-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-2-1.xml", "atomic-date-minexclusive-1-NISTXML-SV-IV-atomic-date-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2005-11-17.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-3-1.xml", "atomic-date-minexclusive-2-NISTXML-SV-IV-atomic-date-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2025-01-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-4-1.xml", "atomic-date-minexclusive-3-NISTXML-SV-IV-atomic-date-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2030-12-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-5-1.xml", "atomic-date-minexclusive-4-NISTXML-SV-IV-atomic-date-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 1970-01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minExclusive-1.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2026-12-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minExclusive-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2010-09-26.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minExclusive-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2027-08-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minExclusive-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minExclusive with value 2030-12-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minExclusive-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 1970-01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-1-1.xml", "atomic-date-mininclusive-NISTXML-SV-IV-atomic-date-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 1973-09-08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-2-1.xml", "atomic-date-mininclusive-1-NISTXML-SV-IV-atomic-date-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2005-07-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-3-1.xml", "atomic-date-mininclusive-2-NISTXML-SV-IV-atomic-date-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 1979-03-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-4-1.xml", "atomic-date-mininclusive-3-NISTXML-SV-IV-atomic-date-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2030-12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-5-1.xml", "atomic-date-mininclusive-4-NISTXML-SV-IV-atomic-date-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-date-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2010-10-14.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minInclusive-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2022-10-26.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minInclusive-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2004-12-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minInclusive-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2023-07-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minInclusive-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet minInclusive with value 2030-12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-minInclusive-6.xsd");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d58-0\d-\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-date-pattern-1-1.xml", "atomic-date-pattern-NISTXML-SV-IV-atomic-date-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-pattern-1.xsd", "NISTXML-SV-IV-atomic-date-pattern-1-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d10-\d4-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-date-pattern-2-1.xml", "atomic-date-pattern-1-NISTXML-SV-IV-atomic-date-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-pattern-2.xsd", "NISTXML-SV-IV-atomic-date-pattern-2-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d90-\d7-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-date-pattern-3-1.xml", "atomic-date-pattern-2-NISTXML-SV-IV-atomic-date-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-pattern-3.xsd", "NISTXML-SV-IV-atomic-date-pattern-3-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value 17\d\d-\d0-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-date-pattern-4-1.xml", "atomic-date-pattern-3-NISTXML-SV-IV-atomic-date-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-pattern-4.xsd", "NISTXML-SV-IV-atomic-date-pattern-4-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d44-\d2-\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-date-pattern-5-1.xml", "atomic-date-pattern-4-NISTXML-SV-IV-atomic-date-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-pattern-5.xsd", "NISTXML-SV-IV-atomic-date-pattern-5-1.xml");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d54-0\d-\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-date-pattern-1.xsd");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d79-0\d-\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-date-pattern-2.xsd");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d35-0\d-\d7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-date-pattern-3.xsd");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value 19\d\d-\d0-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-date-pattern-4.xsd");
    }

    /**
     * Type atomic/date is restricted by facet pattern with value \d\d32-0\d-\d7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-date-pattern-5.xsd");
    }

    /**
     * Type atomic/date is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_date_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-date-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-date-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_date_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-date-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-date-whiteSpace-1-1.xml", "atomic-date-whitespace-NISTXML-SV-IV-atomic-date-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_date_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-date-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-date-whiteSpace-1-1.xml");
    }
}
