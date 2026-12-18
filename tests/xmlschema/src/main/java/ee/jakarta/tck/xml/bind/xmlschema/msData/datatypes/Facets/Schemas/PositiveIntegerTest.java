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
public class PositiveIntegerTest extends MultiSchemaTestSupport {

    public PositiveIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_enumeration001_988() {
        assertCompilationFails("positiveInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=567 1 234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_enumeration002_989() throws Exception {
        checkSignature("positiveInteger_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_fractionDigits001_1011() {
        assertCompilationFails("positiveInteger_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void positiveInteger_fractionDigits002_1012() {
        assertCompilationFails("positiveInteger_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_fractionDigits003_1013() throws Exception {
        checkSignature("positiveInteger_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_fractionDigits004_1014() throws Exception {
        checkSignature("positiveInteger_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void positiveInteger_fractionDigits005_1015() {
        assertCompilationFails("positiveInteger_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void positiveInteger_fractionDigits006_1016() {
        assertCompilationFails("positiveInteger_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_fractionDigits007_1017() throws Exception {
        checkSignature("positiveInteger_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void positiveInteger_fractionDigits008_1018() {
        assertCompilationFails("positiveInteger_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_maxExclusive001_994() {
        assertCompilationFails("positiveInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxExclusive002_995() throws Exception {
        checkSignature("positiveInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=0
     */
    @Test
    @Tag("negative")
    public void positiveInteger_maxExclusive003_996() {
        assertCompilationFails("positiveInteger_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_maxInclusive001_990() {
        assertCompilationFails("positiveInteger_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_maxInclusive002_991() throws Exception {
        checkSignature("positiveInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=0
     */
    @Test
    @Tag("negative")
    public void positiveInteger_maxInclusive003_992() {
        assertCompilationFails("positiveInteger_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void positiveInteger_maxInclusive004_993() {
        assertCompilationFails("positiveInteger_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minExclusive001_1001() {
        assertCompilationFails("positiveInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minExclusive002_1002() throws Exception {
        checkSignature("positiveInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=0
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minExclusive003_1003() {
        assertCompilationFails("positiveInteger_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minExclusive004_1004() {
        assertCompilationFails("positiveInteger_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minInclusive001_997() {
        assertCompilationFails("positiveInteger_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_minInclusive002_998() throws Exception {
        checkSignature("positiveInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=0
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minInclusive003_999() {
        assertCompilationFails("positiveInteger_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void positiveInteger_minInclusive004_1000() {
        assertCompilationFails("positiveInteger_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_pattern001_987() throws Exception {
        checkSignature("positiveInteger_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void positiveInteger_totalDigits001_1005() {
        assertCompilationFails("positiveInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void positiveInteger_totalDigits002_1006() {
        assertCompilationFails("positiveInteger_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void positiveInteger_totalDigits003_1007() {
        assertCompilationFails("positiveInteger_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void positiveInteger_totalDigits004_1008() throws Exception {
        checkSignature("positiveInteger_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void positiveInteger_totalDigits005_1009() {
        assertCompilationFails("positiveInteger_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void positiveInteger_totalDigits006_1010() {
        assertCompilationFails("positiveInteger_totalDigits006.xsd");
    }
}
