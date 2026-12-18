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
public class ReK_2Test extends MultiSchemaTestSupport {

    public ReK_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pe}*', value='#x301E;#xFF63;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK45() throws Exception {
        checkSignature("reK45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pe}*', value='#xAB;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK46() throws Exception {
        checkSignature("reK46.xsd");
    }

    /**
     * Legacy test case: reK46.v
     */
    @Test
    @Tag("positive")
    public void reK46_document() throws Exception {
        validDocument("reK46.xsd", "reK46.xml", "rek46-reK46.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK46_validationCheck() throws Exception {
        validationCheck("reK46.xsd", "reK46.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pi}*', value='#xAB;#x2039;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK47() throws Exception {
        checkSignature("reK47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pi}*', value='#xBB;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK48() throws Exception {
        checkSignature("reK48.xsd");
    }

    /**
     * Legacy test case: reK48.v
     */
    @Test
    @Tag("positive")
    public void reK48_document() throws Exception {
        validDocument("reK48.xsd", "reK48.xml", "rek48-reK48.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK48_validationCheck() throws Exception {
        validationCheck("reK48.xsd", "reK48.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pf}*', value='#xBB;#x203A;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK49() throws Exception {
        checkSignature("reK49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\P{L}*]{0,2}', value='!$#', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK5() throws Exception {
        checkSignature("reK5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Pf}*', value='#xBF;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK50() throws Exception {
        checkSignature("reK50.xsd");
    }

    /**
     * Legacy test case: reK50.v
     */
    @Test
    @Tag("positive")
    public void reK50_document() throws Exception {
        validDocument("reK50.xsd", "reK50.xml", "rek50-reK50.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK50_validationCheck() throws Exception {
        validationCheck("reK50.xsd", "reK50.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Po}*', value='#xBF;#xFF64;', type='invalid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK51() throws Exception {
        checkSignature("reK51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Po}*', value='#x1680;', type='valid', RULE='26,32'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK52() throws Exception {
        checkSignature("reK52.xsd");
    }

    /**
     * Legacy test case: reK52.v
     */
    @Test
    @Tag("positive")
    public void reK52_document() throws Exception {
        validDocument("reK52.xsd", "reK52.xml", "rek52-reK52.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK52_validationCheck() throws Exception {
        validationCheck("reK52.xsd", "reK52.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Z}*', value='#x1680;#x3000;#x2028;#x2028;#x2029;#x2029;', type='invalid',
     * RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK53() throws Exception {
        checkSignature("reK53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Z}*', value='#xBF;', type='valid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK54() throws Exception {
        checkSignature("reK54.xsd");
    }

    /**
     * Legacy test case: reK54.v
     */
    @Test
    @Tag("positive")
    public void reK54_document() throws Exception {
        validDocument("reK54.xsd", "reK54.xml", "rek54-reK54.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK54_validationCheck() throws Exception {
        validationCheck("reK54.xsd", "reK54.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zs}*', value='#x1680;#x3000;', type='invalid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK55() throws Exception {
        checkSignature("reK55.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zs}*', value='#x2028;', type='valid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK56() throws Exception {
        checkSignature("reK56.xsd");
    }

    /**
     * Legacy test case: reK56.v
     */
    @Test
    @Tag("positive")
    public void reK56_document() throws Exception {
        validDocument("reK56.xsd", "reK56.xml", "rek56-reK56.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK56_validationCheck() throws Exception {
        validationCheck("reK56.xsd", "reK56.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zl}*', value='#x2028;', type='invalid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK57() throws Exception {
        checkSignature("reK57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zl}*', value='#x2029;', type='valid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK58() throws Exception {
        checkSignature("reK58.xsd");
    }

    /**
     * Legacy test case: reK58.v
     */
    @Test
    @Tag("positive")
    public void reK58_document() throws Exception {
        validDocument("reK58.xsd", "reK58.xml", "rek58-reK58.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK58_validationCheck() throws Exception {
        validationCheck("reK58.xsd", "reK58.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zp}*', value='#x2029;', type='invalid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK59() throws Exception {
        checkSignature("reK59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='[\P{L}*]{0,2}', value='A', type='invalid', RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK6() throws Exception {
        checkSignature("reK6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Zp}*', value='#x2044;', type='valid', RULE='26,33'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK60() throws Exception {
        checkSignature("reK60.xsd");
    }

    /**
     * Legacy test case: reK60.v
     */
    @Test
    @Tag("positive")
    public void reK60_document() throws Exception {
        validDocument("reK60.xsd", "reK60.xml", "rek60-reK60.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK60_validationCheck() throws Exception {
        validationCheck("reK60.xsd", "reK60.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{S}*',
     * value='#x2044;#xFFE2;#x20A0;#x20A0;#xFFE6;#x309B;#x309B;#xFFE3;#x3190;#x3190;#x1D1DD;', type='invalid',
     * RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK61() throws Exception {
        checkSignature("reK61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{S}*', value='#x1680;', type='valid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK62() throws Exception {
        checkSignature("reK62.xsd");
    }

    /**
     * Legacy test case: reK62.v
     */
    @Test
    @Tag("positive")
    public void reK62_document() throws Exception {
        validDocument("reK62.xsd", "reK62.xml", "rek62-reK62.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK62_validationCheck() throws Exception {
        validationCheck("reK62.xsd", "reK62.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sm}*', value='#x2044;#xFFE2;', type='invalid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK63() throws Exception {
        checkSignature("reK63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sm}*', value='#x20A0;', type='valid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK64() throws Exception {
        checkSignature("reK64.xsd");
    }

    /**
     * Legacy test case: reK64.v
     */
    @Test
    @Tag("positive")
    public void reK64_document() throws Exception {
        validDocument("reK64.xsd", "reK64.xml", "rek64-reK64.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK64_validationCheck() throws Exception {
        validationCheck("reK64.xsd", "reK64.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sc}*', value='#x20A0;#xFFE6;', type='invalid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK65() throws Exception {
        checkSignature("reK65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sc}*', value='#x309B;', type='valid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK66() throws Exception {
        checkSignature("reK66.xsd");
    }

    /**
     * Legacy test case: reK66.v
     */
    @Test
    @Tag("positive")
    public void reK66_document() throws Exception {
        validDocument("reK66.xsd", "reK66.xml", "rek66-reK66.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK66_validationCheck() throws Exception {
        validationCheck("reK66.xsd", "reK66.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sk}*', value='#x309B;#xFFE3;', type='invalid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK67() throws Exception {
        checkSignature("reK67.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Sk}*', value='#x3190;', type='valid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK68() throws Exception {
        checkSignature("reK68.xsd");
    }

    /**
     * Legacy test case: reK68.v
     */
    @Test
    @Tag("positive")
    public void reK68_document() throws Exception {
        validDocument("reK68.xsd", "reK68.xml", "rek68-reK68.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK68_validationCheck() throws Exception {
        validationCheck("reK68.xsd", "reK68.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{So}*', value='#x3190;#x1D1DD;', type='invalid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK69() throws Exception {
        checkSignature("reK69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{So}*', value='#x9;', type='valid', RULE='26,34'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK70() throws Exception {
        checkSignature("reK70.xsd");
    }

    /**
     * Legacy test case: reK70.v
     */
    @Test
    @Tag("positive")
    public void reK70_document() throws Exception {
        validDocument("reK70.xsd", "reK70.xml", "rek70-reK70.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK70_validationCheck() throws Exception {
        validationCheck("reK70.xsd", "reK70.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{C}*',
     * value='#x9;#x070F;#x70F;#xE0078;#xE000;#xE000;#x100000;#xF0000;#xFFFFD;#x10FFFD;', type='invalid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK71() throws Exception {
        checkSignature("reK71.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{C}*', value='#x20A0;', type='valid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK72() throws Exception {
        checkSignature("reK72.xsd");
    }

    /**
     * Legacy test case: reK72.v
     */
    @Test
    @Tag("positive")
    public void reK72_document() throws Exception {
        validDocument("reK72.xsd", "reK72.xml", "rek72-reK72.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK72_validationCheck() throws Exception {
        validationCheck("reK72.xsd", "reK72.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Cc}*', value='#x9;', type='invalid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK73() throws Exception {
        checkSignature("reK73.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Cc}*', value='#x070F;', type='valid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK74() throws Exception {
        checkSignature("reK74.xsd");
    }

    /**
     * Legacy test case: reK74.v
     */
    @Test
    @Tag("positive")
    public void reK74_document() throws Exception {
        validDocument("reK74.xsd", "reK74.xml", "rek74-reK74.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK74_validationCheck() throws Exception {
        validationCheck("reK74.xsd", "reK74.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Cf}*', value='#x70F;#xE0078;', type='invalid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK75() throws Exception {
        checkSignature("reK75.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Cf}*', value='#xE000;', type='valid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK76() throws Exception {
        checkSignature("reK76.xsd");
    }

    /**
     * Legacy test case: reK76.v
     */
    @Test
    @Tag("positive")
    public void reK76_document() throws Exception {
        validDocument("reK76.xsd", "reK76.xml", "rek76-reK76.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK76_validationCheck() throws Exception {
        validationCheck("reK76.xsd", "reK76.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Co}*', value='#xE000;#x100000;#xF0000;#xFFFFD;#x10FFFD;', type='invalid',
     * RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK77() throws Exception {
        checkSignature("reK77.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Co}*', value='#x2044;', type='valid', RULE='26,35'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK78() throws Exception {
        checkSignature("reK78.xsd");
    }

    /**
     * Legacy test case: reK78.v
     */
    @Test
    @Tag("positive")
    public void reK78_document() throws Exception {
        validDocument("reK78.xsd", "reK78.xml", "rek78-reK78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK78_validationCheck() throws Exception {
        validationCheck("reK78.xsd", "reK78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\p{\\L}', value='', type='error', RULE='25,26'
     */
    @Test
    @Tag("negative")
    public void reK82() {
        assertCompilationFails("reK82.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\\\p{L}*', value='\a', type='valid', RULE='25,26'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK84() throws Exception {
        checkSignature("reK84.xsd");
    }

    /**
     * Legacy test case: reK84.v
     */
    @Test
    @Tag("positive")
    public void reK84_document() throws Exception {
        validDocument("reK84.xsd", "reK84.xml", "rek84-reK84.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reK84_validationCheck() throws Exception {
        validationCheck("reK84.xsd", "reK84.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\\\p{L}*', value='a', type='invalid', RULE='25,26'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK85() throws Exception {
        checkSignature("reK85.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{Is}', value='', type='error', RULE='25,36'
     */
    @Test
    @Tag("negative")
    public void reK86() {
        assertCompilationFails("reK86.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{Is}', value='', type='error', RULE='26,36'
     */
    @Test
    @Tag("negative")
    public void reK87() {
        assertCompilationFails("reK87.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\p{IsaA0-a9}', value='', type='error', RULE='25,36'
     */
    @Test
    @Tag("negative")
    public void reK88() {
        assertCompilationFails("reK88.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\P{L}*',
     * value='#x41;#x1D7A8;#x61;#x61;#x1D7C9;#x1C5;#x1C5;#x1FFC;#x2B0;#x2B0;#xFF9F;#x5D0;#x5D0;#x2FA1D;', type='invalid',
     * RULE='26,29'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reK9() throws Exception {
        checkSignature("reK9.xsd");
    }
}
