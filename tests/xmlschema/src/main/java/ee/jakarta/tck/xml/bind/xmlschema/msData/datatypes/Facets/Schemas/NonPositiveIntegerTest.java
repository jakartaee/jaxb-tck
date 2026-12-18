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
public class NonPositiveIntegerTest extends MultiSchemaTestSupport {

    public NonPositiveIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_enumeration001_573() {
        assertCompilationFails("nonPositiveInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_enumeration002_574() throws Exception {
        checkSignature("nonPositiveInteger_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_fractionDigits001_596() {
        assertCompilationFails("nonPositiveInteger_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_fractionDigits002_597() {
        assertCompilationFails("nonPositiveInteger_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_fractionDigits003_598() throws Exception {
        checkSignature("nonPositiveInteger_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_fractionDigits004_599() throws Exception {
        checkSignature("nonPositiveInteger_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_fractionDigits005_600() {
        assertCompilationFails("nonPositiveInteger_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_fractionDigits006_601() {
        assertCompilationFails("nonPositiveInteger_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_fractionDigits007_602() throws Exception {
        checkSignature("nonPositiveInteger_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_fractionDigits008_603() {
        assertCompilationFails("nonPositiveInteger_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_maxExclusive001_579() {
        assertCompilationFails("nonPositiveInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxExclusive002_580() throws Exception {
        checkSignature("nonPositiveInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_maxExclusive003_581() {
        assertCompilationFails("nonPositiveInteger_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_maxInclusive001_575() {
        assertCompilationFails("nonPositiveInteger_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_maxInclusive002_576() throws Exception {
        checkSignature("nonPositiveInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_maxInclusive003_577() {
        assertCompilationFails("nonPositiveInteger_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-5 and facet=maxExclusive and value=-5
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_maxInclusive004_578() {
        assertCompilationFails("nonPositiveInteger_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minExclusive001_586() {
        assertCompilationFails("nonPositiveInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minExclusive002_587() throws Exception {
        checkSignature("nonPositiveInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minExclusive003_588() {
        assertCompilationFails("nonPositiveInteger_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1 and facet=maxExclusive and value=-7
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minExclusive004_589() {
        assertCompilationFails("nonPositiveInteger_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minInclusive001_582() {
        assertCompilationFails("nonPositiveInteger_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_minInclusive002_583() throws Exception {
        checkSignature("nonPositiveInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minInclusive003_584() {
        assertCompilationFails("nonPositiveInteger_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1 and facet=maxInclusive and value=-7
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_minInclusive004_585() {
        assertCompilationFails("nonPositiveInteger_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=-\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_pattern001_572() throws Exception {
        checkSignature("nonPositiveInteger_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_totalDigits001_590() {
        assertCompilationFails("nonPositiveInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_totalDigits002_591() {
        assertCompilationFails("nonPositiveInteger_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_totalDigits003_592() {
        assertCompilationFails("nonPositiveInteger_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nonPositiveInteger_totalDigits004_593() throws Exception {
        checkSignature("nonPositiveInteger_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_totalDigits005_594() {
        assertCompilationFails("nonPositiveInteger_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void nonPositiveInteger_totalDigits006_595() {
        assertCompilationFails("nonPositiveInteger_totalDigits006.xsd");
    }
}
