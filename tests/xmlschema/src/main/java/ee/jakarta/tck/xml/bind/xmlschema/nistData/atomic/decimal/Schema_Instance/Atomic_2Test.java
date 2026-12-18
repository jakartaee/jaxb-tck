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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.decimal.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/decimal/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#decimal">decimal</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.decimal.schema_instance");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value 631308414640570968.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-2-1.xml", "atomic-decimal-minexclusive-1-NISTXML-SV-IV-atomic-decimal-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -67428259604688900.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-3-1.xml", "atomic-decimal-minexclusive-2-NISTXML-SV-IV-atomic-decimal-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -294253147230818967.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-4-1.xml", "atomic-decimal-minexclusive-3-NISTXML-SV-IV-atomic-decimal-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-5-1.xml", "atomic-decimal-minexclusive-4-NISTXML-SV-IV-atomic-decimal-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minExclusive-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -742667420521034182.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minExclusive-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value -990296746466916787.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minExclusive-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value 604887570436412057.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minExclusive-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minExclusive-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-1-1.xml", "atomic-decimal-mininclusive-NISTXML-SV-IV-atomic-decimal-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 229822855408968073.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-2-1.xml", "atomic-decimal-mininclusive-1-NISTXML-SV-IV-atomic-decimal-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value -785368448026986020.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-3-1.xml", "atomic-decimal-mininclusive-2-NISTXML-SV-IV-atomic-decimal-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 325207740352921658.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-4-1.xml", "atomic-decimal-mininclusive-3-NISTXML-SV-IV-atomic-decimal-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-5-1.xml", "atomic-decimal-mininclusive-4-NISTXML-SV-IV-atomic-decimal-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 46766021207033325.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minInclusive-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 217527397529179155.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minInclusive-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value -484062845034851418.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minInclusive-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 913110463857996767.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minInclusive-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-minInclusive-6.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-1-1.xml", "atomic-decimal-pattern-NISTXML-SV-IV-atomic-decimal-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \-\d{2}\.\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-2-1.xml", "atomic-decimal-pattern-1-NISTXML-SV-IV-atomic-decimal-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \-\d{1}\.\d{8}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-3-1.xml", "atomic-decimal-pattern-2-NISTXML-SV-IV-atomic-decimal-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \.\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-4-1.xml", "atomic-decimal-pattern-3-NISTXML-SV-IV-atomic-decimal-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \d{5}\.\d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-5-1.xml", "atomic-decimal-pattern-4-NISTXML-SV-IV-atomic-decimal-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-pattern-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-pattern-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \d{1}\.\d{4}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-pattern-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \-\d{5}\.\d{4}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-pattern-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \d{10}\.\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-pattern-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet pattern with value \-\d{17}\.\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-pattern-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-1-1.xml", "atomic-decimal-totaldigits-NISTXML-SV-IV-atomic-decimal-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-2-1.xml", "atomic-decimal-totaldigits-1-NISTXML-SV-IV-atomic-decimal-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-3-1.xml", "atomic-decimal-totaldigits-2-NISTXML-SV-IV-atomic-decimal-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-4-1.xml", "atomic-decimal-totaldigits-3-NISTXML-SV-IV-atomic-decimal-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-5-1.xml", "atomic-decimal-totaldigits-4-NISTXML-SV-IV-atomic-decimal-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-decimal-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-totalDigits-1.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-totalDigits-2.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-totalDigits-3.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-totalDigits-4.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-decimal-totalDigits-5.xsd");
    }

    /**
     * Type atomic/decimal is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-decimal-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-decimal-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_decimal_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-decimal-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-whiteSpace-1-1.xml", "atomic-decimal-whitespace-NISTXML-SV-IV-atomic-decimal-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_decimal_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-decimal-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-decimal-whiteSpace-1-1.xml");
    }
}
