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
public class ReL_2Test extends MultiSchemaTestSupport {

    public ReL_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMathematicalOperators}+', value='#x2200;#x22FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL47() throws Exception {
        checkSignature("reL47.xsd");
    }

    /**
     * Legacy test case: reL47.v
     */
    @Test
    @Tag("positive")
    public void reL47_document() throws Exception {
        validDocument("reL47.xsd", "reL47.xml", "rel47-reL47.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL47_validationCheck() throws Exception {
        validationCheck("reL47.xsd", "reL47.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousTechnical}+', value='#x2300;#x23FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL48() throws Exception {
        checkSignature("reL48.xsd");
    }

    /**
     * Legacy test case: reL48.v
     */
    @Test
    @Tag("positive")
    public void reL48_document() throws Exception {
        validDocument("reL48.xsd", "reL48.xml", "rel48-reL48.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL48_validationCheck() throws Exception {
        validationCheck("reL48.xsd", "reL48.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsControlPictures}+', value='#x2400;#x243F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL49() throws Exception {
        checkSignature("reL49.xsd");
    }

    /**
     * Legacy test case: reL49.v
     */
    @Test
    @Tag("positive")
    public void reL49_document() throws Exception {
        validDocument("reL49.xsd", "reL49.xml", "rel49-reL49.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL49_validationCheck() throws Exception {
        validationCheck("reL49.xsd", "reL49.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIPAExtensions}+', value='#x0250;#x02AF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL5() throws Exception {
        checkSignature("reL5.xsd");
    }

    /**
     * Legacy test case: reL5.v
     */
    @Test
    @Tag("positive")
    public void reL5_document() throws Exception {
        validDocument("reL5.xsd", "reL5.xml", "rel5-reL5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL5_validationCheck() throws Exception {
        validationCheck("reL5.xsd", "reL5.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOpticalCharacterRecognition}+', value='#x2440;#x245F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL50() throws Exception {
        checkSignature("reL50.xsd");
    }

    /**
     * Legacy test case: reL50.v
     */
    @Test
    @Tag("positive")
    public void reL50_document() throws Exception {
        validDocument("reL50.xsd", "reL50.xml", "rel50-reL50.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL50_validationCheck() throws Exception {
        validationCheck("reL50.xsd", "reL50.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedAlphanumerics}+', value='#x2460;#x24FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL51() throws Exception {
        checkSignature("reL51.xsd");
    }

    /**
     * Legacy test case: reL51.v
     */
    @Test
    @Tag("positive")
    public void reL51_document() throws Exception {
        validDocument("reL51.xsd", "reL51.xml", "rel51-reL51.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL51_validationCheck() throws Exception {
        validationCheck("reL51.xsd", "reL51.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBoxDrawing}+', value='#x2500;#x257F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL52() throws Exception {
        checkSignature("reL52.xsd");
    }

    /**
     * Legacy test case: reL52.v
     */
    @Test
    @Tag("positive")
    public void reL52_document() throws Exception {
        validDocument("reL52.xsd", "reL52.xml", "rel52-reL52.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL52_validationCheck() throws Exception {
        validationCheck("reL52.xsd", "reL52.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBlockElements}+', value='#x2580;#x259F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL53() throws Exception {
        checkSignature("reL53.xsd");
    }

    /**
     * Legacy test case: reL53.v
     */
    @Test
    @Tag("positive")
    public void reL53_document() throws Exception {
        validDocument("reL53.xsd", "reL53.xml", "rel53-reL53.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL53_validationCheck() throws Exception {
        validationCheck("reL53.xsd", "reL53.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeometricShapes}+', value='#x25A0;#x25FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL54() throws Exception {
        checkSignature("reL54.xsd");
    }

    /**
     * Legacy test case: reL54.v
     */
    @Test
    @Tag("positive")
    public void reL54_document() throws Exception {
        validDocument("reL54.xsd", "reL54.xml", "rel54-reL54.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL54_validationCheck() throws Exception {
        validationCheck("reL54.xsd", "reL54.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMiscellaneousSymbols}+', value='#x2600;#x26FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL55() throws Exception {
        checkSignature("reL55.xsd");
    }

    /**
     * Legacy test case: reL55.v
     */
    @Test
    @Tag("positive")
    public void reL55_document() throws Exception {
        validDocument("reL55.xsd", "reL55.xml", "rel55-reL55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL55_validationCheck() throws Exception {
        validationCheck("reL55.xsd", "reL55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDingbats}+', value='#x2700;#x27BF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL56() throws Exception {
        checkSignature("reL56.xsd");
    }

    /**
     * Legacy test case: reL56.v
     */
    @Test
    @Tag("positive")
    public void reL56_document() throws Exception {
        validDocument("reL56.xsd", "reL56.xml", "rel56-reL56.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL56_validationCheck() throws Exception {
        validationCheck("reL56.xsd", "reL56.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBraillePatterns}+', value='#x2800;#x28FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL57() throws Exception {
        checkSignature("reL57.xsd");
    }

    /**
     * Legacy test case: reL57.v
     */
    @Test
    @Tag("positive")
    public void reL57_document() throws Exception {
        validDocument("reL57.xsd", "reL57.xml", "rel57-reL57.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL57_validationCheck() throws Exception {
        validationCheck("reL57.xsd", "reL57.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKRadicalsSupplement}+', value='#x2E80;#x2EFF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL58() throws Exception {
        checkSignature("reL58.xsd");
    }

    /**
     * Legacy test case: reL58.v
     */
    @Test
    @Tag("positive")
    public void reL58_document() throws Exception {
        validDocument("reL58.xsd", "reL58.xml", "rel58-reL58.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL58_validationCheck() throws Exception {
        validationCheck("reL58.xsd", "reL58.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKangxiRadicals}+', value='#x2F00;#x2FDF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL59() throws Exception {
        checkSignature("reL59.xsd");
    }

    /**
     * Legacy test case: reL59.v
     */
    @Test
    @Tag("positive")
    public void reL59_document() throws Exception {
        validDocument("reL59.xsd", "reL59.xml", "rel59-reL59.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL59_validationCheck() throws Exception {
        validationCheck("reL59.xsd", "reL59.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpacingModifierLetters}+', value='#x02B0;#x02FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL6() throws Exception {
        checkSignature("reL6.xsd");
    }

    /**
     * Legacy test case: reL6.v
     */
    @Test
    @Tag("positive")
    public void reL6_document() throws Exception {
        validDocument("reL6.xsd", "reL6.xml", "rel6-reL6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL6_validationCheck() throws Exception {
        validationCheck("reL6.xsd", "reL6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsIdeographicDescriptionCharacters}+', value='#x2FF0;#x2FFF;',
     * type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL60() throws Exception {
        checkSignature("reL60.xsd");
    }

    /**
     * Legacy test case: reL60.v
     */
    @Test
    @Tag("positive")
    public void reL60_document() throws Exception {
        validDocument("reL60.xsd", "reL60.xml", "rel60-reL60.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL60_validationCheck() throws Exception {
        validationCheck("reL60.xsd", "reL60.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKSymbolsandPunctuation}+', value='#x3000;#x303F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL61() throws Exception {
        checkSignature("reL61.xsd");
    }

    /**
     * Legacy test case: reL61.v
     */
    @Test
    @Tag("positive")
    public void reL61_document() throws Exception {
        validDocument("reL61.xsd", "reL61.xml", "rel61-reL61.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL61_validationCheck() throws Exception {
        validationCheck("reL61.xsd", "reL61.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHiragana}+', value='#x3040;#x309F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL62() throws Exception {
        checkSignature("reL62.xsd");
    }

    /**
     * Legacy test case: reL62.v
     */
    @Test
    @Tag("positive")
    public void reL62_document() throws Exception {
        validDocument("reL62.xsd", "reL62.xml", "rel62-reL62.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL62_validationCheck() throws Exception {
        validationCheck("reL62.xsd", "reL62.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKatakana}+', value='#x30A0;#x30FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL63() throws Exception {
        checkSignature("reL63.xsd");
    }

    /**
     * Legacy test case: reL63.v
     */
    @Test
    @Tag("positive")
    public void reL63_document() throws Exception {
        validDocument("reL63.xsd", "reL63.xml", "rel63-reL63.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL63_validationCheck() throws Exception {
        validationCheck("reL63.xsd", "reL63.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofo}+', value='#x3100;#x312F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL64() throws Exception {
        checkSignature("reL64.xsd");
    }

    /**
     * Legacy test case: reL64.v
     */
    @Test
    @Tag("positive")
    public void reL64_document() throws Exception {
        validDocument("reL64.xsd", "reL64.xml", "rel64-reL64.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL64_validationCheck() throws Exception {
        validationCheck("reL64.xsd", "reL64.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulCompatibilityJamo}+', value='#x3130;#x318F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL65() throws Exception {
        checkSignature("reL65.xsd");
    }

    /**
     * Legacy test case: reL65.v
     */
    @Test
    @Tag("positive")
    public void reL65_document() throws Exception {
        validDocument("reL65.xsd", "reL65.xml", "rel65-reL65.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL65_validationCheck() throws Exception {
        validationCheck("reL65.xsd", "reL65.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKanbun}+', value='#x3190;#x319F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL66() throws Exception {
        checkSignature("reL66.xsd");
    }

    /**
     * Legacy test case: reL66.v
     */
    @Test
    @Tag("positive")
    public void reL66_document() throws Exception {
        validDocument("reL66.xsd", "reL66.xml", "rel66-reL66.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL66_validationCheck() throws Exception {
        validationCheck("reL66.xsd", "reL66.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBopomofoExtended}+', value='#x31A0;#x31BF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL67() throws Exception {
        checkSignature("reL67.xsd");
    }

    /**
     * Legacy test case: reL67.v
     */
    @Test
    @Tag("positive")
    public void reL67_document() throws Exception {
        validDocument("reL67.xsd", "reL67.xml", "rel67-reL67.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL67_validationCheck() throws Exception {
        validationCheck("reL67.xsd", "reL67.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEnclosedCJKLettersandMonths}+', value='#x3200;#x32FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL68() throws Exception {
        checkSignature("reL68.xsd");
    }

    /**
     * Legacy test case: reL68.v
     */
    @Test
    @Tag("positive")
    public void reL68_document() throws Exception {
        validDocument("reL68.xsd", "reL68.xml", "rel68-reL68.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL68_validationCheck() throws Exception {
        validationCheck("reL68.xsd", "reL68.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibility}+', value='#x3300;#x33FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL69() throws Exception {
        checkSignature("reL69.xsd");
    }

    /**
     * Legacy test case: reL69.v
     */
    @Test
    @Tag("positive")
    public void reL69_document() throws Exception {
        validDocument("reL69.xsd", "reL69.xml", "rel69-reL69.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL69_validationCheck() throws Exception {
        validationCheck("reL69.xsd", "reL69.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographsExtensionA}+', value='#x3400;#x4DB5;',
     * type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL70() throws Exception {
        checkSignature("reL70.xsd");
    }

    /**
     * Legacy test case: reL70.v
     */
    @Test
    @Tag("positive")
    public void reL70_document() throws Exception {
        validDocument("reL70.xsd", "reL70.xml", "rel70-reL70.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL70_validationCheck() throws Exception {
        validationCheck("reL70.xsd", "reL70.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKUnifiedIdeographs}+', value='#x4E00;#x9FFF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL71() throws Exception {
        checkSignature("reL71.xsd");
    }

    /**
     * Legacy test case: reL71.v
     */
    @Test
    @Tag("positive")
    public void reL71_document() throws Exception {
        validDocument("reL71.xsd", "reL71.xml", "rel71-reL71.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL71_validationCheck() throws Exception {
        validationCheck("reL71.xsd", "reL71.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiSyllables}+', value='#xA000;#xA48F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL72() throws Exception {
        checkSignature("reL72.xsd");
    }

    /**
     * Legacy test case: reL72.v
     */
    @Test
    @Tag("positive")
    public void reL72_document() throws Exception {
        validDocument("reL72.xsd", "reL72.xml", "rel72-reL72.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL72_validationCheck() throws Exception {
        validationCheck("reL72.xsd", "reL72.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsYiRadicals}+', value='#xA490;#xA4CF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL73() throws Exception {
        checkSignature("reL73.xsd");
    }

    /**
     * Legacy test case: reL73.v
     */
    @Test
    @Tag("positive")
    public void reL73_document() throws Exception {
        validDocument("reL73.xsd", "reL73.xml", "rel73-reL73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL73_validationCheck() throws Exception {
        validationCheck("reL73.xsd", "reL73.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulSyllables}+', value='#xAC00;#xD7A3;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL74() throws Exception {
        checkSignature("reL74.xsd");
    }

    /**
     * Legacy test case: reL74.v
     */
    @Test
    @Tag("positive")
    public void reL74_document() throws Exception {
        validDocument("reL74.xsd", "reL74.xml", "rel74-reL74.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL74_validationCheck() throws Exception {
        validationCheck("reL74.xsd", "reL74.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}+', value='#xE000;#xF8FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL78() throws Exception {
        checkSignature("reL78.xsd");
    }

    /**
     * Legacy test case: reL78.v
     */
    @Test
    @Tag("positive")
    public void reL78_document() throws Exception {
        validDocument("reL78.xsd", "reL78.xml", "rel78-reL78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL78_validationCheck() throws Exception {
        validationCheck("reL78.xsd", "reL78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityIdeographs}+', value='#xF900;#xFAFF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL79() throws Exception {
        checkSignature("reL79.xsd");
    }

    /**
     * Legacy test case: reL79.v
     */
    @Test
    @Tag("positive")
    public void reL79_document() throws Exception {
        validDocument("reL79.xsd", "reL79.xml", "rel79-reL79.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL79_validationCheck() throws Exception {
        validationCheck("reL79.xsd", "reL79.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsAlphabeticPresentationForms}+', value='#xFB00;#xFB4F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL80() throws Exception {
        checkSignature("reL80.xsd");
    }

    /**
     * Legacy test case: reL80.v
     */
    @Test
    @Tag("positive")
    public void reL80_document() throws Exception {
        validDocument("reL80.xsd", "reL80.xml", "rel80-reL80.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL80_validationCheck() throws Exception {
        validationCheck("reL80.xsd", "reL80.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabicPresentationForms-A}+', value='#xFB50;#xFDFF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL81() throws Exception {
        checkSignature("reL81.xsd");
    }

    /**
     * Legacy test case: reL81.v
     */
    @Test
    @Tag("positive")
    public void reL81_document() throws Exception {
        validDocument("reL81.xsd", "reL81.xml", "rel81-reL81.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL81_validationCheck() throws Exception {
        validationCheck("reL81.xsd", "reL81.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningHalfMarks}+', value='#xFE20;#xFE2F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL82() throws Exception {
        checkSignature("reL82.xsd");
    }

    /**
     * Legacy test case: reL82.v
     */
    @Test
    @Tag("positive")
    public void reL82_document() throws Exception {
        validDocument("reL82.xsd", "reL82.xml", "rel82-reL82.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL82_validationCheck() throws Exception {
        validationCheck("reL82.xsd", "reL82.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCJKCompatibilityForms}+', value='#xFE30;#xFE4F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL83() throws Exception {
        checkSignature("reL83.xsd");
    }

    /**
     * Legacy test case: reL83.v
     */
    @Test
    @Tag("positive")
    public void reL83_document() throws Exception {
        validDocument("reL83.xsd", "reL83.xml", "rel83-reL83.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL83_validationCheck() throws Exception {
        validationCheck("reL83.xsd", "reL83.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSmallFormVariants}+', value='#xFE50;#xFE6F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL84() throws Exception {
        checkSignature("reL84.xsd");
    }

    /**
     * Legacy test case: reL84.v
     */
    @Test
    @Tag("positive")
    public void reL84_document() throws Exception {
        validDocument("reL84.xsd", "reL84.xml", "rel84-reL84.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL84_validationCheck() throws Exception {
        validationCheck("reL84.xsd", "reL84.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabicPresentationForms-B}+', value='#xFE70;#xFEFE;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL85() throws Exception {
        checkSignature("reL85.xsd");
    }

    /**
     * Legacy test case: reL85.v
     */
    @Test
    @Tag("positive")
    public void reL85_document() throws Exception {
        validDocument("reL85.xsd", "reL85.xml", "rel85-reL85.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL85_validationCheck() throws Exception {
        validationCheck("reL85.xsd", "reL85.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHalfwidthandFullwidthForms}+', value='#xFF00;#xFFEF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL87() throws Exception {
        checkSignature("reL87.xsd");
    }

    /**
     * Legacy test case: reL87.v
     */
    @Test
    @Tag("positive")
    public void reL87_document() throws Exception {
        validDocument("reL87.xsd", "reL87.xml", "rel87-reL87.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL87_validationCheck() throws Exception {
        validationCheck("reL87.xsd", "reL87.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSpecials}+', value='#xFFF0;#xFFFD;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL88() throws Exception {
        checkSignature("reL88.xsd");
    }

    /**
     * Legacy test case: reL88.v
     */
    @Test
    @Tag("positive")
    public void reL88_document() throws Exception {
        validDocument("reL88.xsd", "reL88.xml", "rel88-reL88.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL88_validationCheck() throws Exception {
        validationCheck("reL88.xsd", "reL88.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}+', value='#xF0000;#xFFFFD;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL98() throws Exception {
        checkSignature("reL98.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsPrivateUse}+', value='#x100000;#x10FFFD;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL99() throws Exception {
        checkSignature("reL99.xsd");
    }
}
