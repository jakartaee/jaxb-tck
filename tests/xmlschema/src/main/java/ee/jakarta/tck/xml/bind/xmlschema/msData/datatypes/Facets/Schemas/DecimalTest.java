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
public class DecimalTest extends MultiSchemaTestSupport {

    public DecimalTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void decimal_enumeration001_24() {
        assertCompilationFails("decimal_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_enumeration002_25() throws Exception {
        checkSignature("decimal_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void decimal_fractionDigits001_44() {
        assertCompilationFails("decimal_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void decimal_fractionDigits002_45() {
        assertCompilationFails("decimal_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_fractionDigits003_46() throws Exception {
        checkSignature("decimal_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_fractionDigits004_47() throws Exception {
        checkSignature("decimal_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void decimal_fractionDigits005_48() {
        assertCompilationFails("decimal_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void decimal_fractionDigits006_49() {
        assertCompilationFails("decimal_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_fractionDigits007_50() throws Exception {
        checkSignature("decimal_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void decimal_fractionDigits008_51() {
        assertCompilationFails("decimal_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void decimal_maxExclusive001_29() {
        assertCompilationFails("decimal_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxExclusive002_30() throws Exception {
        checkSignature("decimal_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void decimal_maxInclusive001_26() {
        assertCompilationFails("decimal_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_maxInclusive002_27() throws Exception {
        checkSignature("decimal_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55 and facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("negative")
    public void decimal_maxInclusive003_28() {
        assertCompilationFails("decimal_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void decimal_minExclusive001_34() {
        assertCompilationFails("decimal_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minExclusive002_35() throws Exception {
        checkSignature("decimal_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7.7 and facet=maxExclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void decimal_minExclusive003_36() {
        assertCompilationFails("decimal_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void decimal_minInclusive001_31() {
        assertCompilationFails("decimal_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_minInclusive002_32() throws Exception {
        checkSignature("decimal_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7.7 and facet=maxInclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void decimal_minInclusive003_33() {
        assertCompilationFails("decimal_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_pattern001_23() throws Exception {
        checkSignature("decimal_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void decimal_totalDigits001_37() {
        assertCompilationFails("decimal_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void decimal_totalDigits002_38() {
        assertCompilationFails("decimal_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void decimal_totalDigits003_39() {
        assertCompilationFails("decimal_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void decimal_totalDigits004_40() throws Exception {
        checkSignature("decimal_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void decimal_totalDigits005_41() {
        assertCompilationFails("decimal_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void decimal_totalDigits006_42() {
        assertCompilationFails("decimal_totalDigits006.xsd");
    }
}
