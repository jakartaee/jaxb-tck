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
public class ReVTest extends MultiSchemaTestSupport {

    public ReVTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x2B0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV10() throws Exception {
        checkSignature("reV10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x2B0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV11() throws Exception {
        checkSignature("reV11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xFF9F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV12() throws Exception {
        checkSignature("reV12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x5D0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV13() throws Exception {
        checkSignature("reV13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x5D0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV14() throws Exception {
        checkSignature("reV14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x2FA1D;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV15() throws Exception {
        checkSignature("reV15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x64B;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV16() throws Exception {
        checkSignature("reV16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D1AD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV17() throws Exception {
        checkSignature("reV17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x903;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV18() throws Exception {
        checkSignature("reV18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D172;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV19() throws Exception {
        checkSignature("reV19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x41;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV2() throws Exception {
        checkSignature("reV2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x903;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV20() throws Exception {
        checkSignature("reV20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D172;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV21() throws Exception {
        checkSignature("reV21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x20DD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV22() throws Exception {
        checkSignature("reV22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x20DD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV23() throws Exception {
        checkSignature("reV23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x20E2;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV24() throws Exception {
        checkSignature("reV24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xFF10;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV25() throws Exception {
        checkSignature("reV25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D7FF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV26() throws Exception {
        checkSignature("reV26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1034A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV27() throws Exception {
        checkSignature("reV27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1034A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV28() throws Exception {
        checkSignature("reV28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x3025;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV29() throws Exception {
        checkSignature("reV29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D7A8;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV3() throws Exception {
        checkSignature("reV3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xB2;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV30() throws Exception {
        checkSignature("reV30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xB2;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV31() throws Exception {
        checkSignature("reV31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x10323;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV32() throws Exception {
        checkSignature("reV32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x2044;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV33() throws Exception {
        checkSignature("reV33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xFFE2;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV34() throws Exception {
        checkSignature("reV34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x20A0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV35() throws Exception {
        checkSignature("reV35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x20A0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV36() throws Exception {
        checkSignature("reV36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xFFE6;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV37() throws Exception {
        checkSignature("reV37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x309B;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV38() throws Exception {
        checkSignature("reV38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x309B;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV39() throws Exception {
        checkSignature("reV39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x61;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV4() throws Exception {
        checkSignature("reV4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#xFFE3;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV40() throws Exception {
        checkSignature("reV40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x3190;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV41() throws Exception {
        checkSignature("reV41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x3190;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV42() throws Exception {
        checkSignature("reV42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D1DD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV43() throws Exception {
        checkSignature("reV43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x61;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV5() throws Exception {
        checkSignature("reV5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1D7C9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV6() throws Exception {
        checkSignature("reV6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1C5;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV7() throws Exception {
        checkSignature("reV7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1C5;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV8() throws Exception {
        checkSignature("reV8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\W', value='#x1FFC;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reV9() throws Exception {
        checkSignature("reV9.xsd");
    }
}
