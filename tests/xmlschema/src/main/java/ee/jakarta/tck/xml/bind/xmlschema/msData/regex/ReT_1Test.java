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
public class ReT_1Test extends MultiSchemaTestSupport {

    public ReT_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0030;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT1() throws Exception {
        checkSignature("reT1.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0C66;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT10() throws Exception {
        checkSignature("reT10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0CE6;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT11() throws Exception {
        checkSignature("reT11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0D66;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT12() throws Exception {
        checkSignature("reT12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0E50;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT13() throws Exception {
        checkSignature("reT13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0ED0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT14() throws Exception {
        checkSignature("reT14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0F20;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT15() throws Exception {
        checkSignature("reT15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1040;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT16() throws Exception {
        checkSignature("reT16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1369;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT17() throws Exception {
        checkSignature("reT17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x17E0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT18() throws Exception {
        checkSignature("reT18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1810;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT19() throws Exception {
        checkSignature("reT19.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0660;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT2() throws Exception {
        checkSignature("reT2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#xFF10;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT20() throws Exception {
        checkSignature("reT20.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1D7CE;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT21() throws Exception {
        checkSignature("reT21.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0039;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT22() throws Exception {
        checkSignature("reT22.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0669;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT23() throws Exception {
        checkSignature("reT23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x06F9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT24() throws Exception {
        checkSignature("reT24.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x096F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT25() throws Exception {
        checkSignature("reT25.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x09EF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT26() throws Exception {
        checkSignature("reT26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0A6F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT27() throws Exception {
        checkSignature("reT27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0AEF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT28() throws Exception {
        checkSignature("reT28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0B6F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT29() throws Exception {
        checkSignature("reT29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x06F0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT3() throws Exception {
        checkSignature("reT3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0BEF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT30() throws Exception {
        checkSignature("reT30.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0C6F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT31() throws Exception {
        checkSignature("reT31.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0CEF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT32() throws Exception {
        checkSignature("reT32.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0D6F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT33() throws Exception {
        checkSignature("reT33.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0E59;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT34() throws Exception {
        checkSignature("reT34.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0ED9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT35() throws Exception {
        checkSignature("reT35.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0F29;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT36() throws Exception {
        checkSignature("reT36.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1049;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT37() throws Exception {
        checkSignature("reT37.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1371;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT38() throws Exception {
        checkSignature("reT38.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x17E9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT39() throws Exception {
        checkSignature("reT39.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0966;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT4() throws Exception {
        checkSignature("reT4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1819;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT40() throws Exception {
        checkSignature("reT40.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#xFF19;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT41() throws Exception {
        checkSignature("reT41.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1D7FF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT42() throws Exception {
        checkSignature("reT42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0029;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT43() throws Exception {
        checkSignature("reT43.xsd");
    }

    /**
     * Legacy test case: reT43.v
     */
    @Test
    @Tag("positive")
    public void reT43_document() throws Exception {
        validDocument("reT43.xsd", "reT43.xml", "ret43-reT43.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT43_validationCheck() throws Exception {
        validationCheck("reT43.xsd", "reT43.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0659;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT44() throws Exception {
        checkSignature("reT44.xsd");
    }

    /**
     * Legacy test case: reT44.v
     */
    @Test
    @Tag("positive")
    public void reT44_document() throws Exception {
        validDocument("reT44.xsd", "reT44.xml", "ret44-reT44.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT44_validationCheck() throws Exception {
        validationCheck("reT44.xsd", "reT44.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x06EE;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT45() throws Exception {
        checkSignature("reT45.xsd");
    }

    /**
     * Legacy test case: reT45.v
     */
    @Test
    @Tag("positive")
    public void reT45_document() throws Exception {
        validDocument("reT45.xsd", "reT45.xml", "ret45-reT45.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT45_validationCheck() throws Exception {
        validationCheck("reT45.xsd", "reT45.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0965;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT46() throws Exception {
        checkSignature("reT46.xsd");
    }

    /**
     * Legacy test case: reT46.v
     */
    @Test
    @Tag("positive")
    public void reT46_document() throws Exception {
        validDocument("reT46.xsd", "reT46.xml", "ret46-reT46.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT46_validationCheck() throws Exception {
        validationCheck("reT46.xsd", "reT46.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x09E5;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT47() throws Exception {
        checkSignature("reT47.xsd");
    }

    /**
     * Legacy test case: reT47.v
     */
    @Test
    @Tag("positive")
    public void reT47_document() throws Exception {
        validDocument("reT47.xsd", "reT47.xml", "ret47-reT47.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT47_validationCheck() throws Exception {
        validationCheck("reT47.xsd", "reT47.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0A65;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT48() throws Exception {
        checkSignature("reT48.xsd");
    }

    /**
     * Legacy test case: reT48.v
     */
    @Test
    @Tag("positive")
    public void reT48_document() throws Exception {
        validDocument("reT48.xsd", "reT48.xml", "ret48-reT48.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT48_validationCheck() throws Exception {
        validationCheck("reT48.xsd", "reT48.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0AE5;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT49() throws Exception {
        checkSignature("reT49.xsd");
    }

    /**
     * Legacy test case: reT49.v
     */
    @Test
    @Tag("positive")
    public void reT49_document() throws Exception {
        validDocument("reT49.xsd", "reT49.xml", "ret49-reT49.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT49_validationCheck() throws Exception {
        validationCheck("reT49.xsd", "reT49.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x09E6;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT5() throws Exception {
        checkSignature("reT5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0B65;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT50() throws Exception {
        checkSignature("reT50.xsd");
    }

    /**
     * Legacy test case: reT50.v
     */
    @Test
    @Tag("positive")
    public void reT50_document() throws Exception {
        validDocument("reT50.xsd", "reT50.xml", "ret50-reT50.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT50_validationCheck() throws Exception {
        validationCheck("reT50.xsd", "reT50.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0BE6;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT51() throws Exception {
        checkSignature("reT51.xsd");
    }

    /**
     * Legacy test case: reT51.v
     */
    @Test
    @Tag("positive")
    public void reT51_document() throws Exception {
        validDocument("reT51.xsd", "reT51.xml", "ret51-reT51.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT51_validationCheck() throws Exception {
        validationCheck("reT51.xsd", "reT51.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0C65;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT52() throws Exception {
        checkSignature("reT52.xsd");
    }

    /**
     * Legacy test case: reT52.v
     */
    @Test
    @Tag("positive")
    public void reT52_document() throws Exception {
        validDocument("reT52.xsd", "reT52.xml", "ret52-reT52.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT52_validationCheck() throws Exception {
        validationCheck("reT52.xsd", "reT52.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0CE5;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT53() throws Exception {
        checkSignature("reT53.xsd");
    }

    /**
     * Legacy test case: reT53.v
     */
    @Test
    @Tag("positive")
    public void reT53_document() throws Exception {
        validDocument("reT53.xsd", "reT53.xml", "ret53-reT53.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT53_validationCheck() throws Exception {
        validationCheck("reT53.xsd", "reT53.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0D65;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT54() throws Exception {
        checkSignature("reT54.xsd");
    }

    /**
     * Legacy test case: reT54.v
     */
    @Test
    @Tag("positive")
    public void reT54_document() throws Exception {
        validDocument("reT54.xsd", "reT54.xml", "ret54-reT54.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT54_validationCheck() throws Exception {
        validationCheck("reT54.xsd", "reT54.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0E49;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT55() throws Exception {
        checkSignature("reT55.xsd");
    }

    /**
     * Legacy test case: reT55.v
     */
    @Test
    @Tag("positive")
    public void reT55_document() throws Exception {
        validDocument("reT55.xsd", "reT55.xml", "ret55-reT55.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT55_validationCheck() throws Exception {
        validationCheck("reT55.xsd", "reT55.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0ECF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT56() throws Exception {
        checkSignature("reT56.xsd");
    }

    /**
     * Legacy test case: reT56.v
     */
    @Test
    @Tag("positive")
    public void reT56_document() throws Exception {
        validDocument("reT56.xsd", "reT56.xml", "ret56-reT56.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT56_validationCheck() throws Exception {
        validationCheck("reT56.xsd", "reT56.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0F19;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT57() throws Exception {
        checkSignature("reT57.xsd");
    }

    /**
     * Legacy test case: reT57.v
     */
    @Test
    @Tag("positive")
    public void reT57_document() throws Exception {
        validDocument("reT57.xsd", "reT57.xml", "ret57-reT57.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT57_validationCheck() throws Exception {
        validationCheck("reT57.xsd", "reT57.xml");
    }
}
