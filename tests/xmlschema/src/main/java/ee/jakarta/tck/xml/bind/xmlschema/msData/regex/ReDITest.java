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
public class ReDITest extends MultiSchemaTestSupport {

    public ReDITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='decimal', pattern='\p{Nd}+', value='10000101', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI1() throws Exception {
        checkSignature("reDI1.xsd");
    }

    /**
     * Legacy test case: reDI1.v
     */
    @Test
    @Tag("positive")
    public void reDI1_document() throws Exception {
        validDocument("reDI1.xsd", "reDI1.xml", "redi1-reDI1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI1_validationCheck() throws Exception {
        validationCheck("reDI1.xsd", "reDI1.xml");
    }

    /**
     * TEST :branch : base='unsignedLong', pattern='\d+', value='123', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI10() throws Exception {
        checkSignature("reDI10.xsd");
    }

    /**
     * Legacy test case: reDI10.v
     */
    @Test
    @Tag("positive")
    public void reDI10_document() throws Exception {
        validDocument("reDI10.xsd", "reDI10.xml", "redi10-reDI10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI10_validationCheck() throws Exception {
        validationCheck("reDI10.xsd", "reDI10.xml");
    }

    /**
     * TEST :branch : base='unsignedInt', pattern='\d+', value='123', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI11() throws Exception {
        checkSignature("reDI11.xsd");
    }

    /**
     * Legacy test case: reDI11.v
     */
    @Test
    @Tag("positive")
    public void reDI11_document() throws Exception {
        validDocument("reDI11.xsd", "reDI11.xml", "redi11-reDI11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI11_validationCheck() throws Exception {
        validationCheck("reDI11.xsd", "reDI11.xml");
    }

    /**
     * TEST :branch : base='unsignedShort', pattern='\d+', value='123', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI12() throws Exception {
        checkSignature("reDI12.xsd");
    }

    /**
     * TEST :branch : base='unshgiedByte', pattern='\d+', value='123', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI13() throws Exception {
        checkSignature("reDI13.xsd");
    }

    /**
     * TEST :branch : base='positiveInteger', pattern='\d+', value='123', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI14() throws Exception {
        checkSignature("reDI14.xsd");
    }

    /**
     * Legacy test case: reDI14.v
     */
    @Test
    @Tag("positive")
    public void reDI14_document() throws Exception {
        validDocument("reDI14.xsd", "reDI14.xml", "redi14-reDI14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI14_validationCheck() throws Exception {
        validationCheck("reDI14.xsd", "reDI14.xml");
    }

    /**
     * TEST :branch : base='integer', pattern='\p{Nd}+', value='10000201', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI2() throws Exception {
        checkSignature("reDI2.xsd");
    }

    /**
     * Legacy test case: reDI2.v
     */
    @Test
    @Tag("positive")
    public void reDI2_document() throws Exception {
        validDocument("reDI2.xsd", "reDI2.xml", "redi2-reDI2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI2_validationCheck() throws Exception {
        validationCheck("reDI2.xsd", "reDI2.xml");
    }

    /**
     * TEST :branch : base='nonPositiveIntebger', pattern='\-\d\d', value='11', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI3() throws Exception {
        checkSignature("reDI3.xsd");
    }

    /**
     * TEST :branch : base='negativeInteger', pattern='\-?\d', value='+1', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI4() throws Exception {
        checkSignature("reDI4.xsd");
    }

    /**
     * TEST :branch : base='long', pattern='\d+', value='a', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI5() throws Exception {
        checkSignature("reDI5.xsd");
    }

    /**
     * TEST :branch : base='int', pattern='\d+', value='123', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI6() throws Exception {
        checkSignature("reDI6.xsd");
    }

    /**
     * Legacy test case: reDI6.v
     */
    @Test
    @Tag("positive")
    public void reDI6_document() throws Exception {
        validDocument("reDI6.xsd", "reDI6.xml", "redi6-reDI6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI6_validationCheck() throws Exception {
        validationCheck("reDI6.xsd", "reDI6.xml");
    }

    /**
     * TEST :branch : base='short', pattern='\-?[0-3]{3}', value='-300', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI7() throws Exception {
        checkSignature("reDI7.xsd");
    }

    /**
     * Legacy test case: reDI7.v
     */
    @Test
    @Tag("positive")
    public void reDI7_document() throws Exception {
        validDocument("reDI7.xsd", "reDI7.xml", "redi7-reDI7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI7_validationCheck() throws Exception {
        validationCheck("reDI7.xsd", "reDI7.xml");
    }

    /**
     * TEST :branch : base='byte', pattern='(\- | \+)?((1[0-2]?[0-7]?)|([1-9]?[0-9]?))|(\+?128)', value='128',
     * type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI8() throws Exception {
        checkSignature("reDI8.xsd");
    }

    /**
     * Legacy test case: reDI8.v
     */
    @Test
    @Tag("positive")
    public void reDI8_document() throws Exception {
        validDocument("reDI8.xsd", "reDI8.xml", "redi8-reDI8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI8_validationCheck() throws Exception {
        validationCheck("reDI8.xsd", "reDI8.xml");
    }

    /**
     * TEST :branch : base='nonNegativeInteger', pattern='\d+', value='1111', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDI9() throws Exception {
        checkSignature("reDI9.xsd");
    }

    /**
     * Legacy test case: reDI9.v
     */
    @Test
    @Tag("positive")
    public void reDI9_document() throws Exception {
        validDocument("reDI9.xsd", "reDI9.xml", "redi9-reDI9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDI9_validationCheck() throws Exception {
        validationCheck("reDI9.xsd", "reDI9.xml");
    }
}
