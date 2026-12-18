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
public class RegexOther_4Test extends MultiSchemaTestSupport {

    public RegexOther_4Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : base='time', pattern='\c+', value='abc', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDF3() throws Exception {
        checkSignature("reDF3.xsd");
    }

    /**
     * TEST :branch : base='time', pattern='\p{Nd}+:\d\d:\d\d(\-\d\d:\d\d)?', value='12345:12:12-12:12', type='invalid',
     * RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDF5() throws Exception {
        checkSignature("reDF5.xsd");
    }

    /**
     * TEST :branch : base='date', pattern='\p{Nd}{4}-\p{Nd}{2}-\p{Nd}{2}', value='1999-12-12', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG1() throws Exception {
        checkSignature("reDG1.xsd");
    }

    /**
     * Legacy test case: reDG1.v
     */
    @Test
    @Tag("positive")
    public void reDG1_document() throws Exception {
        validDocument("reDG1.xsd", "reDG1.xml", "redg1-reDG1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDG1_validationCheck() throws Exception {
        validationCheck("reDG1.xsd", "reDG1.xml");
    }

    /**
     * TEST :branch : base='gYearMonth', pattern='\p{Nd}{4}-\[{Nd}{2}', value='12000-11', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    public void reDG2() {
        assertCompiles("reDG2.xsd");
    }

    /**
     * TEST :branch : base='gYear', pattern='\p{Nd}{4}', value='1999', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG3() throws Exception {
        checkSignature("reDG3.xsd");
    }

    /**
     * Legacy test case: reDG3.v
     */
    @Test
    @Tag("positive")
    public void reDG3_document() throws Exception {
        validDocument("reDG3.xsd", "reDG3.xml", "redg3-reDG3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDG3_validationCheck() throws Exception {
        validationCheck("reDG3.xsd", "reDG3.xml");
    }

    /**
     * TEST :branch : base='gYear', pattern='\p{Nd}{2}', value='1999', type='invalid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG4() throws Exception {
        checkSignature("reDG4.xsd");
    }

    /**
     * TEST :branch : base='gMonthDay', pattern='0[123]\-(12|14)', value='03-14', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG5() throws Exception {
        checkSignature("reDG5.xsd");
    }

    /**
     * Legacy test case: reDG5.v
     */
    @Test
    @Tag("positive")
    public void reDG5_document() throws Exception {
        validDocument("reDG5.xsd", "reDG5.xml", "redg5-reDG5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDG5_validationCheck() throws Exception {
        validationCheck("reDG5.xsd", "reDG5.xml");
    }

    /**
     * TEST :branch : base='gDay', pattern='([123]0)|([12]?[1-9])|(31)', value='30', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG6() throws Exception {
        checkSignature("reDG6.xsd");
    }

    /**
     * Legacy test case: reDG6.v
     */
    @Test
    @Tag("positive")
    public void reDG6_document() throws Exception {
        validDocument("reDG6.xsd", "reDG6.xml", "redg6-reDG6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDG6_validationCheck() throws Exception {
        validationCheck("reDG6.xsd", "reDG6.xml");
    }

    /**
     * TEST :branch : base='gMonth', pattern='[123456789]|(10|11|12)', value='9', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDG7() throws Exception {
        checkSignature("reDG7.xsd");
    }

    /**
     * Legacy test case: reDG7.v
     */
    @Test
    @Tag("positive")
    public void reDG7_document() throws Exception {
        validDocument("reDG7.xsd", "reDG7.xml", "redg7-reDG7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDG7_validationCheck() throws Exception {
        validationCheck("reDG7.xsd", "reDG7.xml");
    }

    /**
     * TEST :branch : base='ENTITIES (prohibited)', pattern='\c[\c\d\s]*', value='a b c', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH10() throws Exception {
        checkSignature("reDH10.xsd");
    }

    /**
     * TEST :branch : base='NMTOKEN', pattern='\c[\c\d]*', value='name1', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH11() throws Exception {
        checkSignature("reDH11.xsd");
    }

    /**
     * Legacy test case: reDH11.v
     */
    @Test
    @Tag("positive")
    public void reDH11_document() throws Exception {
        validDocument("reDH11.xsd", "reDH11.xml", "redh11-reDH11.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH11_validationCheck() throws Exception {
        validationCheck("reDH11.xsd", "reDH11.xml");
    }

    /**
     * TEST :branch : base='NMTOKENS (prohibited)', pattern='\c[\c\d\s]*', value='n1 n2 n3', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH12() throws Exception {
        checkSignature("reDH12.xsd");
    }

    /**
     * TEST :branch : base='token', pattern='\c+', value='a', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH2() throws Exception {
        checkSignature("reDH2.xsd");
    }

    /**
     * Legacy test case: reDH2.v
     */
    @Test
    @Tag("positive")
    public void reDH2_document() throws Exception {
        validDocument("reDH2.xsd", "reDH2.xml", "redh2-reDH2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH2_validationCheck() throws Exception {
        validationCheck("reDH2.xsd", "reDH2.xml");
    }

    /**
     * TEST :branch : base='language', pattern='\c{2,4}', value='ch-a', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH3() throws Exception {
        checkSignature("reDH3.xsd");
    }

    /**
     * Legacy test case: reDH3.v
     */
    @Test
    @Tag("positive")
    public void reDH3_document() throws Exception {
        validDocument("reDH3.xsd", "reDH3.xml", "redh3-reDH3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH3_validationCheck() throws Exception {
        validationCheck("reDH3.xsd", "reDH3.xml");
    }

    /**
     * TEST :branch : base='Name', pattern='\c+', value='abcdef', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH4() throws Exception {
        checkSignature("reDH4.xsd");
    }

    /**
     * Legacy test case: reDH4.v
     */
    @Test
    @Tag("positive")
    public void reDH4_document() throws Exception {
        validDocument("reDH4.xsd", "reDH4.xml", "redh4-reDH4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH4_validationCheck() throws Exception {
        validationCheck("reDH4.xsd", "reDH4.xml");
    }

    /**
     * TEST :branch : base='NCName', pattern='[\i-[:]][\c-[:]]*', value='a:b', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH5() throws Exception {
        checkSignature("reDH5.xsd");
    }

    /**
     * Legacy test case: reDH5.v
     */
    @Test
    @Tag("positive")
    public void reDH5_document() throws Exception {
        validDocument("reDH5.xsd", "reDH5.xml", "redh5-reDH5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH5_validationCheck() throws Exception {
        validationCheck("reDH5.xsd", "reDH5.xml");
    }

    /**
     * TEST :branch : base='ID', pattern='\c[\c\d]*', value='a1b', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH6() throws Exception {
        checkSignature("reDH6.xsd");
    }

    /**
     * Legacy test case: reDH6.v
     */
    @Test
    @Tag("positive")
    public void reDH6_document() throws Exception {
        validDocument("reDH6.xsd", "reDH6.xml", "redh6-reDH6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH6_validationCheck() throws Exception {
        validationCheck("reDH6.xsd", "reDH6.xml");
    }

    /**
     * TEST :branch : base='IDREF', pattern='\c[\c\d]*', value='ab', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH7() throws Exception {
        checkSignature("reDH7.xsd");
    }

    /**
     * Legacy test case: reDH7.v
     */
    @Test
    @Tag("positive")
    public void reDH7_document() throws Exception {
        validDocument("reDH7.xsd", "reDH7.xml", "redh7-reDH7.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reDH7_validationCheck() throws Exception {
        validationCheck("reDH7.xsd", "reDH7.xml");
    }

    /**
     * TEST :branch : base='IDREF', pattern='\c[\c\d]*', value='ab', type='valid', RULE=''
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reDH7a() throws Exception {
        checkSignature("reDH7a.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='|', value='', type='error', RULE='10'. This is valid because branch allow
     * zero or more pieces. A single '|' will be same ase EMPTY, it will not allow anything.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reE10() throws Exception {
        checkSignature("reE10.xsd");
    }

    /**
     * Legacy test case: reE10.v
     */
    @Test
    @Tag("positive")
    public void reE10_document() throws Exception {
        validDocument("reE10.xsd", "reE10.xml", "ree10-reE10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reE10_validationCheck() throws Exception {
        validationCheck("reE10.xsd", "reE10.xml");
    }

    /**
     * TEST :branch : base='string', pattern='[', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE11() {
        assertCompilationFails("reE11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\.\\\?\*\+\{\}\[\]\(\)\|', value='.\?*+{}[]()|', type='valid', RULE='10'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reE13() throws Exception {
        checkSignature("reE13.xsd");
    }

    /**
     * Legacy test case: reE13.v
     */
    @Test
    @Tag("positive")
    public void reE13_document() throws Exception {
        validDocument("reE13.xsd", "reE13.xml", "ree13-reE13.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reE13_validationCheck() throws Exception {
        validationCheck("reE13.xsd", "reE13.xml");
    }

    /**
     * TEST :branch : base='string', pattern='(([\.\\\?\*\+\{\}\[\]\(\)\|]?)*)+',
     * value='.\?*+{}[]()|.\?*+{}[]()|.\?*+{}[]()|', type='valid', RULE='10'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reE14() throws Exception {
        checkSignature("reE14.xsd");
    }

    /**
     * Legacy test case: reE14.v
     */
    @Test
    @Tag("positive")
    public void reE14_document() throws Exception {
        validDocument("reE14.xsd", "reE14.xml", "ree14-reE14.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reE14_validationCheck() throws Exception {
        validationCheck("reE14.xsd", "reE14.xml");
    }

    /**
     * TEST :branch : base='string', pattern='\', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE2() {
        assertCompilationFails("reE2.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='?', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE3() {
        assertCompilationFails("reE3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='*', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE4() {
        assertCompilationFails("reE4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='+', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE5() {
        assertCompilationFails("reE5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='(', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE8() {
        assertCompilationFails("reE8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern=')', value='', type='error', RULE='10'
     */
    @Test
    @Tag("negative")
    public void reE9() {
        assertCompilationFails("reE9.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='.', value='a', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reO1() throws Exception {
        checkSignature("reO1.xsd");
    }

    /**
     * Legacy test case: reO1.v
     */
    @Test
    @Tag("positive")
    public void reO1_document() throws Exception {
        validDocument("reO1.xsd", "reO1.xml", "reo1-reO1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reO1_validationCheck() throws Exception {
        validationCheck("reO1.xsd", "reO1.xml");
    }

    /**
     * TEST :branch : base='string', pattern='.', value='#x20;', type='valid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reO2() throws Exception {
        checkSignature("reO2.xsd");
    }

    /**
     * Legacy test case: reO2.v
     */
    @Test
    @Tag("positive")
    public void reO2_document() throws Exception {
        validDocument("reO2.xsd", "reO2.xml", "reo2-reO2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reO2_validationCheck() throws Exception {
        validationCheck("reO2.xsd", "reO2.xml");
    }

    /**
     * TEST :branch : base='string', pattern='.', value='aa', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reO3() throws Exception {
        checkSignature("reO3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='.', value='', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reO4() throws Exception {
        checkSignature("reO4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x201C;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU10() throws Exception {
        checkSignature("reU10.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x00BB;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU11() throws Exception {
        checkSignature("reU11.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x0F04;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU12() throws Exception {
        checkSignature("reU12.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x0020;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU13() throws Exception {
        checkSignature("reU13.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x2028;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU14() throws Exception {
        checkSignature("reU14.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x2029;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU15() throws Exception {
        checkSignature("reU15.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#xF8FF;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU3() throws Exception {
        checkSignature("reU3.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x070F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU4() throws Exception {
        checkSignature("reU4.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x007F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU5() throws Exception {
        checkSignature("reU5.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x023F;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU6() throws Exception {
        checkSignature("reU6.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x2010;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU7() throws Exception {
        checkSignature("reU7.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#xFE37;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU8() throws Exception {
        checkSignature("reU8.xsd");
    }

    /**
     * TEST :branch : base='string', pattern='\w', value='#x007D;', type='invalid', RULE='37'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reU9() throws Exception {
        checkSignature("reU9.xsd");
    }

    /**
     * TEST :branch : XSD: an email regex pattern takes more than one minute to validate
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ001() throws Exception {
        checkSignature("reZ001.xsd");
    }

    /**
     * Legacy test case: reZ001.v
     */
    @Test
    @Tag("positive")
    public void reZ001_document() throws Exception {
        validDocument("reZ001.xsd", "reZ001.xml", "rez001-reZ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reZ001_validationCheck() throws Exception {
        validationCheck("reZ001.xsd", "reZ001.xml");
    }

    /**
     * TEST :branch : 381386 : character class escape whack w in pattern facet matches Low Line
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ002() throws Exception {
        checkSignature("reZ002.xsd");
    }

    /**
     * TEST :branch : Valid characeter mappings from character sequence \w
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ003v() throws Exception {
        checkSignature("reZ003.xsd");
    }

    /**
     * Legacy test case: reZ003v.v
     */
    @Test
    @Tag("positive")
    public void reZ003v_document() throws Exception {
        validDocument("reZ003.xsd", "reZ003v.xml", "rez003v-reZ003v.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reZ003v_validationCheck() throws Exception {
        validationCheck("reZ003.xsd", "reZ003v.xml");
    }

    /**
     * TEST :branch : Invalid characeter mappings from character sequence \d
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ004i() throws Exception {
        checkSignature("schema_d.xsd");
    }

    /**
     * TEST :branch : Valid characeter mappings from character sequence \d
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ004v() throws Exception {
        checkSignature("schema_d.xsd");
    }

    /**
     * Legacy test case: reZ004v.v
     */
    @Test
    @Tag("positive")
    public void reZ004v_document() throws Exception {
        validDocument("schema_d.xsd", "valid.d.xml", "rez004v-valid.d.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reZ004v_validationCheck() throws Exception {
        validationCheck("schema_d.xsd", "valid.d.xml");
    }

    /**
     * TEST :branch : Invalid characeter mappings from character sequence \i
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ005i() throws Exception {
        checkSignature("schema_i.xsd");
    }

    /**
     * TEST :branch : Valid characeter mappings from character sequence \i
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ005v() throws Exception {
        checkSignature("schema_i.xsd");
    }

    /**
     * Legacy test case: reZ005v.v
     */
    @Test
    @Tag("positive")
    public void reZ005v_document() throws Exception {
        validDocument("schema_i.xsd", "valid.i.xml", "rez005v-valid.i.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reZ005v_validationCheck() throws Exception {
        validationCheck("schema_i.xsd", "valid.i.xml");
    }

    /**
     * TEST :branch : Invalid characeter mappings from character sequence \c
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ006i() throws Exception {
        checkSignature("schema_c.xsd");
    }

    /**
     * TEST :branch : Valid characeter mappings from character sequence \c
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void reZ006v() throws Exception {
        checkSignature("schema_c.xsd");
    }

    /**
     * Legacy test case: reZ006v.v
     */
    @Test
    @Tag("positive")
    public void reZ006v_document() throws Exception {
        validDocument("schema_c.xsd", "valid.c.xml", "rez006v-valid.c.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void reZ006v_validationCheck() throws Exception {
        validationCheck("schema_c.xsd", "valid.c.xml");
    }
}
