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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.negativeInteger.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/negativeInteger/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#negativeInteger">negativeInteger</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.negativeinteger.schema_instance");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-5-1.xml", "atomic-negativeinteger-minexclusive-4-NISTXML-SV-IV-atomic-negativeInteger-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minExclusive-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -921633907817531072.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minExclusive-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -976782140546110121.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minExclusive-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -788555704125782685.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minExclusive-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minExclusive-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-1-1.xml", "atomic-negativeinteger-mininclusive-NISTXML-SV-IV-atomic-negativeInteger-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -440277848538184635.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-2-1.xml", "atomic-negativeinteger-mininclusive-1-NISTXML-SV-IV-atomic-negativeInteger-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -539945622984702833.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-3-1.xml", "atomic-negativeinteger-mininclusive-2-NISTXML-SV-IV-atomic-negativeInteger-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -947674826094804355.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-4-1.xml", "atomic-negativeinteger-mininclusive-3-NISTXML-SV-IV-atomic-negativeInteger-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-5-1.xml", "atomic-negativeinteger-mininclusive-4-NISTXML-SV-IV-atomic-negativeInteger-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -383278836725871707.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minInclusive-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -349070581849158068.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minInclusive-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -13084299575343628.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minInclusive-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -176155984517072817.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minInclusive-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minInclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-minInclusive-6.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-1-1.xml", "atomic-negativeinteger-pattern-NISTXML-SV-IV-atomic-negativeInteger-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-2-1.xml", "atomic-negativeinteger-pattern-1-NISTXML-SV-IV-atomic-negativeInteger-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-3-1.xml", "atomic-negativeinteger-pattern-2-NISTXML-SV-IV-atomic-negativeInteger-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-4-1.xml", "atomic-negativeinteger-pattern-3-NISTXML-SV-IV-atomic-negativeInteger-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-5-1.xml", "atomic-negativeinteger-pattern-4-NISTXML-SV-IV-atomic-negativeInteger-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-pattern-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-pattern-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-pattern-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-pattern-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-pattern-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet pattern with value \-\d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-pattern-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-1-1.xml", "atomic-negativeinteger-totaldigits-NISTXML-SV-IV-atomic-negativeInteger-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-2-1.xml", "atomic-negativeinteger-totaldigits-1-NISTXML-SV-IV-atomic-negativeInteger-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-3-1.xml", "atomic-negativeinteger-totaldigits-2-NISTXML-SV-IV-atomic-negativeInteger-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-4-1.xml", "atomic-negativeinteger-totaldigits-3-NISTXML-SV-IV-atomic-negativeInteger-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-5-1.xml", "atomic-negativeinteger-totaldigits-4-NISTXML-SV-IV-atomic-negativeInteger-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-totalDigits-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-totalDigits-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-totalDigits-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-totalDigits-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-totalDigits-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-whiteSpace-1-1.xml", "atomic-negativeinteger-whitespace-NISTXML-SV-IV-atomic-negativeInteger-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-whiteSpace-1-1.xml");
    }
}
