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
public class ReC_1Test extends MultiSchemaTestSupport {

    public ReC_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='a{0}', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC1() throws Exception {
        checkSignature("reC1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='aaaa', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC10() throws Exception {
        checkSignature("reC10.xsd");
    }

    /**
     * Legacy test case: reC10.v
     */
    @Test
    @Tag("positive")
    public void reC10_document() throws Exception {
        validDocument("reC10.xsd", "reC10.xml", "rec10-reC10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC10_validationCheck() throws Exception {
        validationCheck("reC10.xsd", "reC10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='aaaaaaaaaaaaaaaaaaaa', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC11() throws Exception {
        checkSignature("reC11.xsd");
    }

    /**
     * Legacy test case: reC11.v
     */
    @Test
    @Tag("positive")
    public void reC11_document() throws Exception {
        validDocument("reC11.xsd", "reC11.xml", "rec11-reC11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC11_validationCheck() throws Exception {
        validationCheck("reC11.xsd", "reC11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC12() throws Exception {
        checkSignature("reC12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC13() throws Exception {
        checkSignature("reC13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='a2', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC14() throws Exception {
        checkSignature("reC14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})+', value='aaa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC15() throws Exception {
        checkSignature("reC15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC16() throws Exception {
        checkSignature("reC16.xsd");
    }

    /**
     * Legacy test case: reC16.v
     */
    @Test
    @Tag("positive")
    public void reC16_document() throws Exception {
        validDocument("reC16.xsd", "reC16.xml", "rec16-reC16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC16_validationCheck() throws Exception {
        validationCheck("reC16.xsd", "reC16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*', value='aa', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC17() throws Exception {
        checkSignature("reC17.xsd");
    }

    /**
     * Legacy test case: reC17.v
     */
    @Test
    @Tag("positive")
    public void reC17_document() throws Exception {
        validDocument("reC17.xsd", "reC17.xml", "rec17-reC17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC17_validationCheck() throws Exception {
        validationCheck("reC17.xsd", "reC17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*',
     * value='aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa',
     * type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC18() throws Exception {
        checkSignature("reC18.xsd");
    }

    /**
     * Legacy test case: reC18.v
     */
    @Test
    @Tag("positive")
    public void reC18_document() throws Exception {
        validDocument("reC18.xsd", "reC18.xml", "rec18-reC18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC18_validationCheck() throws Exception {
        validationCheck("reC18.xsd", "reC18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC19() throws Exception {
        checkSignature("reC19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0}', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC2() throws Exception {
        checkSignature("reC2.xsd");
    }

    /**
     * Legacy test case: reC2.v
     */
    @Test
    @Tag("positive")
    public void reC2_document() throws Exception {
        validDocument("reC2.xsd", "reC2.xml", "rec2-reC2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC2_validationCheck() throws Exception {
        validationCheck("reC2.xsd", "reC2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*', value='aaa', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC20() throws Exception {
        checkSignature("reC20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(a{2})*',
     * value='aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa',
     * type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC21() throws Exception {
        checkSignature("reC21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='abbc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC22() throws Exception {
        checkSignature("reC22.xsd");
    }

    /**
     * Legacy test case: reC22.v
     */
    @Test
    @Tag("positive")
    public void reC22_document() throws Exception {
        validDocument("reC22.xsd", "reC22.xml", "rec22-reC22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC22_validationCheck() throws Exception {
        validationCheck("reC22.xsd", "reC22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='ac', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC23() throws Exception {
        checkSignature("reC23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='abc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC24() throws Exception {
        checkSignature("reC24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='abbbc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC25() throws Exception {
        checkSignature("reC25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='a', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC26() throws Exception {
        checkSignature("reC26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab{2}c', value='', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC27() throws Exception {
        checkSignature("reC27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc{2}', value='abcc', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC28() throws Exception {
        checkSignature("reC28.xsd");
    }

    /**
     * Legacy test case: reC28.v
     */
    @Test
    @Tag("positive")
    public void reC28_document() throws Exception {
        validDocument("reC28.xsd", "reC28.xml", "rec28-reC28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC28_validationCheck() throws Exception {
        validationCheck("reC28.xsd", "reC28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc{2}', value='abc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC29() throws Exception {
        checkSignature("reC29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='abab', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC3() throws Exception {
        checkSignature("reC3.xsd");
    }

    /**
     * Legacy test case: reC3.v
     */
    @Test
    @Tag("positive")
    public void reC3_document() throws Exception {
        validDocument("reC3.xsd", "reC3.xml", "rec3-reC3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC3_validationCheck() throws Exception {
        validationCheck("reC3.xsd", "reC3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc{2}', value='abccc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC30() throws Exception {
        checkSignature("reC30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc{2}', value='', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC31() throws Exception {
        checkSignature("reC31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='aaabbb', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC32() throws Exception {
        checkSignature("reC32.xsd");
    }

    /**
     * Legacy test case: reC32.v
     */
    @Test
    @Tag("positive")
    public void reC32_document() throws Exception {
        validDocument("reC32.xsd", "reC32.xml", "rec32-reC32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC32_validationCheck() throws Exception {
        validationCheck("reC32.xsd", "reC32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='bb', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC33() throws Exception {
        checkSignature("reC33.xsd");
    }

    /**
     * Legacy test case: reC33.v
     */
    @Test
    @Tag("positive")
    public void reC33_document() throws Exception {
        validDocument("reC33.xsd", "reC33.xml", "rec33-reC33.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC33_validationCheck() throws Exception {
        validationCheck("reC33.xsd", "reC33.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='bbb', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC34() throws Exception {
        checkSignature("reC34.xsd");
    }

    /**
     * Legacy test case: reC34.v
     */
    @Test
    @Tag("positive")
    public void reC34_document() throws Exception {
        validDocument("reC34.xsd", "reC34.xml", "rec34-reC34.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC34_validationCheck() throws Exception {
        validationCheck("reC34.xsd", "reC34.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='bbbb', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC35() throws Exception {
        checkSignature("reC35.xsd");
    }

    /**
     * Legacy test case: reC35.v
     */
    @Test
    @Tag("positive")
    public void reC35_document() throws Exception {
        validDocument("reC35.xsd", "reC35.xml", "rec35-reC35.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC35_validationCheck() throws Exception {
        validationCheck("reC35.xsd", "reC35.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='ab', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC36() throws Exception {
        checkSignature("reC36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='abbc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC37() throws Exception {
        checkSignature("reC37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='bbc', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC38() throws Exception {
        checkSignature("reC38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='abbbbb', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC39() throws Exception {
        checkSignature("reC39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab){2})?', value='', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC4() throws Exception {
        checkSignature("reC4.xsd");
    }

    /**
     * Legacy test case: reC4.v
     */
    @Test
    @Tag("positive")
    public void reC4_document() throws Exception {
        validDocument("reC4.xsd", "reC4.xml", "rec4-reC4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC4_validationCheck() throws Exception {
        validationCheck("reC4.xsd", "reC4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a*b{2,4}c{0}', value='', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC40() throws Exception {
        checkSignature("reC40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='ab', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC41() throws Exception {
        checkSignature("reC41.xsd");
    }

    /**
     * Legacy test case: reC41.v
     */
    @Test
    @Tag("positive")
    public void reC41_document() throws Exception {
        validDocument("reC41.xsd", "reC41.xml", "rec41-reC41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC41_validationCheck() throws Exception {
        validationCheck("reC41.xsd", "reC41.xml");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abac', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC42() throws Exception {
        checkSignature("reC42.xsd");
    }

    /**
     * Legacy test case: reC42.v
     */
    @Test
    @Tag("positive")
    public void reC42_document() throws Exception {
        validDocument("reC42.xsd", "reC42.xml", "rec42-reC42.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC42_validationCheck() throws Exception {
        validationCheck("reC42.xsd", "reC42.xml");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='abacac', type='valid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC43() throws Exception {
        checkSignature("reC43.xsd");
    }

    /**
     * Legacy test case: reC43.v
     */
    @Test
    @Tag("positive")
    public void reC43_document() throws Exception {
        validDocument("reC43.xsd", "reC43.xml", "rec43-reC43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reC43_validationCheck() throws Exception {
        validationCheck("reC43.xsd", "reC43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='((ab)(ac){0,2})?', value='ac', type='invalid', RULE='2,3,4,5,6,7,8'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reC44() throws Exception {
        checkSignature("reC44.xsd");
    }
}
