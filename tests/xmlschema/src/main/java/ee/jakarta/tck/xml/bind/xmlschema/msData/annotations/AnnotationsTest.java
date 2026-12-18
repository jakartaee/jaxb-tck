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

package ee.jakarta.tck.xml.bind.xmlschema.msData.annotations;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/annotations/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAnnotations">cAnnotations</a>
 */
public class AnnotationsTest extends MultiSchemaTestSupport {

    public AnnotationsTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.annotations");
    }

    /**
     * TEST :Annotation Tests : Empty annotation in schema element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA001() {
        assertNoSources("annotA001.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in schema, all, complexType, element element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA002() throws Exception {
        checkSignature("annotA002.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in any, sequence Element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA003() throws Exception {
        checkSignature("annotA003.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in anyAttribute, simpleContent, extension element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA004() throws Exception {
        checkSignature("annotA004.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in appinfo element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA005() {
        assertNoSources("annotA005.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in attribute element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA006() {
        assertNoSources("annotA006.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in attributeGroup element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA007() throws Exception {
        checkSignature("annotA007.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in choice element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA008() throws Exception {
        checkSignature("annotA008.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in complexContent element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA009() throws Exception {
        checkSignature("annotA009.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in field element
     */
    @Test
    @Tag("positive")
    public void annotA011() {
        assertCompiles("annotA011.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in group element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA012() throws Exception {
        checkSignature("annotA012.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in import element
     */
    // Excluded (TCK_Excludes.md, R-49): the schema that this import names (_annotA013.xsd) doesn't exist, so the schema
    // compiler only warns and generates nothing, and the annotation isn't tested. The specification doesn't
    // require that no sources are generated.
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA013() {
        assertNoSources("annotA013.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in include element
     */
    // Excluded (TCK_Excludes.md, R-49): the schema that this include names (_annotA014.xsd) doesn't exist, so the schema
    // compiler only warns and generates nothing, and the annotation isn't tested. The specification doesn't
    // require that no sources are generated.
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA014() {
        assertNoSources("annotA014.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in key element
     */
    @Test
    @Tag("positive")
    public void annotA015() {
        assertCompiles("annotA015.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in keyref element
     */
    @Test
    @Tag("positive")
    public void annotA016() {
        assertCompiles("annotA016.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in list element
     */
    @Test
    @Tag("positive")
    public void annotA017() {
        assertCompiles("annotA017.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in notation element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotA018() {
        assertNoSources("annotA018.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in redefine element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotA019() throws Exception {
        checkSignature("annotA019.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in restriction, simpleType element
     */
    @Test
    @Tag("positive")
    public void annotA020() {
        assertCompiles("annotA020.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in selector element
     */
    @Test
    @Tag("positive")
    public void annotA021() {
        assertCompiles("annotA021.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in union element
     */
    @Test
    @Tag("positive")
    public void annotA022() {
        assertCompiles("annotA022.xsd");
    }

    /**
     * TEST :Annotation Tests : Basic annotation in unique element
     */
    @Test
    @Tag("positive")
    public void annotA023() {
        assertCompiles("annotA023.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation within Annotation
     */
    @Test
    @Tag("negative")
    public void annotB001() {
        assertCompilationFails("annotB001.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation with appinfo's source=""
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotB002() {
        assertNoSources("annotB002.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation with documentation's source=""
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotB003() {
        assertNoSources("annotB003.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the all Element
     */
    @Test
    @Tag("negative")
    public void annotB004() {
        assertCompilationFails("annotB004.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the annotation Element
     */
    @Test
    @Tag("negative")
    public void annotB005() {
        assertCompilationFails("annotB005.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the any Element
     */
    @Test
    @Tag("negative")
    public void annotB006() {
        assertCompilationFails("annotB006.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the anyAttribute Element
     */
    @Test
    @Tag("negative")
    public void annotB007() {
        assertCompilationFails("annotB007.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the appInfo Element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotB008() {
        assertNoSources("annotB008.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the attribute Element
     */
    @Test
    @Tag("negative")
    public void annotB009() {
        assertCompilationFails("annotB009.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the attributeGroup Element
     */
    @Test
    @Tag("negative")
    public void annotB010() {
        assertCompilationFails("annotB010.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the choice Element
     */
    @Test
    @Tag("negative")
    public void annotB011() {
        assertCompilationFails("annotB011.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the complexContent Element
     */
    @Test
    @Tag("negative")
    public void annotB012() {
        assertCompilationFails("annotB012.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the complexType Element
     */
    @Test
    @Tag("negative")
    public void annotB013() {
        assertCompilationFails("annotB013.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the element Element
     */
    @Test
    @Tag("negative")
    public void annotB015() {
        assertCompilationFails("annotB015.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the extension Element
     */
    @Test
    @Tag("negative")
    public void annotB016() {
        assertCompilationFails("annotB016.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the field Element
     */
    @Test
    @Tag("negative")
    public void annotB017() {
        assertCompilationFails("annotB017.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the group Element
     */
    @Test
    @Tag("negative")
    public void annotB018() {
        assertCompilationFails("annotB018.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the import Element
     */
    @Test
    @Tag("negative")
    public void annotB019() {
        assertCompilationFails("annotB019.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the include Element
     */
    @Test
    @Tag("negative")
    public void annotB020() {
        assertCompilationFails("annotB020.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the key Element
     */
    @Test
    @Tag("negative")
    public void annotB021() {
        assertCompilationFails("annotB021.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the keyRef Element
     */
    @Test
    @Tag("negative")
    public void annotB022() {
        assertCompilationFails("annotB022.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the list Element
     */
    @Test
    @Tag("negative")
    public void annotB023() {
        assertCompilationFails("annotB023.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the Notation Element
     */
    @Test
    @Tag("negative")
    public void annotB024() {
        assertCompilationFails("annotB024.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the redefine Element
     */
    @Test
    @Tag("negative")
    public void annotB025() {
        assertCompilationFails("annotB025.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the restriction Element
     */
    @Test
    @Tag("negative")
    public void annotB026() {
        assertCompilationFails("annotB026.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the schema Element
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotB027() {
        assertNoSources("annotB027.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the selector Element
     */
    @Test
    @Tag("negative")
    public void annotB028() {
        assertCompilationFails("annotB028.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the sequence Element
     */
    @Test
    @Tag("negative")
    public void annotB029() {
        assertCompilationFails("annotB029.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the simpleContent Element
     */
    @Test
    @Tag("negative")
    public void annotB030() {
        assertCompilationFails("annotB030.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the simpleType Element
     */
    @Test
    @Tag("negative")
    public void annotB031() {
        assertCompilationFails("annotB031.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the union Element
     */
    @Test
    @Tag("negative")
    public void annotB032() {
        assertCompilationFails("annotB032.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare annotation twice under the unique Element
     */
    @Test
    @Tag("negative")
    public void annotB033() {
        assertCompilationFails("annotB033.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with appinfo with well-formed XML Content &lt;b/&gt; tags
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotC001() {
        assertNoSources("annotC001.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with appinfo with well-formed XML content a:b tags
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotC002() {
        assertNoSources("annotC002.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with two appinfos with text
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotC005() {
        assertNoSources("annotC005.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with documentation with well-formed XML Content &lt;b/&gt; tags
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotD001() {
        assertNoSources("annotD001.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with documentation with well-formed XML content a:b tags
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotD002() {
        assertNoSources("annotD002.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with documentation with source=http://www.w3.org/TR/Schema-0/
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotD003() {
        assertNoSources("annotD003.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with documentation with source=http://www.w3.org/TR/Schema-0/ and text
     * content
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotD004() {
        assertNoSources("annotD004.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with two documentations with text
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotD005() {
        assertNoSources("annotD005.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with two appinfos and two documentations with text
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotE001() {
        assertNoSources("annotE001.xsd");
    }

    /**
     * TEST :Annotation Tests : Declare Annotation with two appinfos and two documentations with well-formed XML
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotE002() {
        assertNoSources("annotE002.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang=""
     */
    @Test
    @Tag("negative")
    public void annotF001() {
        assertCompilationFails("annotF001.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang="english"
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotF002() {
        assertNoSources("annotF002.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang=" "
     */
    @Test
    @Tag("negative")
    public void annotF003() {
        assertCompilationFails("annotF003.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang="en"
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotF004() {
        assertNoSources("annotF004.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang="jp"
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotF005() {
        assertNoSources("annotF005.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with documentation source="http://foo.com" xml:lang="ar"
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotF006() {
        assertNoSources("annotF006.xsd");
    }

    /**
     * TEST :Annotation Tests : If required test documentation element with xml:lang= list of codes listed under
     * HKEY_CLASSES_ROOT\MIME\Database\Rfc1766
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotF008() {
        assertNoSources("annotF008.xsd");
    }

    /**
     * TEST :Annotation Tests : Annotation with an arbit attribute foo="bar"
     */
    @Test
    @Tag("negative")
    public void annotF009() {
        assertCompilationFails("annotF009.xsd");
    }

    /**
     * TEST :Annotation Tests : ID attribute in annotation
     */
    @Test
    @Tag("positive")
    public void annotZ001() {
        assertCompiles("annotZ001.xsd");
    }

    /**
     * TEST :Annotation Tests : large number of annotation elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void annotZ002() throws Exception {
        checkSignature("annotZ002.xsd");
    }

    /**
     * TEST :Annotation Tests : test default namespace declared on xs:documentation should not overwrite the schema's
     * default namespace
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void annotZ004() {
        assertNoSources("annotZ004.xsd");
    }
}
