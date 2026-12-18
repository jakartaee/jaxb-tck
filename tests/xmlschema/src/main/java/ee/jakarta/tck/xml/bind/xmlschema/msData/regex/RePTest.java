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
public class RePTest extends MultiSchemaTestSupport {

    public RePTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='#x20;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP1() throws Exception {
        checkSignature("reP1.xsd");
    }

    /**
     * Legacy test case: reP1.v
     */
    @Test
    @Tag("positive")
    public void reP1_document() throws Exception {
        validDocument("reP1.xsd", "reP1.xml", "rep1-reP1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP1_validationCheck() throws Exception {
        validationCheck("reP1.xsd", "reP1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\s*\c\s?\c\s+\c\s*', value=' a aa ', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP10() throws Exception {
        checkSignature("reP10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a\s{0,3}a', value='aa', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP11() throws Exception {
        checkSignature("reP11.xsd");
    }

    /**
     * Legacy test case: reP11.v
     */
    @Test
    @Tag("positive")
    public void reP11_document() throws Exception {
        validDocument("reP11.xsd", "reP11.xml", "rep11-reP11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP11_validationCheck() throws Exception {
        validationCheck("reP11.xsd", "reP11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a\s{0,3}a', value='a a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP12() throws Exception {
        checkSignature("reP12.xsd");
    }

    /**
     * Legacy test case: reP12.v
     */
    @Test
    @Tag("positive")
    public void reP12_document() throws Exception {
        validDocument("reP12.xsd", "reP12.xml", "rep12-reP12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP12_validationCheck() throws Exception {
        validationCheck("reP12.xsd", "reP12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a\s{0,3}a', value='a a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP13() throws Exception {
        checkSignature("reP13.xsd");
    }

    /**
     * Legacy test case: reP13.v
     */
    @Test
    @Tag("positive")
    public void reP13_document() throws Exception {
        validDocument("reP13.xsd", "reP13.xml", "rep13-reP13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP13_validationCheck() throws Exception {
        validationCheck("reP13.xsd", "reP13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a\s{0,3}a', value='a a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP14() throws Exception {
        checkSignature("reP14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a\s{0,3}a', value='aa a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP15() throws Exception {
        checkSignature("reP15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value=' ', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP16() throws Exception {
        checkSignature("reP16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='#x20;#xA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP17() throws Exception {
        checkSignature("reP17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP18() throws Exception {
        checkSignature("reP18.xsd");
    }

    /**
     * Legacy test case: reP18.v
     */
    @Test
    @Tag("positive")
    public void reP18_document() throws Exception {
        validDocument("reP18.xsd", "reP18.xml", "rep18-reP18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP18_validationCheck() throws Exception {
        validationCheck("reP18.xsd", "reP18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='#x20;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP19() throws Exception {
        checkSignature("reP19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='#xA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP2() throws Exception {
        checkSignature("reP2.xsd");
    }

    /**
     * Legacy test case: reP2.v
     */
    @Test
    @Tag("positive")
    public void reP2_document() throws Exception {
        validDocument("reP2.xsd", "reP2.xml", "rep2-reP2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP2_validationCheck() throws Exception {
        validationCheck("reP2.xsd", "reP2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='#xA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP20() throws Exception {
        checkSignature("reP20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='#xD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP21() throws Exception {
        checkSignature("reP21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='#x9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP22() throws Exception {
        checkSignature("reP22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S', value='aa', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP23() throws Exception {
        checkSignature("reP23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S+', value='a#x20;b', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP24() throws Exception {
        checkSignature("reP24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S*', value='', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP25() throws Exception {
        checkSignature("reP25.xsd");
    }

    /**
     * Legacy test case: reP25.v
     */
    @Test
    @Tag("positive")
    public void reP25_document() throws Exception {
        validDocument("reP25.xsd", "reP25.xml", "rep25-reP25.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP25_validationCheck() throws Exception {
        validationCheck("reP25.xsd", "reP25.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S?\s?\S?\s+', value='a b#x9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP26() throws Exception {
        checkSignature("reP26.xsd");
    }

    /**
     * Legacy test case: reP26.v
     */
    @Test
    @Tag("positive")
    public void reP26_document() throws Exception {
        validDocument("reP26.xsd", "reP26.xml", "rep26-reP26.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP26_validationCheck() throws Exception {
        validationCheck("reP26.xsd", "reP26.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S?\s?\S?\s+', value=' a #xD;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP27() throws Exception {
        checkSignature("reP27.xsd");
    }

    /**
     * Legacy test case: reP27.v
     */
    @Test
    @Tag("positive")
    public void reP27_document() throws Exception {
        validDocument("reP27.xsd", "reP27.xml", "rep27-reP27.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP27_validationCheck() throws Exception {
        validationCheck("reP27.xsd", "reP27.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S?\s?\S?\s+', value='a b', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP28() throws Exception {
        checkSignature("reP28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\S?\s?\S?\s+', value=' a b', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP29() throws Exception {
        checkSignature("reP29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='#xD;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP3() throws Exception {
        checkSignature("reP3.xsd");
    }

    /**
     * Legacy test case: reP3.v
     */
    @Test
    @Tag("positive")
    public void reP3_document() throws Exception {
        validDocument("reP3.xsd", "reP3.xml", "rep3-reP3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP3_validationCheck() throws Exception {
        validationCheck("reP3.xsd", "reP3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\S?\s?\S?\s+', value='ab', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP30() throws Exception {
        checkSignature("reP30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='#x9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP4() throws Exception {
        checkSignature("reP4.xsd");
    }

    /**
     * Legacy test case: reP4.v
     */
    @Test
    @Tag("positive")
    public void reP4_document() throws Exception {
        validDocument("reP4.xsd", "reP4.xml", "rep4-reP4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP4_validationCheck() throws Exception {
        validationCheck("reP4.xsd", "reP4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\s', value='a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP5() throws Exception {
        checkSignature("reP5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s*\c\s?\c\s+\c\s*', value=' #x20;#x9;#xa;#xD;a
     * c#xA;#x9;#xD;#x20;a#x20;#xA;#xD;#x9; #x20;#x20;#xD;#xa;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP6() throws Exception {
        checkSignature("reP6.xsd");
    }

    /**
     * Legacy test case: reP6.v
     */
    @Test
    @Tag("positive")
    public void reP6_document() throws Exception {
        validDocument("reP6.xsd", "reP6.xml", "rep6-reP6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP6_validationCheck() throws Exception {
        validationCheck("reP6.xsd", "reP6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\s*\c\s?\c\s+\c\s*', value='aa a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP7() throws Exception {
        checkSignature("reP7.xsd");
    }

    /**
     * Legacy test case: reP7.v
     */
    @Test
    @Tag("positive")
    public void reP7_document() throws Exception {
        validDocument("reP7.xsd", "reP7.xml", "rep7-reP7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reP7_validationCheck() throws Exception {
        validationCheck("reP7.xsd", "reP7.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\s*\c\s?\c\s+\c\s*', value=' a a a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP8() throws Exception {
        checkSignature("reP8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\s*\c\s?\c\s+\c\s*', value='aaa', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reP9() throws Exception {
        checkSignature("reP9.xsd");
    }
}
