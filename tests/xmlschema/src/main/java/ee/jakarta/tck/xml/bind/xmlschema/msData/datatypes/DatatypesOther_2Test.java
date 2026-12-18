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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/jaxb}.
 */
public class DatatypesOther_2Test extends MultiSchemaTestSupport {

    public DatatypesOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes");
    }

    /**
     * TEST :Facet Schemas for string : value=- - -29
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay002_2056() throws Exception {
        checkSignature("gDay.xsd");
    }

    /**
     * Legacy test case: gDay002_2056.v
     */
    @Test
    @Tag("positive")
    public void gDay002_2056_document() throws Exception {
        validDocument("gDay.xsd", "gDay002.xml", "gday002_2056-gDay002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay002_2056_validationCheck() throws Exception {
        validationCheck("gDay.xsd", "gDay002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=- - -15-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay003_2057() throws Exception {
        checkSignature("gDay.xsd");
    }

    /**
     * Legacy test case: gDay003_2057.v
     */
    @Test
    @Tag("positive")
    public void gDay003_2057_document() throws Exception {
        validDocument("gDay.xsd", "gDay003.xml", "gday003_2057-gDay003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gDay003_2057_validationCheck() throws Exception {
        validationCheck("gDay.xsd", "gDay003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=- -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay004_2058() throws Exception {
        checkSignature("gDay.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay005_2059() throws Exception {
        checkSignature("gDay.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth001_2060() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth002_2061() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * Legacy test case: gMonth002_2061.v
     */
    @Test
    @Tag("positive")
    public void gMonth002_2061_document() throws Exception {
        validDocument("gMonth.xsd", "gMonth002.xml", "gmonth002_2061-gMonth002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth002_2061_validationCheck() throws Exception {
        validationCheck("gMonth.xsd", "gMonth002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth003_2062() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- -05- - -05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth004_2063() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * Legacy test case: gMonth004_2063.v
     */
    @Test
    @Tag("positive")
    public void gMonth004_2063_document() throws Exception {
        validDocument("gMonth.xsd", "gMonth004.xml", "gmonth004_2063-gMonth004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonth004_2063_validationCheck() throws Exception {
        validationCheck("gMonth.xsd", "gMonth004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05-10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth005_2064() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- -3- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth006_2065() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- -15- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth007_2066() throws Exception {
        checkSignature("gMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay001_2049() throws Exception {
        checkSignature("gMonthDay.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay002_2050() throws Exception {
        checkSignature("gMonthDay.xsd");
    }

    /**
     * Legacy test case: gMonthDay002_2050.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay002_2050_document() throws Exception {
        validDocument("gMonthDay.xsd", "gMonthDay002.xml", "gmonthday002_2050-gMonthDay002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay002_2050_validationCheck() throws Exception {
        validationCheck("gMonthDay.xsd", "gMonthDay002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=- -03-15-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay003_2051() throws Exception {
        checkSignature("gMonthDay.xsd");
    }

    /**
     * Legacy test case: gMonthDay003_2051.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay003_2051_document() throws Exception {
        validDocument("gMonthDay.xsd", "gMonthDay003.xml", "gmonthday003_2051-gMonthDay003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay003_2051_validationCheck() throws Exception {
        validationCheck("gMonthDay.xsd", "gMonthDay003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=- -02-29
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay004_2052() throws Exception {
        checkSignature("gMonthDay.xsd");
    }

    /**
     * Legacy test case: gMonthDay004_2052.v
     */
    @Test
    @Tag("positive")
    public void gMonthDay004_2052_document() throws Exception {
        validDocument("gMonthDay.xsd", "gMonthDay004.xml", "gmonthday004_2052-gMonthDay004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gMonthDay004_2052_validationCheck() throws Exception {
        validationCheck("gMonthDay.xsd", "gMonthDay004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=- - -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay005_2053() throws Exception {
        checkSignature("gMonthDay.xsd");
    }

    /**
     * TEST :Facet Schemas for string : gMonthDay should disallow "--02-30" and "--02-31"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay006_2054() throws Exception {
        checkSignature("datatypes.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear001_2045() throws Exception {
        checkSignature("gYear.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear002_2046() throws Exception {
        checkSignature("gYear.xsd");
    }

    /**
     * Legacy test case: gYear002_2046.v
     */
    @Test
    @Tag("positive")
    public void gYear002_2046_document() throws Exception {
        validDocument("gYear.xsd", "gYear002.xml", "gyear002_2046-gYear002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear002_2046_validationCheck() throws Exception {
        validationCheck("gYear.xsd", "gYear002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=2000-00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear005_2047() throws Exception {
        checkSignature("gYear.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear006_2048() throws Exception {
        checkSignature("gYear.xsd");
    }

    /**
     * Legacy test case: gYear006_2048.v
     */
    @Test
    @Tag("positive")
    public void gYear006_2048_document() throws Exception {
        validDocument("gYear.xsd", "gYear006.xml", "gyear006_2048-gYear006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYear006_2048_validationCheck() throws Exception {
        validationCheck("gYear.xsd", "gYear006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth001_2040() throws Exception {
        checkSignature("gYearMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth002_2041() throws Exception {
        checkSignature("gYearMonth.xsd");
    }

    /**
     * Legacy test case: gYearMonth002_2041.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth002_2041_document() throws Exception {
        validDocument("gYearMonth.xsd", "gYearMonth002.xml", "gyearmonth002_2041-gYearMonth002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth002_2041_validationCheck() throws Exception {
        validationCheck("gYearMonth.xsd", "gYearMonth002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-10-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth003_2042() throws Exception {
        checkSignature("gYearMonth.xsd");
    }

    /**
     * Legacy test case: gYearMonth003_2042.v
     */
    @Test
    @Tag("positive")
    public void gYearMonth003_2042_document() throws Exception {
        validDocument("gYearMonth.xsd", "gYearMonth003.xml", "gyearmonth003_2042-gYearMonth003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void gYearMonth003_2042_validationCheck() throws Exception {
        validationCheck("gYearMonth.xsd", "gYearMonth003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=1999-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth004_2043() throws Exception {
        checkSignature("gYearMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=99-10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth006_2044() throws Exception {
        checkSignature("gYearMonth.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary001_2067() throws Exception {
        checkSignature("hexBinary.xsd");
    }

    /**
     * Legacy test case: hexBinary001_2067.v
     */
    @Test
    @Tag("positive")
    public void hexBinary001_2067_document() throws Exception {
        validDocument("hexBinary.xsd", "hexBinary001.xml", "hexbinary001_2067-hexBinary001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary001_2067_validationCheck() throws Exception {
        validationCheck("hexBinary.xsd", "hexBinary001.xml");
    }

    /**
     * TEST :Facet Schemas for string : test for simpleType List of hexBinary
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary002_2068() throws Exception {
        checkSignature("hexBinary002.xsd");
    }

    /**
     * Legacy test case: hexBinary002_2068.v
     */
    @Test
    @Tag("positive")
    public void hexBinary002_2068_document() throws Exception {
        validDocument("hexBinary002.xsd", "hexBinary002.xml", "hexbinary002_2068-hexBinary002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary002_2068_validationCheck() throws Exception {
        validationCheck("hexBinary002.xsd", "hexBinary002.xml");
    }

    /**
     * TEST :Facet Schemas for string : Test for HexBinary value with whitespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary003_2069() throws Exception {
        checkSignature("hexBinary.xsd");
    }

    /**
     * Legacy test case: hexBinary003_2069.v
     */
    @Test
    @Tag("positive")
    public void hexBinary003_2069_document() throws Exception {
        validDocument("hexBinary.xsd", "hexBinary003.xml", "hexbinary003_2069-hexBinary003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void hexBinary003_2069_validationCheck() throws Exception {
        validationCheck("hexBinary.xsd", "hexBinary003.xml");
    }

    /**
     * TEST :Facet Schemas for string : Test for HexBinary value with whitespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary004_2070() throws Exception {
        checkSignature("hexBinary.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int001_2176() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int002_2177() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * Legacy test case: int002_2177.v
     */
    @Test
    @Tag("positive")
    public void int002_2177_document() throws Exception {
        validDocument("int.xsd", "int002.xml", "int002_2177-int002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int002_2177_validationCheck() throws Exception {
        validationCheck("int.xsd", "int002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int003_2178() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * Legacy test case: int003_2178.v
     */
    @Test
    @Tag("positive")
    public void int003_2178_document() throws Exception {
        validDocument("int.xsd", "int003.xml", "int003_2178-int003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int003_2178_validationCheck() throws Exception {
        validationCheck("int.xsd", "int003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=+1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int004_2179() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * Legacy test case: int004_2179.v
     */
    @Test
    @Tag("positive")
    public void int004_2179_document() throws Exception {
        validDocument("int.xsd", "int004.xml", "int004_2179-int004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int004_2179_validationCheck() throws Exception {
        validationCheck("int.xsd", "int004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=2147483647
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int005_2180() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * Legacy test case: int005_2180.v
     */
    @Test
    @Tag("positive")
    public void int005_2180_document() throws Exception {
        validDocument("int.xsd", "int005.xml", "int005_2180-int005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int005_2180_validationCheck() throws Exception {
        validationCheck("int.xsd", "int005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=2147483648
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int006_2181() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=-2147483648
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int007_2182() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * Legacy test case: int007_2182.v
     */
    @Test
    @Tag("positive")
    public void int007_2182_document() throws Exception {
        validDocument("int.xsd", "int007.xml", "int007_2182-int007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void int007_2182_validationCheck() throws Exception {
        validationCheck("int.xsd", "int007.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=-2147483649
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int008_2183() throws Exception {
        checkSignature("int.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language001_2102() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * TEST :Facet Schemas for string : value=EN
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language002_2103() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language002_2103.v
     */
    @Test
    @Tag("positive")
    public void language002_2103_document() throws Exception {
        validDocument("language.xsd", "language002.xml", "language002_2103-language002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language002_2103_validationCheck() throws Exception {
        validationCheck("language.xsd", "language002.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=EN-US
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language003_2104() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language003_2104.v
     */
    @Test
    @Tag("positive")
    public void language003_2104_document() throws Exception {
        validDocument("language.xsd", "language003.xml", "language003_2104-language003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language003_2104_validationCheck() throws Exception {
        validationCheck("language.xsd", "language003.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=en-us
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language004_2105() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language004_2105.v
     */
    @Test
    @Tag("positive")
    public void language004_2105_document() throws Exception {
        validDocument("language.xsd", "language004.xml", "language004_2105-language004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language004_2105_validationCheck() throws Exception {
        validationCheck("language.xsd", "language004.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=en
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language005_2106() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language005_2106.v
     */
    @Test
    @Tag("positive")
    public void language005_2106_document() throws Exception {
        validDocument("language.xsd", "language005.xml", "language005_2106-language005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language005_2106_validationCheck() throws Exception {
        validationCheck("language.xsd", "language005.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=spanish
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language006_2107() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language006_2107.v
     */
    @Test
    @Tag("positive")
    public void language006_2107_document() throws Exception {
        validDocument("language.xsd", "language006.xml", "language006_2107-language006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language006_2107_validationCheck() throws Exception {
        validationCheck("language.xsd", "language006.xml");
    }

    /**
     * TEST :Facet Schemas for string : value=I-en-us
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language007_2108() throws Exception {
        checkSignature("language.xsd");
    }

    /**
     * Legacy test case: language007_2108.v
     */
    @Test
    @Tag("positive")
    public void language007_2108_document() throws Exception {
        validDocument("language.xsd", "language007.xml", "language007_2108-language007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void language007_2108_validationCheck() throws Exception {
        validationCheck("language.xsd", "language007.xml");
    }
}
