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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.nonNegativeInteger.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/nonNegativeInteger/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#nonNegativeInteger">nonNegativeInteger</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.nonnegativeinteger.schema_instance");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-5-1.xml", "atomic-nonnegativeinteger-minexclusive-4-NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minExclusive-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 832032588787707803.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minExclusive-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 105669227618697569.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minExclusive-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 679939135819036087.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minExclusive-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minExclusive-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-1-1.xml", "atomic-nonnegativeinteger-mininclusive-NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 414410475494371377.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-2-1.xml", "atomic-nonnegativeinteger-mininclusive-1-NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 543609894158592842.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-3-1.xml", "atomic-nonnegativeinteger-mininclusive-2-NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 430399820504899332.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-4-1.xml", "atomic-nonnegativeinteger-mininclusive-3-NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-5-1.xml", "atomic-nonnegativeinteger-mininclusive-4-NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 68621188090916995.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minInclusive-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 414683870939169918.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minInclusive-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 705386240938976837.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minInclusive-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 586989978554113389.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minInclusive-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-minInclusive-6.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-1-1.xml", "atomic-nonnegativeinteger-pattern-NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-2-1.xml", "atomic-nonnegativeinteger-pattern-1-NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-3-1.xml", "atomic-nonnegativeinteger-pattern-2-NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-4-1.xml", "atomic-nonnegativeinteger-pattern-3-NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-5-1.xml", "atomic-nonnegativeinteger-pattern-4-NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-pattern-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-pattern-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-pattern-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-pattern-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-pattern-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet pattern with value \d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-pattern-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-1-1.xml", "atomic-nonnegativeinteger-totaldigits-NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-2-1.xml", "atomic-nonnegativeinteger-totaldigits-1-NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-3-1.xml", "atomic-nonnegativeinteger-totaldigits-2-NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-4-1.xml", "atomic-nonnegativeinteger-totaldigits-3-NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-5-1.xml", "atomic-nonnegativeinteger-totaldigits-4-NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-totalDigits-1.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-totalDigits-2.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-totalDigits-3.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-totalDigits-4.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonNegativeInteger-totalDigits-5.xsd");
    }

    /**
     * Type atomic/nonNegativeInteger is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonNegativeInteger-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonNegativeInteger-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonNegativeInteger_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonNegativeInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-whiteSpace-1-1.xml", "atomic-nonnegativeinteger-whitespace-NISTXML-SV-IV-atomic-nonNegativeInteger-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonNegativeInteger_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonNegativeInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-nonNegativeInteger-whiteSpace-1-1.xml");
    }
}
