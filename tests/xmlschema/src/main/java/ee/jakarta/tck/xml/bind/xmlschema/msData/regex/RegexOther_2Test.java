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

package ee.jakarta.tck.xml.bind.xmlschema.msData.regex;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/regex/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-2-20041028/datatypes.html#regexs">regexs</a>
 */
public class RegexOther_2Test extends MultiSchemaTestSupport {

    public RegexOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : Gurmukhi
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Gurmukhi() throws Exception {
        checkSignature("Gurmukhi.xsd");
    }

    /**
     * Legacy test case: Gurmukhi.v
     */
    @Test
    @Tag("positive")
    public void Gurmukhi_document() throws Exception {
        validDocument("Gurmukhi.xsd", "Gurmukhi.xml", "gurmukhi-Gurmukhi.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Gurmukhi_validationCheck() throws Exception {
        validationCheck("Gurmukhi.xsd", "Gurmukhi.xml");
    }

    /**
     * TEST :branch : HalfwidthandFullwidthForms
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void HalfwidthandFullwidthForms() throws Exception {
        checkSignature("HalfwidthandFullwidthForms.xsd");
    }

    /**
     * Legacy test case: HalfwidthandFullwidthForms.v
     */
    @Test
    @Tag("positive")
    public void HalfwidthandFullwidthForms_document() throws Exception {
        validDocument("HalfwidthandFullwidthForms.xsd",
                "HalfwidthandFullwidthForms.xml", "halfwidthandfullwidthforms-HalfwidthandFullwidthForms.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void HalfwidthandFullwidthForms_validationCheck() throws Exception {
        validationCheck("HalfwidthandFullwidthForms.xsd", "HalfwidthandFullwidthForms.xml");
    }

    /**
     * TEST :branch : HangulCompatibilityJamo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void HangulCompatibilityJamo() throws Exception {
        checkSignature("HangulCompatibilityJamo.xsd");
    }

    /**
     * Legacy test case: HangulCompatibilityJamo.v
     */
    @Test
    @Tag("positive")
    public void HangulCompatibilityJamo_document() throws Exception {
        validDocument("HangulCompatibilityJamo.xsd",
                "HangulCompatibilityJamo.xml", "hangulcompatibilityjamo-HangulCompatibilityJamo.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void HangulCompatibilityJamo_validationCheck() throws Exception {
        validationCheck("HangulCompatibilityJamo.xsd", "HangulCompatibilityJamo.xml");
    }

    /**
     * TEST :branch : HangulJamo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void HangulJamo() throws Exception {
        checkSignature("HangulJamo.xsd");
    }

    /**
     * Legacy test case: HangulJamo.v
     */
    @Test
    @Tag("positive")
    public void HangulJamo_document() throws Exception {
        validDocument("HangulJamo.xsd", "HangulJamo.xml", "hanguljamo-HangulJamo.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void HangulJamo_validationCheck() throws Exception {
        validationCheck("HangulJamo.xsd", "HangulJamo.xml");
    }

    /**
     * TEST :branch : Hebrew
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Hebrew() throws Exception {
        checkSignature("Hebrew.xsd");
    }

    /**
     * Legacy test case: Hebrew.v
     */
    @Test
    @Tag("positive")
    public void Hebrew_document() throws Exception {
        validDocument("Hebrew.xsd", "Hebrew.xml", "hebrew-Hebrew.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Hebrew_validationCheck() throws Exception {
        validationCheck("Hebrew.xsd", "Hebrew.xml");
    }

    /**
     * TEST :branch : HighSurrogates
     */
    @Test
    @Tag("positive")
    public void HighSurrogates() {
        assertCompiles("HighSurrogates.xsd");
    }

    /**
     * TEST :branch : Hiragana
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Hiragana() throws Exception {
        checkSignature("Hiragana.xsd");
    }

    /**
     * Legacy test case: Hiragana.v
     */
    @Test
    @Tag("positive")
    public void Hiragana_document() throws Exception {
        validDocument("Hiragana.xsd", "Hiragana.xml", "hiragana-Hiragana.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Hiragana_validationCheck() throws Exception {
        validationCheck("Hiragana.xsd", "Hiragana.xml");
    }

    /**
     * TEST :branch : IPAExtensions
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IPAExtensions() throws Exception {
        checkSignature("IPAExtensions.xsd");
    }

    /**
     * Legacy test case: IPAExtensions.v
     */
    @Test
    @Tag("positive")
    public void IPAExtensions_document() throws Exception {
        validDocument("IPAExtensions.xsd", "IPAExtensions.xml", "ipaextensions-IPAExtensions.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IPAExtensions_validationCheck() throws Exception {
        validationCheck("IPAExtensions.xsd", "IPAExtensions.xml");
    }

    /**
     * TEST :branch : IdeographicDescriptionCharacters
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IdeographicDescriptionCharacters() throws Exception {
        checkSignature("IdeographicDescriptionCharacters.xsd");
    }

    /**
     * Legacy test case: IdeographicDescriptionCharacters.v
     */
    @Test
    @Tag("positive")
    public void IdeographicDescriptionCharacters_document() throws Exception {
        validDocument("IdeographicDescriptionCharacters.xsd",
                "IdeographicDescriptionCharacters.xml", "ideographicdescriptioncharacters-IdeographicDescriptionCharacters.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IdeographicDescriptionCharacters_validationCheck() throws Exception {
        validationCheck("IdeographicDescriptionCharacters.xsd", "IdeographicDescriptionCharacters.xml");
    }

    /**
     * TEST :branch : Kanbun
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Kanbun() throws Exception {
        checkSignature("Kanbun.xsd");
    }

    /**
     * Legacy test case: Kanbun.v
     */
    @Test
    @Tag("positive")
    public void Kanbun_document() throws Exception {
        validDocument("Kanbun.xsd", "Kanbun.xml", "kanbun-Kanbun.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Kanbun_validationCheck() throws Exception {
        validationCheck("Kanbun.xsd", "Kanbun.xml");
    }

    /**
     * TEST :branch : KangxiRadicals
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void KangxiRadicals() throws Exception {
        checkSignature("KangxiRadicals.xsd");
    }

    /**
     * Legacy test case: KangxiRadicals.v
     */
    @Test
    @Tag("positive")
    public void KangxiRadicals_document() throws Exception {
        validDocument("KangxiRadicals.xsd", "KangxiRadicals.xml", "kangxiradicals-KangxiRadicals.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void KangxiRadicals_validationCheck() throws Exception {
        validationCheck("KangxiRadicals.xsd", "KangxiRadicals.xml");
    }

    /**
     * TEST :branch : Kannada
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Kannada() throws Exception {
        checkSignature("Kannada.xsd");
    }

    /**
     * Legacy test case: Kannada.v
     */
    @Test
    @Tag("positive")
    public void Kannada_document() throws Exception {
        validDocument("Kannada.xsd", "Kannada.xml", "kannada-Kannada.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Kannada_validationCheck() throws Exception {
        validationCheck("Kannada.xsd", "Kannada.xml");
    }

    /**
     * TEST :branch : Katakana
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Katakana() throws Exception {
        checkSignature("Katakana.xsd");
    }

    /**
     * Legacy test case: Katakana.v
     */
    @Test
    @Tag("positive")
    public void Katakana_document() throws Exception {
        validDocument("Katakana.xsd", "Katakana.xml", "katakana-Katakana.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Katakana_validationCheck() throws Exception {
        validationCheck("Katakana.xsd", "Katakana.xml");
    }

    /**
     * TEST :branch : Khmer
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Khmer() throws Exception {
        checkSignature("Khmer.xsd");
    }

    /**
     * Legacy test case: Khmer.v
     */
    @Test
    @Tag("positive")
    public void Khmer_document() throws Exception {
        validDocument("Khmer.xsd", "Khmer.xml", "khmer-Khmer.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Khmer_validationCheck() throws Exception {
        validationCheck("Khmer.xsd", "Khmer.xml");
    }

    /**
     * TEST :branch : Lao
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Lao() throws Exception {
        checkSignature("Lao.xsd");
    }

    /**
     * Legacy test case: Lao.v
     */
    @Test
    @Tag("positive")
    public void Lao_document() throws Exception {
        validDocument("Lao.xsd", "Lao.xml", "lao-Lao.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Lao_validationCheck() throws Exception {
        validationCheck("Lao.xsd", "Lao.xml");
    }

    /**
     * TEST :branch : Latin-1Supplement
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Latin_1Supplement() throws Exception {
        checkSignature("Latin-1Supplement.xsd");
    }

    /**
     * Legacy test case: Latin-1Supplement.v
     */
    @Test
    @Tag("positive")
    public void Latin_1Supplement_document() throws Exception {
        validDocument("Latin-1Supplement.xsd", "Latin-1Supplement.xml", "latin-1supplement-Latin-1Supplement.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Latin_1Supplement_validationCheck() throws Exception {
        validationCheck("Latin-1Supplement.xsd", "Latin-1Supplement.xml");
    }

    /**
     * TEST :branch : LatinExtended-A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void LatinExtended_A() throws Exception {
        checkSignature("LatinExtended-A.xsd");
    }

    /**
     * Legacy test case: LatinExtended-A.v
     */
    @Test
    @Tag("positive")
    public void LatinExtended_A_document() throws Exception {
        validDocument("LatinExtended-A.xsd", "LatinExtended-A.xml", "latinextended-a-LatinExtended-A.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void LatinExtended_A_validationCheck() throws Exception {
        validationCheck("LatinExtended-A.xsd", "LatinExtended-A.xml");
    }

    /**
     * TEST :branch : LatinExtended-B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void LatinExtended_B() throws Exception {
        checkSignature("LatinExtended-B.xsd");
    }

    /**
     * Legacy test case: LatinExtended-B.v
     */
    @Test
    @Tag("positive")
    public void LatinExtended_B_document() throws Exception {
        validDocument("LatinExtended-B.xsd", "LatinExtended-B.xml", "latinextended-b-LatinExtended-B.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void LatinExtended_B_validationCheck() throws Exception {
        validationCheck("LatinExtended-B.xsd", "LatinExtended-B.xml");
    }

    /**
     * TEST :branch : LatinExtendedAdditional
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void LatinExtendedAdditional() throws Exception {
        checkSignature("LatinExtendedAdditional.xsd");
    }

    /**
     * Legacy test case: LatinExtendedAdditional.v
     */
    @Test
    @Tag("positive")
    public void LatinExtendedAdditional_document() throws Exception {
        validDocument("LatinExtendedAdditional.xsd",
                "LatinExtendedAdditional.xml", "latinextendedadditional-LatinExtendedAdditional.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void LatinExtendedAdditional_validationCheck() throws Exception {
        validationCheck("LatinExtendedAdditional.xsd", "LatinExtendedAdditional.xml");
    }

    /**
     * TEST :branch : LetterlikeSymbols
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void LetterlikeSymbols() throws Exception {
        checkSignature("LetterlikeSymbols.xsd");
    }

    /**
     * Legacy test case: LetterlikeSymbols.v
     */
    @Test
    @Tag("positive")
    public void LetterlikeSymbols_document() throws Exception {
        validDocument("LetterlikeSymbols.xsd", "LetterlikeSymbols.xml", "letterlikesymbols-LetterlikeSymbols.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void LetterlikeSymbols_validationCheck() throws Exception {
        validationCheck("LetterlikeSymbols.xsd", "LetterlikeSymbols.xml");
    }

    /**
     * TEST :branch : Malayalam
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Malayalam() throws Exception {
        checkSignature("Malayalam.xsd");
    }

    /**
     * Legacy test case: Malayalam.v
     */
    @Test
    @Tag("positive")
    public void Malayalam_document() throws Exception {
        validDocument("Malayalam.xsd", "Malayalam.xml", "malayalam-Malayalam.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Malayalam_validationCheck() throws Exception {
        validationCheck("Malayalam.xsd", "Malayalam.xml");
    }

    /**
     * TEST :branch : MathematicalOperators
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void MathematicalOperators() throws Exception {
        checkSignature("MathematicalOperators.xsd");
    }

    /**
     * Legacy test case: MathematicalOperators.v
     */
    @Test
    @Tag("positive")
    public void MathematicalOperators_document() throws Exception {
        validDocument("MathematicalOperators.xsd",
                "MathematicalOperators.xml", "mathematicaloperators-MathematicalOperators.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void MathematicalOperators_validationCheck() throws Exception {
        validationCheck("MathematicalOperators.xsd", "MathematicalOperators.xml");
    }

    /**
     * TEST :branch : MiscellaneousSymbols
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void MiscellaneousSymbols() throws Exception {
        checkSignature("MiscellaneousSymbols.xsd");
    }

    /**
     * Legacy test case: MiscellaneousSymbols.v
     */
    @Test
    @Tag("positive")
    public void MiscellaneousSymbols_document() throws Exception {
        validDocument("MiscellaneousSymbols.xsd",
                "MiscellaneousSymbols.xml", "miscellaneoussymbols-MiscellaneousSymbols.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void MiscellaneousSymbols_validationCheck() throws Exception {
        validationCheck("MiscellaneousSymbols.xsd", "MiscellaneousSymbols.xml");
    }

    /**
     * TEST :branch : MiscellaneousTechnical
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void MiscellaneousTechnical() throws Exception {
        checkSignature("MiscellaneousTechnical.xsd");
    }

    /**
     * Legacy test case: MiscellaneousTechnical.v
     */
    @Test
    @Tag("positive")
    public void MiscellaneousTechnical_document() throws Exception {
        validDocument("MiscellaneousTechnical.xsd",
                "MiscellaneousTechnical.xml", "miscellaneoustechnical-MiscellaneousTechnical.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void MiscellaneousTechnical_validationCheck() throws Exception {
        validationCheck("MiscellaneousTechnical.xsd", "MiscellaneousTechnical.xml");
    }

    /**
     * TEST :branch : Mongolian
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Mongolian() throws Exception {
        checkSignature("Mongolian.xsd");
    }

    /**
     * Legacy test case: Mongolian.v
     */
    @Test
    @Tag("positive")
    public void Mongolian_document() throws Exception {
        validDocument("Mongolian.xsd", "Mongolian.xml", "mongolian-Mongolian.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Mongolian_validationCheck() throws Exception {
        validationCheck("Mongolian.xsd", "Mongolian.xml");
    }

    /**
     * TEST :branch : Myanmar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Myanmar() throws Exception {
        checkSignature("Myanmar.xsd");
    }

    /**
     * Legacy test case: Myanmar.v
     */
    @Test
    @Tag("positive")
    public void Myanmar_document() throws Exception {
        validDocument("Myanmar.xsd", "Myanmar.xml", "myanmar-Myanmar.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Myanmar_validationCheck() throws Exception {
        validationCheck("Myanmar.xsd", "Myanmar.xml");
    }

    /**
     * TEST :branch : NumberForms
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void NumberForms() throws Exception {
        checkSignature("NumberForms.xsd");
    }

    /**
     * Legacy test case: NumberForms.v
     */
    @Test
    @Tag("positive")
    public void NumberForms_document() throws Exception {
        validDocument("NumberForms.xsd", "NumberForms.xml", "numberforms-NumberForms.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void NumberForms_validationCheck() throws Exception {
        validationCheck("NumberForms.xsd", "NumberForms.xml");
    }

    /**
     * TEST :branch : Ogham
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Ogham() throws Exception {
        checkSignature("Ogham.xsd");
    }

    /**
     * Legacy test case: Ogham.v
     */
    @Test
    @Tag("positive")
    public void Ogham_document() throws Exception {
        validDocument("Ogham.xsd", "Ogham.xml", "ogham-Ogham.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Ogham_validationCheck() throws Exception {
        validationCheck("Ogham.xsd", "Ogham.xml");
    }

    /**
     * TEST :branch : OpticalCharacterRecognition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void OpticalCharacterRecognition() throws Exception {
        checkSignature("OpticalCharacterRecognition.xsd");
    }

    /**
     * Legacy test case: OpticalCharacterRecognition.v
     */
    @Test
    @Tag("positive")
    public void OpticalCharacterRecognition_document() throws Exception {
        validDocument("OpticalCharacterRecognition.xsd",
                "OpticalCharacterRecognition.xml", "opticalcharacterrecognition-OpticalCharacterRecognition.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void OpticalCharacterRecognition_validationCheck() throws Exception {
        validationCheck("OpticalCharacterRecognition.xsd", "OpticalCharacterRecognition.xml");
    }

    /**
     * TEST :branch : Oriya
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Oriya() throws Exception {
        checkSignature("Oriya.xsd");
    }

    /**
     * Legacy test case: Oriya.v
     */
    @Test
    @Tag("positive")
    public void Oriya_document() throws Exception {
        validDocument("Oriya.xsd", "Oriya.xml", "oriya-Oriya.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Oriya_validationCheck() throws Exception {
        validationCheck("Oriya.xsd", "Oriya.xml");
    }

    /**
     * TEST :branch : Runic
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Runic() throws Exception {
        checkSignature("Runic.xsd");
    }

    /**
     * Legacy test case: Runic.v
     */
    @Test
    @Tag("positive")
    public void Runic_document() throws Exception {
        validDocument("Runic.xsd", "Runic.xml", "runic-Runic.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Runic_validationCheck() throws Exception {
        validationCheck("Runic.xsd", "Runic.xml");
    }

    /**
     * TEST :branch : Sinhala
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Sinhala() throws Exception {
        checkSignature("Sinhala.xsd");
    }

    /**
     * Legacy test case: Sinhala.v
     */
    @Test
    @Tag("positive")
    public void Sinhala_document() throws Exception {
        validDocument("Sinhala.xsd", "Sinhala.xml", "sinhala-Sinhala.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Sinhala_validationCheck() throws Exception {
        validationCheck("Sinhala.xsd", "Sinhala.xml");
    }

    /**
     * TEST :branch : SmallFormVariants
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void SmallFormVariants() throws Exception {
        checkSignature("SmallFormVariants.xsd");
    }

    /**
     * Legacy test case: SmallFormVariants.v
     */
    @Test
    @Tag("positive")
    public void SmallFormVariants_document() throws Exception {
        validDocument("SmallFormVariants.xsd", "SmallFormVariants.xml", "smallformvariants-SmallFormVariants.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void SmallFormVariants_validationCheck() throws Exception {
        validationCheck("SmallFormVariants.xsd", "SmallFormVariants.xml");
    }

    /**
     * TEST :branch : SpacingModifierLetters
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void SpacingModifierLetters() throws Exception {
        checkSignature("SpacingModifierLetters.xsd");
    }

    /**
     * Legacy test case: SpacingModifierLetters.v
     */
    @Test
    @Tag("positive")
    public void SpacingModifierLetters_document() throws Exception {
        validDocument("SpacingModifierLetters.xsd",
                "SpacingModifierLetters.xml", "spacingmodifierletters-SpacingModifierLetters.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void SpacingModifierLetters_validationCheck() throws Exception {
        validationCheck("SpacingModifierLetters.xsd", "SpacingModifierLetters.xml");
    }

    /**
     * TEST :branch : Specials
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Specials() throws Exception {
        checkSignature("Specials.xsd");
    }

    /**
     * Legacy test case: Specials.v
     */
    @Test
    @Tag("positive")
    public void Specials_document() throws Exception {
        validDocument("Specials.xsd", "Specials.xml", "specials-Specials.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Specials_validationCheck() throws Exception {
        validationCheck("Specials.xsd", "Specials.xml");
    }
}
