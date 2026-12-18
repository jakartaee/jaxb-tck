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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.unsignedInt.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/unsignedInt/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#unsignedInt">unsignedInt</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedint.schema_instance");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 4294967294.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-5-1.xml", "atomic-unsignedint-minexclusive-4-NISTXML-SV-IV-atomic-unsignedInt-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 1657198128.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 38976714.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 1759037912.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 4294967294.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-1-1.xml", "atomic-unsignedint-mininclusive-NISTXML-SV-IV-atomic-unsignedInt-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 3433747195.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-2-1.xml", "atomic-unsignedint-mininclusive-1-NISTXML-SV-IV-atomic-unsignedInt-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 2401546713.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-3-1.xml", "atomic-unsignedint-mininclusive-2-NISTXML-SV-IV-atomic-unsignedInt-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 2912115668.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-4-1.xml", "atomic-unsignedint-mininclusive-3-NISTXML-SV-IV-atomic-unsignedInt-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 4294967295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-5-1.xml", "atomic-unsignedint-mininclusive-4-NISTXML-SV-IV-atomic-unsignedInt-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 2976894290.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 1076892208.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 2815670596.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 795920399.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minInclusive with value 4294967295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-minInclusive-6.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-1-1.xml", "atomic-unsignedint-pattern-NISTXML-SV-IV-atomic-unsignedInt-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-2-1.xml", "atomic-unsignedint-pattern-1-NISTXML-SV-IV-atomic-unsignedInt-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-3-1.xml", "atomic-unsignedint-pattern-2-NISTXML-SV-IV-atomic-unsignedInt-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{7}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-4-1.xml", "atomic-unsignedint-pattern-3-NISTXML-SV-IV-atomic-unsignedInt-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{10}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-5-1.xml", "atomic-unsignedint-pattern-4-NISTXML-SV-IV-atomic-unsignedInt-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-pattern-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-pattern-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-pattern-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-pattern-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{7}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-pattern-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet pattern with value \d{10}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-pattern-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-1-1.xml", "atomic-unsignedint-totaldigits-NISTXML-SV-IV-atomic-unsignedInt-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-2-1.xml", "atomic-unsignedint-totaldigits-1-NISTXML-SV-IV-atomic-unsignedInt-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-3-1.xml", "atomic-unsignedint-totaldigits-2-NISTXML-SV-IV-atomic-unsignedInt-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-4-1.xml", "atomic-unsignedint-totaldigits-3-NISTXML-SV-IV-atomic-unsignedInt-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-5-1.xml", "atomic-unsignedint-totaldigits-4-NISTXML-SV-IV-atomic-unsignedInt-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-totalDigits-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 2.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-totalDigits-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 3.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-totalDigits-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-totalDigits-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-totalDigits-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-whiteSpace-1-1.xml", "atomic-unsignedint-whitespace-NISTXML-SV-IV-atomic-unsignedInt-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-whiteSpace-1-1.xml");
    }
}
