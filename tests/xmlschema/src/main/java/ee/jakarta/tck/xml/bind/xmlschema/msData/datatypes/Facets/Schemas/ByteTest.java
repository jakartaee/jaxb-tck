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
public class ByteTest extends MultiSchemaTestSupport {

    public ByteTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void byte_enumeration001_776() {
        assertCompilationFails("byte_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_enumeration002_777() throws Exception {
        checkSignature("byte_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void byte_fractionDigits001_803() {
        assertCompilationFails("byte_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void byte_fractionDigits002_804() {
        assertCompilationFails("byte_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_fractionDigits003_805() throws Exception {
        checkSignature("byte_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_fractionDigits004_806() throws Exception {
        checkSignature("byte_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void byte_fractionDigits005_807() {
        assertCompilationFails("byte_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void byte_fractionDigits006_808() {
        assertCompilationFails("byte_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_fractionDigits007_809() throws Exception {
        checkSignature("byte_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void byte_fractionDigits008_810() {
        assertCompilationFails("byte_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void byte_maxExclusive001_783() {
        assertCompilationFails("byte_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxExclusive002_784() throws Exception {
        checkSignature("byte_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-129
     */
    @Test
    @Tag("negative")
    public void byte_maxExclusive003_785() {
        assertCompilationFails("byte_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=128
     */
    @Test
    @Tag("negative")
    public void byte_maxExclusive004_786() {
        assertCompilationFails("byte_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void byte_maxInclusive001_778() {
        assertCompilationFails("byte_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_maxInclusive002_779() throws Exception {
        checkSignature("byte_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-129
     */
    @Test
    @Tag("negative")
    public void byte_maxInclusive003_780() {
        assertCompilationFails("byte_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=128
     */
    @Test
    @Tag("negative")
    public void byte_maxInclusive004_781() {
        assertCompilationFails("byte_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void byte_maxInclusive005_782() {
        assertCompilationFails("byte_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void byte_minExclusive001_792() {
        assertCompilationFails("byte_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minExclusive002_793() throws Exception {
        checkSignature("byte_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-129
     */
    @Test
    @Tag("negative")
    public void byte_minExclusive003_794() {
        assertCompilationFails("byte_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=128
     */
    @Test
    @Tag("negative")
    public void byte_minExclusive004_795() {
        assertCompilationFails("byte_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void byte_minExclusive005_796() {
        assertCompilationFails("byte_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void byte_minInclusive001_787() {
        assertCompilationFails("byte_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_minInclusive002_788() throws Exception {
        checkSignature("byte_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-129
     */
    @Test
    @Tag("negative")
    public void byte_minInclusive003_789() {
        assertCompilationFails("byte_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=128
     */
    @Test
    @Tag("negative")
    public void byte_minInclusive004_790() {
        assertCompilationFails("byte_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void byte_minInclusive005_791() {
        assertCompilationFails("byte_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_pattern001_775() throws Exception {
        checkSignature("byte_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void byte_totalDigits001_797() {
        assertCompilationFails("byte_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void byte_totalDigits002_798() {
        assertCompilationFails("byte_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void byte_totalDigits003_799() {
        assertCompilationFails("byte_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void byte_totalDigits004_800() throws Exception {
        checkSignature("byte_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void byte_totalDigits005_801() {
        assertCompilationFails("byte_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void byte_totalDigits006_802() {
        assertCompilationFails("byte_totalDigits006.xsd");
    }
}
