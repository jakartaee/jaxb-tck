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
public class SchemasOther_3Test extends MultiSchemaTestSupport {

    public SchemasOther_3Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void anyURI_maxLength001_271() {
        assertCompilationFails("anyURI_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void anyURI_maxLength002_272() {
        assertCompilationFails("anyURI_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_maxLength003_273() throws Exception {
        checkSignature("anyURI_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void anyURI_maxLength004_274() {
        assertCompilationFails("anyURI_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void anyURI_maxLength005_275() {
        assertCompilationFails("anyURI_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void anyURI_minLength001_264() {
        assertCompilationFails("anyURI_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void anyURI_minLength002_265() {
        assertCompilationFails("anyURI_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength003_266() throws Exception {
        checkSignature("anyURI_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void anyURI_minLength004_267() {
        assertCompilationFails("anyURI_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void anyURI_minLength005_268() {
        assertCompilationFails("anyURI_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void anyURI_minLength006_269() {
        assertCompilationFails("anyURI_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength007_270() throws Exception {
        checkSignature("anyURI_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_enumeration001_255() throws Exception {
        checkSignature("base64Binary_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=adf789 abcedf 0123456789
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_enumeration002_256() throws Exception {
        checkSignature("base64Binary_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=abc=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_enumeration003_257() throws Exception {
        checkSignature("base64Binary_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void base64Binary_length001_236() {
        assertCompilationFails("base64Binary_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void base64Binary_length002_237() {
        assertCompilationFails("base64Binary_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_length003_238() throws Exception {
        checkSignature("base64Binary_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void base64Binary_length004_239() {
        assertCompilationFails("base64Binary_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void base64Binary_length005_240() {
        assertCompilationFails("base64Binary_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void base64Binary_length006_241() {
        assertCompilationFails("base64Binary_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void base64Binary_length007_242() {
        assertCompilationFails("base64Binary_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void base64Binary_maxLength001_250() {
        assertCompilationFails("base64Binary_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void base64Binary_maxLength002_251() {
        assertCompilationFails("base64Binary_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_maxLength003_252() throws Exception {
        checkSignature("base64Binary_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void base64Binary_maxLength004_253() {
        assertCompilationFails("base64Binary_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void base64Binary_maxLength005_254() {
        assertCompilationFails("base64Binary_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void base64Binary_minLength001_243() {
        assertCompilationFails("base64Binary_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void base64Binary_minLength002_244() {
        assertCompilationFails("base64Binary_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength003_245() throws Exception {
        checkSignature("base64Binary_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void base64Binary_minLength004_246() {
        assertCompilationFails("base64Binary_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void base64Binary_minLength005_247() {
        assertCompilationFails("base64Binary_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void base64Binary_minLength006_248() {
        assertCompilationFails("base64Binary_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void base64Binary_minLength007_249() throws Exception {
        checkSignature("base64Binary_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void dateTime_enumeration001_98() {
        assertCompilationFails("dateTime_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1985-04-12T10:30:00 1985-04-12T12:00:00
     * 1999-07-31T01:00:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_enumeration002_99() throws Exception {
        checkSignature("dateTime_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=2002-01-01T12:01:01.12358
     */
    @Test
    @Tag("positive")
    public void dateTime_enumeration003_100() {
        assertCompiles("dateTime_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void dateTime_maxExclusive001_105() {
        assertCompilationFails("dateTime_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxExclusive002_106() throws Exception {
        checkSignature("dateTime_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void dateTime_maxInclusive001_101() {
        assertCompilationFails("dateTime_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_maxInclusive002_102() throws Exception {
        checkSignature("dateTime_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1985-04-12T10:30:00 and facet=maxExclusive and
     * value=1985-04-12T10:30:00
     */
    @Test
    @Tag("negative")
    public void dateTime_maxInclusive003_103() {
        assertCompilationFails("dateTime_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void dateTime_minExclusive001_110() {
        assertCompilationFails("dateTime_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minExclusive002_111() throws Exception {
        checkSignature("dateTime_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1999-05-12T10:31:00 and facet=maxExclusive and
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("negative")
    public void dateTime_minExclusive003_112() {
        assertCompilationFails("dateTime_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void dateTime_minInclusive001_107() {
        assertCompilationFails("dateTime_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1985-04-12T10:30:00
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_minInclusive002_108() throws Exception {
        checkSignature("dateTime_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1999-05-12T10:31:00 and facet=maxInclusive and
     * value=1981-03-12T10:30:00
     */
    @Test
    @Tag("negative")
    public void dateTime_minInclusive003_109() {
        assertCompilationFails("dateTime_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2}-[0-9]{2}T[0-9]{1,2}:[0-9]{2}:[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void dateTime_pattern001_97() throws Exception {
        checkSignature("dateTime_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void date_enumeration001_129() {
        assertCompilationFails("date_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1999-05-31 1999-07-31 2000-03-10
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_enumeration002_130() throws Exception {
        checkSignature("date_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void date_maxExclusive001_137() {
        assertCompilationFails("date_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxExclusive002_138() throws Exception {
        checkSignature("date_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void date_maxInclusive001_131() {
        assertCompilationFails("date_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_maxInclusive002_132() throws Exception {
        checkSignature("date_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1999-05-31 and facet=maxExclusive and
     * value=1999-05-31
     */
    @Test
    @Tag("negative")
    public void date_maxInclusive003_133() {
        assertCompilationFails("date_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value in derived type greater than in the base
     */
    @Test
    @Tag("negative")
    public void date_maxInclusive007_134() {
        assertCompilationFails("date_maxInclusive007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value in derived type greater than in the base(2)
     */
    @Test
    @Tag("negative")
    public void date_maxInclusive008_135() {
        assertCompilationFails("date_maxInclusive008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void date_minExclusive001_142() {
        assertCompilationFails("date_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minExclusive002_143() throws Exception {
        checkSignature("date_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=2000-05-31 and facet=maxExclusive and
     * value=1999-01-31
     */
    @Test
    @Tag("negative")
    public void date_minExclusive003_144() {
        assertCompilationFails("date_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void date_minInclusive001_139() {
        assertCompilationFails("date_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1999-05-31
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_minInclusive002_140() throws Exception {
        checkSignature("date_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=2000-05-31 and facet=maxInclusive and
     * value=1999-01-31
     */
    @Test
    @Tag("negative")
    public void date_minInclusive003_141() {
        assertCompilationFails("date_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{4}-[0-9]{2}-[0-9]{2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void date_pattern001_128() throws Exception {
        checkSignature("date_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void double_enumeration001_67() {
        assertCompilationFails("double_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_enumeration002_68() throws Exception {
        checkSignature("double_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void double_maxExclusive001_72() {
        assertCompilationFails("double_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxExclusive002_73() throws Exception {
        checkSignature("double_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void double_maxInclusive001_69() {
        assertCompilationFails("double_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_maxInclusive002_70() throws Exception {
        checkSignature("double_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55 and facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("negative")
    public void double_maxInclusive003_71() {
        assertCompilationFails("double_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void double_minExclusive001_77() {
        assertCompilationFails("double_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minExclusive002_78() throws Exception {
        checkSignature("double_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=7.7 and facet=maxExclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void double_minExclusive003_79() {
        assertCompilationFails("double_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void double_minInclusive001_74() {
        assertCompilationFails("double_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_minInclusive002_75() throws Exception {
        checkSignature("double_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=7.7 and facet=maxInclusive and value=1.1
     */
    @Test
    @Tag("negative")
    public void double_minInclusive003_76() {
        assertCompilationFails("double_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[0-9]{0,2}.[0-9]{0,2}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void double_pattern001_66() throws Exception {
        checkSignature("double_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void duration_enumeration001_81() {
        assertCompilationFails("duration_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=P1347Y P1347M P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration002_82() throws Exception {
        checkSignature("duration_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : Duration datatype errors out with a valid value 'P1Y2MT2H'
     */
    @Test
    @Tag("positive")
    public void duration_enumeration003_83() {
        assertCompiles("duration_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : QFE 677 - Duration datatype errors out with a valid value of '0' for any portion
     * of the value ie 'P0Y'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_enumeration004_84() throws Exception {
        checkSignature("duration_enumeration004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void duration_maxExclusive001_88() {
        assertCompilationFails("duration_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxExclusive002_89() throws Exception {
        checkSignature("duration_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void duration_maxInclusive001_85() {
        assertCompilationFails("duration_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_maxInclusive002_86() throws Exception {
        checkSignature("duration_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=P1Y2MT2H and facet=maxExclusive and value=P1Y2MT2H
     */
    @Test
    @Tag("negative")
    public void duration_maxInclusive003_87() {
        assertCompilationFails("duration_maxInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=
     */
    @Test
    @Tag("negative")
    public void duration_minExclusive001_94() {
        assertCompilationFails("duration_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minExclusive002_95() throws Exception {
        checkSignature("duration_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=P2Y3MT2H and facet=maxExclusive and value=P1Y1MT1H
     */
    @Test
    @Tag("negative")
    public void duration_minExclusive003_96() {
        assertCompilationFails("duration_minExclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=
     */
    @Test
    @Tag("negative")
    public void duration_minInclusive001_90() {
        assertCompilationFails("duration_minInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=P1Y2MT2H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_minInclusive002_91() throws Exception {
        checkSignature("duration_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=P2Y3MT2H and facet=maxInclusive and value=P1Y1MT1H
     */
    @Test
    @Tag("negative")
    public void duration_minInclusive003_92() {
        assertCompilationFails("duration_minInclusive003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=P\p{Nd}{1,4}Y\p{Nd}{1,2}MT\p{Nd}{1,2}H
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void duration_pattern001_80() throws Exception {
        checkSignature("duration_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void float_enumeration001_53() {
        assertCompilationFails("float_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=1.1 3.14 2.718
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_enumeration002_54() throws Exception {
        checkSignature("float_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=
     */
    @Test
    @Tag("negative")
    public void float_maxExclusive001_58() {
        assertCompilationFails("float_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxExclusive002_59() throws Exception {
        checkSignature("float_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=
     */
    @Test
    @Tag("negative")
    public void float_maxInclusive001_55() {
        assertCompilationFails("float_maxInclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void float_maxInclusive002_56() throws Exception {
        checkSignature("float_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=5.55 and facet=maxExclusive and value=5.55
     */
    @Test
    @Tag("negative")
    public void float_maxInclusive003_57() {
        assertCompilationFails("float_maxInclusive003.xsd");
    }
}
