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
public class ReNTest extends MultiSchemaTestSupport {

    public ReNTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBasicLatin}', value='#x06FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN1() throws Exception {
        checkSignature("reN1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArmenian}', value='#x04FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN10() throws Exception {
        checkSignature("reN10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHebrew}', value='#x058F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN11() throws Exception {
        checkSignature("reN11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabic}', value='#x05FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN12() throws Exception {
        checkSignature("reN12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSyriac}', value='#x06FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN13() throws Exception {
        checkSignature("reN13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThaana}', value='#x074F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN14() throws Exception {
        checkSignature("reN14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDevanagari}', value='#x07BF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN15() throws Exception {
        checkSignature("reN15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBengali}', value='#x097F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN16() throws Exception {
        checkSignature("reN16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGurmukhi}', value='#x09FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN17() throws Exception {
        checkSignature("reN17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGujarati}', value='#x0A7F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN18() throws Exception {
        checkSignature("reN18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOriya}', value='#x0AFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN19() throws Exception {
        checkSignature("reN19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatin-1Supplement}', value='#x007F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN2() throws Exception {
        checkSignature("reN2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTamil}', value='#x0B7F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN20() throws Exception {
        checkSignature("reN20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTelugu}', value='#x0BFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN21() throws Exception {
        checkSignature("reN21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKannada}', value='#x0C7F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN22() throws Exception {
        checkSignature("reN22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMalayalam}', value='#x0CFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN23() throws Exception {
        checkSignature("reN23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSinhala}', value='#x0D7F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN24() throws Exception {
        checkSignature("reN24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThai}', value='#x0DFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN25() throws Exception {
        checkSignature("reN25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLao}', value='#x0E7F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN26() throws Exception {
        checkSignature("reN26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTibetan}', value='#x0EFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN27() throws Exception {
        checkSignature("reN27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMyanmar}', value='#x0FFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN28() throws Exception {
        checkSignature("reN28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeorgian}', value='#x109F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN29() throws Exception {
        checkSignature("reN29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-A}', value='#x00FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN3() throws Exception {
        checkSignature("reN3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulJamo}', value='#x10FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN30() throws Exception {
        checkSignature("reN30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEthiopic}', value='#x11FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN31() throws Exception {
        checkSignature("reN31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCherokee}', value='#x137F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN32() throws Exception {
        checkSignature("reN32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsUnifiedCanadianAboriginalSyllabics}', value='#x13FF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN33() throws Exception {
        checkSignature("reN33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOgham}', value='#x167F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN34() throws Exception {
        checkSignature("reN34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsRunic}', value='#x169F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN35() throws Exception {
        checkSignature("reN35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKhmer}', value='#x16FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN36() throws Exception {
        checkSignature("reN36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMongolian}', value='#x17FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN37() throws Exception {
        checkSignature("reN37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtendedAdditional}', value='#x18AF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN38() throws Exception {
        checkSignature("reN38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGreekExtended}', value='#x1EFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN39() throws Exception {
        checkSignature("reN39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-B}', value='#x017F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN4() throws Exception {
        checkSignature("reN4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeneralPunctuation}', value='#x1FFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN40() throws Exception {
        checkSignature("reN40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSuperscriptsandSubscripts}', value='#x206F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN41() throws Exception {
        checkSignature("reN41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCurrencySymbols}', value='#x209F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN42() throws Exception {
        checkSignature("reN42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningMarksforSymbols}', value='#x20CF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN43() throws Exception {
        checkSignature("reN43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLetterlikeSymbols}', value='#x20FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN44() throws Exception {
        checkSignature("reN44.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsNumberForms}', value='#x214F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN45() throws Exception {
        checkSignature("reN45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArrows}', value='#x218F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN46() throws Exception {
        checkSignature("reN46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMathematicalOperators}', value='#x21FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN47() throws Exception {
        checkSignature("reN47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousTechnical}', value='#x22FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN48() throws Exception {
        checkSignature("reN48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsControlPictures}', value='#x23FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN49() throws Exception {
        checkSignature("reN49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIPAExtensions}', value='#x024F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN5() throws Exception {
        checkSignature("reN5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOpticalCharacterRecognition}', value='#x243F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN50() throws Exception {
        checkSignature("reN50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedAlphanumerics}', value='#x245F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN51() throws Exception {
        checkSignature("reN51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBoxDrawing}', value='#x24FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN52() throws Exception {
        checkSignature("reN52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBlockElements}', value='#x257F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN53() throws Exception {
        checkSignature("reN53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeometricShapes}', value='#x259F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN54() throws Exception {
        checkSignature("reN54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousSymbols}', value='#x25FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN55() throws Exception {
        checkSignature("reN55.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDingbats}', value='#x26FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN56() throws Exception {
        checkSignature("reN56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBraillePatterns}', value='#x27BF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN57() throws Exception {
        checkSignature("reN57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKRadicalsSupplement}', value='#x28FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN58() throws Exception {
        checkSignature("reN58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKangxiRadicals}', value='#x2EFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN59() throws Exception {
        checkSignature("reN59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpacingModifierLetters}', value='#x02AF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN6() throws Exception {
        checkSignature("reN6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIdeographicDescriptionCharacters}', value='#x2FDF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN60() throws Exception {
        checkSignature("reN60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKSymbolsandPunctuation}', value='#x2FFF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN61() throws Exception {
        checkSignature("reN61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHiragana}', value='#x303F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN62() throws Exception {
        checkSignature("reN62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKatakana}', value='#x309F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN63() throws Exception {
        checkSignature("reN63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofo}', value='#x30FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN64() throws Exception {
        checkSignature("reN64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulCompatibilityJamo}', value='#x312F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN65() throws Exception {
        checkSignature("reN65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKanbun}', value='#x318F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN66() throws Exception {
        checkSignature("reN66.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofoExtended}', value='#x319F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN67() throws Exception {
        checkSignature("reN67.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedCJKLettersandMonths}', value='#x31BF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN68() throws Exception {
        checkSignature("reN68.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibility}', value='#x32FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN69() throws Exception {
        checkSignature("reN69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographsExtensionA}', value='#x33FF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN70() throws Exception {
        checkSignature("reN70.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographs}', value='#x4DB5;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN71() throws Exception {
        checkSignature("reN71.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiSyllables}', value='#x9FFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN72() throws Exception {
        checkSignature("reN72.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiRadicals}', value='#xA48F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN73() throws Exception {
        checkSignature("reN73.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulSyllables}', value='#xA4CF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN74() throws Exception {
        checkSignature("reN74.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHighSurrogates}', value='힣', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    public void reN75() {
        assertCompiles("reN75.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityIdeographs}', value='#xF8FF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN79() throws Exception {
        checkSignature("reN79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGreek}', value='#x036F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN8() throws Exception {
        checkSignature("reN8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsAlphabeticPresentationForms}', value='#xFAFF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN80() throws Exception {
        checkSignature("reN80.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabicPresentationForms-A}', value='#xFB4F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN81() throws Exception {
        checkSignature("reN81.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningHalfMarks}', value='#xFDFF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN82() throws Exception {
        checkSignature("reN82.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityForms}', value='#xFE2F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN83() throws Exception {
        checkSignature("reN83.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSmallFormVariants}', value='#xFE4F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN84() throws Exception {
        checkSignature("reN84.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabicPresentationForms-B}', value='#xFE6F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN85() throws Exception {
        checkSignature("reN85.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpecials}', value='#xFEFE;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN86() throws Exception {
        checkSignature("reN86.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHalfwidthandFullwidthForms}', value='#xFEFF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN87() throws Exception {
        checkSignature("reN87.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpecials}', value='#xFFEF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN88() throws Exception {
        checkSignature("reN88.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOldItalic}', value='#xFFFD;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN89() throws Exception {
        checkSignature("reN89.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCyrillic}', value='#x03FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN9() throws Exception {
        checkSignature("reN9.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGothic}', value='#x1032F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN90() throws Exception {
        checkSignature("reN90.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDeseret}', value='#x1034F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN91() throws Exception {
        checkSignature("reN91.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsByzantineMusicalSymbols}', value='#x1044F;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN92() throws Exception {
        checkSignature("reN92.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMusicalSymbols}', value='#x1D0FF;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN93() throws Exception {
        checkSignature("reN93.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMathematicalAlphanumericSymbols}', value='#x1D1FF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN94() throws Exception {
        checkSignature("reN94.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographsExtensionB}', value='#x1D7FF;', type='invalid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN95() throws Exception {
        checkSignature("reN95.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityIdeographsSupplement}', value='#x2A6D6;',
     * type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN96() throws Exception {
        checkSignature("reN96.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTags}', value='#x2FA1F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN97() throws Exception {
        checkSignature("reN97.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}', value='#xE007F;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN98() throws Exception {
        checkSignature("reN98.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}', value='#xFFFFD;', type='invalid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reN99() throws Exception {
        checkSignature("reN99.xsd");
    }
}
