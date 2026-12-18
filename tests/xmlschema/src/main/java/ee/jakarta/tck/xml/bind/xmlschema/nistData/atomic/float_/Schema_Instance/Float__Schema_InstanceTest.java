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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.float_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/float/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#float">float</a>
 */
public class Float__Schema_InstanceTest extends MultiSchemaTestSupport {

    public Float__Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.float_.schema_instance");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-1-1.xml", "atomic-float-enumeration-NISTXML-SV-IV-atomic-float-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-enumeration-1.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-1-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-2-1.xml", "atomic-float-enumeration-1-NISTXML-SV-IV-atomic-float-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-enumeration-2.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-2-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-3-1.xml", "atomic-float-enumeration-2-NISTXML-SV-IV-atomic-float-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-enumeration-3.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-3-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-4-1.xml", "atomic-float-enumeration-3-NISTXML-SV-IV-atomic-float-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-enumeration-4.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-4-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-5-1.xml", "atomic-float-enumeration-4-NISTXML-SV-IV-atomic-float-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-enumeration-5.xsd",
                "NISTXML-SV-IV-atomic-float-enumeration-5-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-atomic-float-enumeration-1.xsd");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-atomic-float-enumeration-2.xsd");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-atomic-float-enumeration-3.xsd");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-atomic-float-enumeration-4.xsd");
    }

    /**
     * Type atomic/float is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-atomic-float-enumeration-5.xsd");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-float-pattern-1-1.xml", "atomic-float-pattern-NISTXML-SV-IV-atomic-float-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-pattern-1.xsd", "NISTXML-SV-IV-atomic-float-pattern-1-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{2}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-float-pattern-2-1.xml", "atomic-float-pattern-1-NISTXML-SV-IV-atomic-float-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-pattern-2.xsd", "NISTXML-SV-IV-atomic-float-pattern-2-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{2}E\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-float-pattern-3-1.xml", "atomic-float-pattern-2-NISTXML-SV-IV-atomic-float-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-pattern-3.xsd", "NISTXML-SV-IV-atomic-float-pattern-3-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{3}E\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-float-pattern-4-1.xml", "atomic-float-pattern-3-NISTXML-SV-IV-atomic-float-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-pattern-4.xsd", "NISTXML-SV-IV-atomic-float-pattern-4-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{7}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-float-pattern-5-1.xml", "atomic-float-pattern-4-NISTXML-SV-IV-atomic-float-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-pattern-5.xsd", "NISTXML-SV-IV-atomic-float-pattern-5-1.xml");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_5() {
        assertCompiles("NISTSchema-SV-II-atomic-float-pattern-1.xsd");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{2}E\-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_6() {
        assertCompiles("NISTSchema-SV-II-atomic-float-pattern-2.xsd");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{2}E\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_7() {
        assertCompiles("NISTSchema-SV-II-atomic-float-pattern-3.xsd");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{3}E\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_8() {
        assertCompiles("NISTSchema-SV-II-atomic-float-pattern-4.xsd");
    }

    /**
     * Type atomic/float is restricted by facet pattern with value \d{1}\.\d{7}E\-\d{2}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_pattern_9() {
        assertCompiles("NISTSchema-SV-II-atomic-float-pattern-5.xsd");
    }

    /**
     * Type atomic/float is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_float_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-float-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-float-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_float_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-float-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-float-whiteSpace-1-1.xml", "atomic-float-whitespace-NISTXML-SV-IV-atomic-float-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_float_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-float-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-float-whiteSpace-1-1.xml");
    }
}
