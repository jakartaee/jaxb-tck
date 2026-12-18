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
public class ReT_2Test extends MultiSchemaTestSupport {

    public ReT_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1039;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT58() throws Exception {
        checkSignature("reT58.xsd");
    }

    /**
     * Legacy test case: reT58.v
     */
    @Test
    @Tag("positive")
    public void reT58_document() throws Exception {
        validDocument("reT58.xsd", "reT58.xml", "ret58-reT58.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT58_validationCheck() throws Exception {
        validationCheck("reT58.xsd", "reT58.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1368;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT59() throws Exception {
        checkSignature("reT59.xsd");
    }

    /**
     * Legacy test case: reT59.v
     */
    @Test
    @Tag("positive")
    public void reT59_document() throws Exception {
        validDocument("reT59.xsd", "reT59.xml", "ret59-reT59.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT59_validationCheck() throws Exception {
        validationCheck("reT59.xsd", "reT59.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x17DF;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT60() throws Exception {
        checkSignature("reT60.xsd");
    }

    /**
     * Legacy test case: reT60.v
     */
    @Test
    @Tag("positive")
    public void reT60_document() throws Exception {
        validDocument("reT60.xsd", "reT60.xml", "ret60-reT60.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT60_validationCheck() throws Exception {
        validationCheck("reT60.xsd", "reT60.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1809;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT61() throws Exception {
        checkSignature("reT61.xsd");
    }

    /**
     * Legacy test case: reT61.v
     */
    @Test
    @Tag("positive")
    public void reT61_document() throws Exception {
        validDocument("reT61.xsd", "reT61.xml", "ret61-reT61.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT61_validationCheck() throws Exception {
        validationCheck("reT61.xsd", "reT61.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#xFF09;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT62() throws Exception {
        checkSignature("reT62.xsd");
    }

    /**
     * Legacy test case: reT62.v
     */
    @Test
    @Tag("positive")
    public void reT62_document() throws Exception {
        validDocument("reT62.xsd", "reT62.xml", "ret62-reT62.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT62_validationCheck() throws Exception {
        validationCheck("reT62.xsd", "reT62.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1D7CD;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT63() throws Exception {
        checkSignature("reT63.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x003A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT64() throws Exception {
        checkSignature("reT64.xsd");
    }

    /**
     * Legacy test case: reT64.v
     */
    @Test
    @Tag("positive")
    public void reT64_document() throws Exception {
        validDocument("reT64.xsd", "reT64.xml", "ret64-reT64.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT64_validationCheck() throws Exception {
        validationCheck("reT64.xsd", "reT64.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x066A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT65() throws Exception {
        checkSignature("reT65.xsd");
    }

    /**
     * Legacy test case: reT65.v
     */
    @Test
    @Tag("positive")
    public void reT65_document() throws Exception {
        validDocument("reT65.xsd", "reT65.xml", "ret65-reT65.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT65_validationCheck() throws Exception {
        validationCheck("reT65.xsd", "reT65.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x06FA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT66() throws Exception {
        checkSignature("reT66.xsd");
    }

    /**
     * Legacy test case: reT66.v
     */
    @Test
    @Tag("positive")
    public void reT66_document() throws Exception {
        validDocument("reT66.xsd", "reT66.xml", "ret66-reT66.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT66_validationCheck() throws Exception {
        validationCheck("reT66.xsd", "reT66.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0970;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT67() throws Exception {
        checkSignature("reT67.xsd");
    }

    /**
     * Legacy test case: reT67.v
     */
    @Test
    @Tag("positive")
    public void reT67_document() throws Exception {
        validDocument("reT67.xsd", "reT67.xml", "ret67-reT67.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT67_validationCheck() throws Exception {
        validationCheck("reT67.xsd", "reT67.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x09F0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT68() throws Exception {
        checkSignature("reT68.xsd");
    }

    /**
     * Legacy test case: reT68.v
     */
    @Test
    @Tag("positive")
    public void reT68_document() throws Exception {
        validDocument("reT68.xsd", "reT68.xml", "ret68-reT68.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT68_validationCheck() throws Exception {
        validationCheck("reT68.xsd", "reT68.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0A79;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT69() throws Exception {
        checkSignature("reT69.xsd");
    }

    /**
     * Legacy test case: reT69.v
     */
    @Test
    @Tag("positive")
    public void reT69_document() throws Exception {
        validDocument("reT69.xsd", "reT69.xml", "ret69-reT69.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT69_validationCheck() throws Exception {
        validationCheck("reT69.xsd", "reT69.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0AE6;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT7() throws Exception {
        checkSignature("reT7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0AF0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT70() throws Exception {
        checkSignature("reT70.xsd");
    }

    /**
     * Legacy test case: reT70.v
     */
    @Test
    @Tag("positive")
    public void reT70_document() throws Exception {
        validDocument("reT70.xsd", "reT70.xml", "ret70-reT70.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT70_validationCheck() throws Exception {
        validationCheck("reT70.xsd", "reT70.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0B70;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT71() throws Exception {
        checkSignature("reT71.xsd");
    }

    /**
     * Legacy test case: reT71.v
     */
    @Test
    @Tag("positive")
    public void reT71_document() throws Exception {
        validDocument("reT71.xsd", "reT71.xml", "ret71-reT71.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT71_validationCheck() throws Exception {
        validationCheck("reT71.xsd", "reT71.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0BF0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT72() throws Exception {
        checkSignature("reT72.xsd");
    }

    /**
     * Legacy test case: reT72.v
     */
    @Test
    @Tag("positive")
    public void reT72_document() throws Exception {
        validDocument("reT72.xsd", "reT72.xml", "ret72-reT72.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT72_validationCheck() throws Exception {
        validationCheck("reT72.xsd", "reT72.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0C70;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT73() throws Exception {
        checkSignature("reT73.xsd");
    }

    /**
     * Legacy test case: reT73.v
     */
    @Test
    @Tag("positive")
    public void reT73_document() throws Exception {
        validDocument("reT73.xsd", "reT73.xml", "ret73-reT73.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT73_validationCheck() throws Exception {
        validationCheck("reT73.xsd", "reT73.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0CF0;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT74() throws Exception {
        checkSignature("reT74.xsd");
    }

    /**
     * Legacy test case: reT74.v
     */
    @Test
    @Tag("positive")
    public void reT74_document() throws Exception {
        validDocument("reT74.xsd", "reT74.xml", "ret74-reT74.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT74_validationCheck() throws Exception {
        validationCheck("reT74.xsd", "reT74.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0D70;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT75() throws Exception {
        checkSignature("reT75.xsd");
    }

    /**
     * Legacy test case: reT75.v
     */
    @Test
    @Tag("positive")
    public void reT75_document() throws Exception {
        validDocument("reT75.xsd", "reT75.xml", "ret75-reT75.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT75_validationCheck() throws Exception {
        validationCheck("reT75.xsd", "reT75.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0E5A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT76() throws Exception {
        checkSignature("reT76.xsd");
    }

    /**
     * Legacy test case: reT76.v
     */
    @Test
    @Tag("positive")
    public void reT76_document() throws Exception {
        validDocument("reT76.xsd", "reT76.xml", "ret76-reT76.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT76_validationCheck() throws Exception {
        validationCheck("reT76.xsd", "reT76.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0EDA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT77() throws Exception {
        checkSignature("reT77.xsd");
    }

    /**
     * Legacy test case: reT77.v
     */
    @Test
    @Tag("positive")
    public void reT77_document() throws Exception {
        validDocument("reT77.xsd", "reT77.xml", "ret77-reT77.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT77_validationCheck() throws Exception {
        validationCheck("reT77.xsd", "reT77.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0F2A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT78() throws Exception {
        checkSignature("reT78.xsd");
    }

    /**
     * Legacy test case: reT78.v
     */
    @Test
    @Tag("positive")
    public void reT78_document() throws Exception {
        validDocument("reT78.xsd", "reT78.xml", "ret78-reT78.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT78_validationCheck() throws Exception {
        validationCheck("reT78.xsd", "reT78.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x104A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT79() throws Exception {
        checkSignature("reT79.xsd");
    }

    /**
     * Legacy test case: reT79.v
     */
    @Test
    @Tag("positive")
    public void reT79_document() throws Exception {
        validDocument("reT79.xsd", "reT79.xml", "ret79-reT79.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT79_validationCheck() throws Exception {
        validationCheck("reT79.xsd", "reT79.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1372;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT80() throws Exception {
        checkSignature("reT80.xsd");
    }

    /**
     * Legacy test case: reT80.v
     */
    @Test
    @Tag("positive")
    public void reT80_document() throws Exception {
        validDocument("reT80.xsd", "reT80.xml", "ret80-reT80.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT80_validationCheck() throws Exception {
        validationCheck("reT80.xsd", "reT80.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x17EA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT81() throws Exception {
        checkSignature("reT81.xsd");
    }

    /**
     * Legacy test case: reT81.v
     */
    @Test
    @Tag("positive")
    public void reT81_document() throws Exception {
        validDocument("reT81.xsd", "reT81.xml", "ret81-reT81.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT81_validationCheck() throws Exception {
        validationCheck("reT81.xsd", "reT81.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x181A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT82() throws Exception {
        checkSignature("reT82.xsd");
    }

    /**
     * Legacy test case: reT82.v
     */
    @Test
    @Tag("positive")
    public void reT82_document() throws Exception {
        validDocument("reT82.xsd", "reT82.xml", "ret82-reT82.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT82_validationCheck() throws Exception {
        validationCheck("reT82.xsd", "reT82.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#xFF1A;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT83() throws Exception {
        checkSignature("reT83.xsd");
    }

    /**
     * Legacy test case: reT83.v
     */
    @Test
    @Tag("positive")
    public void reT83_document() throws Exception {
        validDocument("reT83.xsd", "reT83.xml", "ret83-reT83.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reT83_validationCheck() throws Exception {
        validationCheck("reT83.xsd", "reT83.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x1D800;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT84() throws Exception {
        checkSignature("reT84.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\D', value='#x0BE7;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reT9() throws Exception {
        checkSignature("reT9.xsd");
    }
}
