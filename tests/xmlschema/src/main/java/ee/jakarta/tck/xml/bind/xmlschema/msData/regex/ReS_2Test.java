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
public class ReS_2Test extends MultiSchemaTestSupport {

    public ReS_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0ED9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS35() throws Exception {
        checkSignature("reS35.xsd");
    }

    /**
     * Legacy test case: reS35.v
     */
    @Test
    @Tag("positive")
    public void reS35_document() throws Exception {
        validDocument("reS35.xsd", "reS35.xml", "res35-reS35.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS35_validationCheck() throws Exception {
        validationCheck("reS35.xsd", "reS35.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0F29;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS36() throws Exception {
        checkSignature("reS36.xsd");
    }

    /**
     * Legacy test case: reS36.v
     */
    @Test
    @Tag("positive")
    public void reS36_document() throws Exception {
        validDocument("reS36.xsd", "reS36.xml", "res36-reS36.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS36_validationCheck() throws Exception {
        validationCheck("reS36.xsd", "reS36.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1049;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS37() throws Exception {
        checkSignature("reS37.xsd");
    }

    /**
     * Legacy test case: reS37.v
     */
    @Test
    @Tag("positive")
    public void reS37_document() throws Exception {
        validDocument("reS37.xsd", "reS37.xml", "res37-reS37.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS37_validationCheck() throws Exception {
        validationCheck("reS37.xsd", "reS37.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1371;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS38() throws Exception {
        checkSignature("reS38.xsd");
    }

    /**
     * Legacy test case: reS38.v
     */
    @Test
    @Tag("positive")
    public void reS38_document() throws Exception {
        validDocument("reS38.xsd", "reS38.xml", "res38-reS38.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS38_validationCheck() throws Exception {
        validationCheck("reS38.xsd", "reS38.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x17E9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS39() throws Exception {
        checkSignature("reS39.xsd");
    }

    /**
     * Legacy test case: reS39.v
     */
    @Test
    @Tag("positive")
    public void reS39_document() throws Exception {
        validDocument("reS39.xsd", "reS39.xml", "res39-reS39.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS39_validationCheck() throws Exception {
        validationCheck("reS39.xsd", "reS39.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1819;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS40() throws Exception {
        checkSignature("reS40.xsd");
    }

    /**
     * Legacy test case: reS40.v
     */
    @Test
    @Tag("positive")
    public void reS40_document() throws Exception {
        validDocument("reS40.xsd", "reS40.xml", "res40-reS40.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS40_validationCheck() throws Exception {
        validationCheck("reS40.xsd", "reS40.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#xFF19;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS41() throws Exception {
        checkSignature("reS41.xsd");
    }

    /**
     * Legacy test case: reS41.v
     */
    @Test
    @Tag("positive")
    public void reS41_document() throws Exception {
        validDocument("reS41.xsd", "reS41.xml", "res41-reS41.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS41_validationCheck() throws Exception {
        validationCheck("reS41.xsd", "reS41.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1D7FF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS42() throws Exception {
        checkSignature("reS42.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0029;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS43() throws Exception {
        checkSignature("reS43.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0659;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS44() throws Exception {
        checkSignature("reS44.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x06EE;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS45() throws Exception {
        checkSignature("reS45.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0965;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS46() throws Exception {
        checkSignature("reS46.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x09E5;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS47() throws Exception {
        checkSignature("reS47.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0A65;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS48() throws Exception {
        checkSignature("reS48.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0AE5;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS49() throws Exception {
        checkSignature("reS49.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x09E6;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS5() throws Exception {
        checkSignature("reS5.xsd");
    }

    /**
     * Legacy test case: reS5.v
     */
    @Test
    @Tag("positive")
    public void reS5_document() throws Exception {
        validDocument("reS5.xsd", "reS5.xml", "res5-reS5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS5_validationCheck() throws Exception {
        validationCheck("reS5.xsd", "reS5.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0B65;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS50() throws Exception {
        checkSignature("reS50.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0BE6;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS51() throws Exception {
        checkSignature("reS51.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0C65;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS52() throws Exception {
        checkSignature("reS52.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0CE5;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS53() throws Exception {
        checkSignature("reS53.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0D65;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS54() throws Exception {
        checkSignature("reS54.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0E49;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS55() throws Exception {
        checkSignature("reS55.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0ECF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS56() throws Exception {
        checkSignature("reS56.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0F19;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS57() throws Exception {
        checkSignature("reS57.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1039;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS58() throws Exception {
        checkSignature("reS58.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1368;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS59() throws Exception {
        checkSignature("reS59.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0A66;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS6() throws Exception {
        checkSignature("reS6.xsd");
    }

    /**
     * Legacy test case: reS6.v
     */
    @Test
    @Tag("positive")
    public void reS6_document() throws Exception {
        validDocument("reS6.xsd", "reS6.xml", "res6-reS6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS6_validationCheck() throws Exception {
        validationCheck("reS6.xsd", "reS6.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x17DF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS60() throws Exception {
        checkSignature("reS60.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1809;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS61() throws Exception {
        checkSignature("reS61.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#xFF09;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS62() throws Exception {
        checkSignature("reS62.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1D7CD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS63() throws Exception {
        checkSignature("reS63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x003A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS64() throws Exception {
        checkSignature("reS64.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x066A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS65() throws Exception {
        checkSignature("reS65.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x06FA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS66() throws Exception {
        checkSignature("reS66.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0970;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS67() throws Exception {
        checkSignature("reS67.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x09F0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS68() throws Exception {
        checkSignature("reS68.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0A79;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS69() throws Exception {
        checkSignature("reS69.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0AE6;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS7() throws Exception {
        checkSignature("reS7.xsd");
    }

    /**
     * Legacy test case: reS7.v
     */
    @Test
    @Tag("positive")
    public void reS7_document() throws Exception {
        validDocument("reS7.xsd", "reS7.xml", "res7-reS7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS7_validationCheck() throws Exception {
        validationCheck("reS7.xsd", "reS7.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0AF0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS70() throws Exception {
        checkSignature("reS70.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0B70;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS71() throws Exception {
        checkSignature("reS71.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0BF0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS72() throws Exception {
        checkSignature("reS72.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0C70;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS73() throws Exception {
        checkSignature("reS73.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0CF0;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS74() throws Exception {
        checkSignature("reS74.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0D70;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS75() throws Exception {
        checkSignature("reS75.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0E5A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS76() throws Exception {
        checkSignature("reS76.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0EDA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS77() throws Exception {
        checkSignature("reS77.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0F2A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS78() throws Exception {
        checkSignature("reS78.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x104A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS79() throws Exception {
        checkSignature("reS79.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0B66;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS8() throws Exception {
        checkSignature("reS8.xsd");
    }

    /**
     * Legacy test case: reS8.v
     */
    @Test
    @Tag("positive")
    public void reS8_document() throws Exception {
        validDocument("reS8.xsd", "reS8.xml", "res8-reS8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS8_validationCheck() throws Exception {
        validationCheck("reS8.xsd", "reS8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1372;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS80() throws Exception {
        checkSignature("reS80.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x17EA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS81() throws Exception {
        checkSignature("reS81.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x181A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS82() throws Exception {
        checkSignature("reS82.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#xFF1A;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS83() throws Exception {
        checkSignature("reS83.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x1D800;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS84() throws Exception {
        checkSignature("reS84.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\d', value='#x0BE7;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reS9() throws Exception {
        checkSignature("reS9.xsd");
    }

    /**
     * Legacy test case: reS9.v
     */
    @Test
    @Tag("positive")
    public void reS9_document() throws Exception {
        validDocument("reS9.xsd", "reS9.xml", "res9-reS9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reS9_validationCheck() throws Exception {
        validationCheck("reS9.xsd", "reS9.xml");
    }
}
