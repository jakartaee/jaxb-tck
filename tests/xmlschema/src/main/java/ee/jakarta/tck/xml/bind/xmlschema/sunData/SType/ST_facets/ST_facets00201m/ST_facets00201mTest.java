/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00201m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00201m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00201mTest extends MultiSchemaTestSupport {

    public ST_facets00201mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00201m");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m1() {
        assertCompiles("ST_facets00201m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m1_document() throws Exception {
        validDocument("ST_facets00201m1.xsd", "ST_facets00201m1_p.xml", "st_facets00201m1-ST_facets00201m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m1_validationCheck() throws Exception {
        validationCheck("ST_facets00201m1.xsd", "ST_facets00201m1_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m10() {
        assertCompiles("ST_facets00201m10.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m10_document() throws Exception {
        validDocument("ST_facets00201m10.xsd", "ST_facets00201m10_p.xml", "st_facets00201m10-ST_facets00201m10_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m10_validationCheck() throws Exception {
        validationCheck("ST_facets00201m10.xsd", "ST_facets00201m10_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m11() {
        assertCompiles("ST_facets00201m11.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m11_document() throws Exception {
        validDocument("ST_facets00201m11.xsd", "ST_facets00201m11_p.xml", "st_facets00201m11-ST_facets00201m11_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m11_validationCheck() throws Exception {
        validationCheck("ST_facets00201m11.xsd", "ST_facets00201m11_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m12() {
        assertCompiles("ST_facets00201m12.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m12_document() throws Exception {
        validDocument("ST_facets00201m12.xsd", "ST_facets00201m12_p.xml", "st_facets00201m12-ST_facets00201m12_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m12_validationCheck() throws Exception {
        validationCheck("ST_facets00201m12.xsd", "ST_facets00201m12_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m13() {
        assertCompiles("ST_facets00201m13.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m13_document() throws Exception {
        validDocument("ST_facets00201m13.xsd", "ST_facets00201m13_p.xml", "st_facets00201m13-ST_facets00201m13_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m13_validationCheck() throws Exception {
        validationCheck("ST_facets00201m13.xsd", "ST_facets00201m13_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m14() {
        assertCompiles("ST_facets00201m14.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m14_document() throws Exception {
        validDocument("ST_facets00201m14.xsd", "ST_facets00201m14_p.xml", "st_facets00201m14-ST_facets00201m14_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m14_validationCheck() throws Exception {
        validationCheck("ST_facets00201m14.xsd", "ST_facets00201m14_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m15() {
        assertCompiles("ST_facets00201m15.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m15_document() throws Exception {
        validDocument("ST_facets00201m15.xsd", "ST_facets00201m15_p.xml", "st_facets00201m15-ST_facets00201m15_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m15_validationCheck() throws Exception {
        validationCheck("ST_facets00201m15.xsd", "ST_facets00201m15_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m16() {
        assertCompiles("ST_facets00201m16.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m16_document() throws Exception {
        validDocument("ST_facets00201m16.xsd", "ST_facets00201m16_p.xml", "st_facets00201m16-ST_facets00201m16_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m16_validationCheck() throws Exception {
        validationCheck("ST_facets00201m16.xsd", "ST_facets00201m16_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m2() {
        assertCompiles("ST_facets00201m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m2_document() throws Exception {
        validDocument("ST_facets00201m2.xsd", "ST_facets00201m2_p.xml", "st_facets00201m2-ST_facets00201m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m2_validationCheck() throws Exception {
        validationCheck("ST_facets00201m2.xsd", "ST_facets00201m2_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m3() {
        assertCompiles("ST_facets00201m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m3_document() throws Exception {
        validDocument("ST_facets00201m3.xsd", "ST_facets00201m3_p.xml", "st_facets00201m3-ST_facets00201m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m3_validationCheck() throws Exception {
        validationCheck("ST_facets00201m3.xsd", "ST_facets00201m3_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m4() {
        assertCompiles("ST_facets00201m4.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m4_document() throws Exception {
        validDocument("ST_facets00201m4.xsd", "ST_facets00201m4_p.xml", "st_facets00201m4-ST_facets00201m4_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m4_validationCheck() throws Exception {
        validationCheck("ST_facets00201m4.xsd", "ST_facets00201m4_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m5() {
        assertCompiles("ST_facets00201m5.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m5_document() throws Exception {
        validDocument("ST_facets00201m5.xsd", "ST_facets00201m5_p.xml", "st_facets00201m5-ST_facets00201m5_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m5_validationCheck() throws Exception {
        validationCheck("ST_facets00201m5.xsd", "ST_facets00201m5_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m6() {
        assertCompiles("ST_facets00201m6.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m6_document() throws Exception {
        validDocument("ST_facets00201m6.xsd", "ST_facets00201m6_p.xml", "st_facets00201m6-ST_facets00201m6_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m6_validationCheck() throws Exception {
        validationCheck("ST_facets00201m6.xsd", "ST_facets00201m6_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m7() {
        assertCompiles("ST_facets00201m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m7_document() throws Exception {
        validDocument("ST_facets00201m7.xsd", "ST_facets00201m7_p.xml", "st_facets00201m7-ST_facets00201m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m7_validationCheck() throws Exception {
        validationCheck("ST_facets00201m7.xsd", "ST_facets00201m7_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m8() {
        assertCompiles("ST_facets00201m8.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m8_document() throws Exception {
        validDocument("ST_facets00201m8.xsd", "ST_facets00201m8_p.xml", "st_facets00201m8-ST_facets00201m8_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m8_validationCheck() throws Exception {
        validationCheck("ST_facets00201m8.xsd", "ST_facets00201m8_p.xml");
    }

    /**
     * maxExclusive facet (valid schema)
     *
     * <p>{facets} for each simple type definition are selected from those defined in [XML Schemas: Datatypes].
     */
    @Test
    @Tag("positive")
    public void st_facets00201m9() {
        assertCompiles("ST_facets00201m9.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void st_facets00201m9_document() throws Exception {
        validDocument("ST_facets00201m9.xsd", "ST_facets00201m9_p.xml", "st_facets00201m9-ST_facets00201m9_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00201m9_validationCheck() throws Exception {
        validationCheck("ST_facets00201m9.xsd", "ST_facets00201m9_p.xml");
    }
}
