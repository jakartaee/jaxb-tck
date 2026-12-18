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
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.nonpositiveinteger.schema_instance");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-1-1.xml", "atomic-nonpositiveinteger-enumeration-NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-2-1.xml", "atomic-nonpositiveinteger-enumeration-1-NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-3-1.xml", "atomic-nonpositiveinteger-enumeration-2-NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-4-1.xml", "atomic-nonpositiveinteger-enumeration-3-NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-5-1.xml", "atomic-nonpositiveinteger-enumeration-4-NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-enumeration-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-enumeration-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-enumeration-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-enumeration-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-enumeration-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-enumeration-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-fractionDigits-1-1.xml", "atomic-nonpositiveinteger-fractiondigits-NISTXML-SV-IV-atomic-nonPositiveInteger-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-1-1.xml", "atomic-nonpositiveinteger-maxexclusive-NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -267691436022826633.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-2-1.xml", "atomic-nonpositiveinteger-maxexclusive-1-NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -64116953963150757.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-3-1.xml", "atomic-nonpositiveinteger-maxexclusive-2-NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -398718969796236887.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-4-1.xml", "atomic-nonpositiveinteger-maxexclusive-3-NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-5-1.xml", "atomic-nonpositiveinteger-maxexclusive-4-NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -999999999999999998.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -698542836566919399.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -730118541643560268.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value -145124311590065779.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-1-1.xml", "atomic-nonpositiveinteger-maxinclusive-NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -63404852978511949.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-2-1.xml", "atomic-nonpositiveinteger-maxinclusive-1-NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -78303033269241706.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-3-1.xml", "atomic-nonpositiveinteger-maxinclusive-2-NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -686635117591375964.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-4-1.xml", "atomic-nonpositiveinteger-maxinclusive-3-NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-5-1.xml", "atomic-nonpositiveinteger-maxinclusive-4-NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -593437050761786099.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -923171155172606060.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -850796917225226100.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet maxInclusive with value -196913225599862462.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-nonPositiveInteger-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -999999999999999999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-1-1.xml", "atomic-nonpositiveinteger-minexclusive-NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -482054947069493477.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-2-1.xml", "atomic-nonpositiveinteger-minexclusive-1-NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -406392790344449528.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-3-1.xml", "atomic-nonpositiveinteger-minexclusive-2-NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/nonPositiveInteger is restricted by facet minExclusive with value -594976296252018754.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_nonPositiveInteger_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-4-1.xml", "atomic-nonpositiveinteger-minexclusive-3-NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_nonPositiveInteger_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-nonPositiveInteger-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-nonPositiveInteger-minExclusive-4-1.xml");
    }
}
