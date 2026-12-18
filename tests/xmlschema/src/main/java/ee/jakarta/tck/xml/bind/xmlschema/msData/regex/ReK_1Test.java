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
public class ReK_1Test extends MultiSchemaTestSupport {

    public ReK_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\P{L}*', value='aAbB', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK1() throws Exception {
        checkSignature("reK1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{L}*', value='#x20DD;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK10() throws Exception {
        checkSignature("reK10.xsd");
    }

    /**
     * Legacy test case: reK10.v
     */
    @Test
    @Tag("positive")
    public void reK10_document() throws Exception {
        validDocument("reK10.xsd", "reK10.xml", "rek10-reK10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK10_validationCheck() throws Exception {
        validationCheck("reK10.xsd", "reK10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lu}*', value='#x41;#x1D7A8;', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK11() throws Exception {
        checkSignature("reK11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lu}*', value='#x61;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK12() throws Exception {
        checkSignature("reK12.xsd");
    }

    /**
     * Legacy test case: reK12.v
     */
    @Test
    @Tag("positive")
    public void reK12_document() throws Exception {
        validDocument("reK12.xsd", "reK12.xml", "rek12-reK12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK12_validationCheck() throws Exception {
        validationCheck("reK12.xsd", "reK12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Ll}*', value='#x61;#x1D7C9;', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK13() throws Exception {
        checkSignature("reK13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Ll}*', value='#x1C5;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK14() throws Exception {
        checkSignature("reK14.xsd");
    }

    /**
     * Legacy test case: reK14.v
     */
    @Test
    @Tag("positive")
    public void reK14_document() throws Exception {
        validDocument("reK14.xsd", "reK14.xml", "rek14-reK14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK14_validationCheck() throws Exception {
        validationCheck("reK14.xsd", "reK14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lt}*', value='#x1C5;#x1FFC;', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK15() throws Exception {
        checkSignature("reK15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lt}*', value='#x2B0;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK16() throws Exception {
        checkSignature("reK16.xsd");
    }

    /**
     * Legacy test case: reK16.v
     */
    @Test
    @Tag("positive")
    public void reK16_document() throws Exception {
        validDocument("reK16.xsd", "reK16.xml", "rek16-reK16.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK16_validationCheck() throws Exception {
        validationCheck("reK16.xsd", "reK16.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lm}*', value='#x2B0;#xFF9F;', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK17() throws Exception {
        checkSignature("reK17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lm}*', value='#x5D0;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK18() throws Exception {
        checkSignature("reK18.xsd");
    }

    /**
     * Legacy test case: reK18.v
     */
    @Test
    @Tag("positive")
    public void reK18_document() throws Exception {
        validDocument("reK18.xsd", "reK18.xml", "rek18-reK18.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK18_validationCheck() throws Exception {
        validationCheck("reK18.xsd", "reK18.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lo}*', value='#x5D0;#x2FA1D;', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK19() throws Exception {
        checkSignature("reK19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{L}*', value='_', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK2() throws Exception {
        checkSignature("reK2.xsd");
    }

    /**
     * Legacy test case: reK2.v
     */
    @Test
    @Tag("positive")
    public void reK2_document() throws Exception {
        validDocument("reK2.xsd", "reK2.xml", "rek2-reK2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK2_validationCheck() throws Exception {
        validationCheck("reK2.xsd", "reK2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Lo}*', value='#x64B;', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK20() throws Exception {
        checkSignature("reK20.xsd");
    }

    /**
     * Legacy test case: reK20.v
     */
    @Test
    @Tag("positive")
    public void reK20_document() throws Exception {
        validDocument("reK20.xsd", "reK20.xml", "rek20-reK20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK20_validationCheck() throws Exception {
        validationCheck("reK20.xsd", "reK20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{M}*',
     * value='#x64B;#x1D1AD;#x903;#x1D172;#x903;#x1D172;#x20DD;#x20DD;#x20E0;', type='invalid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK21() throws Exception {
        checkSignature("reK21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{M}*', value='#x1C5;', type='valid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK22() throws Exception {
        checkSignature("reK22.xsd");
    }

    /**
     * Legacy test case: reK22.v
     */
    @Test
    @Tag("positive")
    public void reK22_document() throws Exception {
        validDocument("reK22.xsd", "reK22.xml", "rek22-reK22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK22_validationCheck() throws Exception {
        validationCheck("reK22.xsd", "reK22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Mn}*', value='#x64B;#x1D1AD;', type='invalid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK23() throws Exception {
        checkSignature("reK23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Mn}*', value='#x903;#x1D172;', type='valid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK24() throws Exception {
        checkSignature("reK24.xsd");
    }

    /**
     * Legacy test case: reK24.v
     */
    @Test
    @Tag("positive")
    public void reK24_document() throws Exception {
        validDocument("reK24.xsd", "reK24.xml", "rek24-reK24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK24_validationCheck() throws Exception {
        validationCheck("reK24.xsd", "reK24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Mc}*', value='#x903;#x1D172;', type='invalid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK25() throws Exception {
        checkSignature("reK25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Mc}*', value='#x20DD;', type='valid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK26() throws Exception {
        checkSignature("reK26.xsd");
    }

    /**
     * Legacy test case: reK26.v
     */
    @Test
    @Tag("positive")
    public void reK26_document() throws Exception {
        validDocument("reK26.xsd", "reK26.xml", "rek26-reK26.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK26_validationCheck() throws Exception {
        validationCheck("reK26.xsd", "reK26.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Me}*', value='#x20DD;#x20E0;', type='invalid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK27() throws Exception {
        checkSignature("reK27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Me}*', value='#xFF10;', type='valid', RULE='26,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK28() throws Exception {
        checkSignature("reK28.xsd");
    }

    /**
     * Legacy test case: reK28.v
     */
    @Test
    @Tag("positive")
    public void reK28_document() throws Exception {
        validDocument("reK28.xsd", "reK28.xml", "rek28-reK28.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK28_validationCheck() throws Exception {
        validationCheck("reK28.xsd", "reK28.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{N}*', value='#xFF10;#x1D7FF;#x1034A;#x1034A;#x3025;#xB2;#xB2;#x10323;',
     * type='invalid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK29() throws Exception {
        checkSignature("reK29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\P{L}*]{0,2}', value='', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK3() throws Exception {
        checkSignature("reK3.xsd");
    }

    /**
     * Legacy test case: reK3.v
     */
    @Test
    @Tag("positive")
    public void reK3_document() throws Exception {
        validDocument("reK3.xsd", "reK3.xml", "rek3-reK3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK3_validationCheck() throws Exception {
        validationCheck("reK3.xsd", "reK3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{N}*', value='#x903;', type='valid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK30() throws Exception {
        checkSignature("reK30.xsd");
    }

    /**
     * Legacy test case: reK30.v
     */
    @Test
    @Tag("positive")
    public void reK30_document() throws Exception {
        validDocument("reK30.xsd", "reK30.xml", "rek30-reK30.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK30_validationCheck() throws Exception {
        validationCheck("reK30.xsd", "reK30.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Nd}*', value='#xFF10;#x1D7FF;', type='invalid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK31() throws Exception {
        checkSignature("reK31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Nd}*', value='#x1034A;', type='valid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK32() throws Exception {
        checkSignature("reK32.xsd");
    }

    /**
     * Legacy test case: reK32.v
     */
    @Test
    @Tag("positive")
    public void reK32_document() throws Exception {
        validDocument("reK32.xsd", "reK32.xml", "rek32-reK32.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK32_validationCheck() throws Exception {
        validationCheck("reK32.xsd", "reK32.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Nl}*', value='#x1034A;#x3025;', type='invalid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK33() throws Exception {
        checkSignature("reK33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Nl}*', value='#xB2;', type='valid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK34() throws Exception {
        checkSignature("reK34.xsd");
    }

    /**
     * Legacy test case: reK34.v
     */
    @Test
    @Tag("positive")
    public void reK34_document() throws Exception {
        validDocument("reK34.xsd", "reK34.xml", "rek34-reK34.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK34_validationCheck() throws Exception {
        validationCheck("reK34.xsd", "reK34.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{No}*', value='#xB2;#x10323;', type='invalid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK35() throws Exception {
        checkSignature("reK35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{No}*', value='#x203F;', type='valid', RULE='26,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK36() throws Exception {
        checkSignature("reK36.xsd");
    }

    /**
     * Legacy test case: reK36.v
     */
    @Test
    @Tag("positive")
    public void reK36_document() throws Exception {
        validDocument("reK36.xsd", "reK36.xml", "rek36-reK36.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK36_validationCheck() throws Exception {
        validationCheck("reK36.xsd", "reK36.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{P}*',
     * value='#x203F;#xFF65;#x301C;#x301C;#xFF0D;#x301D;#x301D;#xFF62;#x301E;#x301E;#xFF63;#xAB;#xAB;#x2039;#xBB;#xBB;#x203A;#xBF;#xBF;#xFF64;',
     * type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK37() throws Exception {
        checkSignature("reK37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{P}*', value='#xB2;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK38() throws Exception {
        checkSignature("reK38.xsd");
    }

    /**
     * Legacy test case: reK38.v
     */
    @Test
    @Tag("positive")
    public void reK38_document() throws Exception {
        validDocument("reK38.xsd", "reK38.xml", "rek38-reK38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK38_validationCheck() throws Exception {
        validationCheck("reK38.xsd", "reK38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pc}*', value='#x203F;#xFF65;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK39() throws Exception {
        checkSignature("reK39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\P{L}*]{0,2}', value='#$', type='valid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK4() throws Exception {
        checkSignature("reK4.xsd");
    }

    /**
     * Legacy test case: reK4.v
     */
    @Test
    @Tag("positive")
    public void reK4_document() throws Exception {
        validDocument("reK4.xsd", "reK4.xml", "rek4-reK4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK4_validationCheck() throws Exception {
        validationCheck("reK4.xsd", "reK4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pc}*', value='#x301C;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK40() throws Exception {
        checkSignature("reK40.xsd");
    }

    /**
     * Legacy test case: reK40.v
     */
    @Test
    @Tag("positive")
    public void reK40_document() throws Exception {
        validDocument("reK40.xsd", "reK40.xml", "rek40-reK40.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK40_validationCheck() throws Exception {
        validationCheck("reK40.xsd", "reK40.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pd}*', value='#x301C;#xFF0D;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK41() throws Exception {
        checkSignature("reK41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pd}*', value='#x301D;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK42() throws Exception {
        checkSignature("reK42.xsd");
    }

    /**
     * Legacy test case: reK42.v
     */
    @Test
    @Tag("positive")
    public void reK42_document() throws Exception {
        validDocument("reK42.xsd", "reK42.xml", "rek42-reK42.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK42_validationCheck() throws Exception {
        validationCheck("reK42.xsd", "reK42.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Ps}*', value='#x301D;#xFF62;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK43() throws Exception {
        checkSignature("reK43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Ps}*', value='#x301E;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK44() throws Exception {
        checkSignature("reK44.xsd");
    }

    /**
     * Legacy test case: reK44.v
     */
    @Test
    @Tag("positive")
    public void reK44_document() throws Exception {
        validDocument("reK44.xsd", "reK44.xml", "rek44-reK44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK44_validationCheck() throws Exception {
        validationCheck("reK44.xsd", "reK44.xml");
    }
}
