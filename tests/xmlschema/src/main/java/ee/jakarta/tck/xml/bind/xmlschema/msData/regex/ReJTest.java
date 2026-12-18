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
public class ReJTest extends MultiSchemaTestSupport {

    public ReJTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\p{L}*', value='#x20DD;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ10() throws Exception {
        checkSignature("reJ10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lu}*', value='#x41;#x1D7A8;', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ11() throws Exception {
        checkSignature("reJ11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lu}*', value='#x61;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ12() throws Exception {
        checkSignature("reJ12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Ll}*', value='#x61;#x1D7C9;', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ13() throws Exception {
        checkSignature("reJ13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Ll}*', value='#x1C5;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ14() throws Exception {
        checkSignature("reJ14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lt}*', value='#x1C5;#x1FFC;', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ15() throws Exception {
        checkSignature("reJ15.xsd");
    }

    /**
     * Legacy test case: reJ15.v
     */
    @Test
    @Tag("positive")
    public void reJ15_document() throws Exception {
        validDocument("reJ15.xsd", "reJ15.xml", "rej15-reJ15.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ15_validationCheck() throws Exception {
        validationCheck("reJ15.xsd", "reJ15.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lt}*', value='#x2B0;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ16() throws Exception {
        checkSignature("reJ16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lm}*', value='#x2B0;#xFF9F;', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ17() throws Exception {
        checkSignature("reJ17.xsd");
    }

    /**
     * Legacy test case: reJ17.v
     */
    @Test
    @Tag("positive")
    public void reJ17_document() throws Exception {
        validDocument("reJ17.xsd", "reJ17.xml", "rej17-reJ17.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ17_validationCheck() throws Exception {
        validationCheck("reJ17.xsd", "reJ17.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lm}*', value='#x5D0;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ18() throws Exception {
        checkSignature("reJ18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lo}*', value='#x5D0;#x2FA1D;', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ19() throws Exception {
        checkSignature("reJ19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Lo}*', value='#x64B;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ20() throws Exception {
        checkSignature("reJ20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{M}*',
     * value='#x64B;#x1D1AD;#x903;#x1D172;#x903;#x1D172;#x20DD;#x20DD;#x20E0;', type='valid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ21() throws Exception {
        checkSignature("reJ21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{M}*', value='#x1C5;', type='invalid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ22() throws Exception {
        checkSignature("reJ22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Mn}*', value='#x64B;#x1D1AD;', type='valid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ23() throws Exception {
        checkSignature("reJ23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Mn}*', value='#x903;', type='invalid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ24() throws Exception {
        checkSignature("reJ24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Mc}*', value='#x903;#x1D172;', type='valid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ25() throws Exception {
        checkSignature("reJ25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Mc}*', value='#x20DD;', type='invalid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ26() throws Exception {
        checkSignature("reJ26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Me}*', value='#x20DD;#x20E0;', type='valid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ27() throws Exception {
        checkSignature("reJ27.xsd");
    }

    /**
     * Legacy test case: reJ27.v
     */
    @Test
    @Tag("positive")
    public void reJ27_document() throws Exception {
        validDocument("reJ27.xsd", "reJ27.xml", "rej27-reJ27.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ27_validationCheck() throws Exception {
        validationCheck("reJ27.xsd", "reJ27.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Me}*', value='#xFF10;', type='invalid', RULE='25,30'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ28() throws Exception {
        checkSignature("reJ28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{N}*', value='#xFF10;#x1D7FF;#x1034A;#x1034A;#x3025;#xB2;#xB2;#x10323;',
     * type='valid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ29() throws Exception {
        checkSignature("reJ29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{N}*', value='#x903;', type='invalid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ30() throws Exception {
        checkSignature("reJ30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Nd}*', value='#xFF10;#x1D7FF;', type='valid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ31() throws Exception {
        checkSignature("reJ31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Nd}*', value='#x1034A;', type='invalid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ32() throws Exception {
        checkSignature("reJ32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Nl}*', value='#x1034A;#x3025;', type='valid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ33() throws Exception {
        checkSignature("reJ33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Nl}*', value='#xB2;', type='invalid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ34() throws Exception {
        checkSignature("reJ34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{No}*', value='#xB2;#x10323;', type='valid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ35() throws Exception {
        checkSignature("reJ35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{No}*', value='#x203F;', type='invalid', RULE='25,31'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ36() throws Exception {
        checkSignature("reJ36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{P}*',
     * value='#x203F;#xFF65;#x301C;#x301C;#xFF0D;#x301D;#x301D;#xFF62;#x301E;#x301E;#xFF63;#xAB;#xAB;#x2039;#xBB;#xBB;#x203A;#xBF;#xBF;#xFF64;',
     * type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ37() throws Exception {
        checkSignature("reJ37.xsd");
    }

    /**
     * Legacy test case: reJ37.v
     */
    @Test
    @Tag("positive")
    public void reJ37_document() throws Exception {
        validDocument("reJ37.xsd", "reJ37.xml", "rej37-reJ37.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ37_validationCheck() throws Exception {
        validationCheck("reJ37.xsd", "reJ37.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{P}*', value='#xB2;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ38() throws Exception {
        checkSignature("reJ38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\p{L}*]{0,2}', value='aX', type='valid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ4() throws Exception {
        checkSignature("reJ4.xsd");
    }

    /**
     * Legacy test case: reJ4.v
     */
    @Test
    @Tag("positive")
    public void reJ4_document() throws Exception {
        validDocument("reJ4.xsd", "reJ4.xml", "rej4-reJ4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ4_validationCheck() throws Exception {
        validationCheck("reJ4.xsd", "reJ4.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pc}*', value='#x301C;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ40() throws Exception {
        checkSignature("reJ40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pd}*', value='#x301C;#xFF0D;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ41() throws Exception {
        checkSignature("reJ41.xsd");
    }

    /**
     * Legacy test case: reJ41.v
     */
    @Test
    @Tag("positive")
    public void reJ41_document() throws Exception {
        validDocument("reJ41.xsd", "reJ41.xml", "rej41-reJ41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ41_validationCheck() throws Exception {
        validationCheck("reJ41.xsd", "reJ41.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pd}*', value='#x301D;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ42() throws Exception {
        checkSignature("reJ42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Ps}*', value='#x301D;#xFF62;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ43() throws Exception {
        checkSignature("reJ43.xsd");
    }

    /**
     * Legacy test case: reJ43.v
     */
    @Test
    @Tag("positive")
    public void reJ43_document() throws Exception {
        validDocument("reJ43.xsd", "reJ43.xml", "rej43-reJ43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ43_validationCheck() throws Exception {
        validationCheck("reJ43.xsd", "reJ43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Ps}*', value='#x301E;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ44() throws Exception {
        checkSignature("reJ44.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pe}*', value='#x301E;#xFF63;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ45() throws Exception {
        checkSignature("reJ45.xsd");
    }

    /**
     * Legacy test case: reJ45.v
     */
    @Test
    @Tag("positive")
    public void reJ45_document() throws Exception {
        validDocument("reJ45.xsd", "reJ45.xml", "rej45-reJ45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ45_validationCheck() throws Exception {
        validationCheck("reJ45.xsd", "reJ45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pe}*', value='#xAB;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ46() throws Exception {
        checkSignature("reJ46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pi}*', value='#xAB;#x2039;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ47() throws Exception {
        checkSignature("reJ47.xsd");
    }

    /**
     * Legacy test case: reJ47.v
     */
    @Test
    @Tag("positive")
    public void reJ47_document() throws Exception {
        validDocument("reJ47.xsd", "reJ47.xml", "rej47-reJ47.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ47_validationCheck() throws Exception {
        validationCheck("reJ47.xsd", "reJ47.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pi}*', value='#xBB;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ48() throws Exception {
        checkSignature("reJ48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pf}*', value='#xBB;#x203A;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ49() throws Exception {
        checkSignature("reJ49.xsd");
    }

    /**
     * Legacy test case: reJ49.v
     */
    @Test
    @Tag("positive")
    public void reJ49_document() throws Exception {
        validDocument("reJ49.xsd", "reJ49.xml", "rej49-reJ49.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ49_validationCheck() throws Exception {
        validationCheck("reJ49.xsd", "reJ49.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[\p{L}*]{0,2}', value='aBC', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ5() throws Exception {
        checkSignature("reJ5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Pf}*', value='#xBF;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ50() throws Exception {
        checkSignature("reJ50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Po}*', value='#xBF;#xFF64;', type='valid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ51() throws Exception {
        checkSignature("reJ51.xsd");
    }

    /**
     * Legacy test case: reJ51.v
     */
    @Test
    @Tag("positive")
    public void reJ51_document() throws Exception {
        validDocument("reJ51.xsd", "reJ51.xml", "rej51-reJ51.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ51_validationCheck() throws Exception {
        validationCheck("reJ51.xsd", "reJ51.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Po}*', value='#x1680;', type='invalid', RULE='25,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ52() throws Exception {
        checkSignature("reJ52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Z}*', value='#x1680;#x3000;#x2028;#x2028;#x2029;#x2029;', type='valid',
     * RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ53() throws Exception {
        checkSignature("reJ53.xsd");
    }

    /**
     * Legacy test case: reJ53.v
     */
    @Test
    @Tag("positive")
    public void reJ53_document() throws Exception {
        validDocument("reJ53.xsd", "reJ53.xml", "rej53-reJ53.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ53_validationCheck() throws Exception {
        validationCheck("reJ53.xsd", "reJ53.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Z}*', value='#xBF;', type='invalid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ54() throws Exception {
        checkSignature("reJ54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zs}*', value='#x1680;#x3000;', type='valid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ55() throws Exception {
        checkSignature("reJ55.xsd");
    }

    /**
     * Legacy test case: reJ55.v
     */
    @Test
    @Tag("positive")
    public void reJ55_document() throws Exception {
        validDocument("reJ55.xsd", "reJ55.xml", "rej55-reJ55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ55_validationCheck() throws Exception {
        validationCheck("reJ55.xsd", "reJ55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zs}*', value='#x2028;', type='invalid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ56() throws Exception {
        checkSignature("reJ56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zl}*', value='#x2028;', type='valid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ57() throws Exception {
        checkSignature("reJ57.xsd");
    }

    /**
     * Legacy test case: reJ57.v
     */
    @Test
    @Tag("positive")
    public void reJ57_document() throws Exception {
        validDocument("reJ57.xsd", "reJ57.xml", "rej57-reJ57.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ57_validationCheck() throws Exception {
        validationCheck("reJ57.xsd", "reJ57.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zl}*', value='#x2029;', type='invalid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ58() throws Exception {
        checkSignature("reJ58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zp}*', value='#x2029;', type='valid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ59() throws Exception {
        checkSignature("reJ59.xsd");
    }

    /**
     * Legacy test case: reJ59.v
     */
    @Test
    @Tag("positive")
    public void reJ59_document() throws Exception {
        validDocument("reJ59.xsd", "reJ59.xml", "rej59-reJ59.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ59_validationCheck() throws Exception {
        validationCheck("reJ59.xsd", "reJ59.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Zp}*', value='#x2044;', type='invalid', RULE='25,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ60() throws Exception {
        checkSignature("reJ60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{S}*',
     * value='#x2044;#xFFE2;#x20A0;#x20A0;#xFFE6;#x309B;#x309B;#xFFE3;#x3190;#x3190;#x1D1DD;', type='valid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ61() throws Exception {
        checkSignature("reJ61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{S}*', value='#x1680;', type='invalid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ62() throws Exception {
        checkSignature("reJ62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sm}*', value='#x2044;#xFFE2;', type='valid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ63() throws Exception {
        checkSignature("reJ63.xsd");
    }

    /**
     * Legacy test case: reJ63.v
     */
    @Test
    @Tag("positive")
    public void reJ63_document() throws Exception {
        validDocument("reJ63.xsd", "reJ63.xml", "rej63-reJ63.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ63_validationCheck() throws Exception {
        validationCheck("reJ63.xsd", "reJ63.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sm}*', value='#x20A0;', type='invalid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ64() throws Exception {
        checkSignature("reJ64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sc}*', value='#x20A0;#xFFE6;', type='valid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ65() throws Exception {
        checkSignature("reJ65.xsd");
    }

    /**
     * Legacy test case: reJ65.v
     */
    @Test
    @Tag("positive")
    public void reJ65_document() throws Exception {
        validDocument("reJ65.xsd", "reJ65.xml", "rej65-reJ65.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ65_validationCheck() throws Exception {
        validationCheck("reJ65.xsd", "reJ65.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sc}*', value='#x309B;', type='invalid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ66() throws Exception {
        checkSignature("reJ66.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sk}*', value='#x309B;#xFFE3;', type='valid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ67() throws Exception {
        checkSignature("reJ67.xsd");
    }

    /**
     * Legacy test case: reJ67.v
     */
    @Test
    @Tag("positive")
    public void reJ67_document() throws Exception {
        validDocument("reJ67.xsd", "reJ67.xml", "rej67-reJ67.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ67_validationCheck() throws Exception {
        validationCheck("reJ67.xsd", "reJ67.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Sk}*', value='#x3190;', type='invalid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ68() throws Exception {
        checkSignature("reJ68.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{So}*', value='#x3190;#x1D1DD;', type='valid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ69() throws Exception {
        checkSignature("reJ69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{So}*', value='#x9;', type='invalid', RULE='25,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ70() throws Exception {
        checkSignature("reJ70.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{C}*', value='#x20A0;', type='invalid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ72() throws Exception {
        checkSignature("reJ72.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Cc}*', value='#x9;', type='valid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ73() throws Exception {
        checkSignature("reJ73.xsd");
    }

    /**
     * Legacy test case: reJ73.v
     */
    @Test
    @Tag("positive")
    public void reJ73_document() throws Exception {
        validDocument("reJ73.xsd", "reJ73.xml", "rej73-reJ73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reJ73_validationCheck() throws Exception {
        validationCheck("reJ73.xsd", "reJ73.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Cc}*', value='#x070F;', type='invalid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ74() throws Exception {
        checkSignature("reJ74.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Cf}*', value='#x70F;#xE0078;', type='valid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ75() throws Exception {
        checkSignature("reJ75.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Cf}*', value='#xE000;', type='invalid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ76() throws Exception {
        checkSignature("reJ76.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Co}*', value='#xE000;#x100000;#xF0000;#xFFFFD;#x10FFFD;', type='valid',
     * RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ77() throws Exception {
        checkSignature("reJ77.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Co}*', value='#x2044;', type='invalid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ78() throws Exception {
        checkSignature("reJ78.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(\p{Ll}\p{Cc}\p{Nd})*', value='#x1680;', type='invalid', RULE='25,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ8() throws Exception {
        checkSignature("reJ8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Cn}*', value='#x9;', type='invalid', RULE='25,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reJ80() throws Exception {
        checkSignature("reJ80.xsd");
    }
}
