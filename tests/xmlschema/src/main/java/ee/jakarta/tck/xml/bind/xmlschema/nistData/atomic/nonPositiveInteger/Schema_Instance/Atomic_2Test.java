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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.nonPositiveInteger.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/nonPositiveInteger/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#nonPositiveInteger">nonPositiveInteger</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.nonpositiveinteger.schema_instance");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-5-1.xml", "atomic-nonpositiveinteger-minexclusive-4-NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minExclusive-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -572157627064420859.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minExclusive-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -717484827624413345.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minExclusive-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -791138773234574931.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minExclusive-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minExclusive-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-1-1.xml", "atomic-nonpositiveinteger-mininclusive-NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -927820889571802863.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-2-1.xml", "atomic-nonpositiveinteger-mininclusive-1-NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -214379312213180406.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-3-1.xml", "atomic-nonpositiveinteger-mininclusive-2-NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -911248228325171715.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-4-1.xml", "atomic-nonpositiveinteger-mininclusive-3-NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-5-1.xml", "atomic-nonpositiveinteger-mininclusive-4-NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -269608150885451202.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minInclusive-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -890254333493681659.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minInclusive-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -203590473966627882.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minInclusive-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value -228784597763440178.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minInclusive-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-minInclusive-6.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-1-1.xml", "atomic-nonpositiveinteger-pattern-NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-2-1.xml", "atomic-nonpositiveinteger-pattern-1-NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-3-1.xml", "atomic-nonpositiveinteger-pattern-2-NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-4-1.xml", "atomic-nonpositiveinteger-pattern-3-NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-5-1.xml", "atomic-nonpositiveinteger-pattern-4-NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-pattern-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-pattern-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-pattern-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-pattern-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-pattern-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet pattern with value \-\d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-pattern-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-1-1.xml", "atomic-nonpositiveinteger-totaldigits-NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-2-1.xml", "atomic-nonpositiveinteger-totaldigits-1-NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-3-1.xml", "atomic-nonpositiveinteger-totaldigits-2-NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-4-1.xml", "atomic-nonpositiveinteger-totaldigits-3-NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-5-1.xml", "atomic-nonpositiveinteger-totaldigits-4-NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-totalDigits-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-totalDigits-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-totalDigits-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-totalDigits-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-totalDigits-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-whiteSpace-1-1.xml", "atomic-nonpositiveinteger-whitespace-NISTXML-SV-IV-atomic-nonPositiveInteger-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-whiteSpace-1-1.xml");
    }
}
