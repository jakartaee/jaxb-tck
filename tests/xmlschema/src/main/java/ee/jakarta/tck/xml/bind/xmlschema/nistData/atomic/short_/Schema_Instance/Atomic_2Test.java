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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.short_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/short/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#short">short</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.short_.schema_instance");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value 32766.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-short-minExclusive-5-1.xml", "atomic-short-minexclusive-4-NISTXML-SV-IV-atomic-short-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-short-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value -32768.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minExclusive-1.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value -18150.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minExclusive-2.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value -30410.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minExclusive-3.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value 18160.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minExclusive-4.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minExclusive with value 32766.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minExclusive-5.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value -32768.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-1-1.xml", "atomic-short-mininclusive-NISTXML-SV-IV-atomic-short-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 11066.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-2-1.xml", "atomic-short-mininclusive-1-NISTXML-SV-IV-atomic-short-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value -26402.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-3-1.xml", "atomic-short-mininclusive-2-NISTXML-SV-IV-atomic-short-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 10698.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-4-1.xml", "atomic-short-mininclusive-3-NISTXML-SV-IV-atomic-short-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 32767.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-5-1.xml", "atomic-short-mininclusive-4-NISTXML-SV-IV-atomic-short-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-short-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 19101.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minInclusive-2.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value -5120.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minInclusive-3.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 26269.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minInclusive-4.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 14671.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minInclusive-5.xsd");
    }

    /**
     * Type atomic/short is restricted by facet minInclusive with value 32767.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-short-minInclusive-6.xsd");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-short-pattern-1-1.xml", "atomic-short-pattern-NISTXML-SV-IV-atomic-short-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-pattern-1.xsd", "NISTXML-SV-IV-atomic-short-pattern-1-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-short-pattern-2-1.xml", "atomic-short-pattern-1-NISTXML-SV-IV-atomic-short-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-pattern-2.xsd", "NISTXML-SV-IV-atomic-short-pattern-2-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-short-pattern-3-1.xml", "atomic-short-pattern-2-NISTXML-SV-IV-atomic-short-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-pattern-3.xsd", "NISTXML-SV-IV-atomic-short-pattern-3-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-short-pattern-4-1.xml", "atomic-short-pattern-3-NISTXML-SV-IV-atomic-short-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-pattern-4.xsd", "NISTXML-SV-IV-atomic-short-pattern-4-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-short-pattern-5-1.xml", "atomic-short-pattern-4-NISTXML-SV-IV-atomic-short-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-pattern-5.xsd", "NISTXML-SV-IV-atomic-short-pattern-5-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-short-pattern-1.xsd");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-short-pattern-2.xsd");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-short-pattern-3.xsd");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-short-pattern-4.xsd");
    }

    /**
     * Type atomic/short is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-short-pattern-5.xsd");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-1-1.xml", "atomic-short-totaldigits-NISTXML-SV-IV-atomic-short-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-2-1.xml", "atomic-short-totaldigits-1-NISTXML-SV-IV-atomic-short-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-3-1.xml", "atomic-short-totaldigits-2-NISTXML-SV-IV-atomic-short-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-4-1.xml", "atomic-short-totaldigits-3-NISTXML-SV-IV-atomic-short-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-5-1.xml", "atomic-short-totaldigits-4-NISTXML-SV-IV-atomic-short-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-short-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-short-totalDigits-1.xsd");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-short-totalDigits-2.xsd");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-short-totalDigits-3.xsd");
    }

    /**
     * Type atomic/short is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-short-totalDigits-4.xsd");
    }

    /**
     * Type atomic/short is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_short_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-short-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-short-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_short_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-short-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-short-whiteSpace-1-1.xml", "atomic-short-whitespace-NISTXML-SV-IV-atomic-short-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_short_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-short-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-short-whiteSpace-1-1.xml");
    }
}
