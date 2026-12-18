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
public class UnsignedByteTest extends MultiSchemaTestSupport {

    public UnsignedByteTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_enumeration001_952() {
        assertCompilationFails("unsignedByte_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=0 1 234
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_enumeration002_953() throws Exception {
        checkSignature("unsignedByte_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_fractionDigits001_979() {
        assertCompilationFails("unsignedByte_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_fractionDigits002_980() {
        assertCompilationFails("unsignedByte_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_fractionDigits003_981() throws Exception {
        checkSignature("unsignedByte_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_fractionDigits004_982() throws Exception {
        checkSignature("unsignedByte_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedByte_fractionDigits005_983() {
        assertCompilationFails("unsignedByte_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedByte_fractionDigits006_984() {
        assertCompilationFails("unsignedByte_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_fractionDigits007_985() throws Exception {
        checkSignature("unsignedByte_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedByte_fractionDigits008_986() {
        assertCompilationFails("unsignedByte_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxExclusive001_959() {
        assertCompilationFails("unsignedByte_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxExclusive002_960() throws Exception {
        checkSignature("unsignedByte_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxExclusive003_961() {
        assertCompilationFails("unsignedByte_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=256
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxExclusive004_962() {
        assertCompilationFails("unsignedByte_maxExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxInclusive001_954() {
        assertCompilationFails("unsignedByte_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_maxInclusive002_955() throws Exception {
        checkSignature("unsignedByte_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxInclusive003_956() {
        assertCompilationFails("unsignedByte_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=256
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxInclusive004_957() {
        assertCompilationFails("unsignedByte_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void unsignedByte_maxInclusive005_958() {
        assertCompilationFails("unsignedByte_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minExclusive001_968() {
        assertCompilationFails("unsignedByte_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minExclusive002_969() throws Exception {
        checkSignature("unsignedByte_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minExclusive003_970() {
        assertCompilationFails("unsignedByte_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=256
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minExclusive004_971() {
        assertCompilationFails("unsignedByte_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minExclusive005_972() {
        assertCompilationFails("unsignedByte_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minInclusive001_963() {
        assertCompilationFails("unsignedByte_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_minInclusive002_964() throws Exception {
        checkSignature("unsignedByte_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minInclusive003_965() {
        assertCompilationFails("unsignedByte_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=256
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minInclusive004_966() {
        assertCompilationFails("unsignedByte_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_minInclusive005_967() {
        assertCompilationFails("unsignedByte_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_pattern001_951() throws Exception {
        checkSignature("unsignedByte_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void unsignedByte_totalDigits001_973() {
        assertCompilationFails("unsignedByte_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void unsignedByte_totalDigits002_974() {
        assertCompilationFails("unsignedByte_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void unsignedByte_totalDigits003_975() {
        assertCompilationFails("unsignedByte_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void unsignedByte_totalDigits004_976() throws Exception {
        checkSignature("unsignedByte_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void unsignedByte_totalDigits005_977() {
        assertCompilationFails("unsignedByte_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void unsignedByte_totalDigits006_978() {
        assertCompilationFails("unsignedByte_totalDigits006.xsd");
    }
}
