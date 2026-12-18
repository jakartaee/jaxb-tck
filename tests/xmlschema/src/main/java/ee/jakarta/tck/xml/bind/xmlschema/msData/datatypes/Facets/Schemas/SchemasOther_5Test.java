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
public class SchemasOther_5Test extends MultiSchemaTestSupport {

    public SchemasOther_5Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_length003_370() throws Exception {
        checkSignature("language_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void language_length004_371() {
        assertCompilationFails("language_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void language_length005_372() {
        assertCompilationFails("language_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void language_length006_373() {
        assertCompilationFails("language_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void language_length007_374() {
        assertCompilationFails("language_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void language_maxLength001_382() {
        assertCompilationFails("language_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void language_maxLength002_383() {
        assertCompilationFails("language_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_maxLength003_384() throws Exception {
        checkSignature("language_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void language_maxLength004_385() {
        assertCompilationFails("language_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void language_maxLength005_386() {
        assertCompilationFails("language_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void language_minLength001_375() {
        assertCompilationFails("language_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void language_minLength002_376() {
        assertCompilationFails("language_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength003_377() throws Exception {
        checkSignature("language_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void language_minLength004_378() {
        assertCompilationFails("language_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void language_minLength005_379() {
        assertCompilationFails("language_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void language_minLength006_380() {
        assertCompilationFails("language_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_minLength007_381() throws Exception {
        checkSignature("language_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void language_pattern001_387() throws Exception {
        checkSignature("language_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration001_342() throws Exception {
        checkSignature("normalizedString_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_enumeration002_343() throws Exception {
        checkSignature("normalizedString_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void normalizedString_length001_322() {
        assertCompilationFails("normalizedString_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void normalizedString_length002_323() {
        assertCompilationFails("normalizedString_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_length003_324() throws Exception {
        checkSignature("normalizedString_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void normalizedString_length004_325() {
        assertCompilationFails("normalizedString_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void normalizedString_length005_326() {
        assertCompilationFails("normalizedString_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void normalizedString_length006_327() {
        assertCompilationFails("normalizedString_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void normalizedString_length007_328() {
        assertCompilationFails("normalizedString_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void normalizedString_maxLength001_336() {
        assertCompilationFails("normalizedString_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void normalizedString_maxLength002_337() {
        assertCompilationFails("normalizedString_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_maxLength003_338() throws Exception {
        checkSignature("normalizedString_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void normalizedString_maxLength004_339() {
        assertCompilationFails("normalizedString_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void normalizedString_maxLength005_340() {
        assertCompilationFails("normalizedString_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void normalizedString_minLength001_329() {
        assertCompilationFails("normalizedString_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void normalizedString_minLength002_330() {
        assertCompilationFails("normalizedString_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength003_331() throws Exception {
        checkSignature("normalizedString_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void normalizedString_minLength004_332() {
        assertCompilationFails("normalizedString_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void normalizedString_minLength005_333() {
        assertCompilationFails("normalizedString_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void normalizedString_minLength006_334() {
        assertCompilationFails("normalizedString_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_minLength007_335() throws Exception {
        checkSignature("normalizedString_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void normalizedString_pattern001_341() throws Exception {
        checkSignature("normalizedString_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : XSD: whitespace handling on xs:normalizedString should be replace
     */
    @Test
    @Tag("negative")
    public void normalizedString_whitespace001_344() {
        assertCompilationFails("normalizedString_whitespace001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration001_21() throws Exception {
        checkSignature("string_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo 123 foo123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_enumeration002_22() throws Exception {
        checkSignature("string_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void string_length001_0() {
        assertCompilationFails("string_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void string_length002_1() {
        assertCompilationFails("string_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_length003_2() throws Exception {
        checkSignature("string_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void string_length004_3() {
        assertCompilationFails("string_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void string_length005_4() {
        assertCompilationFails("string_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void string_length006_5() {
        assertCompilationFails("string_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void string_length007_6() {
        assertCompilationFails("string_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void string_maxLength001_15() {
        assertCompilationFails("string_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void string_maxLength002_16() {
        assertCompilationFails("string_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_maxLength003_17() throws Exception {
        checkSignature("string_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and fixed=true, and drived with different value
     */
    @Test
    @Tag("negative")
    public void string_maxLength004_18() {
        assertCompilationFails("string_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and fixed=true, and drived with same value
     */
    @Test
    @Tag("negative")
    public void string_maxLength005_19() {
        assertCompilationFails("string_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void string_minLength001_7() {
        assertCompilationFails("string_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void string_minLength002_8() {
        assertCompilationFails("string_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength003_9() throws Exception {
        checkSignature("string_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void string_minLength004_10() {
        assertCompilationFails("string_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void string_minLength005_11() {
        assertCompilationFails("string_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void string_minLength006_12() {
        assertCompilationFails("string_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_minLength007_13() throws Exception {
        checkSignature("string_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void string_pattern001_20() throws Exception {
        checkSignature("string_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void time_enumeration001_114() {
        assertCompilationFails("time_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=13:20:00-05:00 13:20:00 01:50:40
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_enumeration002_115() throws Exception {
        checkSignature("time_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void time_maxExclusive001_120() {
        assertCompilationFails("time_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxExclusive002_121() throws Exception {
        checkSignature("time_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void time_maxInclusive001_116() {
        assertCompilationFails("time_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_maxInclusive002_117() throws Exception {
        checkSignature("time_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=13:20:00-05:00 and facet=maxExclusive and
     * value=13:20:00-05:00
     */
    @Test
    @Tag("negative")
    public void time_maxInclusive003_118() {
        assertCompilationFails("time_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value in derived greater than the one in the base
     */
    @Test
    @Tag("negative")
    public void time_maxInclusive007_119() {
        assertCompilationFails("time_maxInclusive007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void time_minExclusive001_125() {
        assertCompilationFails("time_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minExclusive002_126() throws Exception {
        checkSignature("time_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=13:20:00-04:00 and facet=maxExclusive and
     * value=10:21:00-05:00
     */
    @Test
    @Tag("negative")
    public void time_minExclusive003_127() {
        assertCompilationFails("time_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void time_minInclusive001_122() {
        assertCompilationFails("time_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=13:20:00-05:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_minInclusive002_123() throws Exception {
        checkSignature("time_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=13:20:00-04:00 and facet=maxInclusive and
     * value=10:21:00-05:00
     */
    @Test
    @Tag("negative")
    public void time_minInclusive003_124() {
        assertCompilationFails("time_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{1,2}:[0-9]{2}:[0-9]{2}-[0-9]{2}:[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void time_pattern001_113() throws Exception {
        checkSignature("time_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration001_365() throws Exception {
        checkSignature("token_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_enumeration002_366() throws Exception {
        checkSignature("token_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void token_length001_345() {
        assertCompilationFails("token_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void token_length002_346() {
        assertCompilationFails("token_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_length003_347() throws Exception {
        checkSignature("token_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void token_length004_348() {
        assertCompilationFails("token_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void token_length005_349() {
        assertCompilationFails("token_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void token_length006_350() {
        assertCompilationFails("token_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void token_length007_351() {
        assertCompilationFails("token_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void token_maxLength001_359() {
        assertCompilationFails("token_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void token_maxLength002_360() {
        assertCompilationFails("token_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_maxLength003_361() throws Exception {
        checkSignature("token_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void token_maxLength004_362() {
        assertCompilationFails("token_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void token_maxLength005_363() {
        assertCompilationFails("token_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void token_minLength001_352() {
        assertCompilationFails("token_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void token_minLength002_353() {
        assertCompilationFails("token_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength003_354() throws Exception {
        checkSignature("token_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void token_minLength004_355() {
        assertCompilationFails("token_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void token_minLength005_356() {
        assertCompilationFails("token_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void token_minLength006_357() {
        assertCompilationFails("token_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_minLength007_358() throws Exception {
        checkSignature("token_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void token_pattern001_364() throws Exception {
        checkSignature("token_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : processing a schema with an invalid whitespace restriction
     */
    @Test
    @Tag("negative")
    public void token_whitespace001_367() {
        assertCompilationFails("token_whitespace001.xsd");
    }
}
