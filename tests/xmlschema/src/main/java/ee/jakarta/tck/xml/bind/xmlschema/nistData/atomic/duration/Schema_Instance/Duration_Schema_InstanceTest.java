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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.duration.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/duration/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#duration">duration</a>
 */
public class Duration_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Duration_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.duration.schema_instance");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-1-1.xml", "atomic-duration-enumeration-NISTXML-SV-IV-atomic-duration-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-2-1.xml", "atomic-duration-enumeration-1-NISTXML-SV-IV-atomic-duration-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-3-1.xml", "atomic-duration-enumeration-2-NISTXML-SV-IV-atomic-duration-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-4-1.xml", "atomic-duration-enumeration-3-NISTXML-SV-IV-atomic-duration-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-5-1.xml", "atomic-duration-enumeration-4-NISTXML-SV-IV-atomic-duration-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-duration-enumeration-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-enumeration-1.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-enumeration-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-enumeration-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-enumeration-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-enumeration-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1970Y01M01DT00H00M01S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-1-1.xml", "atomic-duration-maxexclusive-NISTXML-SV-IV-atomic-duration-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1990Y06M11DT15H00M05S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-2-1.xml", "atomic-duration-maxexclusive-1-NISTXML-SV-IV-atomic-duration-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P2009Y03M30DT15H11M46S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-3-1.xml", "atomic-duration-maxexclusive-2-NISTXML-SV-IV-atomic-duration-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1983Y12M12DT16H37M58S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-4-1.xml", "atomic-duration-maxexclusive-3-NISTXML-SV-IV-atomic-duration-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P2030Y12M31DT23H59M59S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-5-1.xml", "atomic-duration-maxexclusive-4-NISTXML-SV-IV-atomic-duration-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1970Y01M01DT00H00M01S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1983Y08M22DT12H17M52S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P2024Y06M08DT17H23M35S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P1974Y04M13DT23H56M57S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxExclusive with value P2030Y12M31DT23H59M59S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1970Y01M01DT00H00M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-1-1.xml", "atomic-duration-maxinclusive-NISTXML-SV-IV-atomic-duration-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1970Y02M12DT08H03M16S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-2-1.xml", "atomic-duration-maxinclusive-1-NISTXML-SV-IV-atomic-duration-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1981Y03M20DT22H33M14S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-3-1.xml", "atomic-duration-maxinclusive-2-NISTXML-SV-IV-atomic-duration-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1989Y04M21DT11H28M41S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-4-1.xml", "atomic-duration-maxinclusive-3-NISTXML-SV-IV-atomic-duration-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P2030Y12M31DT23H59M59S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-5-1.xml", "atomic-duration-maxinclusive-4-NISTXML-SV-IV-atomic-duration-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1970Y01M01DT00H00M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P2017Y11M05DT07H47M53S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1983Y03M31DT13H03M25S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P2004Y12M06DT10H36M29S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet maxInclusive with value P1989Y02M14DT22H12M09S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P1970Y01M01DT00H00M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-1-1.xml", "atomic-duration-minexclusive-NISTXML-SV-IV-atomic-duration-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2015Y06M12DT06H42M35S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-2-1.xml", "atomic-duration-minexclusive-1-NISTXML-SV-IV-atomic-duration-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2030Y05M22DT14H53M02S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-3-1.xml", "atomic-duration-minexclusive-2-NISTXML-SV-IV-atomic-duration-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2029Y10M29DT21H06M18S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-4-1.xml", "atomic-duration-minexclusive-3-NISTXML-SV-IV-atomic-duration-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2030Y12M31DT23H59M58S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-5-1.xml", "atomic-duration-minexclusive-4-NISTXML-SV-IV-atomic-duration-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P1970Y01M01DT00H00M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minExclusive-1.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P1974Y08M01DT01H59M52S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minExclusive-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2030Y07M10DT08H51M22S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minExclusive-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P1993Y07M06DT16H26M06S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minExclusive-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minExclusive with value P2030Y12M31DT23H59M58S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minExclusive-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P1970Y01M01DT00H00M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-1-1.xml", "atomic-duration-mininclusive-NISTXML-SV-IV-atomic-duration-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P1978Y12M21DT17H22M44S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-2-1.xml", "atomic-duration-mininclusive-1-NISTXML-SV-IV-atomic-duration-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P1989Y09M10DT10H34M11S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-3-1.xml", "atomic-duration-mininclusive-2-NISTXML-SV-IV-atomic-duration-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P2024Y01M12DT09H17M54S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-4-1.xml", "atomic-duration-mininclusive-3-NISTXML-SV-IV-atomic-duration-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P2030Y12M31DT23H59M59S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-5-1.xml", "atomic-duration-mininclusive-4-NISTXML-SV-IV-atomic-duration-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-duration-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P1979Y05M22DT21H16M00S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minInclusive-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P2020Y07M24DT16H45M10S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minInclusive-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P2020Y02M05DT23H43M19S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minInclusive-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P1985Y11M17DT03H28M39S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minInclusive-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet minInclusive with value P2030Y12M31DT23H59M59S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-minInclusive-6.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d76Y\d4M2\dDT1\dH\d9M\d9S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-1-1.xml", "atomic-duration-pattern-NISTXML-SV-IV-atomic-duration-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-1-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d74Y0\dM\d6DT1\dH\d0M\d7S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-2-1.xml", "atomic-duration-pattern-1-NISTXML-SV-IV-atomic-duration-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-2-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P20\d\dY\d3M\d1DT\d4H\d7M\d6S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-3-1.xml", "atomic-duration-pattern-2-NISTXML-SV-IV-atomic-duration-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-3-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P19\d\dY\d8M\d3DT\d0H1\dM\d2S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-4-1.xml", "atomic-duration-pattern-3-NISTXML-SV-IV-atomic-duration-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-4-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d63Y\d4M1\dDT0\dH\d4M4\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-5-1.xml", "atomic-duration-pattern-4-NISTXML-SV-IV-atomic-duration-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-duration-pattern-5-1.xml");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d69Y\d2M1\dDT\d0H\d9M5\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-pattern-1.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P19\d\dY0\dM2\dDT\d1H\d9M\d9S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-pattern-2.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d24Y0\dM1\dDT1\dH\d0M5\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-pattern-3.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P\d\d80Y\d8M1\dDT1\dH3\dM2\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-pattern-4.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet pattern with value P17\d\dY\d7M\d3DT0\dH0\dM\d5S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-duration-pattern-5.xsd");
    }

    /**
     * Type atomic/duration is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_duration_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-duration-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-duration-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_duration_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-duration-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-duration-whiteSpace-1-1.xml", "atomic-duration-whitespace-NISTXML-SV-IV-atomic-duration-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_duration_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-duration-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-duration-whiteSpace-1-1.xml");
    }
}
