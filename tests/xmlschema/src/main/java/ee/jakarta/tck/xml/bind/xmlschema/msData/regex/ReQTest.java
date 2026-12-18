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
public class ReQTest extends MultiSchemaTestSupport {

    public ReQTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='_', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ1() throws Exception {
        checkSignature("reQ1.xsd");
    }

    /**
     * Legacy test case: reQ1.v
     */
    @Test
    @Tag("positive")
    public void reQ1_document() throws Exception {
        validDocument("reQ1.xsd", "reQ1.xml", "req1-reQ1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ1_validationCheck() throws Exception {
        validationCheck("reQ1.xsd", "reQ1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c\i*a', value='zabcsdea', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ10() throws Exception {
        checkSignature("reQ10.xsd");
    }

    /**
     * Legacy test case: reQ10.v
     */
    @Test
    @Tag("positive")
    public void reQ10_document() throws Exception {
        validDocument("reQ10.xsd", "reQ10.xml", "req10-reQ10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ10_validationCheck() throws Exception {
        validationCheck("reQ10.xsd", "reQ10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c\i*a', value='ab', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ11() throws Exception {
        checkSignature("reQ11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\s\i]*', value='a b c Z :_ d#xd;y #x9;b #xa;#x20; ', type='valid',
     * RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ12() throws Exception {
        checkSignature("reQ12.xsd");
    }

    /**
     * Legacy test case: reQ12.v
     */
    @Test
    @Tag("positive")
    public void reQ12_document() throws Exception {
        validDocument("reQ12.xsd", "reQ12.xml", "req12-reQ12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ12_validationCheck() throws Exception {
        validationCheck("reQ12.xsd", "reQ12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\s\i]*', value='1', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ13() throws Exception {
        checkSignature("reQ13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='_', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ14() throws Exception {
        checkSignature("reQ14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value=':', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ15() throws Exception {
        checkSignature("reQ15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ16() throws Exception {
        checkSignature("reQ16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='#x20;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ17() throws Exception {
        checkSignature("reQ17.xsd");
    }

    /**
     * Legacy test case: reQ17.v
     */
    @Test
    @Tag("positive")
    public void reQ17_document() throws Exception {
        validDocument("reQ17.xsd", "reQ17.xml", "req17-reQ17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ17_validationCheck() throws Exception {
        validationCheck("reQ17.xsd", "reQ17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='#xA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ18() throws Exception {
        checkSignature("reQ18.xsd");
    }

    /**
     * Legacy test case: reQ18.v
     */
    @Test
    @Tag("positive")
    public void reQ18_document() throws Exception {
        validDocument("reQ18.xsd", "reQ18.xml", "req18-reQ18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ18_validationCheck() throws Exception {
        validationCheck("reQ18.xsd", "reQ18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='#xD;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ19() throws Exception {
        checkSignature("reQ19.xsd");
    }

    /**
     * Legacy test case: reQ19.v
     */
    @Test
    @Tag("positive")
    public void reQ19_document() throws Exception {
        validDocument("reQ19.xsd", "reQ19.xml", "req19-reQ19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ19_validationCheck() throws Exception {
        validationCheck("reQ19.xsd", "reQ19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value=':', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ2() throws Exception {
        checkSignature("reQ2.xsd");
    }

    /**
     * Legacy test case: reQ2.v
     */
    @Test
    @Tag("positive")
    public void reQ2_document() throws Exception {
        validDocument("reQ2.xsd", "reQ2.xml", "req2-reQ2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ2_validationCheck() throws Exception {
        validationCheck("reQ2.xsd", "reQ2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\I', value='#x9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ20() throws Exception {
        checkSignature("reQ20.xsd");
    }

    /**
     * Legacy test case: reQ20.v
     */
    @Test
    @Tag("positive")
    public void reQ20_document() throws Exception {
        validDocument("reQ20.xsd", "reQ20.xml", "req20-reQ20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ20_validationCheck() throws Exception {
        validationCheck("reQ20.xsd", "reQ20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\I*', value='1234', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ21() throws Exception {
        checkSignature("reQ21.xsd");
    }

    /**
     * Legacy test case: reQ21.v
     */
    @Test
    @Tag("positive")
    public void reQ21_document() throws Exception {
        validDocument("reQ21.xsd", "reQ21.xml", "req21-reQ21.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ21_validationCheck() throws Exception {
        validationCheck("reQ21.xsd", "reQ21.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a\I+\c', value='a 123c', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ22() throws Exception {
        checkSignature("reQ22.xsd");
    }

    /**
     * Legacy test case: reQ22.v
     */
    @Test
    @Tag("positive")
    public void reQ22_document() throws Exception {
        validDocument("reQ22.xsd", "reQ22.xml", "req22-reQ22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ22_validationCheck() throws Exception {
        validationCheck("reQ22.xsd", "reQ22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='a\I+\c', value='b123c', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ23() throws Exception {
        checkSignature("reQ23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='a\I+\c', value='a123 123cc', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ24() throws Exception {
        checkSignature("reQ24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ3() throws Exception {
        checkSignature("reQ3.xsd");
    }

    /**
     * Legacy test case: reQ3.v
     */
    @Test
    @Tag("positive")
    public void reQ3_document() throws Exception {
        validDocument("reQ3.xsd", "reQ3.xml", "req3-reQ3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ3_validationCheck() throws Exception {
        validationCheck("reQ3.xsd", "reQ3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='#x20;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ4() throws Exception {
        checkSignature("reQ4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='#xA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ5() throws Exception {
        checkSignature("reQ5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='#xD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ6() throws Exception {
        checkSignature("reQ6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\i', value='#x9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ7() throws Exception {
        checkSignature("reQ7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\i*', value='_:abcdefghijklmnopqrstuvwxyzAZ:_', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ8() throws Exception {
        checkSignature("reQ8.xsd");
    }

    /**
     * Legacy test case: reQ8.v
     */
    @Test
    @Tag("positive")
    public void reQ8_document() throws Exception {
        validDocument("reQ8.xsd", "reQ8.xml", "req8-reQ8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reQ8_validationCheck() throws Exception {
        validationCheck("reQ8.xsd", "reQ8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\i+', value='a b', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reQ9() throws Exception {
        checkSignature("reQ9.xsd");
    }
}
