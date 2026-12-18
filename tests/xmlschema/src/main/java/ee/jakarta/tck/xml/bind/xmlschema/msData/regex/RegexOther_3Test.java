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
public class RegexOther_3Test extends MultiSchemaTestSupport {

    public RegexOther_3Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : SuperscriptsandSubscripts
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void SuperscriptsandSubscripts() throws Exception {
        checkSignature("SuperscriptsandSubscripts.xsd");
    }

    /**
     * Legacy test case: SuperscriptsandSubscripts.v
     */
    @Test
    @Tag("positive")
    public void SuperscriptsandSubscripts_document() throws Exception {
        validDocument("SuperscriptsandSubscripts.xsd",
                "SuperscriptsandSubscripts.xml", "superscriptsandsubscripts-SuperscriptsandSubscripts.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void SuperscriptsandSubscripts_validationCheck() throws Exception {
        validationCheck("SuperscriptsandSubscripts.xsd", "SuperscriptsandSubscripts.xml");
    }

    /**
     * TEST :branch : Syriac
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Syriac() throws Exception {
        checkSignature("Syriac.xsd");
    }

    /**
     * Legacy test case: Syriac.v
     */
    @Test
    @Tag("positive")
    public void Syriac_document() throws Exception {
        validDocument("Syriac.xsd", "Syriac.xml", "syriac-Syriac.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Syriac_validationCheck() throws Exception {
        validationCheck("Syriac.xsd", "Syriac.xml");
    }

    /**
     * TEST :branch : Tamil
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Tamil() throws Exception {
        checkSignature("Tamil.xsd");
    }

    /**
     * Legacy test case: Tamil.v
     */
    @Test
    @Tag("positive")
    public void Tamil_document() throws Exception {
        validDocument("Tamil.xsd", "Tamil.xml", "tamil-Tamil.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Tamil_validationCheck() throws Exception {
        validationCheck("Tamil.xsd", "Tamil.xml");
    }

    /**
     * TEST :branch : Telugu
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Telugu() throws Exception {
        checkSignature("Telugu.xsd");
    }

    /**
     * Legacy test case: Telugu.v
     */
    @Test
    @Tag("positive")
    public void Telugu_document() throws Exception {
        validDocument("Telugu.xsd", "Telugu.xml", "telugu-Telugu.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Telugu_validationCheck() throws Exception {
        validationCheck("Telugu.xsd", "Telugu.xml");
    }

    /**
     * TEST :branch : Thaana
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Thaana() throws Exception {
        checkSignature("Thaana.xsd");
    }

    /**
     * Legacy test case: Thaana.v
     */
    @Test
    @Tag("positive")
    public void Thaana_document() throws Exception {
        validDocument("Thaana.xsd", "Thaana.xml", "thaana-Thaana.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Thaana_validationCheck() throws Exception {
        validationCheck("Thaana.xsd", "Thaana.xml");
    }

    /**
     * TEST :branch : Thai
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Thai() throws Exception {
        checkSignature("Thai.xsd");
    }

    /**
     * Legacy test case: Thai.v
     */
    @Test
    @Tag("positive")
    public void Thai_document() throws Exception {
        validDocument("Thai.xsd", "Thai.xml", "thai-Thai.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Thai_validationCheck() throws Exception {
        validationCheck("Thai.xsd", "Thai.xml");
    }

    /**
     * TEST :branch : Tibetan
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void Tibetan() throws Exception {
        checkSignature("Tibetan.xsd");
    }

    /**
     * Legacy test case: Tibetan.v
     */
    @Test
    @Tag("positive")
    public void Tibetan_document() throws Exception {
        validDocument("Tibetan.xsd", "Tibetan.xml", "tibetan-Tibetan.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void Tibetan_validationCheck() throws Exception {
        validationCheck("Tibetan.xsd", "Tibetan.xml");
    }

    /**
     * TEST :branch : UnifiedCanadianAboriginalSyllabics
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void UnifiedCanadianAboriginalSyllabics() throws Exception {
        checkSignature("UnifiedCanadianAboriginalSyllabics.xsd");
    }

    /**
     * Legacy test case: UnifiedCanadianAboriginalSyllabics.v
     */
    @Test
    @Tag("positive")
    public void UnifiedCanadianAboriginalSyllabics_document() throws Exception {
        validDocument("UnifiedCanadianAboriginalSyllabics.xsd",
                "UnifiedCanadianAboriginalSyllabics.xml", "unifiedcanadianaboriginalsyllabics-UnifiedCanadianAboriginalSyllabics.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void UnifiedCanadianAboriginalSyllabics_validationCheck() throws Exception {
        validationCheck("UnifiedCanadianAboriginalSyllabics.xsd", "UnifiedCanadianAboriginalSyllabics.xml");
    }

    /**
     * TEST :branch : YiRadicals
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void YiRadicals() throws Exception {
        checkSignature("YiRadicals.xsd");
    }

    /**
     * Legacy test case: YiRadicals.v
     */
    @Test
    @Tag("positive")
    public void YiRadicals_document() throws Exception {
        validDocument("YiRadicals.xsd", "YiRadicals.xml", "yiradicals-YiRadicals.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void YiRadicals_validationCheck() throws Exception {
        validationCheck("YiRadicals.xsd", "YiRadicals.xml");
    }

    /**
     * TEST :branch : YiSyllables
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void YiSyllables() throws Exception {
        checkSignature("YiSyllables.xsd");
    }

    /**
     * Legacy test case: YiSyllables.v
     */
    @Test
    @Tag("positive")
    public void YiSyllables_document() throws Exception {
        validDocument("YiSyllables.xsd", "YiSyllables.xml", "yisyllables-YiSyllables.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void YiSyllables_validationCheck() throws Exception {
        validationCheck("YiSyllables.xsd", "YiSyllables.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*', value='',
     * type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD1() throws Exception {
        checkSignature("reD1.xsd");
    }

    /**
     * Legacy test case: reD1.v
     */
    @Test
    @Tag("positive")
    public void reD1_document() throws Exception {
        validDocument("reD1.xsd", "reD1.xml", "red1-reD1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD1_validationCheck() throws Exception {
        validationCheck("reD1.xsd", "reD1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a))', value='', type='error', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("negative")
    public void reD10() {
        assertCompilationFails("reD10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab|(d))', value='', type='error', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("negative")
    public void reD11() {
        assertCompilationFails("reD11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((a*(b*)((a))*(a))))', value='', type='error', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("negative")
    public void reD12() {
        assertCompilationFails("reD12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*', value='boy0xx',
     * type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD2() throws Exception {
        checkSignature("reD2.xsd");
    }

    /**
     * Legacy test case: reD2.v
     */
    @Test
    @Tag("positive")
    public void reD2_document() throws Exception {
        validDocument("reD2.xsd", "reD2.xml", "red2-reD2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD2_validationCheck() throws Exception {
        validationCheck("reD2.xsd", "reD2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*',
     * value='woman1y', type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD3() throws Exception {
        checkSignature("reD3.xsd");
    }

    /**
     * Legacy test case: reD3.v
     */
    @Test
    @Tag("positive")
    public void reD3_document() throws Exception {
        validDocument("reD3.xsd", "reD3.xml", "red3-reD3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD3_validationCheck() throws Exception {
        validationCheck("reD3.xsd", "reD3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*',
     * value='girl1xymany', type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD4() throws Exception {
        checkSignature("reD4.xsd");
    }

    /**
     * Legacy test case: reD4.v
     */
    @Test
    @Tag("positive")
    public void reD4_document() throws Exception {
        validDocument("reD4.xsd", "reD4.xml", "red4-reD4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD4_validationCheck() throws Exception {
        validationCheck("reD4.xsd", "reD4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*',
     * value='boy0xxwoman1ygirl1xymany', type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD5() throws Exception {
        checkSignature("reD5.xsd");
    }

    /**
     * Legacy test case: reD5.v
     */
    @Test
    @Tag("positive")
    public void reD5_document() throws Exception {
        validDocument("reD5.xsd", "reD5.xml", "red5-reD5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD5_validationCheck() throws Exception {
        validationCheck("reD5.xsd", "reD5.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*',
     * value='boy0xxwoman1ygirl1xymanyboy0xxwoman1ygirl1xymany', type='valid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD6() throws Exception {
        checkSignature("reD6.xsd");
    }

    /**
     * Legacy test case: reD6.v
     */
    @Test
    @Tag("positive")
    public void reD6_document() throws Exception {
        validDocument("reD6.xsd", "reD6.xml", "red6-reD6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reD6_validationCheck() throws Exception {
        validationCheck("reD6.xsd", "reD6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*',
     * value='boy0xxwoman1ygirl1xyman', type='invalid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD7() throws Exception {
        checkSignature("reD7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(((((boy)|(girl))[0-1][x-z]{2})?)|(man|woman)[0-1]?[y|n])*', value='boyxx',
     * type='invalid', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reD8() throws Exception {
        checkSignature("reD8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((a)', value='', type='error', RULE='2,3,4,5,6,7,8,9'
     */
    @Test
    @Tag("negative")
    public void reD9() {
        assertCompilationFails("reD9.xsd");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='1111', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB1() throws Exception {
        checkSignature("reDB1.xsd");
    }

    /**
     * Legacy test case: reDB1.v
     */
    @Test
    @Tag("positive")
    public void reDB1_document() throws Exception {
        validDocument("reDB1.xsd", "reDB1.xml", "redb1-reDB1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDB1_validationCheck() throws Exception {
        validationCheck("reDB1.xsd", "reDB1.xml");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='110100111', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB2() throws Exception {
        checkSignature("reDB2.xsd");
    }

    /**
     * Legacy test case: reDB2.v
     */
    @Test
    @Tag("positive")
    public void reDB2_document() throws Exception {
        validDocument("reDB2.xsd", "reDB2.xml", "redb2-reDB2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDB2_validationCheck() throws Exception {
        validationCheck("reDB2.xsd", "reDB2.xml");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='111', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB3() throws Exception {
        checkSignature("reDB3.xsd");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='11111', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB4() throws Exception {
        checkSignature("reDB4.xsd");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='1111111', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB5() throws Exception {
        checkSignature("reDB5.xsd");
    }

    /**
     * TEST :branch : base='base64Binary', pattern='([0-1]{4} | (0 | 1){8})', value='111111111', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDB6() throws Exception {
        checkSignature("reDB6.xsd");
    }

    /**
     * TEST :branch : base='hexBinary', pattern='AF01D1', value='AF01D1', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDC1() throws Exception {
        checkSignature("reDC1.xsd");
    }

    /**
     * Legacy test case: reDC1.v
     */
    @Test
    @Tag("positive")
    public void reDC1_document() throws Exception {
        validDocument("reDC1.xsd", "reDC1.xml", "redc1-reDC1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDC1_validationCheck() throws Exception {
        validationCheck("reDC1.xsd", "reDC1.xml");
    }

    /**
     * TEST :branch : base='float', pattern='\d*\.\d+', value='1.001', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDC2() throws Exception {
        checkSignature("reDC2.xsd");
    }

    /**
     * Legacy test case: reDC2.v
     */
    @Test
    @Tag("positive")
    public void reDC2_document() throws Exception {
        validDocument("reDC2.xsd", "reDC2.xml", "redc2-reDC2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDC2_validationCheck() throws Exception {
        validationCheck("reDC2.xsd", "reDC2.xml");
    }

    /**
     * TEST :branch : base='double', pattern='\d*\.\d+', value='1.001', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDC3() throws Exception {
        checkSignature("reDC3.xsd");
    }

    /**
     * Legacy test case: reDC3.v
     */
    @Test
    @Tag("positive")
    public void reDC3_document() throws Exception {
        validDocument("reDC3.xsd", "reDC3.xml", "redc3-reDC3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDC3_validationCheck() throws Exception {
        validationCheck("reDC3.xsd", "reDC3.xml");
    }

    /**
     * TEST :branch : base='anyURI', pattern='http://\c*', value='http://www.foo.com', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDC4() throws Exception {
        checkSignature("reDC4.xsd");
    }

    /**
     * Legacy test case: reDC4.v
     */
    @Test
    @Tag("positive")
    public void reDC4_document() throws Exception {
        validDocument("reDC4.xsd", "reDC4.xml", "redc4-reDC4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDC4_validationCheck() throws Exception {
        validationCheck("reDC4.xsd", "reDC4.xml");
    }

    /**
     * TEST :branch : base='Qname', pattern='[\i-[:]][\c-[:]]+:[\i-[:]][\c-[:]]+', value='a:b', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDC5() throws Exception {
        checkSignature("reDC5.xsd");
    }

    /**
     * Legacy test case: reDC5.v
     */
    @Test
    @Tag("positive")
    public void reDC5_document() throws Exception {
        validDocument("reDC5.xsd", "reDC5.xml", "redc5-reDC5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDC5_validationCheck() throws Exception {
        validationCheck("reDC5.xsd", "reDC5.xml");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P1111Y12M', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD1() throws Exception {
        checkSignature("reDD1.xsd");
    }

    /**
     * Legacy test case: reDD1.v
     */
    @Test
    @Tag("positive")
    public void reDD1_document() throws Exception {
        validDocument("reDD1.xsd", "reDD1.xml", "redd1-reDD1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDD1_validationCheck() throws Exception {
        validationCheck("reDD1.xsd", "reDD1.xml");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P111Y12M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD2() throws Exception {
        checkSignature("reDD2.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P1111Y1M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD3() throws Exception {
        checkSignature("reDD3.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P11111Y12M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD4() throws Exception {
        checkSignature("reDD4.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P1111Y', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD5() throws Exception {
        checkSignature("reDD5.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P12M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD6() throws Exception {
        checkSignature("reDD6.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P11111Y00M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD7() throws Exception {
        checkSignature("reDD7.xsd");
    }

    /**
     * TEST :branch : base='duration', pattern='P\p{Nd}{4}Y\p{Nd}{2}M', value='P11111Y13M', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDD8() throws Exception {
        checkSignature("reDD8.xsd");
    }

    /**
     * TEST :branch : base='dateTime', pattern='\p{Nd}{4}-\d\d-\d\dT\d\d:\d\d:\d\d', value='2001-06-06T12:12:00',
     * type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDE1() throws Exception {
        checkSignature("reDE1.xsd");
    }

    /**
     * Legacy test case: reDE1.v
     */
    @Test
    @Tag("positive")
    public void reDE1_document() throws Exception {
        validDocument("reDE1.xsd", "reDE1.xml", "rede1-reDE1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDE1_validationCheck() throws Exception {
        validationCheck("reDE1.xsd", "reDE1.xml");
    }

    /**
     * TEST :branch : base='dateTime', pattern='\p{Nd}{4}-\d\d-\d\dT\d\d:\d\d:\d\d', value='', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDE2() throws Exception {
        checkSignature("reDE2.xsd");
    }

    /**
     * TEST :branch : base='dateTime', pattern='\p{Nd}{4}-\d\d-\d\dT\d\d:\d\d:\d\d', value='2001-06-06T12:12:61',
     * type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDE3() throws Exception {
        checkSignature("reDE3.xsd");
    }

    /**
     * TEST :branch : base='dateTime', pattern='\p{Nd}{4}-\d\d-\d\dT\d\d:\d\d:\d\d', value='2001-06-32T12:12:00',
     * type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDE4() throws Exception {
        checkSignature("reDE4.xsd");
    }

    /**
     * TEST :branch : base='time', pattern='\p{Nd}{2}:\d\d:\d\d(\-\d\d:\d\d)?', value='11:00:00', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDF1() throws Exception {
        checkSignature("reDF1.xsd");
    }

    /**
     * Legacy test case: reDF1.v
     */
    @Test
    @Tag("positive")
    public void reDF1_document() throws Exception {
        validDocument("reDF1.xsd", "reDF1.xml", "redf1-reDF1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDF1_validationCheck() throws Exception {
        validationCheck("reDF1.xsd", "reDF1.xml");
    }

    /**
     * TEST :branch : base='time', pattern='\p{Nd}{2}:\d\d:\d\d(\-\d\d:\d\d)?', value='13:20:00-5:00', type='valid',
     * RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDF2() throws Exception {
        checkSignature("reDF2.xsd");
    }

    /**
     * Legacy test case: reDF2.v
     */
    @Test
    @Tag("positive")
    public void reDF2_document() throws Exception {
        validDocument("reDF2.xsd", "reDF2.xml", "redf2-reDF2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDF2_validationCheck() throws Exception {
        validationCheck("reDF2.xsd", "reDF2.xml");
    }
}
