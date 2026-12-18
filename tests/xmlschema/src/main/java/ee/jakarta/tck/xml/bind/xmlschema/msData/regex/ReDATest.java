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
public class ReDATest extends MultiSchemaTestSupport {

    public ReDATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='boolean', pattern='true', value='true', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA1() throws Exception {
        checkSignature("reDA1.xsd");
    }

    /**
     * Legacy test case: reDA1.v
     */
    @Test
    @Tag("positive")
    public void reDA1_document() throws Exception {
        validDocument("reDA1.xsd", "reDA1.xml", "reda1-reDA1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA1_validationCheck() throws Exception {
        validationCheck("reDA1.xsd", "reDA1.xml");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='TRUE', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA10() throws Exception {
        checkSignature("reDA10.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='0', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA11() throws Exception {
        checkSignature("reDA11.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='FALSE', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA12() throws Exception {
        checkSignature("reDA12.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA13() throws Exception {
        checkSignature("reDA13.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='2', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA14() throws Exception {
        checkSignature("reDA14.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true|false|0|0)', value='0', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA15() throws Exception {
        checkSignature("reDA15.xsd");
    }

    /**
     * Legacy test case: reDA15.v
     */
    @Test
    @Tag("positive")
    public void reDA15_document() throws Exception {
        validDocument("reDA15.xsd", "reDA15.xml", "reda15-reDA15.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA15_validationCheck() throws Exception {
        validationCheck("reDA15.xsd", "reDA15.xml");
    }

    /**
     * TEST :branch : base='boolean', pattern='true', value='false', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA2() throws Exception {
        checkSignature("reDA2.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='false', value='true', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA3() throws Exception {
        checkSignature("reDA3.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='false', value='false', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA4() throws Exception {
        checkSignature("reDA4.xsd");
    }

    /**
     * Legacy test case: reDA4.v
     */
    @Test
    @Tag("positive")
    public void reDA4_document() throws Exception {
        validDocument("reDA4.xsd", "reDA4.xml", "reda4-reDA4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA4_validationCheck() throws Exception {
        validationCheck("reDA4.xsd", "reDA4.xml");
    }

    /**
     * TEST :branch : base='boolean', pattern='(true|false)', value='true', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA5() throws Exception {
        checkSignature("reDA5.xsd");
    }

    /**
     * Legacy test case: reDA5.v
     */
    @Test
    @Tag("positive")
    public void reDA5_document() throws Exception {
        validDocument("reDA5.xsd", "reDA5.xml", "reda5-reDA5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA5_validationCheck() throws Exception {
        validationCheck("reDA5.xsd", "reDA5.xml");
    }

    /**
     * TEST :branch : base='boolean', pattern='(true|false)', value='false', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA6() throws Exception {
        checkSignature("reDA6.xsd");
    }

    /**
     * Legacy test case: reDA6.v
     */
    @Test
    @Tag("positive")
    public void reDA6_document() throws Exception {
        validDocument("reDA6.xsd", "reDA6.xml", "reda6-reDA6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA6_validationCheck() throws Exception {
        validationCheck("reDA6.xsd", "reDA6.xml");
    }

    /**
     * TEST :branch : base='boolean', pattern='(true|false|maybe)', value='maybe', type='invalid', RULE=''NOTE: valid XSD.
     * Patterns values are tested during validation not compilation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA7() throws Exception {
        checkSignature("reDA7.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(true)+', value='truetrue', type='invalid', RULE='' NOTE: valid XSD.
     * Patterns values are tested during validation not compilation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA8() throws Exception {
        checkSignature("reDA8.xsd");
    }

    /**
     * TEST :branch : base='boolean', pattern='(1|true)', value='1', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDA9() throws Exception {
        checkSignature("reDA9.xsd");
    }

    /**
     * Legacy test case: reDA9.v
     */
    @Test
    @Tag("positive")
    public void reDA9_document() throws Exception {
        validDocument("reDA9.xsd", "reDA9.xml", "reda9-reDA9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDA9_validationCheck() throws Exception {
        validationCheck("reDA9.xsd", "reDA9.xml");
    }
}
