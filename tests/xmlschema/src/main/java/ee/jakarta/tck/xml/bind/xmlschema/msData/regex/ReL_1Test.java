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
public class ReL_1Test extends MultiSchemaTestSupport {

    public ReL_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBasicLatin}+', value='#x9;#xA;#xD;#x20;#x007F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL1() throws Exception {
        checkSignature("reL1.xsd");
    }

    /**
     * Legacy test case: reL1.v
     */
    @Test
    @Tag("positive")
    public void reL1_document() throws Exception {
        validDocument("reL1.xsd", "reL1.xml", "rel1-reL1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL1_validationCheck() throws Exception {
        validationCheck("reL1.xsd", "reL1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArmenian}+', value='#x0530;#x058F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL10() throws Exception {
        checkSignature("reL10.xsd");
    }

    /**
     * Legacy test case: reL10.v
     */
    @Test
    @Tag("positive")
    public void reL10_document() throws Exception {
        validDocument("reL10.xsd", "reL10.xml", "rel10-reL10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL10_validationCheck() throws Exception {
        validationCheck("reL10.xsd", "reL10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHebrew}+', value='#x0590;#x05FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL11() throws Exception {
        checkSignature("reL11.xsd");
    }

    /**
     * Legacy test case: reL11.v
     */
    @Test
    @Tag("positive")
    public void reL11_document() throws Exception {
        validDocument("reL11.xsd", "reL11.xml", "rel11-reL11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL11_validationCheck() throws Exception {
        validationCheck("reL11.xsd", "reL11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArabic}+', value='#x0600;#x06FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL12() throws Exception {
        checkSignature("reL12.xsd");
    }

    /**
     * Legacy test case: reL12.v
     */
    @Test
    @Tag("positive")
    public void reL12_document() throws Exception {
        validDocument("reL12.xsd", "reL12.xml", "rel12-reL12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL12_validationCheck() throws Exception {
        validationCheck("reL12.xsd", "reL12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSyriac}+', value='#x0700;#x074F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL13() throws Exception {
        checkSignature("reL13.xsd");
    }

    /**
     * Legacy test case: reL13.v
     */
    @Test
    @Tag("positive")
    public void reL13_document() throws Exception {
        validDocument("reL13.xsd", "reL13.xml", "rel13-reL13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL13_validationCheck() throws Exception {
        validationCheck("reL13.xsd", "reL13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThaana}+', value='#x0780;#x07BF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL14() throws Exception {
        checkSignature("reL14.xsd");
    }

    /**
     * Legacy test case: reL14.v
     */
    @Test
    @Tag("positive")
    public void reL14_document() throws Exception {
        validDocument("reL14.xsd", "reL14.xml", "rel14-reL14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL14_validationCheck() throws Exception {
        validationCheck("reL14.xsd", "reL14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsDevanagari}+', value='#x0900;#x097F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL15() throws Exception {
        checkSignature("reL15.xsd");
    }

    /**
     * Legacy test case: reL15.v
     */
    @Test
    @Tag("positive")
    public void reL15_document() throws Exception {
        validDocument("reL15.xsd", "reL15.xml", "rel15-reL15.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL15_validationCheck() throws Exception {
        validationCheck("reL15.xsd", "reL15.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsBengali}+', value='#x0980;#x09FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL16() throws Exception {
        checkSignature("reL16.xsd");
    }

    /**
     * Legacy test case: reL16.v
     */
    @Test
    @Tag("positive")
    public void reL16_document() throws Exception {
        validDocument("reL16.xsd", "reL16.xml", "rel16-reL16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL16_validationCheck() throws Exception {
        validationCheck("reL16.xsd", "reL16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGurmukhi}+', value='#x0A00;#x0A7F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL17() throws Exception {
        checkSignature("reL17.xsd");
    }

    /**
     * Legacy test case: reL17.v
     */
    @Test
    @Tag("positive")
    public void reL17_document() throws Exception {
        validDocument("reL17.xsd", "reL17.xml", "rel17-reL17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL17_validationCheck() throws Exception {
        validationCheck("reL17.xsd", "reL17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGujarati}+', value='#x0A80;#x0AFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL18() throws Exception {
        checkSignature("reL18.xsd");
    }

    /**
     * Legacy test case: reL18.v
     */
    @Test
    @Tag("positive")
    public void reL18_document() throws Exception {
        validDocument("reL18.xsd", "reL18.xml", "rel18-reL18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL18_validationCheck() throws Exception {
        validationCheck("reL18.xsd", "reL18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOriya}+', value='#x0B00;#x0B7F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL19() throws Exception {
        checkSignature("reL19.xsd");
    }

    /**
     * Legacy test case: reL19.v
     */
    @Test
    @Tag("positive")
    public void reL19_document() throws Exception {
        validDocument("reL19.xsd", "reL19.xml", "rel19-reL19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL19_validationCheck() throws Exception {
        validationCheck("reL19.xsd", "reL19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatin-1Supplement}+', value='#x0080;#x00FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL2() throws Exception {
        checkSignature("reL2.xsd");
    }

    /**
     * Legacy test case: reL2.v
     */
    @Test
    @Tag("positive")
    public void reL2_document() throws Exception {
        validDocument("reL2.xsd", "reL2.xml", "rel2-reL2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL2_validationCheck() throws Exception {
        validationCheck("reL2.xsd", "reL2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTamil}+', value='#x0B80;#x0BFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL20() throws Exception {
        checkSignature("reL20.xsd");
    }

    /**
     * Legacy test case: reL20.v
     */
    @Test
    @Tag("positive")
    public void reL20_document() throws Exception {
        validDocument("reL20.xsd", "reL20.xml", "rel20-reL20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL20_validationCheck() throws Exception {
        validationCheck("reL20.xsd", "reL20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTelugu}+', value='#x0C00;#x0C7F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL21() throws Exception {
        checkSignature("reL21.xsd");
    }

    /**
     * Legacy test case: reL21.v
     */
    @Test
    @Tag("positive")
    public void reL21_document() throws Exception {
        validDocument("reL21.xsd", "reL21.xml", "rel21-reL21.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL21_validationCheck() throws Exception {
        validationCheck("reL21.xsd", "reL21.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKannada}+', value='#x0C80;#x0CFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL22() throws Exception {
        checkSignature("reL22.xsd");
    }

    /**
     * Legacy test case: reL22.v
     */
    @Test
    @Tag("positive")
    public void reL22_document() throws Exception {
        validDocument("reL22.xsd", "reL22.xml", "rel22-reL22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL22_validationCheck() throws Exception {
        validationCheck("reL22.xsd", "reL22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMalayalam}+', value='#x0D00;#x0D7F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL23() throws Exception {
        checkSignature("reL23.xsd");
    }

    /**
     * Legacy test case: reL23.v
     */
    @Test
    @Tag("positive")
    public void reL23_document() throws Exception {
        validDocument("reL23.xsd", "reL23.xml", "rel23-reL23.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL23_validationCheck() throws Exception {
        validationCheck("reL23.xsd", "reL23.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSinhala}+', value='#x0D80;#x0DFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL24() throws Exception {
        checkSignature("reL24.xsd");
    }

    /**
     * Legacy test case: reL24.v
     */
    @Test
    @Tag("positive")
    public void reL24_document() throws Exception {
        validDocument("reL24.xsd", "reL24.xml", "rel24-reL24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL24_validationCheck() throws Exception {
        validationCheck("reL24.xsd", "reL24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsThai}+', value='#x0E00;#x0E7F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL25() throws Exception {
        checkSignature("reL25.xsd");
    }

    /**
     * Legacy test case: reL25.v
     */
    @Test
    @Tag("positive")
    public void reL25_document() throws Exception {
        validDocument("reL25.xsd", "reL25.xml", "rel25-reL25.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL25_validationCheck() throws Exception {
        validationCheck("reL25.xsd", "reL25.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLao}+', value='#x0E80;#x0EFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL26() throws Exception {
        checkSignature("reL26.xsd");
    }

    /**
     * Legacy test case: reL26.v
     */
    @Test
    @Tag("positive")
    public void reL26_document() throws Exception {
        validDocument("reL26.xsd", "reL26.xml", "rel26-reL26.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL26_validationCheck() throws Exception {
        validationCheck("reL26.xsd", "reL26.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsTibetan}+', value='#x0F00;#x0FFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL27() throws Exception {
        checkSignature("reL27.xsd");
    }

    /**
     * Legacy test case: reL27.v
     */
    @Test
    @Tag("positive")
    public void reL27_document() throws Exception {
        validDocument("reL27.xsd", "reL27.xml", "rel27-reL27.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL27_validationCheck() throws Exception {
        validationCheck("reL27.xsd", "reL27.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMyanmar}+', value='#x1000;#x109F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL28() throws Exception {
        checkSignature("reL28.xsd");
    }

    /**
     * Legacy test case: reL28.v
     */
    @Test
    @Tag("positive")
    public void reL28_document() throws Exception {
        validDocument("reL28.xsd", "reL28.xml", "rel28-reL28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL28_validationCheck() throws Exception {
        validationCheck("reL28.xsd", "reL28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeorgian}+', value='#x10A0;#x10FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL29() throws Exception {
        checkSignature("reL29.xsd");
    }

    /**
     * Legacy test case: reL29.v
     */
    @Test
    @Tag("positive")
    public void reL29_document() throws Exception {
        validDocument("reL29.xsd", "reL29.xml", "rel29-reL29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL29_validationCheck() throws Exception {
        validationCheck("reL29.xsd", "reL29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-A}+', value='#x0100;#x017F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL3() throws Exception {
        checkSignature("reL3.xsd");
    }

    /**
     * Legacy test case: reL3.v
     */
    @Test
    @Tag("positive")
    public void reL3_document() throws Exception {
        validDocument("reL3.xsd", "reL3.xml", "rel3-reL3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL3_validationCheck() throws Exception {
        validationCheck("reL3.xsd", "reL3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsHangulJamo}+', value='#x1100;#x11FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL30() throws Exception {
        checkSignature("reL30.xsd");
    }

    /**
     * Legacy test case: reL30.v
     */
    @Test
    @Tag("positive")
    public void reL30_document() throws Exception {
        validDocument("reL30.xsd", "reL30.xml", "rel30-reL30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL30_validationCheck() throws Exception {
        validationCheck("reL30.xsd", "reL30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsEthiopic}+', value='#x1200;#x137F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL31() throws Exception {
        checkSignature("reL31.xsd");
    }

    /**
     * Legacy test case: reL31.v
     */
    @Test
    @Tag("positive")
    public void reL31_document() throws Exception {
        validDocument("reL31.xsd", "reL31.xml", "rel31-reL31.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL31_validationCheck() throws Exception {
        validationCheck("reL31.xsd", "reL31.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCherokee}+', value='#x13A0;#x13FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL32() throws Exception {
        checkSignature("reL32.xsd");
    }

    /**
     * Legacy test case: reL32.v
     */
    @Test
    @Tag("positive")
    public void reL32_document() throws Exception {
        validDocument("reL32.xsd", "reL32.xml", "rel32-reL32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL32_validationCheck() throws Exception {
        validationCheck("reL32.xsd", "reL32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsUnifiedCanadianAboriginalSyllabics}+', value='#x1400;#x167F;',
     * type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL33() throws Exception {
        checkSignature("reL33.xsd");
    }

    /**
     * Legacy test case: reL33.v
     */
    @Test
    @Tag("positive")
    public void reL33_document() throws Exception {
        validDocument("reL33.xsd", "reL33.xml", "rel33-reL33.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL33_validationCheck() throws Exception {
        validationCheck("reL33.xsd", "reL33.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsOgham}+', value='#x1680;#x169F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL34() throws Exception {
        checkSignature("reL34.xsd");
    }

    /**
     * Legacy test case: reL34.v
     */
    @Test
    @Tag("positive")
    public void reL34_document() throws Exception {
        validDocument("reL34.xsd", "reL34.xml", "rel34-reL34.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL34_validationCheck() throws Exception {
        validationCheck("reL34.xsd", "reL34.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsRunic}+', value='#x16A0;#x16FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL35() throws Exception {
        checkSignature("reL35.xsd");
    }

    /**
     * Legacy test case: reL35.v
     */
    @Test
    @Tag("positive")
    public void reL35_document() throws Exception {
        validDocument("reL35.xsd", "reL35.xml", "rel35-reL35.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL35_validationCheck() throws Exception {
        validationCheck("reL35.xsd", "reL35.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsKhmer}+', value='#x1780;#x17FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL36() throws Exception {
        checkSignature("reL36.xsd");
    }

    /**
     * Legacy test case: reL36.v
     */
    @Test
    @Tag("positive")
    public void reL36_document() throws Exception {
        validDocument("reL36.xsd", "reL36.xml", "rel36-reL36.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL36_validationCheck() throws Exception {
        validationCheck("reL36.xsd", "reL36.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsMongolian}+', value='#x1800;#x18AF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL37() throws Exception {
        checkSignature("reL37.xsd");
    }

    /**
     * Legacy test case: reL37.v
     */
    @Test
    @Tag("positive")
    public void reL37_document() throws Exception {
        validDocument("reL37.xsd", "reL37.xml", "rel37-reL37.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL37_validationCheck() throws Exception {
        validationCheck("reL37.xsd", "reL37.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtendedAdditional}+', value='#x1E00;#x1EFF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL38() throws Exception {
        checkSignature("reL38.xsd");
    }

    /**
     * Legacy test case: reL38.v
     */
    @Test
    @Tag("positive")
    public void reL38_document() throws Exception {
        validDocument("reL38.xsd", "reL38.xml", "rel38-reL38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL38_validationCheck() throws Exception {
        validationCheck("reL38.xsd", "reL38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGreekExtended}+', value='#x1F00;#x1FFF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL39() throws Exception {
        checkSignature("reL39.xsd");
    }

    /**
     * Legacy test case: reL39.v
     */
    @Test
    @Tag("positive")
    public void reL39_document() throws Exception {
        validDocument("reL39.xsd", "reL39.xml", "rel39-reL39.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL39_validationCheck() throws Exception {
        validationCheck("reL39.xsd", "reL39.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLatinExtended-B}+', value='#x0180;#x024F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL4() throws Exception {
        checkSignature("reL4.xsd");
    }

    /**
     * Legacy test case: reL4.v
     */
    @Test
    @Tag("positive")
    public void reL4_document() throws Exception {
        validDocument("reL4.xsd", "reL4.xml", "rel4-reL4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL4_validationCheck() throws Exception {
        validationCheck("reL4.xsd", "reL4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsGeneralPunctuation}+', value='#x2000;#x206F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL40() throws Exception {
        checkSignature("reL40.xsd");
    }

    /**
     * Legacy test case: reL40.v
     */
    @Test
    @Tag("positive")
    public void reL40_document() throws Exception {
        validDocument("reL40.xsd", "reL40.xml", "rel40-reL40.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL40_validationCheck() throws Exception {
        validationCheck("reL40.xsd", "reL40.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsSuperscriptsandSubscripts}+', value='#x2070;#x209F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL41() throws Exception {
        checkSignature("reL41.xsd");
    }

    /**
     * Legacy test case: reL41.v
     */
    @Test
    @Tag("positive")
    public void reL41_document() throws Exception {
        validDocument("reL41.xsd", "reL41.xml", "rel41-reL41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL41_validationCheck() throws Exception {
        validationCheck("reL41.xsd", "reL41.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCurrencySymbols}+', value='#x20A0;#x20CF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL42() throws Exception {
        checkSignature("reL42.xsd");
    }

    /**
     * Legacy test case: reL42.v
     */
    @Test
    @Tag("positive")
    public void reL42_document() throws Exception {
        validDocument("reL42.xsd", "reL42.xml", "rel42-reL42.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL42_validationCheck() throws Exception {
        validationCheck("reL42.xsd", "reL42.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsCombiningMarksforSymbols}+', value='#x20D0;#x20FF;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL43() throws Exception {
        checkSignature("reL43.xsd");
    }

    /**
     * Legacy test case: reL43.v
     */
    @Test
    @Tag("positive")
    public void reL43_document() throws Exception {
        validDocument("reL43.xsd", "reL43.xml", "rel43-reL43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL43_validationCheck() throws Exception {
        validationCheck("reL43.xsd", "reL43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsLetterlikeSymbols}+', value='#x2100;#x214F;', type='valid',
     * RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL44() throws Exception {
        checkSignature("reL44.xsd");
    }

    /**
     * Legacy test case: reL44.v
     */
    @Test
    @Tag("positive")
    public void reL44_document() throws Exception {
        validDocument("reL44.xsd", "reL44.xml", "rel44-reL44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL44_validationCheck() throws Exception {
        validationCheck("reL44.xsd", "reL44.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsNumberForms}+', value='#x2150;#x218F;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL45() throws Exception {
        checkSignature("reL45.xsd");
    }

    /**
     * Legacy test case: reL45.v
     */
    @Test
    @Tag("positive")
    public void reL45_document() throws Exception {
        validDocument("reL45.xsd", "reL45.xml", "rel45-reL45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL45_validationCheck() throws Exception {
        validationCheck("reL45.xsd", "reL45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsArrows}+', value='#x2190;#x21FF;', type='valid', RULE='25,36'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reL46() throws Exception {
        checkSignature("reL46.xsd");
    }

    /**
     * Legacy test case: reL46.v
     */
    @Test
    @Tag("positive")
    public void reL46_document() throws Exception {
        validDocument("reL46.xsd", "reL46.xml", "rel46-reL46.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reL46_validationCheck() throws Exception {
        validationCheck("reL46.xsd", "reL46.xml");
    }
}
