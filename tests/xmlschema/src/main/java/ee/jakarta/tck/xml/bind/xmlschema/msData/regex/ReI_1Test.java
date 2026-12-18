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
public class ReI_1Test extends MultiSchemaTestSupport {

    public ReI_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='(\n\r\t\\\|\.\-\^\?\*\+\{\}\[\]\(\))*',
     * value='\|.-^?*+[]{}()*[[]{}}))#xA;#xD;#x9;#x9;#xA;#xa;#xd;*()', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI1() throws Exception {
        checkSignature("reI1.xsd");
    }

    /**
     * Legacy test case: reI1.v
     */
    @Test
    @Tag("positive")
    public void reI1_document() throws Exception {
        validDocument("reI1.xsd", "reI1.xml", "rei1-reI1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI1_validationCheck() throws Exception {
        validationCheck("reI1.xsd", "reI1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[a\*]*', value='a', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI10() throws Exception {
        checkSignature("reI10.xsd");
    }

    /**
     * Legacy test case: reI10.v
     */
    @Test
    @Tag("positive")
    public void reI10_document() throws Exception {
        validDocument("reI10.xsd", "reI10.xml", "rei10-reI10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI10_validationCheck() throws Exception {
        validationCheck("reI10.xsd", "reI10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI11() throws Exception {
        checkSignature("reI11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='a?', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI12() throws Exception {
        checkSignature("reI12.xsd");
    }

    /**
     * Legacy test case: reI12.v
     */
    @Test
    @Tag("positive")
    public void reI12_document() throws Exception {
        validDocument("reI12.xsd", "reI12.xml", "rei12-reI12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI12_validationCheck() throws Exception {
        validationCheck("reI12.xsd", "reI12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='a?a?a?', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI13() throws Exception {
        checkSignature("reI13.xsd");
    }

    /**
     * Legacy test case: reI13.v
     */
    @Test
    @Tag("positive")
    public void reI13_document() throws Exception {
        validDocument("reI13.xsd", "reI13.xml", "rei13-reI13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI13_validationCheck() throws Exception {
        validationCheck("reI13.xsd", "reI13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='a', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI14() throws Exception {
        checkSignature("reI14.xsd");
    }

    /**
     * Legacy test case: reI14.v
     */
    @Test
    @Tag("positive")
    public void reI14_document() throws Exception {
        validDocument("reI14.xsd", "reI14.xml", "rei14-reI14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI14_validationCheck() throws Exception {
        validationCheck("reI14.xsd", "reI14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='a??', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI15() throws Exception {
        checkSignature("reI15.xsd");
    }

    /**
     * Legacy test case: reI15.v
     */
    @Test
    @Tag("positive")
    public void reI15_document() throws Exception {
        validDocument("reI15.xsd", "reI15.xml", "rei15-reI15.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI15_validationCheck() throws Exception {
        validationCheck("reI15.xsd", "reI15.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[(a\?)?]+', value='aa?', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI16() throws Exception {
        checkSignature("reI16.xsd");
    }

    /**
     * Legacy test case: reI16.v
     */
    @Test
    @Tag("positive")
    public void reI16_document() throws Exception {
        validDocument("reI16.xsd", "reI16.xml", "rei16-reI16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI16_validationCheck() throws Exception {
        validationCheck("reI16.xsd", "reI16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\t', value='\t', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI17() throws Exception {
        checkSignature("reI17.xsd");
    }

    /**
     * Legacy test case: reI17.v
     */
    @Test
    @Tag("positive")
    public void reI17_document() throws Exception {
        validDocument("reI17.xsd", "reI17.xml", "rei17-reI17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI17_validationCheck() throws Exception {
        validationCheck("reI17.xsd", "reI17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\t', value='t', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI18() throws Exception {
        checkSignature("reI18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\t', value='\\t', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI19() throws Exception {
        checkSignature("reI19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\t', value='#x9;', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI20() throws Exception {
        checkSignature("reI20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\n', value='\n', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI21() throws Exception {
        checkSignature("reI21.xsd");
    }

    /**
     * Legacy test case: reI21.v
     */
    @Test
    @Tag("positive")
    public void reI21_document() throws Exception {
        validDocument("reI21.xsd", "reI21.xml", "rei21-reI21.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI21_validationCheck() throws Exception {
        validationCheck("reI21.xsd", "reI21.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\n', value='n', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI22() throws Exception {
        checkSignature("reI22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\n', value='\\n', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI23() throws Exception {
        checkSignature("reI23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\n', value='#xA;', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI24() throws Exception {
        checkSignature("reI24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\r', value='\r', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI25() throws Exception {
        checkSignature("reI25.xsd");
    }

    /**
     * Legacy test case: reI25.v
     */
    @Test
    @Tag("positive")
    public void reI25_document() throws Exception {
        validDocument("reI25.xsd", "reI25.xml", "rei25-reI25.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI25_validationCheck() throws Exception {
        validationCheck("reI25.xsd", "reI25.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\r', value='r', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI26() throws Exception {
        checkSignature("reI26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\r', value='\\r', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI27() throws Exception {
        checkSignature("reI27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\r', value='#xD;', type='invalid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI28() throws Exception {
        checkSignature("reI28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\n', value='#xA;', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI29() throws Exception {
        checkSignature("reI29.xsd");
    }

    /**
     * Legacy test case: reI29.v
     */
    @Test
    @Tag("positive")
    public void reI29_document() throws Exception {
        validDocument("reI29.xsd", "reI29.xml", "rei29-reI29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI29_validationCheck() throws Exception {
        validationCheck("reI29.xsd", "reI29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\t', value='#x9;', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI31() throws Exception {
        checkSignature("reI31.xsd");
    }

    /**
     * Legacy test case: reI31.v
     */
    @Test
    @Tag("positive")
    public void reI31_document() throws Exception {
        validDocument("reI31.xsd", "reI31.xml", "rei31-reI31.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI31_validationCheck() throws Exception {
        validationCheck("reI31.xsd", "reI31.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\', value='\', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI32() throws Exception {
        checkSignature("reI32.xsd");
    }

    /**
     * Legacy test case: reI32.v
     */
    @Test
    @Tag("positive")
    public void reI32_document() throws Exception {
        validDocument("reI32.xsd", "reI32.xml", "rei32-reI32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI32_validationCheck() throws Exception {
        validationCheck("reI32.xsd", "reI32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\|', value='|', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI33() throws Exception {
        checkSignature("reI33.xsd");
    }

    /**
     * Legacy test case: reI33.v
     */
    @Test
    @Tag("positive")
    public void reI33_document() throws Exception {
        validDocument("reI33.xsd", "reI33.xml", "rei33-reI33.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI33_validationCheck() throws Exception {
        validationCheck("reI33.xsd", "reI33.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\.', value='.', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI34() throws Exception {
        checkSignature("reI34.xsd");
    }

    /**
     * Legacy test case: reI34.v
     */
    @Test
    @Tag("positive")
    public void reI34_document() throws Exception {
        validDocument("reI34.xsd", "reI34.xml", "rei34-reI34.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI34_validationCheck() throws Exception {
        validationCheck("reI34.xsd", "reI34.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\-', value='-', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI35() throws Exception {
        checkSignature("reI35.xsd");
    }

    /**
     * Legacy test case: reI35.v
     */
    @Test
    @Tag("positive")
    public void reI35_document() throws Exception {
        validDocument("reI35.xsd", "reI35.xml", "rei35-reI35.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI35_validationCheck() throws Exception {
        validationCheck("reI35.xsd", "reI35.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\^', value='^', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI36() throws Exception {
        checkSignature("reI36.xsd");
    }

    /**
     * Legacy test case: reI36.v
     */
    @Test
    @Tag("positive")
    public void reI36_document() throws Exception {
        validDocument("reI36.xsd", "reI36.xml", "rei36-reI36.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI36_validationCheck() throws Exception {
        validationCheck("reI36.xsd", "reI36.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\?', value='?', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI37() throws Exception {
        checkSignature("reI37.xsd");
    }

    /**
     * Legacy test case: reI37.v
     */
    @Test
    @Tag("positive")
    public void reI37_document() throws Exception {
        validDocument("reI37.xsd", "reI37.xml", "rei37-reI37.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI37_validationCheck() throws Exception {
        validationCheck("reI37.xsd", "reI37.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\*', value='*', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI38() throws Exception {
        checkSignature("reI38.xsd");
    }

    /**
     * Legacy test case: reI38.v
     */
    @Test
    @Tag("positive")
    public void reI38_document() throws Exception {
        validDocument("reI38.xsd", "reI38.xml", "rei38-reI38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI38_validationCheck() throws Exception {
        validationCheck("reI38.xsd", "reI38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\+', value='+', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI39() throws Exception {
        checkSignature("reI39.xsd");
    }

    /**
     * Legacy test case: reI39.v
     */
    @Test
    @Tag("positive")
    public void reI39_document() throws Exception {
        validDocument("reI39.xsd", "reI39.xml", "rei39-reI39.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI39_validationCheck() throws Exception {
        validationCheck("reI39.xsd", "reI39.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\{', value='{', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI40() throws Exception {
        checkSignature("reI40.xsd");
    }

    /**
     * Legacy test case: reI40.v
     */
    @Test
    @Tag("positive")
    public void reI40_document() throws Exception {
        validDocument("reI40.xsd", "reI40.xml", "rei40-reI40.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI40_validationCheck() throws Exception {
        validationCheck("reI40.xsd", "reI40.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\}', value='}', type='valid', RULE='24'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reI41() throws Exception {
        checkSignature("reI41.xsd");
    }

    /**
     * Legacy test case: reI41.v
     */
    @Test
    @Tag("positive")
    public void reI41_document() throws Exception {
        validDocument("reI41.xsd", "reI41.xml", "rei41-reI41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reI41_validationCheck() throws Exception {
        validationCheck("reI41.xsd", "reI41.xml");
    }
}
