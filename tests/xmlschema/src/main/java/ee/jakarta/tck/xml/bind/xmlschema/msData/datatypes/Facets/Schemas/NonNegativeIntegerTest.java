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
public class NonNegativeIntegerTest extends MultiSchemaTestSupport {

    public NonNegativeIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_enumeration001_812() {
        assertCompilationFails("nonNegativeInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=456 789 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_enumeration002_813() throws Exception {
        checkSignature("nonNegativeInteger_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_fractionDigits001_835() {
        assertCompilationFails("nonNegativeInteger_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_fractionDigits002_836() {
        assertCompilationFails("nonNegativeInteger_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_fractionDigits003_837() throws Exception {
        checkSignature("nonNegativeInteger_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_fractionDigits004_838() throws Exception {
        checkSignature("nonNegativeInteger_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_fractionDigits005_839() {
        assertCompilationFails("nonNegativeInteger_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_fractionDigits006_840() {
        assertCompilationFails("nonNegativeInteger_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_fractionDigits007_841() throws Exception {
        checkSignature("nonNegativeInteger_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_fractionDigits008_842() {
        assertCompilationFails("nonNegativeInteger_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_maxExclusive001_818() {
        assertCompilationFails("nonNegativeInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxExclusive002_819() throws Exception {
        checkSignature("nonNegativeInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_maxExclusive003_820() {
        assertCompilationFails("nonNegativeInteger_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_maxInclusive001_814() {
        assertCompilationFails("nonNegativeInteger_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_maxInclusive002_815() throws Exception {
        checkSignature("nonNegativeInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_maxInclusive003_816() {
        assertCompilationFails("nonNegativeInteger_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_maxInclusive004_817() {
        assertCompilationFails("nonNegativeInteger_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minExclusive001_825() {
        assertCompilationFails("nonNegativeInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minExclusive002_826() throws Exception {
        checkSignature("nonNegativeInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minExclusive003_827() {
        assertCompilationFails("nonNegativeInteger_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minExclusive004_828() {
        assertCompilationFails("nonNegativeInteger_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minInclusive001_821() {
        assertCompilationFails("nonNegativeInteger_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_minInclusive002_822() throws Exception {
        checkSignature("nonNegativeInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minInclusive003_823() {
        assertCompilationFails("nonNegativeInteger_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_minInclusive004_824() {
        assertCompilationFails("nonNegativeInteger_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_pattern001_811() throws Exception {
        checkSignature("nonNegativeInteger_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_totalDigits001_829() {
        assertCompilationFails("nonNegativeInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_totalDigits002_830() {
        assertCompilationFails("nonNegativeInteger_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_totalDigits003_831() {
        assertCompilationFails("nonNegativeInteger_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonNegativeInteger_totalDigits004_832() throws Exception {
        checkSignature("nonNegativeInteger_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_totalDigits005_833() {
        assertCompilationFails("nonNegativeInteger_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void nonNegativeInteger_totalDigits006_834() {
        assertCompilationFails("nonNegativeInteger_totalDigits006.xsd");
    }
}
