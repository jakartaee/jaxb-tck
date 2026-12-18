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
public class UnsignedLongTest extends MultiSchemaTestSupport {

    public UnsignedLongTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_enumeration001_844() {
        assertCompilationFails("unsignedLong_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_enumeration002_845() throws Exception {
        checkSignature("unsignedLong_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_fractionDigits001_871() {
        assertCompilationFails("unsignedLong_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_fractionDigits002_872() {
        assertCompilationFails("unsignedLong_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_fractionDigits003_873() throws Exception {
        checkSignature("unsignedLong_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_fractionDigits004_874() throws Exception {
        checkSignature("unsignedLong_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedLong_fractionDigits005_875() {
        assertCompilationFails("unsignedLong_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedLong_fractionDigits006_876() {
        assertCompilationFails("unsignedLong_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_fractionDigits007_877() throws Exception {
        checkSignature("unsignedLong_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedLong_fractionDigits008_878() {
        assertCompilationFails("unsignedLong_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxExclusive001_851() {
        assertCompilationFails("unsignedLong_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxExclusive002_852() throws Exception {
        checkSignature("unsignedLong_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxExclusive003_853() {
        assertCompilationFails("unsignedLong_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=18446744073709551616
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxExclusive004_854() {
        assertCompilationFails("unsignedLong_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxInclusive001_846() {
        assertCompilationFails("unsignedLong_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_maxInclusive002_847() throws Exception {
        checkSignature("unsignedLong_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxInclusive003_848() {
        assertCompilationFails("unsignedLong_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=18446744073709551616
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxInclusive004_849() {
        assertCompilationFails("unsignedLong_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedLong_maxInclusive005_850() {
        assertCompilationFails("unsignedLong_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minExclusive001_860() {
        assertCompilationFails("unsignedLong_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minExclusive002_861() throws Exception {
        checkSignature("unsignedLong_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minExclusive003_862() {
        assertCompilationFails("unsignedLong_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=18446744073709551616
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minExclusive004_863() {
        assertCompilationFails("unsignedLong_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minExclusive005_864() {
        assertCompilationFails("unsignedLong_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minInclusive001_855() {
        assertCompilationFails("unsignedLong_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_minInclusive002_856() throws Exception {
        checkSignature("unsignedLong_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minInclusive003_857() {
        assertCompilationFails("unsignedLong_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=18446744073709551616
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minInclusive004_858() {
        assertCompilationFails("unsignedLong_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_minInclusive005_859() {
        assertCompilationFails("unsignedLong_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_pattern001_843() throws Exception {
        checkSignature("unsignedLong_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedLong_totalDigits001_865() {
        assertCompilationFails("unsignedLong_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedLong_totalDigits002_866() {
        assertCompilationFails("unsignedLong_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void unsignedLong_totalDigits003_867() {
        assertCompilationFails("unsignedLong_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedLong_totalDigits004_868() throws Exception {
        checkSignature("unsignedLong_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedLong_totalDigits005_869() {
        assertCompilationFails("unsignedLong_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedLong_totalDigits006_870() {
        assertCompilationFails("unsignedLong_totalDigits006.xsd");
    }
}
