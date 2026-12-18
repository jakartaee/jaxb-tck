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
public class LongTest extends MultiSchemaTestSupport {

    public LongTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void long_enumeration001_637() {
        assertCompilationFails("long_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_enumeration002_638() throws Exception {
        checkSignature("long_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void long_fractionDigits001_664() {
        assertCompilationFails("long_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void long_fractionDigits002_665() {
        assertCompilationFails("long_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_fractionDigits003_666() throws Exception {
        checkSignature("long_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_fractionDigits004_667() throws Exception {
        checkSignature("long_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void long_fractionDigits005_668() {
        assertCompilationFails("long_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void long_fractionDigits006_669() {
        assertCompilationFails("long_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_fractionDigits007_670() throws Exception {
        checkSignature("long_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void long_fractionDigits008_671() {
        assertCompilationFails("long_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void long_maxExclusive001_644() {
        assertCompilationFails("long_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxExclusive002_645() throws Exception {
        checkSignature("long_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-9223372036854775809
     */
    @Test
    @Tag("negative")
    public void long_maxExclusive003_646() {
        assertCompilationFails("long_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=9223372036854775808
     */
    @Test
    @Tag("negative")
    public void long_maxExclusive004_647() {
        assertCompilationFails("long_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void long_maxInclusive001_639() {
        assertCompilationFails("long_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_maxInclusive002_640() throws Exception {
        checkSignature("long_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-9223372036854775809
     */
    @Test
    @Tag("negative")
    public void long_maxInclusive003_641() {
        assertCompilationFails("long_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=9223372036854775808
     */
    @Test
    @Tag("negative")
    public void long_maxInclusive004_642() {
        assertCompilationFails("long_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void long_maxInclusive005_643() {
        assertCompilationFails("long_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void long_minExclusive001_653() {
        assertCompilationFails("long_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minExclusive002_654() throws Exception {
        checkSignature("long_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-9223372036854775809
     */
    @Test
    @Tag("negative")
    public void long_minExclusive003_655() {
        assertCompilationFails("long_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=9223372036854775808
     */
    @Test
    @Tag("negative")
    public void long_minExclusive004_656() {
        assertCompilationFails("long_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void long_minExclusive005_657() {
        assertCompilationFails("long_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void long_minInclusive001_648() {
        assertCompilationFails("long_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_minInclusive002_649() throws Exception {
        checkSignature("long_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-9223372036854775809
     */
    @Test
    @Tag("negative")
    public void long_minInclusive003_650() {
        assertCompilationFails("long_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=9223372036854775808
     */
    @Test
    @Tag("negative")
    public void long_minInclusive004_651() {
        assertCompilationFails("long_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void long_minInclusive005_652() {
        assertCompilationFails("long_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_pattern001_636() throws Exception {
        checkSignature("long_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void long_totalDigits001_658() {
        assertCompilationFails("long_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void long_totalDigits002_659() {
        assertCompilationFails("long_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void long_totalDigits003_660() {
        assertCompilationFails("long_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void long_totalDigits004_661() throws Exception {
        checkSignature("long_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void long_totalDigits005_662() {
        assertCompilationFails("long_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void long_totalDigits006_663() {
        assertCompilationFails("long_totalDigits006.xsd");
    }
}
