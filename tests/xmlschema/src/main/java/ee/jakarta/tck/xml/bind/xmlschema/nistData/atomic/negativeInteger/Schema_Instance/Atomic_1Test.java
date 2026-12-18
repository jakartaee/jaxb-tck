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
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.negativeinteger.schema_instance");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-1-1.xml", "atomic-negativeinteger-enumeration-NISTXML-SV-IV-atomic-negativeInteger-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-2-1.xml", "atomic-negativeinteger-enumeration-1-NISTXML-SV-IV-atomic-negativeInteger-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-3-1.xml", "atomic-negativeinteger-enumeration-2-NISTXML-SV-IV-atomic-negativeInteger-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-4-1.xml", "atomic-negativeinteger-enumeration-3-NISTXML-SV-IV-atomic-negativeInteger-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-5-1.xml", "atomic-negativeinteger-enumeration-4-NISTXML-SV-IV-atomic-negativeInteger-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-enumeration-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-enumeration-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-enumeration-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-enumeration-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-enumeration-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-enumeration-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-fractionDigits-1-1.xml", "atomic-negativeinteger-fractiondigits-NISTXML-SV-IV-atomic-negativeInteger-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-1-1.xml", "atomic-negativeinteger-maxexclusive-NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -866521354558973720.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-2-1.xml", "atomic-negativeinteger-maxexclusive-1-NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -184935339155753553.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-3-1.xml", "atomic-negativeinteger-maxexclusive-2-NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -572450131914860271.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-4-1.xml", "atomic-negativeinteger-maxexclusive-3-NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-5-1.xml", "atomic-negativeinteger-maxexclusive-4-NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -466339041882621318.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -954414372192710523.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -367996043905826186.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxExclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-1-1.xml", "atomic-negativeinteger-maxinclusive-NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -922333322214573646.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-2-1.xml", "atomic-negativeinteger-maxinclusive-1-NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -34749374507754505.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-3-1.xml", "atomic-negativeinteger-maxinclusive-2-NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -666057423564200834.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-4-1.xml", "atomic-negativeinteger-maxinclusive-3-NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-5-1.xml", "atomic-negativeinteger-maxinclusive-4-NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -369278887790841392.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -177604717942529411.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -411412970005971434.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet maxInclusive with value -135951110411760890.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-negativeInteger-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-1-1.xml", "atomic-negativeinteger-minexclusive-NISTXML-SV-IV-atomic-negativeInteger-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -435976618086570511.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-2-1.xml", "atomic-negativeinteger-minexclusive-1-NISTXML-SV-IV-atomic-negativeInteger-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -900435039333670416.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-3-1.xml", "atomic-negativeinteger-minexclusive-2-NISTXML-SV-IV-atomic-negativeInteger-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/negativeInteger is restricted by facet minExclusive with value -495295756372066909.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-negativeInteger-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_negativeInteger_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-4-1.xml", "atomic-negativeinteger-minexclusive-3-NISTXML-SV-IV-atomic-negativeInteger-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_negativeInteger_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-negativeInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-negativeInteger-minExclusive-4-1.xml");
    }
}
