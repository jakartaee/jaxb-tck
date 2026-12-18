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
public class ReFTest extends MultiSchemaTestSupport {

    public ReFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='[^(]{0,2}', value='a', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF10() throws Exception {
        checkSignature("reF10.xsd");
    }

    /**
     * Legacy test case: reF10.v
     */
    @Test
    @Tag("positive")
    public void reF10_document() throws Exception {
        validDocument("reF10.xsd", "reF10.xml", "ref10-reF10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF10_validationCheck() throws Exception {
        validationCheck("reF10.xsd", "reF10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[^(]{0,2}', value='ab', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF11() throws Exception {
        checkSignature("reF11.xsd");
    }

    /**
     * Legacy test case: reF11.v
     */
    @Test
    @Tag("positive")
    public void reF11_document() throws Exception {
        validDocument("reF11.xsd", "reF11.xml", "ref11-reF11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF11_validationCheck() throws Exception {
        validationCheck("reF11.xsd", "reF11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[^(]{0,2}', value=' a', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF12() throws Exception {
        checkSignature("reF12.xsd");
    }

    /**
     * Legacy test case: reF12.v
     */
    @Test
    @Tag("positive")
    public void reF12_document() throws Exception {
        validDocument("reF12.xsd", "reF12.xml", "ref12-reF12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF12_validationCheck() throws Exception {
        validationCheck("reF12.xsd", "reF12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[^(]{0,2}', value='&#64;', type='invalid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF13() throws Exception {
        checkSignature("reF13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^-z]+', value='aaz', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF14() throws Exception {
        checkSignature("reF14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^-z]+', value='a-z', type='invalid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF15() throws Exception {
        checkSignature("reF15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-d-[b-c]]', value='b', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF17() throws Exception {
        checkSignature("reF17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-d-[b-c]]', value='c', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF18() throws Exception {
        checkSignature("reF18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^a-d-b-c]', value='a-b', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF20() throws Exception {
        checkSignature("reF20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^a-d-b-c]', value='c-c', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF21() throws Exception {
        checkSignature("reF21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^a-d-b-c]', value='ab', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF22() throws Exception {
        checkSignature("reF22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^a-d-b-c]', value='cc', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF23() throws Exception {
        checkSignature("reF23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-\}]+', value='abcxyz}', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF32() throws Exception {
        checkSignature("reF32.xsd");
    }

    /**
     * Legacy test case: reF32.v
     */
    @Test
    @Tag("positive")
    public void reF32_document() throws Exception {
        validDocument("reF32.xsd", "reF32.xml", "ref32-reF32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF32_validationCheck() throws Exception {
        validationCheck("reF32.xsd", "reF32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-b-[0-9]]+', value='a1', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF34() throws Exception {
        checkSignature("reF34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-c-[^a-c]]', value='d', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF36() throws Exception {
        checkSignature("reF36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-z-[^a]]', value='b', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF39() throws Exception {
        checkSignature("reF39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^2-9a-x]{2}', value='1z', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF4() throws Exception {
        checkSignature("reF4.xsd");
    }

    /**
     * Legacy test case: reF4.v
     */
    @Test
    @Tag("positive")
    public void reF4_document() throws Exception {
        validDocument("reF4.xsd", "reF4.xml", "ref4-reF4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF4_validationCheck() throws Exception {
        validationCheck("reF4.xsd", "reF4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='^\p{IsBasicLatin}', value='#x0100;', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF40() throws Exception {
        checkSignature("reF40.xsd");
    }

    /**
     * Legacy test case: reF40.v
     */
    @Test
    @Tag("positive")
    public void reF40_document() throws Exception {
        validDocument("reF40.xsd", "reF40.xml", "ref40-reF40.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF40_validationCheck() throws Exception {
        validationCheck("reF40.xsd", "reF40.xml");
    }

    /**
     * TEST :branch : base='string', pattern='^\p{IsBasicLatin}', value='a', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF41() throws Exception {
        checkSignature("reF41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='^\P{IsBasicLatin}', value='#x0100;', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF42() throws Exception {
        checkSignature("reF42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='^\P{IsBasicLatin}', value='a', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF43() throws Exception {
        checkSignature("reF43.xsd");
    }

    /**
     * Legacy test case: reF43.v
     */
    @Test
    @Tag("positive")
    public void reF43_document() throws Exception {
        validDocument("reF43.xsd", "reF43.xml", "ref43-reF43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF43_validationCheck() throws Exception {
        validationCheck("reF43.xsd", "reF43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='^\?', value='?', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF44() throws Exception {
        checkSignature("reF44.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(^\?)*', value='a+*abc', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF45() throws Exception {
        checkSignature("reF45.xsd");
    }

    /**
     * Legacy test case: reF45.v
     */
    @Test
    @Tag("positive")
    public void reF45_document() throws Exception {
        validDocument("reF45.xsd", "reF45.xml", "ref45-reF45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF45_validationCheck() throws Exception {
        validationCheck("reF45.xsd", "reF45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='a*a', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF46() throws Exception {
        checkSignature("reF46.xsd");
    }

    /**
     * Legacy test case: reF46.v
     */
    @Test
    @Tag("positive")
    public void reF46_document() throws Exception {
        validDocument("reF46.xsd", "reF46.xml", "ref46-reF46.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF46_validationCheck() throws Exception {
        validationCheck("reF46.xsd", "reF46.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='aa', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF47() throws Exception {
        checkSignature("reF47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='a c', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF48() throws Exception {
        checkSignature("reF48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='a z', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF49() throws Exception {
        checkSignature("reF49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='a c', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF50() throws Exception {
        checkSignature("reF50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c^\d\c', value='a r', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF51() throws Exception {
        checkSignature("reF51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='^\^a', value='^', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF52() throws Exception {
        checkSignature("reF52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='^^a', value='^a', type='invalid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF53() throws Exception {
        checkSignature("reF53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a-abc]', value='abc', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF54() throws Exception {
        checkSignature("reF54.xsd");
    }

    /**
     * Legacy test case: reF54.v
     */
    @Test
    @Tag("positive")
    public void reF54_document() throws Exception {
        validDocument("reF54.xsd", "reF54.xml", "ref54-reF54.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF54_validationCheck() throws Exception {
        validationCheck("reF54.xsd", "reF54.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-\}-]', value='}-', type='valid', RULE='15,16'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF55() throws Exception {
        checkSignature("reF55.xsd");
    }

    /**
     * Legacy test case: reF55.v
     */
    @Test
    @Tag("positive")
    public void reF55_document() throws Exception {
        validDocument("reF55.xsd", "reF55.xml", "ref55-reF55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF55_validationCheck() throws Exception {
        validationCheck("reF55.xsd", "reF55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a-z--[b-z]]', value='', type='error', RULE='15,16'
     */
    @Test
    @Tag("positive")
    public void reF56() {
        assertCompiles("reF56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[a--b]', value='', type='error', RULE='15,16'
     */
    @Test
    @Tag("negative")
    public void reF57() {
        assertCompilationFails("reF57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^[a-b]]', value='', type='error', RULE='15,16'
     */
    @Test
    @Tag("positive")
    public void reF58() {
        assertCompiles("reF58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^2-9a-x]{2}', value='1x', type='invalid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF6() throws Exception {
        checkSignature("reF6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^\s]{3}', value='abc', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF7() throws Exception {
        checkSignature("reF7.xsd");
    }

    /**
     * Legacy test case: reF7.v
     */
    @Test
    @Tag("positive")
    public void reF7_document() throws Exception {
        validDocument("reF7.xsd", "reF7.xml", "ref7-reF7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF7_validationCheck() throws Exception {
        validationCheck("reF7.xsd", "reF7.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[^\s]{3}', value='a c', type='invalid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF8() throws Exception {
        checkSignature("reF8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[^(]{0,2}', value='', type='valid', RULE='15'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reF9() throws Exception {
        checkSignature("reF9.xsd");
    }

    /**
     * Legacy test case: reF9.v
     */
    @Test
    @Tag("positive")
    public void reF9_document() throws Exception {
        validDocument("reF9.xsd", "reF9.xml", "ref9-reF9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reF9_validationCheck() throws Exception {
        validationCheck("reF9.xsd", "reF9.xml");
    }
}
