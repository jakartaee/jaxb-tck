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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.positiveInteger.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/positiveInteger/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#positiveInteger">positiveInteger</a>
 */
public class Atomic_2Test extends MultiSchemaTestSupport {

    public Atomic_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.positiveinteger.schema_instance");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minExclusive-5-1.xml", "atomic-positiveinteger-minexclusive-4-NISTXML-SV-IV-atomic-positiveInteger-minExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minExclusive-5-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minExclusive-1.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 159779689100354561.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minExclusive-2.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 196998635864784277.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minExclusive-3.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 975773071955124413.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minExclusive-4.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minExclusive with value 999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minExclusive-5.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-1-1.xml", "atomic-positiveinteger-mininclusive-NISTXML-SV-IV-atomic-positiveInteger-minInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-1-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 15066261577183049.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-2-1.xml", "atomic-positiveinteger-mininclusive-1-NISTXML-SV-IV-atomic-positiveInteger-minInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-2-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 828758841369869991.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-3-1.xml", "atomic-positiveinteger-mininclusive-2-NISTXML-SV-IV-atomic-positiveInteger-minInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-3-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 69860014844260743.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-4-1.xml", "atomic-positiveinteger-mininclusive-3-NISTXML-SV-IV-atomic-positiveInteger-minInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-4-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-minInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-5-1.xml", "atomic-positiveinteger-mininclusive-4-NISTXML-SV-IV-atomic-positiveInteger-minInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_minInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-minInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-minInclusive-5-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 874370595268603056.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minInclusive-2.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 975077401610746407.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minInclusive-3.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 520520563111862677.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minInclusive-4.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 884867483068111581.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minInclusive-5.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet minInclusive with value 999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minInclusive">rf-minInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_minInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-minInclusive-6.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-1-1.xml", "atomic-positiveinteger-pattern-NISTXML-SV-IV-atomic-positiveInteger-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-1-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-2-1.xml", "atomic-positiveinteger-pattern-1-NISTXML-SV-IV-atomic-positiveInteger-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-2-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-3-1.xml", "atomic-positiveinteger-pattern-2-NISTXML-SV-IV-atomic-positiveInteger-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-3-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-4-1.xml", "atomic-positiveinteger-pattern-3-NISTXML-SV-IV-atomic-positiveInteger-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-4-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-5-1.xml", "atomic-positiveinteger-pattern-4-NISTXML-SV-IV-atomic-positiveInteger-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-pattern-5-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-pattern-1.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-pattern-2.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-pattern-3.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{13}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-pattern-4.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet pattern with value \d{18}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-pattern-5.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-totalDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-1-1.xml", "atomic-positiveinteger-totaldigits-NISTXML-SV-IV-atomic-positiveInteger-totalDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_totalDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-1-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 5.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-totalDigits-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-2-1.xml", "atomic-positiveinteger-totaldigits-1-NISTXML-SV-IV-atomic-positiveInteger-totalDigits-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_totalDigits_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-2.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-2-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-totalDigits-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-3-1.xml", "atomic-positiveinteger-totaldigits-2-NISTXML-SV-IV-atomic-positiveInteger-totalDigits-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_totalDigits_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-3.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-3-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-totalDigits-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-4-1.xml", "atomic-positiveinteger-totaldigits-3-NISTXML-SV-IV-atomic-positiveInteger-totalDigits-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_totalDigits_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-4.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-4-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 18.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-totalDigits-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-5-1.xml", "atomic-positiveinteger-totaldigits-4-NISTXML-SV-IV-atomic-positiveInteger-totalDigits-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_totalDigits_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-totalDigits-5.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-totalDigits-5-1.xml");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_5() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-totalDigits-1.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_6() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-totalDigits-2.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_7() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-totalDigits-3.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 10.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_8() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-totalDigits-4.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet totalDigits with value 13.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-totalDigits">rf-totalDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_totalDigits_9() {
        assertCompiles("NISTSchema-SV-II-atomic-positiveInteger-totalDigits-5.xsd");
    }

    /**
     * Type atomic/positiveInteger is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-positiveInteger-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-positiveInteger-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_positiveInteger_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-positiveInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-whiteSpace-1-1.xml", "atomic-positiveinteger-whitespace-NISTXML-SV-IV-atomic-positiveInteger-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_positiveInteger_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-positiveInteger-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-positiveInteger-whiteSpace-1-1.xml");
    }
}
