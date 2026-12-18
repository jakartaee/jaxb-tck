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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.atomic.boolean_.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/atomic/boolean/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#boolean">boolean</a>
 */
public class Boolean__Schema_InstanceTest extends MultiSchemaTestSupport {

    public Boolean__Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.atomic.boolean_.schema_instance");
    }

    /**
     * Type atomic/boolean is restricted by facet pattern with value [1]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-1-1.xml", "atomic-boolean-pattern-NISTXML-SV-IV-atomic-boolean-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-pattern-1.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-1-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet pattern with value false.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-2-1.xml", "atomic-boolean-pattern-1-NISTXML-SV-IV-atomic-boolean-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-pattern-2.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-2-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet pattern with value [1]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-3-1.xml", "atomic-boolean-pattern-2-NISTXML-SV-IV-atomic-boolean-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-pattern-3.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-3-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet pattern with value false.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-4-1.xml", "atomic-boolean-pattern-3-NISTXML-SV-IV-atomic-boolean-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-pattern-4.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-4-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet pattern with value [1]{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-5-1.xml", "atomic-boolean-pattern-4-NISTXML-SV-IV-atomic-boolean-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-pattern-5.xsd",
                "NISTXML-SV-IV-atomic-boolean-pattern-5-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-whiteSpace-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-whiteSpace-1-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-1-1.xml", "atomic-boolean-whitespace-NISTXML-SV-IV-atomic-boolean-whiteSpace-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_whiteSpace_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-whiteSpace-1.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-1-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_1() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-whiteSpace-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-whiteSpace-2-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-whiteSpace-2.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-2-1.xml", "atomic-boolean-whitespace-1-NISTXML-SV-IV-atomic-boolean-whiteSpace-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_whiteSpace_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-whiteSpace-2.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-2-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_2() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-whiteSpace-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-whiteSpace-3-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-whiteSpace-3.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-3-1.xml", "atomic-boolean-whitespace-2-NISTXML-SV-IV-atomic-boolean-whiteSpace-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_whiteSpace_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-whiteSpace-3.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-3-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_3() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-whiteSpace-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-whiteSpace-4-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-whiteSpace-4.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-4-1.xml", "atomic-boolean-whitespace-3-NISTXML-SV-IV-atomic-boolean-whiteSpace-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_whiteSpace_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-whiteSpace-4.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-4-1.xml");
    }

    /**
     * Type atomic/boolean is restricted by facet whiteSpace with value collapse.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-whiteSpace">rf-whiteSpace</a>
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_4() {
        assertCompiles("NISTSchema-SV-IV-atomic-boolean-whiteSpace-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-atomic-boolean-whiteSpace-5-1
     */
    @Test
    @Tag("positive")
    public void atomic_boolean_whiteSpace_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-atomic-boolean-whiteSpace-5.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-5-1.xml", "atomic-boolean-whitespace-4-NISTXML-SV-IV-atomic-boolean-whiteSpace-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void atomic_boolean_whiteSpace_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-atomic-boolean-whiteSpace-5.xsd",
                "NISTXML-SV-IV-atomic-boolean-whiteSpace-5-1.xml");
    }
}
