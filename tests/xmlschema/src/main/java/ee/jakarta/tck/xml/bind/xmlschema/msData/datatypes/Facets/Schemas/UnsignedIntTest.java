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
public class UnsignedIntTest extends MultiSchemaTestSupport {

    public UnsignedIntTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_enumeration001_880() {
        assertCompilationFails("unsignedInt_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_enumeration002_881() throws Exception {
        checkSignature("unsignedInt_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_fractionDigits001_907() {
        assertCompilationFails("unsignedInt_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_fractionDigits002_908() {
        assertCompilationFails("unsignedInt_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_fractionDigits003_909() throws Exception {
        checkSignature("unsignedInt_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_fractionDigits004_910() throws Exception {
        checkSignature("unsignedInt_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedInt_fractionDigits005_911() {
        assertCompilationFails("unsignedInt_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedInt_fractionDigits006_912() {
        assertCompilationFails("unsignedInt_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_fractionDigits007_913() throws Exception {
        checkSignature("unsignedInt_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedInt_fractionDigits008_914() {
        assertCompilationFails("unsignedInt_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxExclusive001_887() {
        assertCompilationFails("unsignedInt_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxExclusive002_888() throws Exception {
        checkSignature("unsignedInt_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxExclusive003_889() {
        assertCompilationFails("unsignedInt_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=4294967296
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxExclusive004_890() {
        assertCompilationFails("unsignedInt_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxInclusive001_882() {
        assertCompilationFails("unsignedInt_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_maxInclusive002_883() throws Exception {
        checkSignature("unsignedInt_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxInclusive003_884() {
        assertCompilationFails("unsignedInt_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=4294967296
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxInclusive004_885() {
        assertCompilationFails("unsignedInt_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedInt_maxInclusive005_886() {
        assertCompilationFails("unsignedInt_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minExclusive001_896() {
        assertCompilationFails("unsignedInt_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minExclusive002_897() throws Exception {
        checkSignature("unsignedInt_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minExclusive003_898() {
        assertCompilationFails("unsignedInt_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=4294967296
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minExclusive004_899() {
        assertCompilationFails("unsignedInt_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minExclusive005_900() {
        assertCompilationFails("unsignedInt_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minInclusive001_891() {
        assertCompilationFails("unsignedInt_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_minInclusive002_892() throws Exception {
        checkSignature("unsignedInt_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minInclusive003_893() {
        assertCompilationFails("unsignedInt_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=4294967296
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minInclusive004_894() {
        assertCompilationFails("unsignedInt_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_minInclusive005_895() {
        assertCompilationFails("unsignedInt_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_pattern001_879() throws Exception {
        checkSignature("unsignedInt_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedInt_totalDigits001_901() {
        assertCompilationFails("unsignedInt_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedInt_totalDigits002_902() {
        assertCompilationFails("unsignedInt_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void unsignedInt_totalDigits003_903() {
        assertCompilationFails("unsignedInt_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedInt_totalDigits004_904() throws Exception {
        checkSignature("unsignedInt_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedInt_totalDigits005_905() {
        assertCompilationFails("unsignedInt_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedInt_totalDigits006_906() {
        assertCompilationFails("unsignedInt_totalDigits006.xsd");
    }
}
