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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.gDay.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/gDay/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gDay">gDay</a>
 */
public class GDay_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GDay_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.gday.schema_instance");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-1-1.xml", "atomic-gday-enumeration-NISTXML-SV-IV-atomic-gDay-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-2-1.xml", "atomic-gday-enumeration-1-NISTXML-SV-IV-atomic-gDay-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-3-1.xml", "atomic-gday-enumeration-2-NISTXML-SV-IV-atomic-gDay-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-4-1.xml", "atomic-gday-enumeration-3-NISTXML-SV-IV-atomic-gDay-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-5-1.xml", "atomic-gday-enumeration-4-NISTXML-SV-IV-atomic-gDay-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-enumeration-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-enumeration-1.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-enumeration-2.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-enumeration-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-enumeration-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-enumeration-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-1-1.xml", "atomic-gday-maxexclusive-NISTXML-SV-IV-atomic-gDay-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---25.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-2-1.xml", "atomic-gday-maxexclusive-1-NISTXML-SV-IV-atomic-gDay-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-3-1.xml", "atomic-gday-maxexclusive-2-NISTXML-SV-IV-atomic-gDay-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---15.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-4-1.xml", "atomic-gday-maxexclusive-3-NISTXML-SV-IV-atomic-gDay-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-5-1.xml", "atomic-gday-maxexclusive-4-NISTXML-SV-IV-atomic-gDay-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---26.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxExclusive with value ---31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-1-1.xml", "atomic-gday-maxinclusive-NISTXML-SV-IV-atomic-gDay-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---07.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-2-1.xml", "atomic-gday-maxinclusive-1-NISTXML-SV-IV-atomic-gDay-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-3-1.xml", "atomic-gday-maxinclusive-2-NISTXML-SV-IV-atomic-gDay-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-4-1.xml", "atomic-gday-maxinclusive-3-NISTXML-SV-IV-atomic-gDay-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-5-1.xml", "atomic-gday-maxinclusive-4-NISTXML-SV-IV-atomic-gDay-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet maxInclusive with value ---12.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-1-1.xml", "atomic-gday-minexclusive-NISTXML-SV-IV-atomic-gDay-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---20.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-2-1.xml", "atomic-gday-minexclusive-1-NISTXML-SV-IV-atomic-gDay-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-3-1.xml", "atomic-gday-minexclusive-2-NISTXML-SV-IV-atomic-gDay-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---04.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-4-1.xml", "atomic-gday-minexclusive-3-NISTXML-SV-IV-atomic-gDay-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-5-1.xml", "atomic-gday-minexclusive-4-NISTXML-SV-IV-atomic-gDay-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minExclusive-1.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minExclusive-2.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---02.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minExclusive-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minExclusive-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minExclusive with value ---30.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minExclusive-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---01.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-1-1.xml", "atomic-gday-mininclusive-NISTXML-SV-IV-atomic-gDay-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---16.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-2-1.xml", "atomic-gday-mininclusive-1-NISTXML-SV-IV-atomic-gDay-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---24.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-3-1.xml", "atomic-gday-mininclusive-2-NISTXML-SV-IV-atomic-gDay-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---08.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-4-1.xml", "atomic-gday-mininclusive-3-NISTXML-SV-IV-atomic-gDay-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-5-1.xml", "atomic-gday-mininclusive-4-NISTXML-SV-IV-atomic-gDay-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---11.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minInclusive-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---05.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minInclusive-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---16.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minInclusive-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet minInclusive with value ---31.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-minInclusive-6.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-pattern-1-1.xml", "atomic-gday-pattern-NISTXML-SV-IV-atomic-gDay-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-pattern-1.xsd", "NISTXML-SV-IV-atomic-gDay-pattern-1-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---\d5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gDay-pattern-2-1.xml", "atomic-gday-pattern-1-NISTXML-SV-IV-atomic-gDay-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-pattern-2.xsd", "NISTXML-SV-IV-atomic-gDay-pattern-2-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gDay-pattern-3-1.xml", "atomic-gday-pattern-2-NISTXML-SV-IV-atomic-gDay-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-pattern-3.xsd", "NISTXML-SV-IV-atomic-gDay-pattern-3-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---\d2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gDay-pattern-4-1.xml", "atomic-gday-pattern-3-NISTXML-SV-IV-atomic-gDay-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-pattern-4.xsd", "NISTXML-SV-IV-atomic-gDay-pattern-4-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gDay-pattern-5-1.xml", "atomic-gday-pattern-4-NISTXML-SV-IV-atomic-gDay-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-pattern-5.xsd", "NISTXML-SV-IV-atomic-gDay-pattern-5-1.xml");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-pattern-1.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---\d3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-pattern-2.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---\d4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-pattern-3.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-pattern-4.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet pattern with value ---1\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gDay-pattern-5.xsd");
    }

    /**
     * Type atomic/gDay is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-gDay-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gDay-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gDay_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-whiteSpace-1-1.xml", "atomic-gday-whitespace-NISTXML-SV-IV-atomic-gDay-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gDay_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gDay-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gDay-whiteSpace-1-1.xml");
    }
}
