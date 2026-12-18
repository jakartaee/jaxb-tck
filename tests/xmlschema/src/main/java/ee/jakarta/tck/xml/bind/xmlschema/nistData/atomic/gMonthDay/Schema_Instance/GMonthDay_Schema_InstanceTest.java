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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.gMonthDay.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/gMonthDay/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gMonthDay">gMonthDay</a>
 */
public class GMonthDay_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GMonthDay_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.gmonthday.schema_instance");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-1-1.xml", "atomic-gmonthday-enumeration-NISTXML-SV-IV-atomic-gMonthDay-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-2-1.xml", "atomic-gmonthday-enumeration-1-NISTXML-SV-IV-atomic-gMonthDay-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-3-1.xml", "atomic-gmonthday-enumeration-2-NISTXML-SV-IV-atomic-gMonthDay-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-4-1.xml", "atomic-gmonthday-enumeration-3-NISTXML-SV-IV-atomic-gMonthDay-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-5-1.xml", "atomic-gmonthday-enumeration-4-NISTXML-SV-IV-atomic-gMonthDay-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-enumeration-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-enumeration-1.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-enumeration-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-enumeration-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-enumeration-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-enumeration-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --01-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-1-1.xml", "atomic-gmonthday-maxexclusive-NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --10-09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-2-1.xml", "atomic-gmonthday-maxexclusive-1-NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --07-23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-3-1.xml", "atomic-gmonthday-maxexclusive-2-NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --11-27.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-4-1.xml", "atomic-gmonthday-maxexclusive-3-NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-5-1.xml", "atomic-gmonthday-maxexclusive-4-NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --01-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --06-29.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --05-20.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --01-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxExclusive with value --12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-1-1.xml", "atomic-gmonthday-maxinclusive-NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --02-24.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-2-1.xml", "atomic-gmonthday-maxinclusive-1-NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --06-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-3-1.xml", "atomic-gmonthday-maxinclusive-2-NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --07-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-4-1.xml", "atomic-gmonthday-maxinclusive-3-NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-5-1.xml", "atomic-gmonthday-maxinclusive-4-NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --07-17.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --08-08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --10-12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet maxInclusive with value --10-20.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-1-1.xml", "atomic-gmonthday-minexclusive-NISTXML-SV-IV-atomic-gMonthDay-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --10-23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-2-1.xml", "atomic-gmonthday-minexclusive-1-NISTXML-SV-IV-atomic-gMonthDay-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --06-21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-3-1.xml", "atomic-gmonthday-minexclusive-2-NISTXML-SV-IV-atomic-gMonthDay-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-4-1.xml", "atomic-gmonthday-minexclusive-3-NISTXML-SV-IV-atomic-gMonthDay-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --12-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-5-1.xml", "atomic-gmonthday-minexclusive-4-NISTXML-SV-IV-atomic-gMonthDay-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minExclusive-1.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --11-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minExclusive-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --07-10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minExclusive-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --12-26.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minExclusive-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minExclusive with value --12-30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minExclusive-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --01-01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-1-1.xml", "atomic-gmonthday-mininclusive-NISTXML-SV-IV-atomic-gMonthDay-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --06-11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-2-1.xml", "atomic-gmonthday-mininclusive-1-NISTXML-SV-IV-atomic-gMonthDay-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --07-02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-3-1.xml", "atomic-gmonthday-mininclusive-2-NISTXML-SV-IV-atomic-gMonthDay-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --03-04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-4-1.xml", "atomic-gmonthday-mininclusive-3-NISTXML-SV-IV-atomic-gMonthDay-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-5-1.xml", "atomic-gmonthday-mininclusive-4-NISTXML-SV-IV-atomic-gMonthDay-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --08-23.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minInclusive-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --06-04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minInclusive-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --07-26.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minInclusive-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --04-03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minInclusive-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet minInclusive with value --12-31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-minInclusive-6.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d2-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-1-1.xml", "atomic-gmonthday-pattern-NISTXML-SV-IV-atomic-gMonthDay-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-1-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d1-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-2-1.xml", "atomic-gmonthday-pattern-1-NISTXML-SV-IV-atomic-gMonthDay-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-2-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --0\d-\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-3-1.xml", "atomic-gmonthday-pattern-2-NISTXML-SV-IV-atomic-gMonthDay-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-3-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d3-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-4-1.xml", "atomic-gmonthday-pattern-3-NISTXML-SV-IV-atomic-gMonthDay-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-4-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --0\d-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-5-1.xml", "atomic-gmonthday-pattern-4-NISTXML-SV-IV-atomic-gMonthDay-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-pattern-5-1.xml");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d1-1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-pattern-1.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d6-\d8.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-pattern-2.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --0\d-\d0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-pattern-3.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --0\d-\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-pattern-4.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet pattern with value --\d5-\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonthDay-pattern-5.xsd");
    }

    /**
     * Type atomic/gMonthDay is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonthDay-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonthDay-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonthDay_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonthDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-whiteSpace-1-1.xml", "atomic-gmonthday-whitespace-NISTXML-SV-IV-atomic-gMonthDay-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonthDay_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonthDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gMonthDay-whiteSpace-1-1.xml");
    }
}
