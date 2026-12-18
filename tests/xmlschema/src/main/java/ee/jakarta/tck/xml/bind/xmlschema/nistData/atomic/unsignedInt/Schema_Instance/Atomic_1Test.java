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
public class Atomic_1Test extends MultiSchemaTestSupport {

    public Atomic_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.unsignedint.schema_instance");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-1-1.xml", "atomic-unsignedint-enumeration-NISTXML-SV-IV-atomic-unsignedInt-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-2-1.xml", "atomic-unsignedint-enumeration-1-NISTXML-SV-IV-atomic-unsignedInt-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-3-1.xml", "atomic-unsignedint-enumeration-2-NISTXML-SV-IV-atomic-unsignedInt-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-4-1.xml", "atomic-unsignedint-enumeration-3-NISTXML-SV-IV-atomic-unsignedInt-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-5-1.xml", "atomic-unsignedint-enumeration-4-NISTXML-SV-IV-atomic-unsignedInt-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-enumeration-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-enumeration-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-enumeration-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-enumeration-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-enumeration-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-enumeration-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet fractionDigits with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-fractionDigits">rf-fractionDigits</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_fractionDigits() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-fractionDigits-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-fractionDigits-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_fractionDigits_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-fractionDigits-1-1.xml", "atomic-unsignedint-fractiondigits-NISTXML-SV-IV-atomic-unsignedInt-fractionDigits-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_fractionDigits_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-fractionDigits-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-fractionDigits-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-1-1.xml", "atomic-unsignedint-maxexclusive-NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 339569650.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-2-1.xml", "atomic-unsignedint-maxexclusive-1-NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 1539442072.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-3-1.xml", "atomic-unsignedint-maxexclusive-2-NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 1033689612.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-4-1.xml", "atomic-unsignedint-maxexclusive-3-NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 4294967295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-5-1.xml", "atomic-unsignedint-maxexclusive-4-NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxExclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxExclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxExclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxExclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 3352947019.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxExclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 205769955.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxExclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 1758636711.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxExclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxExclusive with value 4294967295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxExclusive">rf-maxExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxExclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxExclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-1-1.xml", "atomic-unsignedint-maxinclusive-NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxInclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 3323681229.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-2-1.xml", "atomic-unsignedint-maxinclusive-1-NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxInclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 637454996.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-3-1.xml", "atomic-unsignedint-maxinclusive-2-NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxInclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 3479012164.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-4-1.xml", "atomic-unsignedint-maxinclusive-3-NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxInclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-4-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 4294967295.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-5-1.xml", "atomic-unsignedint-maxinclusive-4-NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_maxInclusive_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-maxInclusive-5.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-maxInclusive-5-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_5() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxInclusive-1.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 1116575447.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_6() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxInclusive-2.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 3663158687.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_7() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxInclusive-3.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 1600916644.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_8() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxInclusive-4.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet maxInclusive with value 2354971999.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-maxInclusive">rf-maxInclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_maxInclusive_9() {
        assertCompiles("NISTSchema-SV-II-atomic-unsignedInt-maxInclusive-5.xsd");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minExclusive-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-1-1.xml", "atomic-unsignedint-minexclusive-NISTXML-SV-IV-atomic-unsignedInt-minExclusive-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minExclusive_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-1.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-1-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 72170852.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minExclusive-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-2-1.xml", "atomic-unsignedint-minexclusive-1-NISTXML-SV-IV-atomic-unsignedInt-minExclusive-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minExclusive_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-2.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-2-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 2085810236.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minExclusive-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-3-1.xml", "atomic-unsignedint-minexclusive-2-NISTXML-SV-IV-atomic-unsignedInt-minExclusive-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minExclusive_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-3.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-3-1.xml");
    }

    /**
     * Type atomic/unsignedInt is restricted by facet minExclusive with value 4242349370.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-minExclusive">rf-minExclusive</a>
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-unsignedInt-minExclusive-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_unsignedInt_minExclusive_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-4-1.xml", "atomic-unsignedint-minexclusive-3-NISTXML-SV-IV-atomic-unsignedInt-minExclusive-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_unsignedInt_minExclusive_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-unsignedInt-minExclusive-4.xsd",
                "NISTXML-SV-IV-atomic-unsignedInt-minExclusive-4-1.xml");
    }
}
