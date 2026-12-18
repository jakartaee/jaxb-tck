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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.gYearMonth.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/gYearMonth/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gYearMonth">gYearMonth</a>
 */
public class GYearMonth_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GYearMonth_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.gyearmonth.schema_instance");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-1-1.xml", "atomic-gyearmonth-enumeration-NISTXML-SV-IV-atomic-gYearMonth-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-2-1.xml", "atomic-gyearmonth-enumeration-1-NISTXML-SV-IV-atomic-gYearMonth-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-3-1.xml", "atomic-gyearmonth-enumeration-2-NISTXML-SV-IV-atomic-gYearMonth-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-4-1.xml", "atomic-gyearmonth-enumeration-3-NISTXML-SV-IV-atomic-gYearMonth-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-5-1.xml", "atomic-gyearmonth-enumeration-4-NISTXML-SV-IV-atomic-gYearMonth-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-enumeration-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1970-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-1-1.xml", "atomic-gyearmonth-maxexclusive-NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1983-06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-2-1.xml", "atomic-gyearmonth-maxexclusive-1-NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1971-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-3-1.xml", "atomic-gyearmonth-maxexclusive-2-NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1981-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-4-1.xml", "atomic-gyearmonth-maxexclusive-3-NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 2030-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-5-1.xml", "atomic-gyearmonth-maxexclusive-4-NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1970-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 2014-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1995-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 1979-10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxExclusive with value 2030-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1970-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-1-1.xml", "atomic-gyearmonth-maxinclusive-NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 2010-06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-2-1.xml", "atomic-gyearmonth-maxinclusive-1-NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1986-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-3-1.xml", "atomic-gyearmonth-maxinclusive-2-NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 2014-07.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-4-1.xml", "atomic-gyearmonth-maxinclusive-3-NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 2030-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-5-1.xml", "atomic-gyearmonth-maxinclusive-4-NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1970-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1977-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1983-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 1971-08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet maxInclusive with value 2004-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 1970-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-1-1.xml", "atomic-gyearmonth-minexclusive-NISTXML-SV-IV-atomic-gYearMonth-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2030-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-2-1.xml", "atomic-gyearmonth-minexclusive-1-NISTXML-SV-IV-atomic-gYearMonth-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2029-04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-3-1.xml", "atomic-gyearmonth-minexclusive-2-NISTXML-SV-IV-atomic-gYearMonth-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 1970-06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-4-1.xml", "atomic-gyearmonth-minexclusive-3-NISTXML-SV-IV-atomic-gYearMonth-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2030-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-5-1.xml", "atomic-gyearmonth-minexclusive-4-NISTXML-SV-IV-atomic-gYearMonth-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 1970-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minExclusive-1.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2009-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minExclusive-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2018-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minExclusive-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 1982-07.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minExclusive-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minExclusive with value 2030-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minExclusive-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1970-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-1-1.xml", "atomic-gyearmonth-mininclusive-NISTXML-SV-IV-atomic-gYearMonth-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 2012-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-2-1.xml", "atomic-gyearmonth-mininclusive-1-NISTXML-SV-IV-atomic-gYearMonth-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1974-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-3-1.xml", "atomic-gyearmonth-mininclusive-2-NISTXML-SV-IV-atomic-gYearMonth-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1988-05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-4-1.xml", "atomic-gyearmonth-mininclusive-3-NISTXML-SV-IV-atomic-gYearMonth-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 2030-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-5-1.xml", "atomic-gyearmonth-mininclusive-4-NISTXML-SV-IV-atomic-gYearMonth-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1975-10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minInclusive-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1998-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minInclusive-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1997-07.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minInclusive-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 1973-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minInclusive-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet minInclusive with value 2030-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-minInclusive-6.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value 17\d\d-\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-1-1.xml", "atomic-gyearmonth-pattern-NISTXML-SV-IV-atomic-gYearMonth-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-1-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value \d\d31-\d3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-2-1.xml", "atomic-gyearmonth-pattern-1-NISTXML-SV-IV-atomic-gYearMonth-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-2-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value \d\d76-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-3-1.xml", "atomic-gyearmonth-pattern-2-NISTXML-SV-IV-atomic-gYearMonth-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-3-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value 17\d\d-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-4-1.xml", "atomic-gyearmonth-pattern-3-NISTXML-SV-IV-atomic-gYearMonth-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-4-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value 18\d\d-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-5-1.xml", "atomic-gyearmonth-pattern-4-NISTXML-SV-IV-atomic-gYearMonth-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-pattern-5-1.xml");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value \d\d10-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-pattern-1.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value 19\d\d-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-pattern-2.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value 19\d\d-\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-pattern-3.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value \d\d54-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-pattern-4.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet pattern with value \d\d41-\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYearMonth-pattern-5.xsd");
    }

    /**
     * Type atomic/gYearMonth is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYearMonth-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYearMonth-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYearMonth_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYearMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-whiteSpace-1-1.xml", "atomic-gyearmonth-whitespace-NISTXML-SV-IV-atomic-gYearMonth-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYearMonth_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYearMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gYearMonth-whiteSpace-1-1.xml");
    }
}
