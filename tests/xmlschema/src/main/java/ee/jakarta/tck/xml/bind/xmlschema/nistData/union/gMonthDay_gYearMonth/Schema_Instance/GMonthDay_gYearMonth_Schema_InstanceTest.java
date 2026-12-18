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

package ee.jakarta.tck.xml.bind.xmlschema.nistData.union.gMonthDay_gYearMonth.Schema_Instance;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/nistData/union/gMonthDay-gYearMonth/Schema+Instance/jaxb}.
 *
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#union-datatypes">union-datatypes</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gMonthDay">gMonthDay</a>
 * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#gYearMonth">gYearMonth</a>
 */
public class GMonthDay_gYearMonth_Schema_InstanceTest extends MultiSchemaTestSupport {

    public GMonthDay_gYearMonth_Schema_InstanceTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.union.gmonthday_gyearmonth.schema_instance");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-1-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-1-1.xml", "union-gmonthday-gyearmonth-enumeration-NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_enumeration_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-1.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-1-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_1() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-2-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-2-1.xml", "union-gmonthday-gyearmonth-enumeration-1-NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_enumeration_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-2.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-2-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_2() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-3-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-3-1.xml", "union-gmonthday-gyearmonth-enumeration-2-NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_enumeration_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-3.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-3-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_3() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-4-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-4-1.xml", "union-gmonthday-gyearmonth-enumeration-3-NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_enumeration_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-4.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-4-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_4() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-5-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-5-1.xml", "union-gmonthday-gyearmonth-enumeration-4-NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_enumeration_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-enumeration-5.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-enumeration-5-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_5() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-enumeration-1.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_6() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-enumeration-2.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_7() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-enumeration-3.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_8() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-enumeration-4.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet enumeration.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-enumeration">rf-enumeration</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_enumeration_9() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-enumeration-5.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --\d7-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-1.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-1-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-1-1.xml", "union-gmonthday-gyearmonth-pattern-NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-1-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_pattern_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-1.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-1-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value \d\d65-\d1.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_1() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-2.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-2-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_1_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-2-1.xml", "union-gmonthday-gyearmonth-pattern-1-NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-2-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_pattern_1_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-2.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-2-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --\d2-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_2() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-3.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-3-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_2_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-3-1.xml", "union-gmonthday-gyearmonth-pattern-2-NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-3-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_pattern_2_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-3.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-3-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value 18\d\d-\d0.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_3() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-4.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-4-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_3_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-4-1.xml", "union-gmonthday-gyearmonth-pattern-3-NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-4-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_pattern_3_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-4.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-4-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value 19\d\d-\d9.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_4() {
        assertCompiles("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-5.xsd");
    }

    /**
     * Legacy test case: NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-5-1
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_4_document() throws Exception {
        validDocument("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-5-1.xml", "union-gmonthday-gyearmonth-pattern-4-NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-5-1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void union_gMonthDay_gYearMonth_pattern_4_validationCheck() throws Exception {
        validationCheck("NISTSchema-SV-IV-union-gMonthDay-gYearMonth-pattern-5.xsd",
                "NISTXML-SV-IV-union-gMonthDay-gYearMonth-pattern-5-1.xml");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --0\d-\d4.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_5() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-pattern-1.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --0\d-2\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_6() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-pattern-2.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value \d\d11-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_7() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-pattern-3.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --\d1-0\d.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_8() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-pattern-4.xsd");
    }

    /**
     * Type union/gMonthDay-gYearMonth is restricted by facet pattern with value --0\d-\d7.
     *
     *
     * @see <a href="http://www.w3.org/XML/Group/2002/09/xmlschema-2/datatypes-with-errata.html#rf-pattern">rf-pattern</a>
     */
    @Test
    @Tag("positive")
    public void union_gMonthDay_gYearMonth_pattern_9() {
        assertCompiles("NISTSchema-SV-II-union-gMonthDay-gYearMonth-pattern-5.xsd");
    }
}
