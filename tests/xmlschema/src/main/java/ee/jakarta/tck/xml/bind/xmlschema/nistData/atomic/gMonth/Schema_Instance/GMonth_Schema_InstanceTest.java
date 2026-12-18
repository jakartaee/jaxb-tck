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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.gMonth.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/gMonth/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gMonth">gMonth</a>
 */
public class GMonth_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GMonth_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.gmonth.schema_instance");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-1-1.xml", "atomic-gmonth-enumeration-NISTXML-SV-IV-atomic-gMonth-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-2-1.xml", "atomic-gmonth-enumeration-1-NISTXML-SV-IV-atomic-gMonth-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-3-1.xml", "atomic-gmonth-enumeration-2-NISTXML-SV-IV-atomic-gMonth-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-4-1.xml", "atomic-gmonth-enumeration-3-NISTXML-SV-IV-atomic-gMonth-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-5-1.xml", "atomic-gmonth-enumeration-4-NISTXML-SV-IV-atomic-gMonth-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-enumeration-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-enumeration-1.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-enumeration-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-enumeration-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-enumeration-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-enumeration-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-1-1.xml", "atomic-gmonth-maxexclusive-NISTXML-SV-IV-atomic-gMonth-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-2-1.xml", "atomic-gmonth-maxexclusive-1-NISTXML-SV-IV-atomic-gMonth-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-3-1.xml", "atomic-gmonth-maxexclusive-2-NISTXML-SV-IV-atomic-gMonth-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-4-1.xml", "atomic-gmonth-maxexclusive-3-NISTXML-SV-IV-atomic-gMonth-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-5-1.xml", "atomic-gmonth-maxexclusive-4-NISTXML-SV-IV-atomic-gMonth-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxExclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-1-1.xml", "atomic-gmonth-maxinclusive-NISTXML-SV-IV-atomic-gMonth-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-2-1.xml", "atomic-gmonth-maxinclusive-1-NISTXML-SV-IV-atomic-gMonth-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-3-1.xml", "atomic-gmonth-maxinclusive-2-NISTXML-SV-IV-atomic-gMonth-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-4-1.xml", "atomic-gmonth-maxinclusive-3-NISTXML-SV-IV-atomic-gMonth-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-5-1.xml", "atomic-gmonth-maxinclusive-4-NISTXML-SV-IV-atomic-gMonth-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet maxInclusive with value --03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-1-1.xml", "atomic-gmonth-minexclusive-NISTXML-SV-IV-atomic-gMonth-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --09.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-2-1.xml", "atomic-gmonth-minexclusive-1-NISTXML-SV-IV-atomic-gMonth-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --03.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-3-1.xml", "atomic-gmonth-minexclusive-2-NISTXML-SV-IV-atomic-gMonth-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-4-1.xml", "atomic-gmonth-minexclusive-3-NISTXML-SV-IV-atomic-gMonth-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-5-1.xml", "atomic-gmonth-minexclusive-4-NISTXML-SV-IV-atomic-gMonth-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minExclusive-1.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minExclusive-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minExclusive-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minExclusive-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minExclusive with value --11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minExclusive-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-1-1.xml", "atomic-gmonth-mininclusive-NISTXML-SV-IV-atomic-gMonth-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-2-1.xml", "atomic-gmonth-mininclusive-1-NISTXML-SV-IV-atomic-gMonth-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --07.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-3-1.xml", "atomic-gmonth-mininclusive-2-NISTXML-SV-IV-atomic-gMonth-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-4-1.xml", "atomic-gmonth-mininclusive-3-NISTXML-SV-IV-atomic-gMonth-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-5-1.xml", "atomic-gmonth-mininclusive-4-NISTXML-SV-IV-atomic-gMonth-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minInclusive-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minInclusive-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minInclusive-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minInclusive-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet minInclusive with value --12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-minInclusive-6.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-pattern-1-1.xml", "atomic-gmonth-pattern-NISTXML-SV-IV-atomic-gMonth-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-pattern-1.xsd", "NISTXML-SV-IV-atomic-gMonth-pattern-1-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gMonth-pattern-2-1.xml", "atomic-gmonth-pattern-1-NISTXML-SV-IV-atomic-gMonth-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-pattern-2.xsd", "NISTXML-SV-IV-atomic-gMonth-pattern-2-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gMonth-pattern-3-1.xml", "atomic-gmonth-pattern-2-NISTXML-SV-IV-atomic-gMonth-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-pattern-3.xsd", "NISTXML-SV-IV-atomic-gMonth-pattern-3-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --\d6.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gMonth-pattern-4-1.xml", "atomic-gmonth-pattern-3-NISTXML-SV-IV-atomic-gMonth-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-pattern-4.xsd", "NISTXML-SV-IV-atomic-gMonth-pattern-4-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gMonth-pattern-5-1.xml", "atomic-gmonth-pattern-4-NISTXML-SV-IV-atomic-gMonth-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-pattern-5.xsd", "NISTXML-SV-IV-atomic-gMonth-pattern-5-1.xml");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-pattern-1.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-pattern-2.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-pattern-3.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-pattern-4.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet pattern with value --1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gMonth-pattern-5.xsd");
    }

    /**
     * Type atomic/gMonth is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-gMonth-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gMonth-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gMonth_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-whiteSpace-1-1.xml", "atomic-gmonth-whitespace-NISTXML-SV-IV-atomic-gMonth-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gMonth_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gMonth-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gMonth-whiteSpace-1-1.xml");
    }
}
