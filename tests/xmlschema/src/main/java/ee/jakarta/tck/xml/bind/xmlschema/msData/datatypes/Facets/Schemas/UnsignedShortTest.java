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
public class UnsignedShortTest extends MultiSchemaTestSupport {

    public UnsignedShortTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_enumeration001_916() {
        assertCompilationFails("unsignedShort_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_enumeration002_917() throws Exception {
        checkSignature("unsignedShort_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_fractionDigits001_943() {
        assertCompilationFails("unsignedShort_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_fractionDigits002_944() {
        assertCompilationFails("unsignedShort_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_fractionDigits003_945() throws Exception {
        checkSignature("unsignedShort_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_fractionDigits004_946() throws Exception {
        checkSignature("unsignedShort_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedShort_fractionDigits005_947() {
        assertCompilationFails("unsignedShort_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedShort_fractionDigits006_948() {
        assertCompilationFails("unsignedShort_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_fractionDigits007_949() throws Exception {
        checkSignature("unsignedShort_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedShort_fractionDigits008_950() {
        assertCompilationFails("unsignedShort_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxExclusive001_923() {
        assertCompilationFails("unsignedShort_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxExclusive002_924() throws Exception {
        checkSignature("unsignedShort_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxExclusive003_925() {
        assertCompilationFails("unsignedShort_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=65536
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxExclusive004_926() {
        assertCompilationFails("unsignedShort_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxInclusive001_918() {
        assertCompilationFails("unsignedShort_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_maxInclusive002_919() throws Exception {
        checkSignature("unsignedShort_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxInclusive003_920() {
        assertCompilationFails("unsignedShort_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=65536
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxInclusive004_921() {
        assertCompilationFails("unsignedShort_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedShort_maxInclusive005_922() {
        assertCompilationFails("unsignedShort_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minExclusive001_932() {
        assertCompilationFails("unsignedShort_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minExclusive002_933() throws Exception {
        checkSignature("unsignedShort_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minExclusive003_934() {
        assertCompilationFails("unsignedShort_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=65536
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minExclusive004_935() {
        assertCompilationFails("unsignedShort_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minExclusive005_936() {
        assertCompilationFails("unsignedShort_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minInclusive001_927() {
        assertCompilationFails("unsignedShort_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_minInclusive002_928() throws Exception {
        checkSignature("unsignedShort_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minInclusive003_929() {
        assertCompilationFails("unsignedShort_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=65536
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minInclusive004_930() {
        assertCompilationFails("unsignedShort_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_minInclusive005_931() {
        assertCompilationFails("unsignedShort_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_pattern001_915() throws Exception {
        checkSignature("unsignedShort_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedShort_totalDigits001_937() {
        assertCompilationFails("unsignedShort_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedShort_totalDigits002_938() {
        assertCompilationFails("unsignedShort_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void unsignedShort_totalDigits003_939() {
        assertCompilationFails("unsignedShort_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedShort_totalDigits004_940() throws Exception {
        checkSignature("unsignedShort_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedShort_totalDigits005_941() {
        assertCompilationFails("unsignedShort_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedShort_totalDigits006_942() {
        assertCompilationFails("unsignedShort_totalDigits006.xsd");
    }
}
