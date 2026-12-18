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
public class ReMTest extends MultiSchemaTestSupport {

    public ReMTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBasicLatin}?', value='#x0080;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM1() throws Exception {
        checkSignature("reM1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArmenian}?', value='#x0590;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM10() throws Exception {
        checkSignature("reM10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHebrew}?', value='#x0600;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM11() throws Exception {
        checkSignature("reM11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabic}?', value='#x0700;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM12() throws Exception {
        checkSignature("reM12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSyriac}?', value='#x0780;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM13() throws Exception {
        checkSignature("reM13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThaana}?', value='#x0900;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM14() throws Exception {
        checkSignature("reM14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDevanagari}?', value='#x0980;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM15() throws Exception {
        checkSignature("reM15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBengali}?', value='#x0A00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM16() throws Exception {
        checkSignature("reM16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGurmukhi}?', value='#x0A80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM17() throws Exception {
        checkSignature("reM17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGujarati}?', value='#x0B00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM18() throws Exception {
        checkSignature("reM18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOriya}?', value='#x0B80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM19() throws Exception {
        checkSignature("reM19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatin-1Supplement}?', value='#x0100;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM2() throws Exception {
        checkSignature("reM2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTamil}?', value='#x0C00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM20() throws Exception {
        checkSignature("reM20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTelugu}?', value='#x0C80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM21() throws Exception {
        checkSignature("reM21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKannada}?', value='#x0D00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM22() throws Exception {
        checkSignature("reM22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMalayalam}?', value='#x0D80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM23() throws Exception {
        checkSignature("reM23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSinhala}?', value='#x0E00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM24() throws Exception {
        checkSignature("reM24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThai}?', value='#x0E80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM25() throws Exception {
        checkSignature("reM25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLao}?', value='#x0F00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM26() throws Exception {
        checkSignature("reM26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTibetan}?', value='#x1000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM27() throws Exception {
        checkSignature("reM27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMyanmar}?', value='#x10A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM28() throws Exception {
        checkSignature("reM28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeorgian}?', value='#x1100;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM29() throws Exception {
        checkSignature("reM29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-A}?', value='#x0180;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM3() throws Exception {
        checkSignature("reM3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulJamo}?', value='#x1200;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM30() throws Exception {
        checkSignature("reM30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEthiopic}?', value='#x13A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM31() throws Exception {
        checkSignature("reM31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCherokee}?', value='#x1400;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM32() throws Exception {
        checkSignature("reM32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsUnifiedCanadianAboriginalSyllabics}?', value='#x1680;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM33() throws Exception {
        checkSignature("reM33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOgham}?', value='#x16A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM34() throws Exception {
        checkSignature("reM34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsRunic}?', value='#x1780;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM35() throws Exception {
        checkSignature("reM35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKhmer}?', value='#x1800;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM36() throws Exception {
        checkSignature("reM36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMongolian}?', value='#x1E00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM37() throws Exception {
        checkSignature("reM37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtendedAdditional}?', value='#x1F00;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM38() throws Exception {
        checkSignature("reM38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGreekExtended}?', value='#x2000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM39() throws Exception {
        checkSignature("reM39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-B}?', value='#x0250;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM4() throws Exception {
        checkSignature("reM4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeneralPunctuation}?', value='#x2070;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM40() throws Exception {
        checkSignature("reM40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSuperscriptsandSubscripts}?', value='#x20A0;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM41() throws Exception {
        checkSignature("reM41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCurrencySymbols}?', value='#x20D0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM42() throws Exception {
        checkSignature("reM42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningMarksforSymbols}?', value='#x2100;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM43() throws Exception {
        checkSignature("reM43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLetterlikeSymbols}?', value='#x2150;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM44() throws Exception {
        checkSignature("reM44.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsNumberForms}?', value='#x2190;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM45() throws Exception {
        checkSignature("reM45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArrows}?', value='#x2200;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM46() throws Exception {
        checkSignature("reM46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMathematicalOperators}?', value='#x2300;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM47() throws Exception {
        checkSignature("reM47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousTechnical}?', value='#x2400;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM48() throws Exception {
        checkSignature("reM48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsControlPictures}?', value='#x2440;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM49() throws Exception {
        checkSignature("reM49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIPAExtensions}?', value='#x02B0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM5() throws Exception {
        checkSignature("reM5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOpticalCharacterRecognition}?', value='#x2460;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM50() throws Exception {
        checkSignature("reM50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedAlphanumerics}?', value='#x2500;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM51() throws Exception {
        checkSignature("reM51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBoxDrawing}?', value='#x2580;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM52() throws Exception {
        checkSignature("reM52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBlockElements}?', value='#x25A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM53() throws Exception {
        checkSignature("reM53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeometricShapes}?', value='#x2600;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM54() throws Exception {
        checkSignature("reM54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousSymbols}?', value='#x2700;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM55() throws Exception {
        checkSignature("reM55.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDingbats}?', value='#x2800;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM56() throws Exception {
        checkSignature("reM56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBraillePatterns}?', value='#x2E80;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM57() throws Exception {
        checkSignature("reM57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKRadicalsSupplement}?', value='#x2F00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM58() throws Exception {
        checkSignature("reM58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKangxiRadicals}?', value='#x2FF0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM59() throws Exception {
        checkSignature("reM59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpacingModifierLetters}?', value='#x0300;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM6() throws Exception {
        checkSignature("reM6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIdeographicDescriptionCharacters}?', value='#x3000;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM60() throws Exception {
        checkSignature("reM60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKSymbolsandPunctuation}?', value='#x3040;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM61() throws Exception {
        checkSignature("reM61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHiragana}?', value='#x30A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM62() throws Exception {
        checkSignature("reM62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKatakana}?', value='#x3100;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM63() throws Exception {
        checkSignature("reM63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofo}?', value='#x3130;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM64() throws Exception {
        checkSignature("reM64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulCompatibilityJamo}?', value='#x3190;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM65() throws Exception {
        checkSignature("reM65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKanbun}?', value='#x31A0;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM66() throws Exception {
        checkSignature("reM66.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofoExtended}?', value='#x3200;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM67() throws Exception {
        checkSignature("reM67.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedCJKLettersandMonths}?', value='#x3300;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM68() throws Exception {
        checkSignature("reM68.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibility}?', value='#x3400;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM69() throws Exception {
        checkSignature("reM69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographsExtensionA}?', value='#x4E00;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM70() throws Exception {
        checkSignature("reM70.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographs}?', value='#xA000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM71() throws Exception {
        checkSignature("reM71.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiSyllables}?', value='#xA490;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM72() throws Exception {
        checkSignature("reM72.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiRadicals}?', value='#xAC00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM73() throws Exception {
        checkSignature("reM73.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLowSurrogates}?', value='#xE000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    public void reM77() {
        assertCompiles("reM77.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}?', value='#xF900;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM78() throws Exception {
        checkSignature("reM78.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityIdeographs}?', value='#xFB00;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM79() throws Exception {
        checkSignature("reM79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsAlphabeticPresentationForms}?', value='#xFB50;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM80() throws Exception {
        checkSignature("reM80.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabicPresentationForms-A}?', value='#xFE20;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM81() throws Exception {
        checkSignature("reM81.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningHalfMarks}?', value='#xFE30;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM82() throws Exception {
        checkSignature("reM82.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityForms}?', value='#xFE50;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM83() throws Exception {
        checkSignature("reM83.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSmallFormVariants}?', value='#xFE70;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM84() throws Exception {
        checkSignature("reM84.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpecials}?', value='#xFF00;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM86() throws Exception {
        checkSignature("reM86.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHalfwidthandFullwidthForms}?', value='#xFFF0;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM87() throws Exception {
        checkSignature("reM87.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpecials}?', value='#x10300;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM88() throws Exception {
        checkSignature("reM88.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOldItalic}?', value='#x10330;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM89() throws Exception {
        checkSignature("reM89.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCyrillic}?', value='#x0530;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM9() throws Exception {
        checkSignature("reM9.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGothic}?', value='#x10400;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM90() throws Exception {
        checkSignature("reM90.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDeseret}?', value='#x1D000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM91() throws Exception {
        checkSignature("reM91.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsByzantineMusicalSymbols}?', value='#x1D100;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM92() throws Exception {
        checkSignature("reM92.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMusicalSymbols}?', value='#x1D400;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM93() throws Exception {
        checkSignature("reM93.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMathematicalAlphanumericSymbols}?', value='#x20000;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM94() throws Exception {
        checkSignature("reM94.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographsExtensionB}?', value='#x2F800;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM95() throws Exception {
        checkSignature("reM95.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityIdeographsSupplement}?', value='#xE0000;',
     * type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM96() throws Exception {
        checkSignature("reM96.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTags}?', value='#xF0000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM97() throws Exception {
        checkSignature("reM97.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}?', value='#x100000;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM98() throws Exception {
        checkSignature("reM98.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}?', value='#x007F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reM99() throws Exception {
        checkSignature("reM99.xsd");
    }
}
