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
public class SchemasOther_2Test extends MultiSchemaTestSupport {

    public SchemasOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.schemas");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_minLength002_441() {
        assertCompilationFails("NMTOKENS_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_minLength003_442() throws Exception {
        checkSignature("NMTOKENS_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_minLength004_443() {
        assertCompilationFails("NMTOKENS_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_minLength005_444() {
        assertCompilationFails("NMTOKENS_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void NMTOKENS_minLength006_445() {
        assertCompilationFails("NMTOKENS_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKENS_minLength007_446() throws Exception {
        checkSignature("NMTOKENS_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_enumeration001_431() {
        assertCompilationFails("NMTOKEN_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_enumeration002_432() throws Exception {
        checkSignature("NMTOKEN_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length001_411() {
        assertCompilationFails("NMTOKEN_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length002_412() {
        assertCompilationFails("NMTOKEN_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_length003_413() throws Exception {
        checkSignature("NMTOKEN_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length004_414() {
        assertCompilationFails("NMTOKEN_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length005_415() {
        assertCompilationFails("NMTOKEN_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length006_416() {
        assertCompilationFails("NMTOKEN_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_length007_417() {
        assertCompilationFails("NMTOKEN_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_maxLength001_425() {
        assertCompilationFails("NMTOKEN_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_maxLength002_426() {
        assertCompilationFails("NMTOKEN_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_maxLength003_427() throws Exception {
        checkSignature("NMTOKEN_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_maxLength004_428() {
        assertCompilationFails("NMTOKEN_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_maxLength005_429() {
        assertCompilationFails("NMTOKEN_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_minLength001_418() {
        assertCompilationFails("NMTOKEN_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_minLength002_419() {
        assertCompilationFails("NMTOKEN_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength003_420() throws Exception {
        checkSignature("NMTOKEN_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_minLength004_421() {
        assertCompilationFails("NMTOKEN_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_minLength005_422() {
        assertCompilationFails("NMTOKEN_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void NMTOKEN_minLength006_423() {
        assertCompilationFails("NMTOKEN_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_minLength007_424() throws Exception {
        checkSignature("NMTOKEN_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NMTOKEN_pattern001_430() throws Exception {
        checkSignature("NMTOKEN_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void NOTATION_enumeration001_320() {
        assertCompilationFails("NOTATION_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_enumeration002_321() throws Exception {
        checkSignature("NOTATION_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void NOTATION_length001_300() {
        assertCompilationFails("NOTATION_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void NOTATION_length002_301() {
        assertCompilationFails("NOTATION_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_length003_302() throws Exception {
        checkSignature("NOTATION_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void NOTATION_length004_303() {
        assertCompilationFails("NOTATION_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void NOTATION_length005_304() {
        assertCompilationFails("NOTATION_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void NOTATION_length006_305() {
        assertCompilationFails("NOTATION_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void NOTATION_length007_306() {
        assertCompilationFails("NOTATION_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void NOTATION_maxLength001_314() {
        assertCompilationFails("NOTATION_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NOTATION_maxLength002_315() {
        assertCompilationFails("NOTATION_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_maxLength003_316() throws Exception {
        checkSignature("NOTATION_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void NOTATION_maxLength004_317() {
        assertCompilationFails("NOTATION_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NOTATION_maxLength005_318() {
        assertCompilationFails("NOTATION_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void NOTATION_minLength001_307() {
        assertCompilationFails("NOTATION_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void NOTATION_minLength002_308() {
        assertCompilationFails("NOTATION_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength003_309() throws Exception {
        checkSignature("NOTATION_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void NOTATION_minLength004_310() {
        assertCompilationFails("NOTATION_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void NOTATION_minLength005_311() {
        assertCompilationFails("NOTATION_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void NOTATION_minLength006_312() {
        assertCompilationFails("NOTATION_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_minLength007_313() throws Exception {
        checkSignature("NOTATION_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NOTATION_pattern001_319() throws Exception {
        checkSignature("NOTATION_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void Name_enumeration001_474() {
        assertCompilationFails("Name_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_enumeration002_475() throws Exception {
        checkSignature("Name_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void Name_length001_454() {
        assertCompilationFails("Name_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void Name_length002_455() {
        assertCompilationFails("Name_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_length003_456() throws Exception {
        checkSignature("Name_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void Name_length004_457() {
        assertCompilationFails("Name_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void Name_length005_458() {
        assertCompilationFails("Name_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void Name_length006_459() {
        assertCompilationFails("Name_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void Name_length007_460() {
        assertCompilationFails("Name_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void Name_maxLength001_468() {
        assertCompilationFails("Name_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void Name_maxLength002_469() {
        assertCompilationFails("Name_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_maxLength003_470() throws Exception {
        checkSignature("Name_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void Name_maxLength004_471() {
        assertCompilationFails("Name_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void Name_maxLength005_472() {
        assertCompilationFails("Name_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void Name_minLength001_461() {
        assertCompilationFails("Name_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void Name_minLength002_462() {
        assertCompilationFails("Name_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength003_463() throws Exception {
        checkSignature("Name_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void Name_minLength004_464() {
        assertCompilationFails("Name_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void Name_minLength005_465() {
        assertCompilationFails("Name_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void Name_minLength006_466() {
        assertCompilationFails("Name_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_minLength007_467() throws Exception {
        checkSignature("Name_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Name_pattern001_473() throws Exception {
        checkSignature("Name_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("negative")
    public void QName_enumeration001_298() {
        assertCompilationFails("QName_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo:fo foo:foo123 foo:fu1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_enumeration002_299() throws Exception {
        checkSignature("QName_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=
     */
    @Test
    @Tag("negative")
    public void QName_length001_278() {
        assertCompilationFails("QName_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void QName_length002_279() {
        assertCompilationFails("QName_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_length003_280() throws Exception {
        checkSignature("QName_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void QName_length004_281() {
        assertCompilationFails("QName_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void QName_length005_282() {
        assertCompilationFails("QName_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void QName_length006_283() {
        assertCompilationFails("QName_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void QName_length007_284() {
        assertCompilationFails("QName_length007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=
     */
    @Test
    @Tag("negative")
    public void QName_maxLength001_292() {
        assertCompilationFails("QName_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=-1
     */
    @Test
    @Tag("negative")
    public void QName_maxLength002_293() {
        assertCompilationFails("QName_maxLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_maxLength003_294() throws Exception {
        checkSignature("QName_maxLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=a
     */
    @Test
    @Tag("negative")
    public void QName_maxLength004_295() {
        assertCompilationFails("QName_maxLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void QName_maxLength005_296() {
        assertCompilationFails("QName_maxLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=
     */
    @Test
    @Tag("negative")
    public void QName_minLength001_285() {
        assertCompilationFails("QName_minLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=-1
     */
    @Test
    @Tag("negative")
    public void QName_minLength002_286() {
        assertCompilationFails("QName_minLength002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength003_287() throws Exception {
        checkSignature("QName_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=a
     */
    @Test
    @Tag("negative")
    public void QName_minLength004_288() {
        assertCompilationFails("QName_minLength004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1e2
     */
    @Test
    @Tag("negative")
    public void QName_minLength005_289() {
        assertCompilationFails("QName_minLength005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and facet=maxLength and value=5
     */
    @Test
    @Tag("negative")
    public void QName_minLength006_290() {
        assertCompilationFails("QName_minLength006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and facet=maxLength and value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength007_291() throws Exception {
        checkSignature("QName_minLength007.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3}
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_pattern001_297() throws Exception {
        checkSignature("QName_pattern001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration001_276() throws Exception {
        checkSignature("anyURI_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo http://www.microsoft.com
     * mailto:davebrow&#64;microsoft.com
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration002_277() throws Exception {
        checkSignature("anyURI_enumeration002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=-1
     */
    @Test
    @Tag("negative")
    public void anyURI_length002_258() {
        assertCompilationFails("anyURI_length002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_length003_259() throws Exception {
        checkSignature("anyURI_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=a
     */
    @Test
    @Tag("negative")
    public void anyURI_length004_260() {
        assertCompilationFails("anyURI_length004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1e2
     */
    @Test
    @Tag("negative")
    public void anyURI_length005_261() {
        assertCompilationFails("anyURI_length005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=minLength and value=1
     */
    @Test
    @Tag("negative")
    public void anyURI_length006_262() {
        assertCompilationFails("anyURI_length006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and facet=maxLength and value=10
     */
    @Test
    @Tag("negative")
    public void anyURI_length007_263() {
        assertCompilationFails("anyURI_length007.xsd");
    }
}
