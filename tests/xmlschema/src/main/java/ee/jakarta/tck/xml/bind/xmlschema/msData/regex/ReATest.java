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
public class ReATest extends MultiSchemaTestSupport {

    public ReATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='', value='', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA1() throws Exception {
        checkSignature("reA1.xsd");
    }

    /**
     * Legacy test case: reA1.v
     */
    @Test
    @Tag("positive")
    public void reA1_document() throws Exception {
        validDocument("reA1.xsd", "reA1.xml", "rea1-reA1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA1_validationCheck() throws Exception {
        validationCheck("reA1.xsd", "reA1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a', value='b', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA10() throws Exception {
        checkSignature("reA10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a', value='', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA11() throws Exception {
        checkSignature("reA11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|a', value='a', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA12() throws Exception {
        checkSignature("reA12.xsd");
    }

    /**
     * Legacy test case: reA12.v
     */
    @Test
    @Tag("positive")
    public void reA12_document() throws Exception {
        validDocument("reA12.xsd", "reA12.xml", "rea12-reA12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA12_validationCheck() throws Exception {
        validationCheck("reA12.xsd", "reA12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|a', value='aa', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA13() throws Exception {
        checkSignature("reA13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|a', value='b', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA14() throws Exception {
        checkSignature("reA14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|a', value='', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA15() throws Exception {
        checkSignature("reA15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='a', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA16() throws Exception {
        checkSignature("reA16.xsd");
    }

    /**
     * Legacy test case: reA16.v
     */
    @Test
    @Tag("positive")
    public void reA16_document() throws Exception {
        validDocument("reA16.xsd", "reA16.xml", "rea16-reA16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA16_validationCheck() throws Exception {
        validationCheck("reA16.xsd", "reA16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='b', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA17() throws Exception {
        checkSignature("reA17.xsd");
    }

    /**
     * Legacy test case: reA17.v
     */
    @Test
    @Tag("positive")
    public void reA17_document() throws Exception {
        validDocument("reA17.xsd", "reA17.xml", "rea17-reA17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA17_validationCheck() throws Exception {
        validationCheck("reA17.xsd", "reA17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='aa', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA18() throws Exception {
        checkSignature("reA18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='bb', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA19() throws Exception {
        checkSignature("reA19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='', value='a', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA2() throws Exception {
        checkSignature("reA2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='ab', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA20() throws Exception {
        checkSignature("reA20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b', value='', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA21() throws Exception {
        checkSignature("reA21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='a', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA22() throws Exception {
        checkSignature("reA22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='b', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA23() throws Exception {
        checkSignature("reA23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='ab', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA24() throws Exception {
        checkSignature("reA24.xsd");
    }

    /**
     * Legacy test case: reA24.v
     */
    @Test
    @Tag("positive")
    public void reA24_document() throws Exception {
        validDocument("reA24.xsd", "reA24.xml", "rea24-reA24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA24_validationCheck() throws Exception {
        validationCheck("reA24.xsd", "reA24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='aa', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA25() throws Exception {
        checkSignature("reA25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='bb', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA26() throws Exception {
        checkSignature("reA26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab', value='', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA27() throws Exception {
        checkSignature("reA27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='a', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA28() throws Exception {
        checkSignature("reA28.xsd");
    }

    /**
     * Legacy test case: reA28.v
     */
    @Test
    @Tag("positive")
    public void reA28_document() throws Exception {
        validDocument("reA28.xsd", "reA28.xml", "rea28-reA28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA28_validationCheck() throws Exception {
        validationCheck("reA28.xsd", "reA28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='b', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA29() throws Exception {
        checkSignature("reA29.xsd");
    }

    /**
     * Legacy test case: reA29.v
     */
    @Test
    @Tag("positive")
    public void reA29_document() throws Exception {
        validDocument("reA29.xsd", "reA29.xml", "rea29-reA29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA29_validationCheck() throws Exception {
        validationCheck("reA29.xsd", "reA29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='', value='#x20;', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA3() throws Exception {
        checkSignature("reA3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='c', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA30() throws Exception {
        checkSignature("reA30.xsd");
    }

    /**
     * Legacy test case: reA30.v
     */
    @Test
    @Tag("positive")
    public void reA30_document() throws Exception {
        validDocument("reA30.xsd", "reA30.xml", "rea30-reA30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA30_validationCheck() throws Exception {
        validationCheck("reA30.xsd", "reA30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='d', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA31() throws Exception {
        checkSignature("reA31.xsd");
    }

    /**
     * Legacy test case: reA31.v
     */
    @Test
    @Tag("positive")
    public void reA31_document() throws Exception {
        validDocument("reA31.xsd", "reA31.xml", "rea31-reA31.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA31_validationCheck() throws Exception {
        validationCheck("reA31.xsd", "reA31.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='aa', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA32() throws Exception {
        checkSignature("reA32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='ac', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA33() throws Exception {
        checkSignature("reA33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|b|a|c|b|d|a', value='e', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA34() throws Exception {
        checkSignature("reA34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='|', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA35() throws Exception {
        checkSignature("reA35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='||', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA36() throws Exception {
        checkSignature("reA36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='|a', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA37() throws Exception {
        checkSignature("reA37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a|', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA38() throws Exception {
        checkSignature("reA38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a||b', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA39() throws Exception {
        checkSignature("reA39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='', value='#xD;', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA4() throws Exception {
        checkSignature("reA4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a |b', value='', type='error', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA40() throws Exception {
        checkSignature("reA40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern=' a|b ', value='a', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA45() throws Exception {
        checkSignature("reA45.xsd");
    }

    /**
     * Legacy test case: reA45.v
     */
    @Test
    @Tag("positive")
    public void reA45_document() throws Exception {
        validDocument("reA45.xsd", "reA45.xml", "rea45-reA45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA45_validationCheck() throws Exception {
        validationCheck("reA45.xsd", "reA45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='', value='#x9;', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA5() throws Exception {
        checkSignature("reA5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='', value='#xA;', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA6() throws Exception {
        checkSignature("reA6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='', value='', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA7() throws Exception {
        checkSignature("reA7.xsd");
    }

    /**
     * Legacy test case: reA7.v
     */
    @Test
    @Tag("positive")
    public void reA7_document() throws Exception {
        validDocument("reA7.xsd", "reA7.xml", "rea7-reA7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA7_validationCheck() throws Exception {
        validationCheck("reA7.xsd", "reA7.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a', value='a', type='valid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA8() throws Exception {
        checkSignature("reA8.xsd");
    }

    /**
     * Legacy test case: reA8.v
     */
    @Test
    @Tag("positive")
    public void reA8_document() throws Exception {
        validDocument("reA8.xsd", "reA8.xml", "rea8-reA8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reA8_validationCheck() throws Exception {
        validationCheck("reA8.xsd", "reA8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a', value='aa', type='invalid', RULE='1'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reA9() throws Exception {
        checkSignature("reA9.xsd");
    }
}
