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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.Schemas;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/Schemas/jaxb}.
 */
public class SchemasOther_4Test extends MultiSchemaTestSupport {

    public SchemasOther_4Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void float_minExclusive001_63() {
        assertCompilationFails("float_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minExclusive002_64() throws Exception {
        checkSignature("float_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7.7 and facet=maxExclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void float_minExclusive003_65() {
        assertCompilationFails("float_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void float_minInclusive001_60() {
        assertCompilationFails("float_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_minInclusive002_61() throws Exception {
        checkSignature("float_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7.7 and facet=maxInclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void float_minInclusive003_62() {
        assertCompilationFails("float_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_pattern001_52() throws Exception {
        checkSignature("float_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void gDay_enumeration001_188() {
        assertCompilationFails("gDay_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- - -15 - - -01 - - -30
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_enumeration002_189() throws Exception {
        checkSignature("gDay_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gDay_maxExclusive001_193() {
        assertCompilationFails("gDay_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxExclusive002_194() throws Exception {
        checkSignature("gDay_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gDay_maxInclusive001_190() {
        assertCompilationFails("gDay_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_maxInclusive002_191() throws Exception {
        checkSignature("gDay_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- - -15 and facet=maxExclusive and value=- - -15
     */
    @Test
    @Tag("negative")
    public void gDay_maxInclusive003_192() {
        assertCompilationFails("gDay_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gDay_minExclusive001_198() {
        assertCompilationFails("gDay_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minExclusive002_199() throws Exception {
        checkSignature("gDay_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- - -30 and facet=maxExclusive and value=- - -01
     */
    @Test
    @Tag("negative")
    public void gDay_minExclusive003_200() {
        assertCompilationFails("gDay_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gDay_minInclusive001_195() {
        assertCompilationFails("gDay_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- - -15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_minInclusive002_196() throws Exception {
        checkSignature("gDay_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- - -30 and facet=maxInclusive and value=- - -01
     */
    @Test
    @Tag("negative")
    public void gDay_minInclusive003_197() {
        assertCompilationFails("gDay_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- - -[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gDay_pattern001_187() throws Exception {
        checkSignature("gDay_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void gMonthDay_enumeration001_174() {
        assertCompilationFails("gMonthDay_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -03-15 - -01-01 - -10-01
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_enumeration002_175() throws Exception {
        checkSignature("gMonthDay_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonthDay_maxExclusive001_179() {
        assertCompilationFails("gMonthDay_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxExclusive002_180() throws Exception {
        checkSignature("gMonthDay_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonthDay_maxInclusive001_176() {
        assertCompilationFails("gMonthDay_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_maxInclusive002_177() throws Exception {
        checkSignature("gMonthDay_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -03-15 and facet=maxExclusive and value=- -03-15
     */
    @Test
    @Tag("negative")
    public void gMonthDay_maxInclusive003_178() {
        assertCompilationFails("gMonthDay_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonthDay_minExclusive001_184() {
        assertCompilationFails("gMonthDay_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minExclusive002_185() throws Exception {
        checkSignature("gMonthDay_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -10-01 and facet=maxExclusive and value=- -01-01
     */
    @Test
    @Tag("negative")
    public void gMonthDay_minExclusive003_186() {
        assertCompilationFails("gMonthDay_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonthDay_minInclusive001_181() {
        assertCompilationFails("gMonthDay_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -03-15
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_minInclusive002_182() throws Exception {
        checkSignature("gMonthDay_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -10-01 and facet=maxInclusive and value=- -01-01
     */
    @Test
    @Tag("negative")
    public void gMonthDay_minInclusive003_183() {
        assertCompilationFails("gMonthDay_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- -[0-9]{2}-[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonthDay_pattern001_173() throws Exception {
        checkSignature("gMonthDay_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void gMonth_enumeration001_202() {
        assertCompilationFails("gMonth_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=- -10- - - -01- - - -11- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_enumeration002_203() throws Exception {
        checkSignature("gMonth_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonth_maxExclusive001_207() {
        assertCompilationFails("gMonth_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxExclusive002_208() throws Exception {
        checkSignature("gMonth_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonth_maxInclusive001_204() {
        assertCompilationFails("gMonth_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_maxInclusive002_205() throws Exception {
        checkSignature("gMonth_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=- -03- - and facet=maxExclusive and value=- -03- -
     */
    @Test
    @Tag("negative")
    public void gMonth_maxInclusive003_206() {
        assertCompilationFails("gMonth_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonth_minExclusive001_212() {
        assertCompilationFails("gMonth_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minExclusive002_213() throws Exception {
        checkSignature("gMonth_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=- -10- - and facet=maxExclusive and value=- -01- -
     */
    @Test
    @Tag("negative")
    public void gMonth_minExclusive003_214() {
        assertCompilationFails("gMonth_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gMonth_minInclusive001_209() {
        assertCompilationFails("gMonth_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -03- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_minInclusive002_210() throws Exception {
        checkSignature("gMonth_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=- -10- - and facet=maxInclusive and value=- -01- -
     */
    @Test
    @Tag("negative")
    public void gMonth_minInclusive003_211() {
        assertCompilationFails("gMonth_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=- -[0-9]{2}- -
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gMonth_pattern001_201() throws Exception {
        checkSignature("gMonth_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void gYearMonth_enumeration001_146() {
        assertCompilationFails("gYearMonth_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2001-03 2000-10 2001-12
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_enumeration002_147() throws Exception {
        checkSignature("gYearMonth_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYearMonth_maxExclusive001_151() {
        assertCompilationFails("gYearMonth_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxExclusive002_152() throws Exception {
        checkSignature("gYearMonth_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYearMonth_maxInclusive001_148() {
        assertCompilationFails("gYearMonth_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_maxInclusive002_149() throws Exception {
        checkSignature("gYearMonth_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2001-03 and facet=maxExclusive and value=2001-03
     */
    @Test
    @Tag("negative")
    public void gYearMonth_maxInclusive003_150() {
        assertCompilationFails("gYearMonth_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYearMonth_minExclusive001_156() {
        assertCompilationFails("gYearMonth_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minExclusive002_157() throws Exception {
        checkSignature("gYearMonth_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2001-12 and facet=maxExclusive and value=2000-12
     */
    @Test
    @Tag("negative")
    public void gYearMonth_minExclusive003_158() {
        assertCompilationFails("gYearMonth_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYearMonth_minInclusive001_153() {
        assertCompilationFails("gYearMonth_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2001-03
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_minInclusive002_154() throws Exception {
        checkSignature("gYearMonth_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2001-12 and facet=maxInclusive and value=2000-12
     */
    @Test
    @Tag("negative")
    public void gYearMonth_minInclusive003_155() {
        assertCompilationFails("gYearMonth_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYearMonth_pattern001_145() throws Exception {
        checkSignature("gYearMonth_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void gYear_enumeration001_160() {
        assertCompilationFails("gYear_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2000 1999 2038
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_enumeration002_161() throws Exception {
        checkSignature("gYear_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYear_maxExclusive001_165() {
        assertCompilationFails("gYear_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxExclusive002_166() throws Exception {
        checkSignature("gYear_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYear_maxInclusive001_162() {
        assertCompilationFails("gYear_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_maxInclusive002_163() throws Exception {
        checkSignature("gYear_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2000 and facet=maxExclusive and value=2000
     */
    @Test
    @Tag("negative")
    public void gYear_maxInclusive003_164() {
        assertCompilationFails("gYear_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYear_minExclusive001_170() {
        assertCompilationFails("gYear_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minExclusive002_171() throws Exception {
        checkSignature("gYear_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2002 and facet=maxExclusive and value=1998
     */
    @Test
    @Tag("negative")
    public void gYear_minExclusive003_172() {
        assertCompilationFails("gYear_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void gYear_minInclusive001_167() {
        assertCompilationFails("gYear_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2000
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_minInclusive002_168() throws Exception {
        checkSignature("gYear_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2002 and facet=maxInclusive and value=1998
     */
    @Test
    @Tag("negative")
    public void gYear_minInclusive003_169() {
        assertCompilationFails("gYear_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void gYear_pattern001_159() throws Exception {
        checkSignature("gYear_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration001_234() throws Exception {
        checkSignature("hexBinary_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 abcedf 0123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_enumeration002_235() throws Exception {
        checkSignature("hexBinary_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void hexBinary_length001_215() {
        assertCompilationFails("hexBinary_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void hexBinary_length002_216() {
        assertCompilationFails("hexBinary_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_length003_217() throws Exception {
        checkSignature("hexBinary_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void hexBinary_length004_218() {
        assertCompilationFails("hexBinary_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void hexBinary_length005_219() {
        assertCompilationFails("hexBinary_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void hexBinary_length006_220() {
        assertCompilationFails("hexBinary_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void hexBinary_length007_221() {
        assertCompilationFails("hexBinary_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void hexBinary_maxLength001_229() {
        assertCompilationFails("hexBinary_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void hexBinary_maxLength002_230() {
        assertCompilationFails("hexBinary_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_maxLength003_231() throws Exception {
        checkSignature("hexBinary_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void hexBinary_maxLength004_232() {
        assertCompilationFails("hexBinary_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void hexBinary_maxLength005_233() {
        assertCompilationFails("hexBinary_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void hexBinary_minLength001_222() {
        assertCompilationFails("hexBinary_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void hexBinary_minLength002_223() {
        assertCompilationFails("hexBinary_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength003_224() throws Exception {
        checkSignature("hexBinary_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void hexBinary_minLength004_225() {
        assertCompilationFails("hexBinary_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void hexBinary_minLength005_226() {
        assertCompilationFails("hexBinary_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void hexBinary_minLength006_227() {
        assertCompilationFails("hexBinary_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void hexBinary_minLength007_228() throws Exception {
        checkSignature("hexBinary_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void language_enumeration001_388() {
        assertCompilationFails("language_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=en fr de
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_enumeration002_389() throws Exception {
        checkSignature("language_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void language_length001_368() {
        assertCompilationFails("language_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void language_length002_369() {
        assertCompilationFails("language_length002.xsd");
    }
}
