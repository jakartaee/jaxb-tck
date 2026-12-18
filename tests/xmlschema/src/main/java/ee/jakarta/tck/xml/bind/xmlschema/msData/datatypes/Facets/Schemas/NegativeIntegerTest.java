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
public class NegativeIntegerTest extends MultiSchemaTestSupport {

    public NegativeIntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_enumeration001_605() {
        assertCompilationFails("negativeInteger_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-456 -789 -1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_enumeration002_606() throws Exception {
        checkSignature("negativeInteger_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_fractionDigits001_628() {
        assertCompilationFails("negativeInteger_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void negativeInteger_fractionDigits002_629() {
        assertCompilationFails("negativeInteger_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_fractionDigits003_630() throws Exception {
        checkSignature("negativeInteger_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_fractionDigits004_631() throws Exception {
        checkSignature("negativeInteger_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void negativeInteger_fractionDigits005_632() {
        assertCompilationFails("negativeInteger_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void negativeInteger_fractionDigits006_633() {
        assertCompilationFails("negativeInteger_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_fractionDigits007_634() throws Exception {
        checkSignature("negativeInteger_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void negativeInteger_fractionDigits008_635() {
        assertCompilationFails("negativeInteger_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_maxExclusive001_611() {
        assertCompilationFails("negativeInteger_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxExclusive002_612() throws Exception {
        checkSignature("negativeInteger_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=0
     */
    @Test
    @Tag("negative")
    public void negativeInteger_maxExclusive003_613() {
        assertCompilationFails("negativeInteger_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_maxInclusive001_607() {
        assertCompilationFails("negativeInteger_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_maxInclusive002_608() throws Exception {
        checkSignature("negativeInteger_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=0
     */
    @Test
    @Tag("negative")
    public void negativeInteger_maxInclusive003_609() {
        assertCompilationFails("negativeInteger_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-5 and facet=maxExclusive and value=-5
     */
    @Test
    @Tag("negative")
    public void negativeInteger_maxInclusive004_610() {
        assertCompilationFails("negativeInteger_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minExclusive001_618() {
        assertCompilationFails("negativeInteger_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minExclusive002_619() throws Exception {
        checkSignature("negativeInteger_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=0
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minExclusive003_620() {
        assertCompilationFails("negativeInteger_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1 and facet=maxExclusive and value=-7
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minExclusive004_621() {
        assertCompilationFails("negativeInteger_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minInclusive001_614() {
        assertCompilationFails("negativeInteger_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_minInclusive002_615() throws Exception {
        checkSignature("negativeInteger_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=0
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minInclusive003_616() {
        assertCompilationFails("negativeInteger_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1 and facet=maxInclusive and value=-7
     */
    @Test
    @Tag("negative")
    public void negativeInteger_minInclusive004_617() {
        assertCompilationFails("negativeInteger_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=-\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_pattern001_604() throws Exception {
        checkSignature("negativeInteger_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void negativeInteger_totalDigits001_622() {
        assertCompilationFails("negativeInteger_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void negativeInteger_totalDigits002_623() {
        assertCompilationFails("negativeInteger_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void negativeInteger_totalDigits003_624() {
        assertCompilationFails("negativeInteger_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void negativeInteger_totalDigits004_625() throws Exception {
        checkSignature("negativeInteger_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void negativeInteger_totalDigits005_626() {
        assertCompilationFails("negativeInteger_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void negativeInteger_totalDigits006_627() {
        assertCompilationFails("negativeInteger_totalDigits006.xsd");
    }
}
