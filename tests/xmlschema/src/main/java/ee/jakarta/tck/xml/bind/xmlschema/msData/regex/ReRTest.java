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
public class ReRTest extends MultiSchemaTestSupport {

    public ReRTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='_', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR1() throws Exception {
        checkSignature("reR1.xsd");
    }

    /**
     * Legacy test case: reR1.v
     */
    @Test
    @Tag("positive")
    public void reR1_document() throws Exception {
        validDocument("reR1.xsd", "reR1.xml", "rer1-reR1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR1_validationCheck() throws Exception {
        validationCheck("reR1.xsd", "reR1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\?\d\s\c+', value='aa?3 c', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR10() throws Exception {
        checkSignature("reR10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\?\d\s\c+', value='a?2#xa;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR11() throws Exception {
        checkSignature("reR11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\c+\c*', value='a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR12() throws Exception {
        checkSignature("reR12.xsd");
    }

    /**
     * Legacy test case: reR12.v
     */
    @Test
    @Tag("positive")
    public void reR12_document() throws Exception {
        validDocument("reR12.xsd", "reR12.xml", "rer12-reR12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR12_validationCheck() throws Exception {
        validationCheck("reR12.xsd", "reR12.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\c+\c*', value='aa', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR13() throws Exception {
        checkSignature("reR13.xsd");
    }

    /**
     * Legacy test case: reR13.v
     */
    @Test
    @Tag("positive")
    public void reR13_document() throws Exception {
        validDocument("reR13.xsd", "reR13.xml", "rer13-reR13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR13_validationCheck() throws Exception {
        validationCheck("reR13.xsd", "reR13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\c+\c*', value='aaaaaaaaaaaaaaaaaaaaaaaaaa', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR14() throws Exception {
        checkSignature("reR14.xsd");
    }

    /**
     * Legacy test case: reR14.v
     */
    @Test
    @Tag("positive")
    public void reR14_document() throws Exception {
        validDocument("reR14.xsd", "reR14.xml", "rer14-reR14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR14_validationCheck() throws Exception {
        validationCheck("reR14.xsd", "reR14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\c+\c*', value='', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR15() throws Exception {
        checkSignature("reR15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='_', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR16() throws Exception {
        checkSignature("reR16.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value=':', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR17() throws Exception {
        checkSignature("reR17.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR18() throws Exception {
        checkSignature("reR18.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='#x20;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR19() throws Exception {
        checkSignature("reR19.xsd");
    }

    /**
     * Legacy test case: reR19.v
     */
    @Test
    @Tag("positive")
    public void reR19_document() throws Exception {
        validDocument("reR19.xsd", "reR19.xml", "rer19-reR19.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR19_validationCheck() throws Exception {
        validationCheck("reR19.xsd", "reR19.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value=':', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR2() throws Exception {
        checkSignature("reR2.xsd");
    }

    /**
     * Legacy test case: reR2.v
     */
    @Test
    @Tag("positive")
    public void reR2_document() throws Exception {
        validDocument("reR2.xsd", "reR2.xml", "rer2-reR2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR2_validationCheck() throws Exception {
        validationCheck("reR2.xsd", "reR2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='#xA;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR20() throws Exception {
        checkSignature("reR20.xsd");
    }

    /**
     * Legacy test case: reR20.v
     */
    @Test
    @Tag("positive")
    public void reR20_document() throws Exception {
        validDocument("reR20.xsd", "reR20.xml", "rer20-reR20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR20_validationCheck() throws Exception {
        validationCheck("reR20.xsd", "reR20.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='#xD;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR21() throws Exception {
        checkSignature("reR21.xsd");
    }

    /**
     * Legacy test case: reR21.v
     */
    @Test
    @Tag("positive")
    public void reR21_document() throws Exception {
        validDocument("reR21.xsd", "reR21.xml", "rer21-reR21.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR21_validationCheck() throws Exception {
        validationCheck("reR21.xsd", "reR21.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\C', value='#x9;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR22() throws Exception {
        checkSignature("reR22.xsd");
    }

    /**
     * Legacy test case: reR22.v
     */
    @Test
    @Tag("positive")
    public void reR22_document() throws Exception {
        validDocument("reR22.xsd", "reR22.xml", "rer22-reR22.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR22_validationCheck() throws Exception {
        validationCheck("reR22.xsd", "reR22.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='', type='', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR23() throws Exception {
        checkSignature("reR23.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='a1a2a3', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR24() throws Exception {
        checkSignature("reR24.xsd");
    }

    /**
     * Legacy test case: reR24.v
     */
    @Test
    @Tag("positive")
    public void reR24_document() throws Exception {
        validDocument("reR24.xsd", "reR24.xml", "rer24-reR24.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR24_validationCheck() throws Exception {
        validationCheck("reR24.xsd", "reR24.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='aa2a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR25() throws Exception {
        checkSignature("reR25.xsd");
    }

    /**
     * Legacy test case: reR25.v
     */
    @Test
    @Tag("positive")
    public void reR25_document() throws Exception {
        validDocument("reR25.xsd", "reR25.xml", "rer25-reR25.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR25_validationCheck() throws Exception {
        validationCheck("reR25.xsd", "reR25.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='a12b1c1', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR26() throws Exception {
        checkSignature("reR26.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='ab12345', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR27() throws Exception {
        checkSignature("reR27.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='1a2a2', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR28() throws Exception {
        checkSignature("reR28.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c\C?\c\C+\c\C*', value='a1b1c1a', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR29() throws Exception {
        checkSignature("reR29.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR3() throws Exception {
        checkSignature("reR3.xsd");
    }

    /**
     * Legacy test case: reR3.v
     */
    @Test
    @Tag("positive")
    public void reR3_document() throws Exception {
        validDocument("reR3.xsd", "reR3.xml", "rer3-reR3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR3_validationCheck() throws Exception {
        validationCheck("reR3.xsd", "reR3.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='#x20;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR4() throws Exception {
        checkSignature("reR4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='#xA;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR5() throws Exception {
        checkSignature("reR5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='#xD;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR6() throws Exception {
        checkSignature("reR6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c', value='#x9;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR7() throws Exception {
        checkSignature("reR7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\?\d\s\c+', value='c?1 abc', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR8() throws Exception {
        checkSignature("reR8.xsd");
    }

    /**
     * Legacy test case: reR8.v
     */
    @Test
    @Tag("positive")
    public void reR8_document() throws Exception {
        validDocument("reR8.xsd", "reR8.xml", "rer8-reR8.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR8_validationCheck() throws Exception {
        validationCheck("reR8.xsd", "reR8.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\c?\?\d\s\c+', value='?0#xd;zzz', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reR9() throws Exception {
        checkSignature("reR9.xsd");
    }

    /**
     * Legacy test case: reR9.v
     */
    @Test
    @Tag("positive")
    public void reR9_document() throws Exception {
        validDocument("reR9.xsd", "reR9.xml", "rer9-reR9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reR9_validationCheck() throws Exception {
        validationCheck("reR9.xsd", "reR9.xml");
    }
}
