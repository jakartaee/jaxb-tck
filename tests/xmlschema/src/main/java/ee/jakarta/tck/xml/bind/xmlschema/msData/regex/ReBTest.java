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
public class ReBTest extends MultiSchemaTestSupport {

    public ReBTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='ac', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB1() throws Exception {
        checkSignature("reB1.xsd");
    }

    /**
     * Legacy test case: reB1.v
     */
    @Test
    @Tag("positive")
    public void reB1_document() throws Exception {
        validDocument("reB1.xsd", "reB1.xml", "reb1-reB1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB1_validationCheck() throws Exception {
        validationCheck("reB1.xsd", "reB1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB10() throws Exception {
        checkSignature("reB10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='ab', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB11() throws Exception {
        checkSignature("reB11.xsd");
    }

    /**
     * Legacy test case: reB11.v
     */
    @Test
    @Tag("positive")
    public void reB11_document() throws Exception {
        validDocument("reB11.xsd", "reB11.xml", "reb11-reB11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB11_validationCheck() throws Exception {
        validationCheck("reB11.xsd", "reB11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB12() throws Exception {
        checkSignature("reB12.xsd");
    }

    /**
     * Legacy test case: reB12.v
     */
    @Test
    @Tag("positive")
    public void reB12_document() throws Exception {
        validDocument("reB12.xsd", "reB12.xml", "reb12-reB12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB12_validationCheck() throws Exception {
        validationCheck("reB12.xsd", "reB12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB13() throws Exception {
        checkSignature("reB13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='bc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB14() throws Exception {
        checkSignature("reB14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='abcc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB15() throws Exception {
        checkSignature("reB15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc?', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB16() throws Exception {
        checkSignature("reB16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB17() throws Exception {
        checkSignature("reB17.xsd");
    }

    /**
     * Legacy test case: reB17.v
     */
    @Test
    @Tag("positive")
    public void reB17_document() throws Exception {
        validDocument("reB17.xsd", "reB17.xml", "reb17-reB17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB17_validationCheck() throws Exception {
        validationCheck("reB17.xsd", "reB17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c',
     * value='abbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbc',
     * type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB18() throws Exception {
        checkSignature("reB18.xsd");
    }

    /**
     * Legacy test case: reB18.v
     */
    @Test
    @Tag("positive")
    public void reB18_document() throws Exception {
        validDocument("reB18.xsd", "reB18.xml", "reb18-reB18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB18_validationCheck() throws Exception {
        validationCheck("reB18.xsd", "reB18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c', value='ac', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB19() throws Exception {
        checkSignature("reB19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB2() throws Exception {
        checkSignature("reB2.xsd");
    }

    /**
     * Legacy test case: reB2.v
     */
    @Test
    @Tag("positive")
    public void reB2_document() throws Exception {
        validDocument("reB2.xsd", "reB2.xml", "reb2-reB2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB2_validationCheck() throws Exception {
        validationCheck("reB2.xsd", "reB2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c', value='bbbc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB20() throws Exception {
        checkSignature("reB20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c', value='abbb', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB21() throws Exception {
        checkSignature("reB21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab+c', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB22() throws Exception {
        checkSignature("reB22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc+', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB23() throws Exception {
        checkSignature("reB23.xsd");
    }

    /**
     * Legacy test case: reB23.v
     */
    @Test
    @Tag("positive")
    public void reB23_document() throws Exception {
        validDocument("reB23.xsd", "reB23.xml", "reb23-reB23.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB23_validationCheck() throws Exception {
        validationCheck("reB23.xsd", "reB23.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc+',
     * value='abccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc',
     * type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB24() throws Exception {
        checkSignature("reB24.xsd");
    }

    /**
     * Legacy test case: reB24.v
     */
    @Test
    @Tag("positive")
    public void reB24_document() throws Exception {
        validDocument("reB24.xsd", "reB24.xml", "reb24-reB24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB24_validationCheck() throws Exception {
        validationCheck("reB24.xsd", "reB24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc+', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB25() throws Exception {
        checkSignature("reB25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc+', value='ab', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB26() throws Exception {
        checkSignature("reB26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc+', value='abcd', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB27() throws Exception {
        checkSignature("reB27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB28() throws Exception {
        checkSignature("reB28.xsd");
    }

    /**
     * Legacy test case: reB28.v
     */
    @Test
    @Tag("positive")
    public void reB28_document() throws Exception {
        validDocument("reB28.xsd", "reB28.xml", "reb28-reB28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB28_validationCheck() throws Exception {
        validationCheck("reB28.xsd", "reB28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='abbbbbbbc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB29() throws Exception {
        checkSignature("reB29.xsd");
    }

    /**
     * Legacy test case: reB29.v
     */
    @Test
    @Tag("positive")
    public void reB29_document() throws Exception {
        validDocument("reB29.xsd", "reB29.xml", "reb29-reB29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB29_validationCheck() throws Exception {
        validationCheck("reB29.xsd", "reB29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB3() throws Exception {
        checkSignature("reB3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='ac', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB30() throws Exception {
        checkSignature("reB30.xsd");
    }

    /**
     * Legacy test case: reB30.v
     */
    @Test
    @Tag("positive")
    public void reB30_document() throws Exception {
        validDocument("reB30.xsd", "reB30.xml", "reb30-reB30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB30_validationCheck() throws Exception {
        validationCheck("reB30.xsd", "reB30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB31() throws Exception {
        checkSignature("reB31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='ab', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB32() throws Exception {
        checkSignature("reB32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='bc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB33() throws Exception {
        checkSignature("reB33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='c', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB34() throws Exception {
        checkSignature("reB34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='abcb', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB35() throws Exception {
        checkSignature("reB35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab*c', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB36() throws Exception {
        checkSignature("reB36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB37() throws Exception {
        checkSignature("reB37.xsd");
    }

    /**
     * Legacy test case: reB37.v
     */
    @Test
    @Tag("positive")
    public void reB37_document() throws Exception {
        validDocument("reB37.xsd", "reB37.xml", "reb37-reB37.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB37_validationCheck() throws Exception {
        validationCheck("reB37.xsd", "reB37.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='ab', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB38() throws Exception {
        checkSignature("reB38.xsd");
    }

    /**
     * Legacy test case: reB38.v
     */
    @Test
    @Tag("positive")
    public void reB38_document() throws Exception {
        validDocument("reB38.xsd", "reB38.xml", "reb38-reB38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB38_validationCheck() throws Exception {
        validationCheck("reB38.xsd", "reB38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='abc*',
     * value='abccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc',
     * type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB39() throws Exception {
        checkSignature("reB39.xsd");
    }

    /**
     * Legacy test case: reB39.v
     */
    @Test
    @Tag("positive")
    public void reB39_document() throws Exception {
        validDocument("reB39.xsd", "reB39.xml", "reb39-reB39.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB39_validationCheck() throws Exception {
        validationCheck("reB39.xsd", "reB39.xml");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='ab', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB4() throws Exception {
        checkSignature("reB4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB40() throws Exception {
        checkSignature("reB40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='abcd', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB41() throws Exception {
        checkSignature("reB41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='abbc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB42() throws Exception {
        checkSignature("reB42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='abc*', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB43() throws Exception {
        checkSignature("reB43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='b', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB44() throws Exception {
        checkSignature("reB44.xsd");
    }

    /**
     * Legacy test case: reB44.v
     */
    @Test
    @Tag("positive")
    public void reB44_document() throws Exception {
        validDocument("reB44.xsd", "reB44.xml", "reb44-reB44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB44_validationCheck() throws Exception {
        validationCheck("reB44.xsd", "reB44.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='ab', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB45() throws Exception {
        checkSignature("reB45.xsd");
    }

    /**
     * Legacy test case: reB45.v
     */
    @Test
    @Tag("positive")
    public void reB45_document() throws Exception {
        validDocument("reB45.xsd", "reB45.xml", "reb45-reB45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB45_validationCheck() throws Exception {
        validationCheck("reB45.xsd", "reB45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='bcccccc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB46() throws Exception {
        checkSignature("reB46.xsd");
    }

    /**
     * Legacy test case: reB46.v
     */
    @Test
    @Tag("positive")
    public void reB46_document() throws Exception {
        validDocument("reB46.xsd", "reB46.xml", "reb46-reB46.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB46_validationCheck() throws Exception {
        validationCheck("reB46.xsd", "reB46.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='abc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB47() throws Exception {
        checkSignature("reB47.xsd");
    }

    /**
     * Legacy test case: reB47.v
     */
    @Test
    @Tag("positive")
    public void reB47_document() throws Exception {
        validDocument("reB47.xsd", "reB47.xml", "reb47-reB47.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB47_validationCheck() throws Exception {
        validationCheck("reB47.xsd", "reB47.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='abbbc', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB48() throws Exception {
        checkSignature("reB48.xsd");
    }

    /**
     * Legacy test case: reB48.v
     */
    @Test
    @Tag("positive")
    public void reB48_document() throws Exception {
        validDocument("reB48.xsd", "reB48.xml", "reb48-reB48.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB48_validationCheck() throws Exception {
        validationCheck("reB48.xsd", "reB48.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='aabc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB49() throws Exception {
        checkSignature("reB49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='ab?c', value='bc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB5() throws Exception {
        checkSignature("reB5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='a', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB50() throws Exception {
        checkSignature("reB50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='c', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB51() throws Exception {
        checkSignature("reB51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='ac', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB52() throws Exception {
        checkSignature("reB52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a?b+c*', value='', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB53() throws Exception {
        checkSignature("reB53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abc?', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB54() throws Exception {
        checkSignature("reB54.xsd");
    }

    /**
     * Legacy test case: reB54.v
     */
    @Test
    @Tag("positive")
    public void reB54_document() throws Exception {
        validDocument("reB54.xsd", "reB54.xml", "reb54-reB54.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB54_validationCheck() throws Exception {
        validationCheck("reB54.xsd", "reB54.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abbbc??', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB55() throws Exception {
        checkSignature("reB55.xsd");
    }

    /**
     * Legacy test case: reB55.v
     */
    @Test
    @Tag("positive")
    public void reB55_document() throws Exception {
        validDocument("reB55.xsd", "reB55.xml", "reb55-reB55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB55_validationCheck() throws Exception {
        validationCheck("reB55.xsd", "reB55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abca??', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB56() throws Exception {
        checkSignature("reB56.xsd");
    }

    /**
     * Legacy test case: reB56.v
     */
    @Test
    @Tag("positive")
    public void reB56_document() throws Exception {
        validDocument("reB56.xsd", "reB56.xml", "reb56-reB56.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB56_validationCheck() throws Exception {
        validationCheck("reB56.xsd", "reB56.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abbbbca?', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB57() throws Exception {
        checkSignature("reB57.xsd");
    }

    /**
     * Legacy test case: reB57.v
     */
    @Test
    @Tag("positive")
    public void reB57_document() throws Exception {
        validDocument("reB57.xsd", "reB57.xml", "reb57-reB57.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB57_validationCheck() throws Exception {
        validationCheck("reB57.xsd", "reB57.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='ac??', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB58() throws Exception {
        checkSignature("reB58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='bc??', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB59() throws Exception {
        checkSignature("reB59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abc', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB60() throws Exception {
        checkSignature("reB60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(ab+c)a?\?\??', value='abc???', type='invalid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB61() throws Exception {
        checkSignature("reB61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='?a', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB62() {
        assertCompilationFails("reB62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='+a', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB63() {
        assertCompilationFails("reB63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='*a', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB64() {
        assertCompilationFails("reB64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='{1}a', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB65() {
        assertCompilationFails("reB65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{0}', value='', type='valid', RULE='2,3,4'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reB78() throws Exception {
        checkSignature("reB78.xsd");
    }

    /**
     * Legacy test case: reB78.v
     */
    @Test
    @Tag("positive")
    public void reB78_document() throws Exception {
        validDocument("reB78.xsd", "reB78.xml", "reb78-reB78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reB78_validationCheck() throws Exception {
        validationCheck("reB78.xsd", "reB78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a{2,1}', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB79() {
        assertCompilationFails("reB79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a{1,0}', value='', type='error', RULE='2,3,4'
     */
    @Test
    @Tag("negative")
    public void reB80() {
        assertCompilationFails("reB80.xsd");
    }
}
