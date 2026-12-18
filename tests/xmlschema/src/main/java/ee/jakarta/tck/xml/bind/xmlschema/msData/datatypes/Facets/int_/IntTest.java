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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.int_;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/int/jaxb}.
 */
public class IntTest extends MultiSchemaTestSupport {

    public IntTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.int_");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_enumeration001_1634() throws Exception {
        checkSignature("int_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_enumeration002_1635() throws Exception {
        checkSignature("int_enumeration002.xsd");
    }

    /**
     * Legacy test case: int_enumeration002_1635.v
     */
    @Test
    @Tag("positive")
    public void int_enumeration002_1635_document() throws Exception {
        validDocument("int_enumeration002.xsd",
                "int_enumeration002.xml", "int_enumeration002_1635-int_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_enumeration002_1635_validationCheck() throws Exception {
        validationCheck("int_enumeration002.xsd", "int_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_enumeration003_1636() throws Exception {
        checkSignature("int_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1 and document value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_enumeration004_1637() throws Exception {
        checkSignature("int_enumeration004.xsd");
    }

    /**
     * Legacy test case: int_enumeration004_1637.v
     */
    @Test
    @Tag("positive")
    public void int_enumeration004_1637_document() throws Exception {
        validDocument("int_enumeration004.xsd",
                "int_enumeration004.xml", "int_enumeration004_1637-int_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_enumeration004_1637_validationCheck() throws Exception {
        validationCheck("int_enumeration004.xsd", "int_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive001_1641() throws Exception {
        checkSignature("int_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive002_1642() throws Exception {
        checkSignature("int_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive003_1643() throws Exception {
        checkSignature("int_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: int_maxExclusive003_1643.v
     */
    @Test
    @Tag("positive")
    public void int_maxExclusive003_1643_document() throws Exception {
        validDocument("int_maxExclusive003.xsd",
                "int_maxExclusive003.xml", "int_maxexclusive003_1643-int_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_maxExclusive003_1643_validationCheck() throws Exception {
        validationCheck("int_maxExclusive003.xsd", "int_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : base facet=maxExclusive value=10, derived facet maxExclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive004b_692() {
        assertCompilationFails("int_maxExclusive004b.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=maxInclusive value=10, derived facet maxExclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive004c_693() {
        assertCompilationFails("int_maxExclusive004c.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=maxInclusive value=10, derived facet maxExclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive004d_694() throws Exception {
        checkSignature("int_maxExclusive004d.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=maxInclusive value=10, derived facet maxExclusive value=9
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive004e_695() throws Exception {
        checkSignature("int_maxExclusive004e.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=minInclusive value=10, derived facet maxExclusive value=9
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive004f_696() {
        assertCompilationFails("int_maxExclusive004f.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=minInclusive value=10, derived facet maxExclusive value=11
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive004h_697() throws Exception {
        checkSignature("int_maxExclusive004h.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet=minExclusive value=10, derived facet maxExclusive value=9
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive004i_698() {
        assertCompilationFails("int_maxExclusive004i.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive001_1638() throws Exception {
        checkSignature("int_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: int_maxInclusive001_1638.v
     */
    @Test
    @Tag("positive")
    public void int_maxInclusive001_1638_document() throws Exception {
        validDocument("int_maxInclusive001.xsd",
                "int_maxInclusive001.xml", "int_maxinclusive001_1638-int_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_maxInclusive001_1638_validationCheck() throws Exception {
        validationCheck("int_maxInclusive001.xsd", "int_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive002_1639() throws Exception {
        checkSignature("int_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive003_1640() throws Exception {
        checkSignature("int_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: int_maxInclusive003_1640.v
     */
    @Test
    @Tag("positive")
    public void int_maxInclusive003_1640_document() throws Exception {
        validDocument("int_maxInclusive003.xsd",
                "int_maxInclusive003.xml", "int_maxinclusive003_1640-int_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_maxInclusive003_1640_validationCheck() throws Exception {
        validationCheck("int_maxInclusive003.xsd", "int_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxInclusive value=10, derived facet maxInclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive004a_679() throws Exception {
        checkSignature("int_maxInclusive004a.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxInclusive value=10, derived facet maxInclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive004b_680() {
        assertCompilationFails("int_maxInclusive004b.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet maxInclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive004c_681() {
        assertCompilationFails("int_maxInclusive004c.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet maxInclusive value=10
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive004d_682() {
        assertCompilationFails("int_maxInclusive004d.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet maxInclusive value=9
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive004e_683() throws Exception {
        checkSignature("int_maxInclusive004e.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minInclusive value=10, derived facet maxInclusive value=9
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive004f_684() {
        assertCompilationFails("int_maxInclusive004f.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minInclusive value=10, derived facet maxInclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive004g_685() throws Exception {
        checkSignature("int_maxInclusive004g.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minInclusive value=10, derived facet maxInclusive value=11
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive004h_686() throws Exception {
        checkSignature("int_maxInclusive004h.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minExclusive value=10, derived facet maxInclusive value=11
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive004i_687() throws Exception {
        checkSignature("int_maxInclusive004i.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive001_1649() throws Exception {
        checkSignature("int_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive002_1650() throws Exception {
        checkSignature("int_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive003_1651() throws Exception {
        checkSignature("int_minExclusive003.xsd");
    }

    /**
     * Legacy test case: int_minExclusive003_1651.v
     */
    @Test
    @Tag("positive")
    public void int_minExclusive003_1651_document() throws Exception {
        validDocument("int_minExclusive003.xsd",
                "int_minExclusive003.xml", "int_minexclusive003_1651-int_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minExclusive003_1651_validationCheck() throws Exception {
        validationCheck("int_minExclusive003.xsd", "int_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive004_1652() throws Exception {
        checkSignature("int_minExclusive004.xsd");
    }

    /**
     * Legacy test case: int_minExclusive004_1652.v
     */
    @Test
    @Tag("positive")
    public void int_minExclusive004_1652_document() throws Exception {
        validDocument("int_minExclusive004.xsd",
                "int_minExclusive004.xml", "int_minexclusive004_1652-int_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minExclusive004_1652_validationCheck() throws Exception {
        validationCheck("int_minExclusive004.xsd", "int_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive005_1653() throws Exception {
        checkSignature("int_minExclusive005.xsd");
    }

    /**
     * Legacy test case: int_minExclusive005_1653.v
     */
    @Test
    @Tag("positive")
    public void int_minExclusive005_1653_document() throws Exception {
        validDocument("int_minExclusive005.xsd",
                "int_minExclusive005.xml", "int_minexclusive005_1653-int_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minExclusive005_1653_validationCheck() throws Exception {
        validationCheck("int_minExclusive005.xsd", "int_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=minExclusive value=10, derived facet=minExclusive value=8
     */
    @Test
    @Tag("negative")
    public void int_minExclusive006a_717() {
        assertCompilationFails("int_minExclusive006a.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=minExclusive value=10, derived facet=minExclusive value=11
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive006c_718() throws Exception {
        checkSignature("int_minExclusive006c.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=maxInclusive value=10, derived facet=minExclusive value=9
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive006e_719() throws Exception {
        checkSignature("int_minExclusive006e.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=minInclusive value=10, derived facet=minExclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive006f_720() throws Exception {
        checkSignature("int_minExclusive006f.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=minInclusive value=10, derived facet=minExclusive value=11
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive006g_721() throws Exception {
        checkSignature("int_minExclusive006g.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=maxExclusive value=10, derived facet=minExclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_minExclusive006h_722() {
        assertCompilationFails("int_minExclusive006h.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=maxExclusive value=10, derived facet=minExclusive value=10
     */
    @Test
    @Tag("negative")
    public void int_minExclusive006i_723() {
        assertCompilationFails("int_minExclusive006i.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Base facet=maxExclusive value=10, derived facet=minExclusive value=9
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive006j_724() throws Exception {
        checkSignature("int_minExclusive006j.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive001_1644() throws Exception {
        checkSignature("int_minInclusive001.xsd");
    }

    /**
     * Legacy test case: int_minInclusive001_1644.v
     */
    @Test
    @Tag("positive")
    public void int_minInclusive001_1644_document() throws Exception {
        validDocument("int_minInclusive001.xsd",
                "int_minInclusive001.xml", "int_mininclusive001_1644-int_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minInclusive001_1644_validationCheck() throws Exception {
        validationCheck("int_minInclusive001.xsd", "int_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive002_1645() throws Exception {
        checkSignature("int_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive003_1646() throws Exception {
        checkSignature("int_minInclusive003.xsd");
    }

    /**
     * Legacy test case: int_minInclusive003_1646.v
     */
    @Test
    @Tag("positive")
    public void int_minInclusive003_1646_document() throws Exception {
        validDocument("int_minInclusive003.xsd",
                "int_minInclusive003.xml", "int_mininclusive003_1646-int_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minInclusive003_1646_validationCheck() throws Exception {
        validationCheck("int_minInclusive003.xsd", "int_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive004_1647() throws Exception {
        checkSignature("int_minInclusive004.xsd");
    }

    /**
     * Legacy test case: int_minInclusive004_1647.v
     */
    @Test
    @Tag("positive")
    public void int_minInclusive004_1647_document() throws Exception {
        validDocument("int_minInclusive004.xsd",
                "int_minInclusive004.xml", "int_mininclusive004_1647-int_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minInclusive004_1647_validationCheck() throws Exception {
        validationCheck("int_minInclusive004.xsd", "int_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive005_1648() throws Exception {
        checkSignature("int_minInclusive005.xsd");
    }

    /**
     * Legacy test case: int_minInclusive005_1648.v
     */
    @Test
    @Tag("positive")
    public void int_minInclusive005_1648_document() throws Exception {
        validDocument("int_minInclusive005.xsd",
                "int_minInclusive005.xml", "int_mininclusive005_1648-int_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_minInclusive005_1648_validationCheck() throws Exception {
        validationCheck("int_minInclusive005.xsd", "int_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : base facet minInclusive value=10, derived facet minInclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive006a_704() throws Exception {
        checkSignature("int_minInclusive006a.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minInclusive value=10, derived facet minInclusive value=9
     */
    @Test
    @Tag("negative")
    public void int_minInclusive006b_705() {
        assertCompilationFails("int_minInclusive006b.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxInclusive value=10, derived facet minInclusive value=10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive006c_706() throws Exception {
        checkSignature("int_minInclusive006c.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxInclusive value=10, derived facet minInclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_minInclusive006d_707() {
        assertCompilationFails("int_minInclusive006d.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet minExclusive value=10, derived facet minInclusive value=9
     */
    @Test
    @Tag("negative")
    public void int_minInclusive006f_708() {
        assertCompilationFails("int_minInclusive006f.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet minInclusive value=9
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive006g_709() throws Exception {
        checkSignature("int_minInclusive006g.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet minInclusive value=10
     */
    @Test
    @Tag("negative")
    public void int_minInclusive006h_710() {
        assertCompilationFails("int_minInclusive006h.xsd");
    }

    /**
     * TEST :Facet Schemas for string : base facet maxExclusive value=10, derived facet minInclusive value=11
     */
    @Test
    @Tag("negative")
    public void int_minInclusive006i_711() {
        assertCompilationFails("int_minInclusive006i.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_pattern001_1633() throws Exception {
        checkSignature("int_pattern001.xsd");
    }

    /**
     * Legacy test case: int_pattern001_1633.v
     */
    @Test
    @Tag("positive")
    public void int_pattern001_1633_document() throws Exception {
        validDocument("int_pattern001.xsd", "int_pattern001.xml", "int_pattern001_1633-int_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_pattern001_1633_validationCheck() throws Exception {
        validationCheck("int_pattern001.xsd", "int_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_totalDigits001_1654() throws Exception {
        checkSignature("int_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_totalDigits002_1655() throws Exception {
        checkSignature("int_totalDigits002.xsd");
    }

    /**
     * Legacy test case: int_totalDigits002_1655.v
     */
    @Test
    @Tag("positive")
    public void int_totalDigits002_1655_document() throws Exception {
        validDocument("int_totalDigits002.xsd",
                "int_totalDigits002.xml", "int_totaldigits002_1655-int_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_totalDigits002_1655_validationCheck() throws Exception {
        validationCheck("int_totalDigits002.xsd", "int_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_totalDigits003_1656() throws Exception {
        checkSignature("int_totalDigits003.xsd");
    }

    /**
     * Legacy test case: int_totalDigits003_1656.v
     */
    @Test
    @Tag("positive")
    public void int_totalDigits003_1656_document() throws Exception {
        validDocument("int_totalDigits003.xsd",
                "int_totalDigits003.xml", "int_totaldigits003_1656-int_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int_totalDigits003_1656_validationCheck() throws Exception {
        validationCheck("int_totalDigits003.xsd", "int_totalDigits003.xml");
    }

    /**
     * TEST :Facet Schemas for string : test derived maxExclusive to be equal to the base maxInclusive
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void test111092_1657() throws Exception {
        checkSignature("test111092.xsd");
    }
}
