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
public class ReS_1Test extends MultiSchemaTestSupport {

    public ReS_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0030;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS1() throws Exception {
        checkSignature("reS1.xsd");
    }

    /**
     * Legacy test case: reS1.v
     */
    @Test
    @Tag("positive")
    public void reS1_document() throws Exception {
        validDocument("reS1.xsd", "reS1.xml", "res1-reS1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS1_validationCheck() throws Exception {
        validationCheck("reS1.xsd", "reS1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0C66;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS10() throws Exception {
        checkSignature("reS10.xsd");
    }

    /**
     * Legacy test case: reS10.v
     */
    @Test
    @Tag("positive")
    public void reS10_document() throws Exception {
        validDocument("reS10.xsd", "reS10.xml", "res10-reS10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS10_validationCheck() throws Exception {
        validationCheck("reS10.xsd", "reS10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0CE6;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS11() throws Exception {
        checkSignature("reS11.xsd");
    }

    /**
     * Legacy test case: reS11.v
     */
    @Test
    @Tag("positive")
    public void reS11_document() throws Exception {
        validDocument("reS11.xsd", "reS11.xml", "res11-reS11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS11_validationCheck() throws Exception {
        validationCheck("reS11.xsd", "reS11.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0D66;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS12() throws Exception {
        checkSignature("reS12.xsd");
    }

    /**
     * Legacy test case: reS12.v
     */
    @Test
    @Tag("positive")
    public void reS12_document() throws Exception {
        validDocument("reS12.xsd", "reS12.xml", "res12-reS12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS12_validationCheck() throws Exception {
        validationCheck("reS12.xsd", "reS12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0E50;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS13() throws Exception {
        checkSignature("reS13.xsd");
    }

    /**
     * Legacy test case: reS13.v
     */
    @Test
    @Tag("positive")
    public void reS13_document() throws Exception {
        validDocument("reS13.xsd", "reS13.xml", "res13-reS13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS13_validationCheck() throws Exception {
        validationCheck("reS13.xsd", "reS13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0ED0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS14() throws Exception {
        checkSignature("reS14.xsd");
    }

    /**
     * Legacy test case: reS14.v
     */
    @Test
    @Tag("positive")
    public void reS14_document() throws Exception {
        validDocument("reS14.xsd", "reS14.xml", "res14-reS14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS14_validationCheck() throws Exception {
        validationCheck("reS14.xsd", "reS14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0F20;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS15() throws Exception {
        checkSignature("reS15.xsd");
    }

    /**
     * Legacy test case: reS15.v
     */
    @Test
    @Tag("positive")
    public void reS15_document() throws Exception {
        validDocument("reS15.xsd", "reS15.xml", "res15-reS15.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS15_validationCheck() throws Exception {
        validationCheck("reS15.xsd", "reS15.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1040;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS16() throws Exception {
        checkSignature("reS16.xsd");
    }

    /**
     * Legacy test case: reS16.v
     */
    @Test
    @Tag("positive")
    public void reS16_document() throws Exception {
        validDocument("reS16.xsd", "reS16.xml", "res16-reS16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS16_validationCheck() throws Exception {
        validationCheck("reS16.xsd", "reS16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1369;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS17() throws Exception {
        checkSignature("reS17.xsd");
    }

    /**
     * Legacy test case: reS17.v
     */
    @Test
    @Tag("positive")
    public void reS17_document() throws Exception {
        validDocument("reS17.xsd", "reS17.xml", "res17-reS17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS17_validationCheck() throws Exception {
        validationCheck("reS17.xsd", "reS17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x17E0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS18() throws Exception {
        checkSignature("reS18.xsd");
    }

    /**
     * Legacy test case: reS18.v
     */
    @Test
    @Tag("positive")
    public void reS18_document() throws Exception {
        validDocument("reS18.xsd", "reS18.xml", "res18-reS18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS18_validationCheck() throws Exception {
        validationCheck("reS18.xsd", "reS18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1810;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS19() throws Exception {
        checkSignature("reS19.xsd");
    }

    /**
     * Legacy test case: reS19.v
     */
    @Test
    @Tag("positive")
    public void reS19_document() throws Exception {
        validDocument("reS19.xsd", "reS19.xml", "res19-reS19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS19_validationCheck() throws Exception {
        validationCheck("reS19.xsd", "reS19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#xFF10;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS20() throws Exception {
        checkSignature("reS20.xsd");
    }

    /**
     * Legacy test case: reS20.v
     */
    @Test
    @Tag("positive")
    public void reS20_document() throws Exception {
        validDocument("reS20.xsd", "reS20.xml", "res20-reS20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS20_validationCheck() throws Exception {
        validationCheck("reS20.xsd", "reS20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1D7CE;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS21() throws Exception {
        checkSignature("reS21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0039;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS22() throws Exception {
        checkSignature("reS22.xsd");
    }

    /**
     * Legacy test case: reS22.v
     */
    @Test
    @Tag("positive")
    public void reS22_document() throws Exception {
        validDocument("reS22.xsd", "reS22.xml", "res22-reS22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS22_validationCheck() throws Exception {
        validationCheck("reS22.xsd", "reS22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0669;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS23() throws Exception {
        checkSignature("reS23.xsd");
    }

    /**
     * Legacy test case: reS23.v
     */
    @Test
    @Tag("positive")
    public void reS23_document() throws Exception {
        validDocument("reS23.xsd", "reS23.xml", "res23-reS23.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS23_validationCheck() throws Exception {
        validationCheck("reS23.xsd", "reS23.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x06F9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS24() throws Exception {
        checkSignature("reS24.xsd");
    }

    /**
     * Legacy test case: reS24.v
     */
    @Test
    @Tag("positive")
    public void reS24_document() throws Exception {
        validDocument("reS24.xsd", "reS24.xml", "res24-reS24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS24_validationCheck() throws Exception {
        validationCheck("reS24.xsd", "reS24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x096F;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS25() throws Exception {
        checkSignature("reS25.xsd");
    }

    /**
     * Legacy test case: reS25.v
     */
    @Test
    @Tag("positive")
    public void reS25_document() throws Exception {
        validDocument("reS25.xsd", "reS25.xml", "res25-reS25.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS25_validationCheck() throws Exception {
        validationCheck("reS25.xsd", "reS25.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x09EF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS26() throws Exception {
        checkSignature("reS26.xsd");
    }

    /**
     * Legacy test case: reS26.v
     */
    @Test
    @Tag("positive")
    public void reS26_document() throws Exception {
        validDocument("reS26.xsd", "reS26.xml", "res26-reS26.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS26_validationCheck() throws Exception {
        validationCheck("reS26.xsd", "reS26.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0A6F;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS27() throws Exception {
        checkSignature("reS27.xsd");
    }

    /**
     * Legacy test case: reS27.v
     */
    @Test
    @Tag("positive")
    public void reS27_document() throws Exception {
        validDocument("reS27.xsd", "reS27.xml", "res27-reS27.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS27_validationCheck() throws Exception {
        validationCheck("reS27.xsd", "reS27.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0AEF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS28() throws Exception {
        checkSignature("reS28.xsd");
    }

    /**
     * Legacy test case: reS28.v
     */
    @Test
    @Tag("positive")
    public void reS28_document() throws Exception {
        validDocument("reS28.xsd", "reS28.xml", "res28-reS28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS28_validationCheck() throws Exception {
        validationCheck("reS28.xsd", "reS28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0B6F;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS29() throws Exception {
        checkSignature("reS29.xsd");
    }

    /**
     * Legacy test case: reS29.v
     */
    @Test
    @Tag("positive")
    public void reS29_document() throws Exception {
        validDocument("reS29.xsd", "reS29.xml", "res29-reS29.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS29_validationCheck() throws Exception {
        validationCheck("reS29.xsd", "reS29.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x06F0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS3() throws Exception {
        checkSignature("reS3.xsd");
    }

    /**
     * Legacy test case: reS3.v
     */
    @Test
    @Tag("positive")
    public void reS3_document() throws Exception {
        validDocument("reS3.xsd", "reS3.xml", "res3-reS3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS3_validationCheck() throws Exception {
        validationCheck("reS3.xsd", "reS3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0BEF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS30() throws Exception {
        checkSignature("reS30.xsd");
    }

    /**
     * Legacy test case: reS30.v
     */
    @Test
    @Tag("positive")
    public void reS30_document() throws Exception {
        validDocument("reS30.xsd", "reS30.xml", "res30-reS30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS30_validationCheck() throws Exception {
        validationCheck("reS30.xsd", "reS30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0C6F;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS31() throws Exception {
        checkSignature("reS31.xsd");
    }

    /**
     * Legacy test case: reS31.v
     */
    @Test
    @Tag("positive")
    public void reS31_document() throws Exception {
        validDocument("reS31.xsd", "reS31.xml", "res31-reS31.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS31_validationCheck() throws Exception {
        validationCheck("reS31.xsd", "reS31.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0CEF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS32() throws Exception {
        checkSignature("reS32.xsd");
    }

    /**
     * Legacy test case: reS32.v
     */
    @Test
    @Tag("positive")
    public void reS32_document() throws Exception {
        validDocument("reS32.xsd", "reS32.xml", "res32-reS32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS32_validationCheck() throws Exception {
        validationCheck("reS32.xsd", "reS32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0D6F;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS33() throws Exception {
        checkSignature("reS33.xsd");
    }

    /**
     * Legacy test case: reS33.v
     */
    @Test
    @Tag("positive")
    public void reS33_document() throws Exception {
        validDocument("reS33.xsd", "reS33.xml", "res33-reS33.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS33_validationCheck() throws Exception {
        validationCheck("reS33.xsd", "reS33.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0E59;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS34() throws Exception {
        checkSignature("reS34.xsd");
    }

    /**
     * Legacy test case: reS34.v
     */
    @Test
    @Tag("positive")
    public void reS34_document() throws Exception {
        validDocument("reS34.xsd", "reS34.xml", "res34-reS34.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS34_validationCheck() throws Exception {
        validationCheck("reS34.xsd", "reS34.xml");
    }
}
