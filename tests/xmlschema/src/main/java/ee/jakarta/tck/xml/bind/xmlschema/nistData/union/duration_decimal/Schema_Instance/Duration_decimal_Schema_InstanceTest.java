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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.union.duration_decimal.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/union/duration-decimal/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#union-datatypes">union-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#duration">duration</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#decimal">decimal</a>
 */
public class Duration_decimal_Schema_InstanceTest extends MultiSchemaTestSupport {

    public Duration_decimal_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.union.duration_decimal.schema_instance");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-enumeration-1.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-1-1.xml", "union-duration-decimal-enumeration-NISTXML-SV-IV-union-duration-decimal-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-enumeration-1.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-1-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-enumeration-2.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-2-1.xml", "union-duration-decimal-enumeration-1-NISTXML-SV-IV-union-duration-decimal-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-enumeration-2.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-2-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-enumeration-3.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-3-1.xml", "union-duration-decimal-enumeration-2-NISTXML-SV-IV-union-duration-decimal-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-enumeration-3.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-3-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-enumeration-4.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-4-1.xml", "union-duration-decimal-enumeration-3-NISTXML-SV-IV-union-duration-decimal-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-enumeration-4.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-4-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-enumeration-5.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-5-1.xml", "union-duration-decimal-enumeration-4-NISTXML-SV-IV-union-duration-decimal-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-enumeration-5.xsd",
                "NISTXML-SV-IV-union-duration-decimal-enumeration-5-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-enumeration-1.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-enumeration-2.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-enumeration-3.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-enumeration-4.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-enumeration-5.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \-\.\d{5}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-pattern-1.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-1-1.xml", "union-duration-decimal-pattern-NISTXML-SV-IV-union-duration-decimal-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-pattern-1.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-1-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \d{9}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-pattern-2.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-2-1.xml", "union-duration-decimal-pattern-1-NISTXML-SV-IV-union-duration-decimal-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-pattern-2.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-2-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \-\d{10}\.\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-pattern-3.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-3-1.xml", "union-duration-decimal-pattern-2-NISTXML-SV-IV-union-duration-decimal-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-pattern-3.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-3-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value P\d\d47Y\d3M1\dDT\d9H2\dM2\dS.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-pattern-4.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-4-1.xml", "union-duration-decimal-pattern-3-NISTXML-SV-IV-union-duration-decimal-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-pattern-4.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-4-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \-\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-union-duration-decimal-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-duration-decimal-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-duration-decimal-pattern-5.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-5-1.xml", "union-duration-decimal-pattern-4-NISTXML-SV-IV-union-duration-decimal-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_duration_decimal_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-duration-decimal-pattern-5.xsd",
                "NISTXML-SV-IV-union-duration-decimal-pattern-5-1.xml");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \d{6}\.\d{3}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_5() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-pattern-1.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value P17\d\dY0\dM\d6DT\d4H\d2M\d8S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_6() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-pattern-2.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value P19\d\dY0\dM\d2DT\d1H1\dM\d4S.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_7() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-pattern-3.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \-\d{4}\.\d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_8() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-pattern-4.xsd");
    }

    /**
     * Type union/duration-decimal is restricted by facet pattern with value \d{1}.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_duration_decimal_pattern_9() {
        assertCompiles("NISTSchema-SV-II-union-duration-decimal-pattern-5.xsd");
    }
}
