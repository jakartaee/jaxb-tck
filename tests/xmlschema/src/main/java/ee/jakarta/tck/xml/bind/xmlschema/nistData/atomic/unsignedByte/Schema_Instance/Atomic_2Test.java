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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.unsignedByte.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/unsignedByte/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#unsignedByte">unsignedByte</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedbyte.schema_instance");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 253.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-3-1.xml", "atomic-unsignedbyte-minexclusive-2-NISTXML-SV-IV-atomic-unsignedByte-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 145.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-4-1.xml", "atomic-unsignedbyte-minexclusive-3-NISTXML-SV-IV-atomic-unsignedByte-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 254.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-5-1.xml", "atomic-unsignedbyte-minexclusive-4-NISTXML-SV-IV-atomic-unsignedByte-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 35.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 137.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 251.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minExclusive with value 254.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-1-1.xml", "atomic-unsignedbyte-mininclusive-NISTXML-SV-IV-atomic-unsignedByte-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 14.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-2-1.xml", "atomic-unsignedbyte-mininclusive-1-NISTXML-SV-IV-atomic-unsignedByte-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-3-1.xml", "atomic-unsignedbyte-mininclusive-2-NISTXML-SV-IV-atomic-unsignedByte-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 25.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-4-1.xml", "atomic-unsignedbyte-mininclusive-3-NISTXML-SV-IV-atomic-unsignedByte-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 255.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-5-1.xml", "atomic-unsignedbyte-mininclusive-4-NISTXML-SV-IV-atomic-unsignedByte-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 70.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 202.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 252.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 171.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet minInclusive with value 255.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-minInclusive-6.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-1-1.xml", "atomic-unsignedbyte-pattern-NISTXML-SV-IV-atomic-unsignedByte-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-2-1.xml", "atomic-unsignedbyte-pattern-1-NISTXML-SV-IV-atomic-unsignedByte-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-3-1.xml", "atomic-unsignedbyte-pattern-2-NISTXML-SV-IV-atomic-unsignedByte-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-4-1.xml", "atomic-unsignedbyte-pattern-3-NISTXML-SV-IV-atomic-unsignedByte-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-4-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-5-1.xml", "atomic-unsignedbyte-pattern-4-NISTXML-SV-IV-atomic-unsignedByte-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-pattern-5-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-pattern-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-pattern-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-pattern-3.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-pattern-4.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-pattern-5.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-1-1.xml", "atomic-unsignedbyte-totaldigits-NISTXML-SV-IV-atomic-unsignedByte-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet totalDigits with value 2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-2-1.xml", "atomic-unsignedbyte-totaldigits-1-NISTXML-SV-IV-atomic-unsignedByte-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet totalDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-3-1.xml", "atomic-unsignedbyte-totaldigits-2-NISTXML-SV-IV-atomic-unsignedByte-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_3() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-totalDigits-1.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet totalDigits with value 2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_totalDigits_4() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedByte-totalDigits-2.xsd");
    }

    /**
     * Type atomic/unsignedByte is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedByte-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedByte-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedByte_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedByte-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-whiteSpace-1-1.xml", "atomic-unsignedbyte-whitespace-NISTXML-SV-IV-atomic-unsignedByte-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedByte_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedByte-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedByte-whiteSpace-1-1.xml");
    }
}
