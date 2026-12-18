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
public class RegexOther_1Test extends MultiSchemaTestSupport {

    public RegexOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : AlphabeticPresentationForms
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void AlphabeticPresentationForms() throws Exception {
        checkSignature("AlphabeticPresentationForms.xsd");
    }

    /**
     * Legacy test case: AlphabeticPresentationForms.v
     */
    @Test
    @Tag("positive")
    public void AlphabeticPresentationForms_document() throws Exception {
        validDocument("AlphabeticPresentationForms.xsd",
                "AlphabeticPresentationForms.xml", "alphabeticpresentationforms-AlphabeticPresentationForms.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void AlphabeticPresentationForms_validationCheck() throws Exception {
        validationCheck("AlphabeticPresentationForms.xsd", "AlphabeticPresentationForms.xml");
    }

    /**
     * TEST :branch : Arabic
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Arabic() throws Exception {
        checkSignature("Arabic.xsd");
    }

    /**
     * Legacy test case: Arabic.v
     */
    @Test
    @Tag("positive")
    public void Arabic_document() throws Exception {
        validDocument("Arabic.xsd", "Arabic.xml", "arabic-Arabic.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Arabic_validationCheck() throws Exception {
        validationCheck("Arabic.xsd", "Arabic.xml");
    }

    /**
     * TEST :branch : ArabicPresentationForms-A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ArabicPresentationForms_A() throws Exception {
        checkSignature("ArabicPresentationForms-A.xsd");
    }

    /**
     * Legacy test case: ArabicPresentationForms-A.v
     */
    @Test
    @Tag("positive")
    public void ArabicPresentationForms_A_document() throws Exception {
        validDocument("ArabicPresentationForms-A.xsd",
                "ArabicPresentationForms-A.xml", "arabicpresentationforms-a-ArabicPresentationForms-A.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ArabicPresentationForms_A_validationCheck() throws Exception {
        validationCheck("ArabicPresentationForms-A.xsd", "ArabicPresentationForms-A.xml");
    }

    /**
     * TEST :branch : Armenian
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Armenian() throws Exception {
        checkSignature("Armenian.xsd");
    }

    /**
     * Legacy test case: Armenian.v
     */
    @Test
    @Tag("positive")
    public void Armenian_document() throws Exception {
        validDocument("Armenian.xsd", "Armenian.xml", "armenian-Armenian.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Armenian_validationCheck() throws Exception {
        validationCheck("Armenian.xsd", "Armenian.xml");
    }

    /**
     * TEST :branch : Arrows
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Arrows() throws Exception {
        checkSignature("Arrows.xsd");
    }

    /**
     * Legacy test case: Arrows.v
     */
    @Test
    @Tag("positive")
    public void Arrows_document() throws Exception {
        validDocument("Arrows.xsd", "Arrows.xml", "arrows-Arrows.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Arrows_validationCheck() throws Exception {
        validationCheck("Arrows.xsd", "Arrows.xml");
    }

    /**
     * TEST :branch : BasicLatin
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void BasicLatin() throws Exception {
        checkSignature("BasicLatin.xsd");
    }

    /**
     * Legacy test case: BasicLatin.v
     */
    @Test
    @Tag("positive")
    public void BasicLatin_document() throws Exception {
        validDocument("BasicLatin.xsd", "BasicLatin.xml", "basiclatin-BasicLatin.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void BasicLatin_validationCheck() throws Exception {
        validationCheck("BasicLatin.xsd", "BasicLatin.xml");
    }

    /**
     * TEST :branch : Bengali
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Bengali() throws Exception {
        checkSignature("Bengali.xsd");
    }

    /**
     * Legacy test case: Bengali.v
     */
    @Test
    @Tag("positive")
    public void Bengali_document() throws Exception {
        validDocument("Bengali.xsd", "Bengali.xml", "bengali-Bengali.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Bengali_validationCheck() throws Exception {
        validationCheck("Bengali.xsd", "Bengali.xml");
    }

    /**
     * TEST :branch : BlockElements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void BlockElements() throws Exception {
        checkSignature("BlockElements.xsd");
    }

    /**
     * Legacy test case: BlockElements.v
     */
    @Test
    @Tag("positive")
    public void BlockElements_document() throws Exception {
        validDocument("BlockElements.xsd", "BlockElements.xml", "blockelements-BlockElements.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void BlockElements_validationCheck() throws Exception {
        validationCheck("BlockElements.xsd", "BlockElements.xml");
    }

    /**
     * TEST :branch : Bopomofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Bopomofo() throws Exception {
        checkSignature("Bopomofo.xsd");
    }

    /**
     * Legacy test case: Bopomofo.v
     */
    @Test
    @Tag("positive")
    public void Bopomofo_document() throws Exception {
        validDocument("Bopomofo.xsd", "Bopomofo.xml", "bopomofo-Bopomofo.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Bopomofo_validationCheck() throws Exception {
        validationCheck("Bopomofo.xsd", "Bopomofo.xml");
    }

    /**
     * TEST :branch : BopomofoExtended
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void BopomofoExtended() throws Exception {
        checkSignature("BopomofoExtended.xsd");
    }

    /**
     * Legacy test case: BopomofoExtended.v
     */
    @Test
    @Tag("positive")
    public void BopomofoExtended_document() throws Exception {
        validDocument("BopomofoExtended.xsd", "BopomofoExtended.xml", "bopomofoextended-BopomofoExtended.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void BopomofoExtended_validationCheck() throws Exception {
        validationCheck("BopomofoExtended.xsd", "BopomofoExtended.xml");
    }

    /**
     * TEST :branch : BoxDrawing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void BoxDrawing() throws Exception {
        checkSignature("BoxDrawing.xsd");
    }

    /**
     * Legacy test case: BoxDrawing.v
     */
    @Test
    @Tag("positive")
    public void BoxDrawing_document() throws Exception {
        validDocument("BoxDrawing.xsd", "BoxDrawing.xml", "boxdrawing-BoxDrawing.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void BoxDrawing_validationCheck() throws Exception {
        validationCheck("BoxDrawing.xsd", "BoxDrawing.xml");
    }

    /**
     * TEST :branch : BraillePatterns
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void BraillePatterns() throws Exception {
        checkSignature("BraillePatterns.xsd");
    }

    /**
     * Legacy test case: BraillePatterns.v
     */
    @Test
    @Tag("positive")
    public void BraillePatterns_document() throws Exception {
        validDocument("BraillePatterns.xsd", "BraillePatterns.xml", "braillepatterns-BraillePatterns.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void BraillePatterns_validationCheck() throws Exception {
        validationCheck("BraillePatterns.xsd", "BraillePatterns.xml");
    }

    /**
     * TEST :branch : CJKCompatibility
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKCompatibility() throws Exception {
        checkSignature("CJKCompatibility.xsd");
    }

    /**
     * Legacy test case: CJKCompatibility.v
     */
    @Test
    @Tag("positive")
    public void CJKCompatibility_document() throws Exception {
        validDocument("CJKCompatibility.xsd", "CJKCompatibility.xml", "cjkcompatibility-CJKCompatibility.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKCompatibility_validationCheck() throws Exception {
        validationCheck("CJKCompatibility.xsd", "CJKCompatibility.xml");
    }

    /**
     * TEST :branch : CJKCompatibilityForms
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKCompatibilityForms() throws Exception {
        checkSignature("CJKCompatibilityForms.xsd");
    }

    /**
     * Legacy test case: CJKCompatibilityForms.v
     */
    @Test
    @Tag("positive")
    public void CJKCompatibilityForms_document() throws Exception {
        validDocument("CJKCompatibilityForms.xsd",
                "CJKCompatibilityForms.xml", "cjkcompatibilityforms-CJKCompatibilityForms.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKCompatibilityForms_validationCheck() throws Exception {
        validationCheck("CJKCompatibilityForms.xsd", "CJKCompatibilityForms.xml");
    }

    /**
     * TEST :branch : CJKCompatibilityIdeographs
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKCompatibilityIdeographs() throws Exception {
        checkSignature("CJKCompatibilityIdeographs.xsd");
    }

    /**
     * Legacy test case: CJKCompatibilityIdeographs.v
     */
    @Test
    @Tag("positive")
    public void CJKCompatibilityIdeographs_document() throws Exception {
        validDocument("CJKCompatibilityIdeographs.xsd",
                "CJKCompatibilityIdeographs.xml", "cjkcompatibilityideographs-CJKCompatibilityIdeographs.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKCompatibilityIdeographs_validationCheck() throws Exception {
        validationCheck("CJKCompatibilityIdeographs.xsd", "CJKCompatibilityIdeographs.xml");
    }

    /**
     * TEST :branch : CJKRadicalsSupplement
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKRadicalsSupplement() throws Exception {
        checkSignature("CJKRadicalsSupplement.xsd");
    }

    /**
     * Legacy test case: CJKRadicalsSupplement.v
     */
    @Test
    @Tag("positive")
    public void CJKRadicalsSupplement_document() throws Exception {
        validDocument("CJKRadicalsSupplement.xsd",
                "CJKRadicalsSupplement.xml", "cjkradicalssupplement-CJKRadicalsSupplement.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKRadicalsSupplement_validationCheck() throws Exception {
        validationCheck("CJKRadicalsSupplement.xsd", "CJKRadicalsSupplement.xml");
    }

    /**
     * TEST :branch : CJKSymbolsandPunctuation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKSymbolsandPunctuation() throws Exception {
        checkSignature("CJKSymbolsandPunctuation.xsd");
    }

    /**
     * Legacy test case: CJKSymbolsandPunctuation.v
     */
    @Test
    @Tag("positive")
    public void CJKSymbolsandPunctuation_document() throws Exception {
        validDocument("CJKSymbolsandPunctuation.xsd",
                "CJKSymbolsandPunctuation.xml", "cjksymbolsandpunctuation-CJKSymbolsandPunctuation.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKSymbolsandPunctuation_validationCheck() throws Exception {
        validationCheck("CJKSymbolsandPunctuation.xsd", "CJKSymbolsandPunctuation.xml");
    }

    /**
     * TEST :branch : CJKUnifiedIdeographs
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CJKUnifiedIdeographs() throws Exception {
        checkSignature("CJKUnifiedIdeographs.xsd");
    }

    /**
     * Legacy test case: CJKUnifiedIdeographs.v
     */
    @Test
    @Tag("positive")
    public void CJKUnifiedIdeographs_document() throws Exception {
        validDocument("CJKUnifiedIdeographs.xsd",
                "CJKUnifiedIdeographs.xml", "cjkunifiedideographs-CJKUnifiedIdeographs.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CJKUnifiedIdeographs_validationCheck() throws Exception {
        validationCheck("CJKUnifiedIdeographs.xsd", "CJKUnifiedIdeographs.xml");
    }

    /**
     * TEST :branch : Cherokee
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Cherokee() throws Exception {
        checkSignature("Cherokee.xsd");
    }

    /**
     * Legacy test case: Cherokee.v
     */
    @Test
    @Tag("positive")
    public void Cherokee_document() throws Exception {
        validDocument("Cherokee.xsd", "Cherokee.xml", "cherokee-Cherokee.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Cherokee_validationCheck() throws Exception {
        validationCheck("Cherokee.xsd", "Cherokee.xml");
    }

    /**
     * TEST :branch : CombiningDiacriticalMarks
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CombiningDiacriticalMarks() throws Exception {
        checkSignature("CombiningDiacriticalMarks.xsd");
    }

    /**
     * Legacy test case: CombiningDiacriticalMarks.v
     */
    @Test
    @Tag("positive")
    public void CombiningDiacriticalMarks_document() throws Exception {
        validDocument("CombiningDiacriticalMarks.xsd",
                "CombiningDiacriticalMarks.xml", "combiningdiacriticalmarks-CombiningDiacriticalMarks.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CombiningDiacriticalMarks_validationCheck() throws Exception {
        validationCheck("CombiningDiacriticalMarks.xsd", "CombiningDiacriticalMarks.xml");
    }

    /**
     * TEST :branch : CombiningHalfMarks
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CombiningHalfMarks() throws Exception {
        checkSignature("CombiningHalfMarks.xsd");
    }

    /**
     * Legacy test case: CombiningHalfMarks.v
     */
    @Test
    @Tag("positive")
    public void CombiningHalfMarks_document() throws Exception {
        validDocument("CombiningHalfMarks.xsd", "CombiningHalfMarks.xml", "combininghalfmarks-CombiningHalfMarks.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CombiningHalfMarks_validationCheck() throws Exception {
        validationCheck("CombiningHalfMarks.xsd", "CombiningHalfMarks.xml");
    }

    /**
     * TEST :branch : ControlPictures
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ControlPictures() throws Exception {
        checkSignature("ControlPictures.xsd");
    }

    /**
     * Legacy test case: ControlPictures.v
     */
    @Test
    @Tag("positive")
    public void ControlPictures_document() throws Exception {
        validDocument("ControlPictures.xsd", "ControlPictures.xml", "controlpictures-ControlPictures.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ControlPictures_validationCheck() throws Exception {
        validationCheck("ControlPictures.xsd", "ControlPictures.xml");
    }

    /**
     * TEST :branch : CurrencySymbols
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void CurrencySymbols() throws Exception {
        checkSignature("CurrencySymbols.xsd");
    }

    /**
     * Legacy test case: CurrencySymbols.v
     */
    @Test
    @Tag("positive")
    public void CurrencySymbols_document() throws Exception {
        validDocument("CurrencySymbols.xsd", "CurrencySymbols.xml", "currencysymbols-CurrencySymbols.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void CurrencySymbols_validationCheck() throws Exception {
        validationCheck("CurrencySymbols.xsd", "CurrencySymbols.xml");
    }

    /**
     * TEST :branch : Cyrillic
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Cyrillic() throws Exception {
        checkSignature("Cyrillic.xsd");
    }

    /**
     * Legacy test case: Cyrillic.v
     */
    @Test
    @Tag("positive")
    public void Cyrillic_document() throws Exception {
        validDocument("Cyrillic.xsd", "Cyrillic.xml", "cyrillic-Cyrillic.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Cyrillic_validationCheck() throws Exception {
        validationCheck("Cyrillic.xsd", "Cyrillic.xml");
    }

    /**
     * TEST :branch : Devanagari
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Devanagari() throws Exception {
        checkSignature("Devanagari.xsd");
    }

    /**
     * Legacy test case: Devanagari.v
     */
    @Test
    @Tag("positive")
    public void Devanagari_document() throws Exception {
        validDocument("Devanagari.xsd", "Devanagari.xml", "devanagari-Devanagari.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Devanagari_validationCheck() throws Exception {
        validationCheck("Devanagari.xsd", "Devanagari.xml");
    }

    /**
     * TEST :branch : Dingbats
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Dingbats() throws Exception {
        checkSignature("Dingbats.xsd");
    }

    /**
     * Legacy test case: Dingbats.v
     */
    @Test
    @Tag("positive")
    public void Dingbats_document() throws Exception {
        validDocument("Dingbats.xsd", "Dingbats.xml", "dingbats-Dingbats.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Dingbats_validationCheck() throws Exception {
        validationCheck("Dingbats.xsd", "Dingbats.xml");
    }

    /**
     * TEST :branch : EnclosedAlphanumerics
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void EnclosedAlphanumerics() throws Exception {
        checkSignature("EnclosedAlphanumerics.xsd");
    }

    /**
     * Legacy test case: EnclosedAlphanumerics.v
     */
    @Test
    @Tag("positive")
    public void EnclosedAlphanumerics_document() throws Exception {
        validDocument("EnclosedAlphanumerics.xsd",
                "EnclosedAlphanumerics.xml", "enclosedalphanumerics-EnclosedAlphanumerics.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void EnclosedAlphanumerics_validationCheck() throws Exception {
        validationCheck("EnclosedAlphanumerics.xsd", "EnclosedAlphanumerics.xml");
    }

    /**
     * TEST :branch : EnclosedCJKLettersandMonths
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void EnclosedCJKLettersandMonths() throws Exception {
        checkSignature("EnclosedCJKLettersandMonths.xsd");
    }

    /**
     * Legacy test case: EnclosedCJKLettersandMonths.v
     */
    @Test
    @Tag("positive")
    public void EnclosedCJKLettersandMonths_document() throws Exception {
        validDocument("EnclosedCJKLettersandMonths.xsd",
                "EnclosedCJKLettersandMonths.xml", "enclosedcjklettersandmonths-EnclosedCJKLettersandMonths.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void EnclosedCJKLettersandMonths_validationCheck() throws Exception {
        validationCheck("EnclosedCJKLettersandMonths.xsd", "EnclosedCJKLettersandMonths.xml");
    }

    /**
     * TEST :branch : Ethiopic
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Ethiopic() throws Exception {
        checkSignature("Ethiopic.xsd");
    }

    /**
     * Legacy test case: Ethiopic.v
     */
    @Test
    @Tag("positive")
    public void Ethiopic_document() throws Exception {
        validDocument("Ethiopic.xsd", "Ethiopic.xml", "ethiopic-Ethiopic.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Ethiopic_validationCheck() throws Exception {
        validationCheck("Ethiopic.xsd", "Ethiopic.xml");
    }

    /**
     * TEST :branch : GeneralPunctuation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void GeneralPunctuation() throws Exception {
        checkSignature("GeneralPunctuation.xsd");
    }

    /**
     * Legacy test case: GeneralPunctuation.v
     */
    @Test
    @Tag("positive")
    public void GeneralPunctuation_document() throws Exception {
        validDocument("GeneralPunctuation.xsd", "GeneralPunctuation.xml", "generalpunctuation-GeneralPunctuation.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void GeneralPunctuation_validationCheck() throws Exception {
        validationCheck("GeneralPunctuation.xsd", "GeneralPunctuation.xml");
    }

    /**
     * TEST :branch : GeometricShapes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void GeometricShapes() throws Exception {
        checkSignature("GeometricShapes.xsd");
    }

    /**
     * Legacy test case: GeometricShapes.v
     */
    @Test
    @Tag("positive")
    public void GeometricShapes_document() throws Exception {
        validDocument("GeometricShapes.xsd", "GeometricShapes.xml", "geometricshapes-GeometricShapes.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void GeometricShapes_validationCheck() throws Exception {
        validationCheck("GeometricShapes.xsd", "GeometricShapes.xml");
    }

    /**
     * TEST :branch : Georgian
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Georgian() throws Exception {
        checkSignature("Georgian.xsd");
    }

    /**
     * Legacy test case: Georgian.v
     */
    @Test
    @Tag("positive")
    public void Georgian_document() throws Exception {
        validDocument("Georgian.xsd", "Georgian.xml", "georgian-Georgian.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Georgian_validationCheck() throws Exception {
        validationCheck("Georgian.xsd", "Georgian.xml");
    }

    /**
     * TEST :branch : GreekExtended
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void GreekExtended() throws Exception {
        checkSignature("GreekExtended.xsd");
    }

    /**
     * Legacy test case: GreekExtended.v
     */
    @Test
    @Tag("positive")
    public void GreekExtended_document() throws Exception {
        validDocument("GreekExtended.xsd", "GreekExtended.xml", "greekextended-GreekExtended.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void GreekExtended_validationCheck() throws Exception {
        validationCheck("GreekExtended.xsd", "GreekExtended.xml");
    }

    /**
     * TEST :branch : Gujarati
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Gujarati() throws Exception {
        checkSignature("Gujarati.xsd");
    }

    /**
     * Legacy test case: Gujarati.v
     */
    @Test
    @Tag("positive")
    public void Gujarati_document() throws Exception {
        validDocument("Gujarati.xsd", "Gujarati.xml", "gujarati-Gujarati.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Gujarati_validationCheck() throws Exception {
        validationCheck("Gujarati.xsd", "Gujarati.xml");
    }
}
