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
public class IntTest extends MultiSchemaTestSupport {

    public IntTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void int_enumeration001_673() {
        assertCompilationFails("int_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=-1 0 1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_enumeration002_674() throws Exception {
        checkSignature("int_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=
     */
    @Test
    @Tag("negative")
    public void int_fractionDigits001_731() {
        assertCompilationFails("int_fractionDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void int_fractionDigits002_732() {
        assertCompilationFails("int_fractionDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_fractionDigits003_733() throws Exception {
        checkSignature("int_fractionDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_fractionDigits004_734() throws Exception {
        checkSignature("int_fractionDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=a
     */
    @Test
    @Tag("negative")
    public void int_fractionDigits005_735() {
        assertCompilationFails("int_fractionDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void int_fractionDigits006_736() {
        assertCompilationFails("int_fractionDigits006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=5 and facet=totalDigits and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_fractionDigits007_737() throws Exception {
        checkSignature("int_fractionDigits007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=fractionDigits and value=6 and facet=totalDigits and value=5
     */
    @Test
    @Tag("negative")
    public void int_fractionDigits008_738() {
        assertCompilationFails("int_fractionDigits008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive001_689() {
        assertCompilationFails("int_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxExclusive002_690() throws Exception {
        checkSignature("int_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=-2147483649
     */
    @Test
    @Tag("negative")
    public void int_maxExclusive003_691() {
        assertCompilationFails("int_maxExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive001_675() {
        assertCompilationFails("int_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_maxInclusive002_676() throws Exception {
        checkSignature("int_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=-2147483649
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive003_677() {
        assertCompilationFails("int_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=2147483648
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive004_678() {
        assertCompilationFails("int_maxInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5 and facet=maxExclusive and value=5
     */
    @Test
    @Tag("negative")
    public void int_maxInclusive005_688() {
        assertCompilationFails("int_maxInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void int_minExclusive001_712() {
        assertCompilationFails("int_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minExclusive002_713() throws Exception {
        checkSignature("int_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=-2147483649
     */
    @Test
    @Tag("negative")
    public void int_minExclusive003_714() {
        assertCompilationFails("int_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2147483648
     */
    @Test
    @Tag("negative")
    public void int_minExclusive004_715() {
        assertCompilationFails("int_minExclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7 and facet=maxExclusive and value=1
     */
    @Test
    @Tag("negative")
    public void int_minExclusive005_716() {
        assertCompilationFails("int_minExclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void int_minInclusive001_699() {
        assertCompilationFails("int_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_minInclusive002_700() throws Exception {
        checkSignature("int_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=-2147483649
     */
    @Test
    @Tag("negative")
    public void int_minInclusive003_701() {
        assertCompilationFails("int_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2147483648
     */
    @Test
    @Tag("negative")
    public void int_minInclusive004_702() {
        assertCompilationFails("int_minInclusive004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7 and facet=maxInclusive and value=1
     */
    @Test
    @Tag("negative")
    public void int_minInclusive005_703() {
        assertCompilationFails("int_minInclusive005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_pattern001_672() throws Exception {
        checkSignature("int_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=
     */
    @Test
    @Tag("negative")
    public void int_totalDigits001_725() {
        assertCompilationFails("int_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=-1
     */
    @Test
    @Tag("negative")
    public void int_totalDigits002_726() {
        assertCompilationFails("int_totalDigits002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=0
     */
    @Test
    @Tag("negative")
    public void int_totalDigits003_727() {
        assertCompilationFails("int_totalDigits003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void int_totalDigits004_728() throws Exception {
        checkSignature("int_totalDigits004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=a
     */
    @Test
    @Tag("negative")
    public void int_totalDigits005_729() {
        assertCompilationFails("int_totalDigits005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=1e2
     */
    @Test
    @Tag("negative")
    public void int_totalDigits006_730() {
        assertCompilationFails("int_totalDigits006.xsd");
    }
}
