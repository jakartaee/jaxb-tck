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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.gYear.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/gYear/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gYear">gYear</a>
 */
public class GYear_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GYear_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.gyear.schema_instance");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-1-1.xml", "atomic-gyear-enumeration-NISTXML-SV-IV-atomic-gYear-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-2-1.xml", "atomic-gyear-enumeration-1-NISTXML-SV-IV-atomic-gYear-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-3-1.xml", "atomic-gyear-enumeration-2-NISTXML-SV-IV-atomic-gYear-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-4-1.xml", "atomic-gyear-enumeration-3-NISTXML-SV-IV-atomic-gYear-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-5-1.xml", "atomic-gyear-enumeration-4-NISTXML-SV-IV-atomic-gYear-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-enumeration-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-enumeration-1.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-enumeration-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-enumeration-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-enumeration-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-enumeration-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 1971.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-1-1.xml", "atomic-gyear-maxexclusive-NISTXML-SV-IV-atomic-gYear-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2022.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-2-1.xml", "atomic-gyear-maxexclusive-1-NISTXML-SV-IV-atomic-gYear-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2003.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-3-1.xml", "atomic-gyear-maxexclusive-2-NISTXML-SV-IV-atomic-gYear-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2005.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-4-1.xml", "atomic-gyear-maxexclusive-3-NISTXML-SV-IV-atomic-gYear-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2030.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-5-1.xml", "atomic-gyear-maxexclusive-4-NISTXML-SV-IV-atomic-gYear-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 1971.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 1993.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2014.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2011.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxExclusive with value 2030.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1970.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-1-1.xml", "atomic-gyear-maxinclusive-NISTXML-SV-IV-atomic-gYear-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1975.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-2-1.xml", "atomic-gyear-maxinclusive-1-NISTXML-SV-IV-atomic-gYear-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 2019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-3-1.xml", "atomic-gyear-maxinclusive-2-NISTXML-SV-IV-atomic-gYear-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-4-1.xml", "atomic-gyear-maxinclusive-3-NISTXML-SV-IV-atomic-gYear-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 2030.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-5-1.xml", "atomic-gyear-maxinclusive-4-NISTXML-SV-IV-atomic-gYear-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1970.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1978.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1993.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1985.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet maxInclusive with value 1982.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 1970.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-1-1.xml", "atomic-gyear-minexclusive-NISTXML-SV-IV-atomic-gYear-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2008.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-2-1.xml", "atomic-gyear-minexclusive-1-NISTXML-SV-IV-atomic-gYear-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2025.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-3-1.xml", "atomic-gyear-minexclusive-2-NISTXML-SV-IV-atomic-gYear-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2012.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-4-1.xml", "atomic-gyear-minexclusive-3-NISTXML-SV-IV-atomic-gYear-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2029.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-5-1.xml", "atomic-gyear-minexclusive-4-NISTXML-SV-IV-atomic-gYear-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 1970.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minExclusive-1.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minExclusive-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 1993.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minExclusive-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 1988.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minExclusive-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minExclusive with value 2029.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minExclusive-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 1970.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-1-1.xml", "atomic-gyear-mininclusive-NISTXML-SV-IV-atomic-gYear-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2010.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-2-1.xml", "atomic-gyear-mininclusive-1-NISTXML-SV-IV-atomic-gYear-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 1974.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-3-1.xml", "atomic-gyear-mininclusive-2-NISTXML-SV-IV-atomic-gYear-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 1997.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-4-1.xml", "atomic-gyear-mininclusive-3-NISTXML-SV-IV-atomic-gYear-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2030.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-5-1.xml", "atomic-gyear-mininclusive-4-NISTXML-SV-IV-atomic-gYear-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minInclusive-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minInclusive-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2017.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minInclusive-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 1980.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minInclusive-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet minInclusive with value 2030.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-minInclusive-6.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d47.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-pattern-1-1.xml", "atomic-gyear-pattern-NISTXML-SV-IV-atomic-gYear-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-pattern-1.xsd", "NISTXML-SV-IV-atomic-gYear-pattern-1-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d61.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-gYear-pattern-2-1.xml", "atomic-gyear-pattern-1-NISTXML-SV-IV-atomic-gYear-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-pattern-2.xsd", "NISTXML-SV-IV-atomic-gYear-pattern-2-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d86.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-gYear-pattern-3-1.xml", "atomic-gyear-pattern-2-NISTXML-SV-IV-atomic-gYear-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-pattern-3.xsd", "NISTXML-SV-IV-atomic-gYear-pattern-3-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d14.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-gYear-pattern-4-1.xml", "atomic-gyear-pattern-3-NISTXML-SV-IV-atomic-gYear-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-pattern-4.xsd", "NISTXML-SV-IV-atomic-gYear-pattern-4-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d21.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-gYear-pattern-5-1.xml", "atomic-gyear-pattern-4-NISTXML-SV-IV-atomic-gYear-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-pattern-5.xsd", "NISTXML-SV-IV-atomic-gYear-pattern-5-1.xml");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d06.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-pattern-1.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value 19\d\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-pattern-2.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value 17\d\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-pattern-3.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d66.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-pattern-4.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet pattern with value \d\d77.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-gYear-pattern-5.xsd");
    }

    /**
     * Type atomic/gYear is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-gYear-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-gYear-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_gYear_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-gYear-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-whiteSpace-1-1.xml", "atomic-gyear-whitespace-NISTXML-SV-IV-atomic-gYear-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_gYear_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-gYear-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-gYear-whiteSpace-1-1.xml");
    }
}
