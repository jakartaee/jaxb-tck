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
public class SchemasOther_1Test extends MultiSchemaTestSupport {

    public SchemasOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void IDREFS_enumeration001_409() {
        assertCompilationFails("IDREFS_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_enumeration002_410() throws Exception {
        checkSignature("IDREFS_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void IDREFS_length001_390() {
        assertCompilationFails("IDREFS_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREFS_length002_391() {
        assertCompilationFails("IDREFS_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_length003_392() throws Exception {
        checkSignature("IDREFS_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void IDREFS_length004_393() {
        assertCompilationFails("IDREFS_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREFS_length005_394() {
        assertCompilationFails("IDREFS_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_length006_395() throws Exception {
        checkSignature("IDREFS_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void IDREFS_length007_396() {
        assertCompilationFails("IDREFS_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void IDREFS_maxLength001_404() {
        assertCompilationFails("IDREFS_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREFS_maxLength002_405() {
        assertCompilationFails("IDREFS_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_maxLength003_406() throws Exception {
        checkSignature("IDREFS_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void IDREFS_maxLength004_407() {
        assertCompilationFails("IDREFS_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREFS_maxLength005_408() {
        assertCompilationFails("IDREFS_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void IDREFS_minLength001_397() {
        assertCompilationFails("IDREFS_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREFS_minLength002_398() {
        assertCompilationFails("IDREFS_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength003_399() throws Exception {
        checkSignature("IDREFS_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void IDREFS_minLength004_400() {
        assertCompilationFails("IDREFS_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREFS_minLength005_401() {
        assertCompilationFails("IDREFS_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void IDREFS_minLength006_402() {
        assertCompilationFails("IDREFS_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength007_403() throws Exception {
        checkSignature("IDREFS_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void IDREF_enumeration001_540() {
        assertCompilationFails("IDREF_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_enumeration002_541() throws Exception {
        checkSignature("IDREF_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void IDREF_length001_520() {
        assertCompilationFails("IDREF_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREF_length002_521() {
        assertCompilationFails("IDREF_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_length003_522() throws Exception {
        checkSignature("IDREF_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void IDREF_length004_523() {
        assertCompilationFails("IDREF_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREF_length005_524() {
        assertCompilationFails("IDREF_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void IDREF_length006_525() {
        assertCompilationFails("IDREF_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void IDREF_length007_526() {
        assertCompilationFails("IDREF_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void IDREF_maxLength001_534() {
        assertCompilationFails("IDREF_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREF_maxLength002_535() {
        assertCompilationFails("IDREF_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_maxLength003_536() throws Exception {
        checkSignature("IDREF_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void IDREF_maxLength004_537() {
        assertCompilationFails("IDREF_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREF_maxLength005_538() {
        assertCompilationFails("IDREF_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void IDREF_minLength001_527() {
        assertCompilationFails("IDREF_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void IDREF_minLength002_528() {
        assertCompilationFails("IDREF_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength003_529() throws Exception {
        checkSignature("IDREF_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void IDREF_minLength004_530() {
        assertCompilationFails("IDREF_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void IDREF_minLength005_531() {
        assertCompilationFails("IDREF_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void IDREF_minLength006_532() {
        assertCompilationFails("IDREF_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_minLength007_533() throws Exception {
        checkSignature("IDREF_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREF_pattern001_539() throws Exception {
        checkSignature("IDREF_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void ID_enumeration001_518() {
        assertCompilationFails("ID_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_enumeration002_519() throws Exception {
        checkSignature("ID_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void ID_length001_498() {
        assertCompilationFails("ID_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void ID_length002_499() {
        assertCompilationFails("ID_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_length003_500() throws Exception {
        checkSignature("ID_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void ID_length004_501() {
        assertCompilationFails("ID_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void ID_length005_502() {
        assertCompilationFails("ID_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void ID_length006_503() {
        assertCompilationFails("ID_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void ID_length007_504() {
        assertCompilationFails("ID_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void ID_maxLength001_512() {
        assertCompilationFails("ID_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void ID_maxLength002_513() {
        assertCompilationFails("ID_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_maxLength003_514() throws Exception {
        checkSignature("ID_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void ID_maxLength004_515() {
        assertCompilationFails("ID_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void ID_maxLength005_516() {
        assertCompilationFails("ID_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void ID_minLength001_505() {
        assertCompilationFails("ID_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void ID_minLength002_506() {
        assertCompilationFails("ID_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength003_507() throws Exception {
        checkSignature("ID_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void ID_minLength004_508() {
        assertCompilationFails("ID_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void ID_minLength005_509() {
        assertCompilationFails("ID_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void ID_minLength006_510() {
        assertCompilationFails("ID_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_minLength007_511() throws Exception {
        checkSignature("ID_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ID_pattern001_517() throws Exception {
        checkSignature("ID_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void NCName_enumeration001_496() {
        assertCompilationFails("NCName_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_enumeration002_497() throws Exception {
        checkSignature("NCName_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void NCName_length001_476() {
        assertCompilationFails("NCName_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void NCName_length002_477() {
        assertCompilationFails("NCName_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_length003_478() throws Exception {
        checkSignature("NCName_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void NCName_length004_479() {
        assertCompilationFails("NCName_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void NCName_length005_480() {
        assertCompilationFails("NCName_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void NCName_length006_481() {
        assertCompilationFails("NCName_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void NCName_length007_482() {
        assertCompilationFails("NCName_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void NCName_maxLength001_490() {
        assertCompilationFails("NCName_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NCName_maxLength002_491() {
        assertCompilationFails("NCName_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_maxLength003_492() throws Exception {
        checkSignature("NCName_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void NCName_maxLength004_493() {
        assertCompilationFails("NCName_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NCName_maxLength005_494() {
        assertCompilationFails("NCName_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void NCName_minLength001_483() {
        assertCompilationFails("NCName_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NCName_minLength002_484() {
        assertCompilationFails("NCName_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength003_485() throws Exception {
        checkSignature("NCName_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void NCName_minLength004_486() {
        assertCompilationFails("NCName_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NCName_minLength005_487() {
        assertCompilationFails("NCName_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void NCName_minLength006_488() {
        assertCompilationFails("NCName_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_minLength007_489() throws Exception {
        checkSignature("NCName_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NCName_pattern001_495() throws Exception {
        checkSignature("NCName_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_enumeration001_452() {
        assertCompilationFails("NMTOKENS_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_enumeration002_453() throws Exception {
        checkSignature("NMTOKENS_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_length001_433() {
        assertCompilationFails("NMTOKENS_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_length002_434() {
        assertCompilationFails("NMTOKENS_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_length003_435() throws Exception {
        checkSignature("NMTOKENS_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_length004_436() {
        assertCompilationFails("NMTOKENS_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_length005_437() {
        assertCompilationFails("NMTOKENS_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_length006_438() throws Exception {
        checkSignature("NMTOKENS_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_length007_439() {
        assertCompilationFails("NMTOKENS_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_maxLength001_447() {
        assertCompilationFails("NMTOKENS_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_maxLength002_448() {
        assertCompilationFails("NMTOKENS_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_maxLength003_449() throws Exception {
        checkSignature("NMTOKENS_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_maxLength004_450() {
        assertCompilationFails("NMTOKENS_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_maxLength005_451() {
        assertCompilationFails("NMTOKENS_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_minLength001_440() {
        assertCompilationFails("NMTOKENS_minLength001.xsd");
    }
}
