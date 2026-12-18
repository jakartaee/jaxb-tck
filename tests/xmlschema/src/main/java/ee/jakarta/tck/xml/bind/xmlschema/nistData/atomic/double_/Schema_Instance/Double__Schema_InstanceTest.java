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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.double_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/double/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#double">double</a>
 */
public class Double__Schema_InstanceTest extends MultiSchemaTestSupport {

    public Double__Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.double_.schema_instance");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-1-1.xml", "atomic-double-enumeration-NISTXML-SV-IV-atomic-double-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-1-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-2-1.xml", "atomic-double-enumeration-1-NISTXML-SV-IV-atomic-double-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-2-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-3-1.xml", "atomic-double-enumeration-2-NISTXML-SV-IV-atomic-double-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-3-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-4-1.xml", "atomic-double-enumeration-3-NISTXML-SV-IV-atomic-double-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-4-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-5-1.xml", "atomic-double-enumeration-4-NISTXML-SV-IV-atomic-double-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-double-enumeration-5-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-double-enumeration-1.xsd");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-double-enumeration-2.xsd");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-double-enumeration-3.xsd");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-double-enumeration-4.xsd");
    }

    /**
     * Type atomic/double is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-double-enumeration-5.xsd");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}E\-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-double-pattern-1-1.xml", "atomic-double-pattern-NISTXML-SV-IV-atomic-double-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-pattern-1.xsd", "NISTXML-SV-IV-atomic-double-pattern-1-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{4}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-double-pattern-2-1.xml", "atomic-double-pattern-1-NISTXML-SV-IV-atomic-double-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-pattern-2.xsd", "NISTXML-SV-IV-atomic-double-pattern-2-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{8}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-double-pattern-3-1.xml", "atomic-double-pattern-2-NISTXML-SV-IV-atomic-double-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-pattern-3.xsd", "NISTXML-SV-IV-atomic-double-pattern-3-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{12}E\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-double-pattern-4-1.xml", "atomic-double-pattern-3-NISTXML-SV-IV-atomic-double-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-pattern-4.xsd", "NISTXML-SV-IV-atomic-double-pattern-4-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{16}E\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-double-pattern-5-1.xml", "atomic-double-pattern-4-NISTXML-SV-IV-atomic-double-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-pattern-5.xsd", "NISTXML-SV-IV-atomic-double-pattern-5-1.xml");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}E\-\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-double-pattern-1.xsd");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{4}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-double-pattern-2.xsd");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{8}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-double-pattern-3.xsd");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{12}E\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-double-pattern-4.xsd");
    }

    /**
     * Type atomic/double is restricted by facet pattern with value \d{1}\.\d{16}E\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-double-pattern-5.xsd");
    }

    /**
     * Type atomic/double is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_double_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-double-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-double-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_double_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-double-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-double-whiteSpace-1-1.xml", "atomic-double-whitespace-NISTXML-SV-IV-atomic-double-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_double_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-double-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-double-whiteSpace-1-1.xml");
    }
}
