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
public class ReGTest extends MultiSchemaTestSupport {

    public ReGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='[0-z]*', value='/', type='invalid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG10() throws Exception {
        checkSignature("reG10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\n]', value='#xA;', type='valid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG11() throws Exception {
        checkSignature("reG11.xsd");
    }

    /**
     * Legacy test case: reG11.v
     */
    @Test
    @Tag("positive")
    public void reG11_document() throws Exception {
        validDocument("reG11.xsd", "reG11.xml", "reg11-reG11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG11_validationCheck() throws Exception {
        validationCheck("reG11.xsd", "reG11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\t]', value='#x9;', type='valid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG13() throws Exception {
        checkSignature("reG13.xsd");
    }

    /**
     * Legacy test case: reG13.v
     */
    @Test
    @Tag("positive")
    public void reG13_document() throws Exception {
        validDocument("reG13.xsd", "reG13.xml", "reg13-reG13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG13_validationCheck() throws Exception {
        validationCheck("reG13.xsd", "reG13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\\\|\.\?\*\+\(\)\{\}\-\[\]\^]*', value='\|.?*+(){}-[]^', type='valid',
     * RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG14() throws Exception {
        checkSignature("reG14.xsd");
    }

    /**
     * Legacy test case: reG14.v
     */
    @Test
    @Tag("positive")
    public void reG14_document() throws Exception {
        validDocument("reG14.xsd", "reG14.xml", "reg14-reG14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG14_validationCheck() throws Exception {
        validationCheck("reG14.xsd", "reG14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[^a-z^]', value='', type='error', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG16() throws Exception {
        checkSignature("reG16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\\-\{^]', value='', type='error', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG17() throws Exception {
        checkSignature("reG17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?a?', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG18() throws Exception {
        checkSignature("reG18.xsd");
    }

    /**
     * Legacy test case: reG18.v
     */
    @Test
    @Tag("positive")
    public void reG18_document() throws Exception {
        validDocument("reG18.xsd", "reG18.xml", "reg18-reG18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG18_validationCheck() throws Exception {
        validationCheck("reG18.xsd", "reG18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?b?', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG19() throws Exception {
        checkSignature("reG19.xsd");
    }

    /**
     * Legacy test case: reG19.v
     */
    @Test
    @Tag("positive")
    public void reG19_document() throws Exception {
        validDocument("reG19.xsd", "reG19.xml", "reg19-reG19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG19_validationCheck() throws Exception {
        validationCheck("reG19.xsd", "reG19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a]', value='b', type='invalid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG2() throws Exception {
        checkSignature("reG2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?c?', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG20() throws Exception {
        checkSignature("reG20.xsd");
    }

    /**
     * Legacy test case: reG20.v
     */
    @Test
    @Tag("positive")
    public void reG20_document() throws Exception {
        validDocument("reG20.xsd", "reG20.xml", "reg20-reG20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG20_validationCheck() throws Exception {
        validationCheck("reG20.xsd", "reG20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?d?', type='invalid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG21() throws Exception {
        checkSignature("reG21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG22() throws Exception {
        checkSignature("reG22.xsd");
    }

    /**
     * Legacy test case: reG22.v
     */
    @Test
    @Tag("positive")
    public void reG22_document() throws Exception {
        validDocument("reG22.xsd", "reG22.xml", "reg22-reG22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG22_validationCheck() throws Exception {
        validationCheck("reG22.xsd", "reG22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?1?', type='invalid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG23() throws Exception {
        checkSignature("reG23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='? ?', type='invalid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG24() throws Exception {
        checkSignature("reG24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\S\D\?a-c\?]+', value='?#x9;?', type='invalid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG25() throws Exception {
        checkSignature("reG25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG26() throws Exception {
        checkSignature("reG26.xsd");
    }

    /**
     * Legacy test case: reG26.v
     */
    @Test
    @Tag("positive")
    public void reG26_document() throws Exception {
        validDocument("reG26.xsd", "reG26.xml", "reg26-reG26.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG26_validationCheck() throws Exception {
        validationCheck("reG26.xsd", "reG26.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='a-1x-7', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG27() throws Exception {
        checkSignature("reG27.xsd");
    }

    /**
     * Legacy test case: reG27.v
     */
    @Test
    @Tag("positive")
    public void reG27_document() throws Exception {
        validDocument("reG27.xsd", "reG27.xml", "reg27-reG27.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG27_validationCheck() throws Exception {
        validationCheck("reG27.xsd", "reG27.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='c-4z-9', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG28() throws Exception {
        checkSignature("reG28.xsd");
    }

    /**
     * Legacy test case: reG28.v
     */
    @Test
    @Tag("positive")
    public void reG28_document() throws Exception {
        validDocument("reG28.xsd", "reG28.xml", "reg28-reG28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG28_validationCheck() throws Exception {
        validationCheck("reG28.xsd", "reG28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='a-1z-8a-1z-9', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG29() throws Exception {
        checkSignature("reG29.xsd");
    }

    /**
     * Legacy test case: reG29.v
     */
    @Test
    @Tag("positive")
    public void reG29_document() throws Exception {
        validDocument("reG29.xsd", "reG29.xml", "reg29-reG29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG29_validationCheck() throws Exception {
        validationCheck("reG29.xsd", "reG29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a]', value='', type='invalid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG3() throws Exception {
        checkSignature("reG3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='a1z-9', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG30() throws Exception {
        checkSignature("reG30.xsd");
    }

    /**
     * Legacy test case: reG30.v
     */
    @Test
    @Tag("positive")
    public void reG30_document() throws Exception {
        validDocument("reG30.xsd", "reG30.xml", "reg30-reG30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG30_validationCheck() throws Exception {
        validationCheck("reG30.xsd", "reG30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='a-1z8', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG31() throws Exception {
        checkSignature("reG31.xsd");
    }

    /**
     * Legacy test case: reG31.v
     */
    @Test
    @Tag("positive")
    public void reG31_document() throws Exception {
        validDocument("reG31.xsd", "reG31.xml", "reg31-reG31.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG31_validationCheck() throws Exception {
        validationCheck("reG31.xsd", "reG31.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='a-1', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG32() throws Exception {
        checkSignature("reG32.xsd");
    }

    /**
     * Legacy test case: reG32.v
     */
    @Test
    @Tag("positive")
    public void reG32_document() throws Exception {
        validDocument("reG32.xsd", "reG32.xml", "reg32-reG32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG32_validationCheck() throws Exception {
        validationCheck("reG32.xsd", "reG32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-1-4x-z-7-9]*', value='z-9', type='valid', RULE='14'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG33() throws Exception {
        checkSignature("reG33.xsd");
    }

    /**
     * Legacy test case: reG33.v
     */
    @Test
    @Tag("positive")
    public void reG33_document() throws Exception {
        validDocument("reG33.xsd", "reG33.xml", "reg33-reG33.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG33_validationCheck() throws Exception {
        validationCheck("reG33.xsd", "reG33.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-\\]', value='', type='error', RULE='18'
     */
    @Test
    @Tag("negative")
    public void reG34() {
        assertCompilationFails("reG34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-\[]', value='', type='invalid', RULE='18'
     */
    @Test
    @Tag("negative")
    public void reG35() {
        assertCompilationFails("reG35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\*a]*', value='a*a****aaaaa*', type='valid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG36() throws Exception {
        checkSignature("reG36.xsd");
    }

    /**
     * Legacy test case: reG36.v
     */
    @Test
    @Tag("positive")
    public void reG36_document() throws Exception {
        validDocument("reG36.xsd", "reG36.xml", "reg36-reG36.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG36_validationCheck() throws Exception {
        validationCheck("reG36.xsd", "reG36.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-;]', value='', type='error', RULE='18'
     */
    @Test
    @Tag("negative")
    public void reG37() {
        assertCompilationFails("reG37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[1-\]]+', value='1]', type='valid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG38() throws Exception {
        checkSignature("reG38.xsd");
    }

    /**
     * Legacy test case: reG38.v
     */
    @Test
    @Tag("positive")
    public void reG38_document() throws Exception {
        validDocument("reG38.xsd", "reG38.xml", "reg38-reG38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG38_validationCheck() throws Exception {
        validationCheck("reG38.xsd", "reG38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[1-\]]+', value='0', type='invalid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG39() throws Exception {
        checkSignature("reG39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[1-3]{1,4}', value='123', type='valid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG4() throws Exception {
        checkSignature("reG4.xsd");
    }

    /**
     * Legacy test case: reG4.v
     */
    @Test
    @Tag("positive")
    public void reG4_document() throws Exception {
        validDocument("reG4.xsd", "reG4.xml", "reg4-reG4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG4_validationCheck() throws Exception {
        validationCheck("reG4.xsd", "reG4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[1-\]]+', value='^', type='invalid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG40() throws Exception {
        checkSignature("reG40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[2-\\]', value='', type='error', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG41() throws Exception {
        checkSignature("reG41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[2-\[]', value='', type='error', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG42() throws Exception {
        checkSignature("reG42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[=-&gt;]', value='=', type='valid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG43() throws Exception {
        checkSignature("reG43.xsd");
    }

    /**
     * Legacy test case: reG43.v
     */
    @Test
    @Tag("positive")
    public void reG43_document() throws Exception {
        validDocument("reG43.xsd", "reG43.xml", "reg43-reG43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG43_validationCheck() throws Exception {
        validationCheck("reG43.xsd", "reG43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[=-&gt;]', value='&gt;', type='valid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG44() throws Exception {
        checkSignature("reG44.xsd");
    }

    /**
     * Legacy test case: reG44.v
     */
    @Test
    @Tag("positive")
    public void reG44_document() throws Exception {
        validDocument("reG44.xsd", "reG44.xml", "reg44-reG44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG44_validationCheck() throws Exception {
        validationCheck("reG44.xsd", "reG44.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[=-&gt;]', value='\?', type='invalid', RULE='18'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG45() throws Exception {
        checkSignature("reG45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[&gt;-=]', value='', type='error', RULE='18'
     */
    @Test
    @Tag("negative")
    public void reG46() {
        assertCompilationFails("reG46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[&#64;]', value='&#64;', type='valid', RULE='19'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG47() throws Exception {
        checkSignature("reG47.xsd");
    }

    /**
     * Legacy test case: reG47.v
     */
    @Test
    @Tag("positive")
    public void reG47_document() throws Exception {
        validDocument("reG47.xsd", "reG47.xml", "reg47-reG47.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG47_validationCheck() throws Exception {
        validationCheck("reG47.xsd", "reG47.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[&#64;]', value='a', type='invalid', RULE='19'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG48() throws Exception {
        checkSignature("reG48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[?]', value='#x0FFF;', type='valid', RULE='19'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG49() throws Exception {
        checkSignature("reG49.xsd");
    }

    /**
     * Legacy test case: reG49.v
     */
    @Test
    @Tag("positive")
    public void reG49_document() throws Exception {
        validDocument("reG49.xsd", "reG49.xml", "reg49-reG49.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG49_validationCheck() throws Exception {
        validationCheck("reG49.xsd", "reG49.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[#x10000;]', value='#x10000;', type='valid', RULE='19'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG50() throws Exception {
        checkSignature("reG50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[#x10000;]', value='#x10001;', type='invalid', RULE='19'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG51() throws Exception {
        checkSignature("reG51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-a]', value='a', type='valid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG6() throws Exception {
        checkSignature("reG6.xsd");
    }

    /**
     * Legacy test case: reG6.v
     */
    @Test
    @Tag("positive")
    public void reG6_document() throws Exception {
        validDocument("reG6.xsd", "reG6.xml", "reg6-reG6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG6_validationCheck() throws Exception {
        validationCheck("reG6.xsd", "reG6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-a]', value='b', type='invalid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG7() throws Exception {
        checkSignature("reG7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[0-z]*', value='1234567890:;&lt;=&gt;?&#64;Azaz', type='valid',
     * RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG8() throws Exception {
        checkSignature("reG8.xsd");
    }

    /**
     * Legacy test case: reG8.v
     */
    @Test
    @Tag("positive")
    public void reG8_document() throws Exception {
        validDocument("reG8.xsd", "reG8.xml", "reg8-reG8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reG8_validationCheck() throws Exception {
        validationCheck("reG8.xsd", "reG8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[0-z]*', value='{', type='invalid', RULE='12,13,14,17'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reG9() throws Exception {
        checkSignature("reG9.xsd");
    }
}
