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

package ee.jakarta.tck.xml.bind.xmlschema.msData.simpleType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/simpleType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class SimpleTypeOtherTest extends MultiSchemaTestSupport {

    public SimpleTypeOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.simpletype");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute id = 'foo123' , another
     * object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void stA002() {
        assertCompilationFails("stA002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void stA004() {
        assertCompilationFails("stA004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void stA005() {
        assertCompilationFails("stA005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is simpleType restriction
     */
    @Test
    @Tag("negative")
    public void stA008() {
        assertCompilationFails("stA008.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is list
     */
    @Test
    @Tag("negative")
    public void stA009() {
        assertCompilationFails("stA009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is union
     */
    @Test
    @Tag("negative")
    public void stA010() {
        assertCompilationFails("stA010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is attribute
     */
    @Test
    @Tag("negative")
    public void stA011() {
        assertCompilationFails("stA011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is element
     */
    @Test
    @Tag("negative")
    public void stA012() {
        assertCompilationFails("stA012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'fooType' ,
     * simpleType not global, parent is simpleContent restriction
     */
    @Test
    @Tag("negative")
    public void stA013() {
        assertCompilationFails("stA013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = 'a:b'
     */
    @Test
    @Tag("negative")
    public void stA014() {
        assertCompilationFails("stA014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = ''
     */
    @Test
    @Tag("negative")
    public void stA015() {
        assertCompilationFails("stA015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Declaration with optional attribute name = '1foo'
     */
    @Test
    @Tag("negative")
    public void stA017() {
        assertCompilationFails("stA017.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content of single annotation
     */
    @Test
    @Tag("negative")
    public void stB001() {
        assertCompilationFails("stB001.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two annotations
     */
    @Test
    @Tag("negative")
    public void stB002() {
        assertCompilationFails("stB002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two restrctions
     */
    @Test
    @Tag("negative")
    public void stB004() {
        assertCompilationFails("stB004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with restriction then annotation
     */
    @Test
    @Tag("negative")
    public void stB005() {
        assertCompilationFails("stB005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with annotation then restriction
     */
    @Test
    @Tag("positive")
    public void stB006() {
        assertCompiles("stB006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with restriction then attribute
     */
    @Test
    @Tag("negative")
    public void stB007() {
        assertCompilationFails("stB007.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two lists
     */
    @Test
    @Tag("negative")
    public void stB009() {
        assertCompilationFails("stB009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with list then annotation
     */
    @Test
    @Tag("negative")
    public void stB010() {
        assertCompilationFails("stB010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with annotation then list
     */
    @Test
    @Tag("positive")
    public void stB011() {
        assertCompiles("stB011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two unions
     */
    @Test
    @Tag("negative")
    public void stB013() {
        assertCompilationFails("stB013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with union then annotation
     */
    @Test
    @Tag("negative")
    public void stB014() {
        assertCompilationFails("stB014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with annotation then union
     */
    @Test
    @Tag("positive")
    public void stB015() {
        assertCompiles("stB015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two annotations then restriction
     */
    @Test
    @Tag("negative")
    public void stB016() {
        assertCompilationFails("stB016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two annotations then list
     */
    @Test
    @Tag("negative")
    public void stB017() {
        assertCompilationFails("stB017.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with two annotations then union
     */
    @Test
    @Tag("negative")
    public void stB018() {
        assertCompilationFails("stB018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with list then restriction
     */
    @Test
    @Tag("negative")
    public void stB019() {
        assertCompilationFails("stB019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with list then union
     */
    @Test
    @Tag("negative")
    public void stB020() {
        assertCompilationFails("stB020.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with restriction then list
     */
    @Test
    @Tag("negative")
    public void stB021() {
        assertCompilationFails("stB021.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with restriction then union
     */
    @Test
    @Tag("negative")
    public void stB022() {
        assertCompilationFails("stB022.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with union then list
     */
    @Test
    @Tag("negative")
    public void stB023() {
        assertCompilationFails("stB023.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : content with union then restriction
     */
    @Test
    @Tag("negative")
    public void stB024() {
        assertCompilationFails("stB024.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute base = 'xsd:something'
     */
    @Test
    @Tag("negative")
    public void stC002() {
        assertCompilationFails("stC002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute base = 'xsd:anyType'
     */
    @Test
    @Tag("negative")
    public void stC003() {
        assertCompilationFails("stC003.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute base = 'foo:string' foo is
     * not defined
     */
    @Test
    @Tag("negative")
    public void stC004() {
        assertCompilationFails("stC004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute id = 'foo123' , another
     * object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void stC006() {
        assertCompilationFails("stC006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void stC008() {
        assertCompilationFails("stC008.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void stC009() {
        assertCompilationFails("stC009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. content of two simpleTypes
     */
    @Test
    @Tag("negative")
    public void stC011() {
        assertCompilationFails("stC011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base is valid for restriction facet and content of
     * duration
     */
    @Test
    @Tag("negative")
    public void stC012() {
        assertCompilationFails("stC012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base is valid for restriction facet and content of
     * encoding
     */
    @Test
    @Tag("negative")
    public void stC013() {
        assertCompilationFails("stC013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base is valid for restriction facet and content of
     * enumeration
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stC014() throws Exception {
        checkSignature("stC014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base is valid for restriction facet and content of
     * period
     */
    @Test
    @Tag("negative")
    public void stC023() {
        assertCompilationFails("stC023.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base is valid for restriction facet and content of
     * attribute
     */
    @Test
    @Tag("negative")
    public void stC027() {
        assertCompilationFails("stC027.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. content of attributeGroup
     */
    @Test
    @Tag("negative")
    public void stC028() {
        assertCompilationFails("stC028.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. content of anyAttribute
     */
    @Test
    @Tag("negative")
    public void stC029() {
        assertCompilationFails("stC029.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base = 'xsd:string and content of annotation and
     * length=5
     */
    @Test
    @Tag("positive")
    public void stC030() {
        assertCompiles("stC030.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. base = 'xsd:string' and content of simpleType
     */
    @Test
    @Tag("negative")
    public void stC031() {
        assertCompilationFails("stC031.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Restriction. content of simpleType and length=5
     */
    @Test
    @Tag("negative")
    public void stC032() {
        assertCompilationFails("stC032.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : error for duration value that is not conformed to the duration
     * format.
     */
    @Test
    @Tag("positive")
    public void stC034() {
        assertCompiles("stC034.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : fraction of second for the duration datatype
     */
    @Test
    @Tag("positive")
    public void stC035() {
        assertCompiles("stC035.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute id = 'foo123' , another object with
     * an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void stD002() {
        assertCompilationFails("stD002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void stD004() {
        assertCompilationFails("stD004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void stD005() {
        assertCompilationFails("stD005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute itemType = 'foo:myInteger' foo is
     * not defined
     */
    @Test
    @Tag("negative")
    public void stD009() {
        assertCompilationFails("stD009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute itemType = ''
     */
    @Test
    @Tag("negative")
    public void stD010() {
        assertCompilationFails("stD010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List content of single annotation
     */
    @Test
    @Tag("positive")
    public void stD013() {
        assertCompiles("stD013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List content of single annotation then simpleType
     */
    @Test
    @Tag("positive")
    public void stD014() {
        assertCompiles("stD014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List content of two simpleTypes
     */
    @Test
    @Tag("negative")
    public void stD015() {
        assertCompilationFails("stD015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List content of two annotations then simpleType
     */
    @Test
    @Tag("negative")
    public void stD016() {
        assertCompilationFails("stD016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List content of simpleType then annotation
     */
    @Test
    @Tag("negative")
    public void stD017() {
        assertCompilationFails("stD017.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute itemType = 'xsd:Integer' content of
     * simpleType
     */
    @Test
    @Tag("negative")
    public void stD018() {
        assertCompilationFails("stD018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : List with optional attribute itemType = 'myTest' myTest is a
     * complexType
     */
    @Test
    @Tag("negative")
    public void stD019() {
        assertCompilationFails("stD019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema defines a union of positiveInteger with minInclusive and
     * maxInclusive restrictions and NMTOKEN with enumeration instance document has valid values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH001() throws Exception {
        checkSignature("stH001.xsd");
    }

    /**
     * Legacy test case: stH001.v
     */
    @Test
    @Tag("positive")
    public void stH001_document() throws Exception {
        validDocument("stH001.xsd", "stH001.xml", "sth001-stH001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stH001_validationCheck() throws Exception {
        validationCheck("stH001.xsd", "stH001.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema defines a union of positiveInteger with minInclusive and
     * maxInclusive restrictions and NMTOKEN with enumeration instance document an invalid value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH002() throws Exception {
        checkSignature("stH002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema defines a union with memberTypes of a list of
     * states(restricted strings) and a list of zip codes(restricted positiveIntegers) instance document has valid values
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH003() throws Exception {
        checkSignature("stH003.xsd");
    }

    /**
     * Legacy test case: stH003.v
     */
    @Test
    @Tag("positive")
    public void stH003_document() throws Exception {
        validDocument("stH003.xsd", "stH003.xml", "sth003-stH003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stH003_validationCheck() throws Exception {
        validationCheck("stH003.xsd", "stH003.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : schema defines a union with memberTypes of a list of
     * states(restricted strings) and a list of zip codes(restricted positiveIntegers) instance document has zip code out
     * of range
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH004() throws Exception {
        checkSignature("stH004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union derived from list of zip codes with restriction facet
     * 'pattern' with a value of '[0-8]{5}' instance document has zip code='12345'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH005() throws Exception {
        checkSignature("stH005.xsd");
    }

    /**
     * Legacy test case: stH005.v
     */
    @Test
    @Tag("positive")
    public void stH005_document() throws Exception {
        validDocument("stH005.xsd", "stH005.xml", "sth005-stH005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stH005_validationCheck() throws Exception {
        validationCheck("stH005.xsd", "stH005.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union derived from list of zip codes with restriction facet
     * 'pattern' with a value of '[0-8]{5}' instance document has zip code = '98765'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH006() throws Exception {
        checkSignature("stH006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union derived from list of states with restriction facet
     * 'enumeration' with a value of 'CA' instance document has state = 'CA'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH007() throws Exception {
        checkSignature("stH007.xsd");
    }

    /**
     * Legacy test case: stH007.v
     */
    @Test
    @Tag("positive")
    public void stH007_document() throws Exception {
        validDocument("stH007.xsd", "stH007.xml", "sth007-stH007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void stH007_validationCheck() throws Exception {
        validationCheck("stH007.xsd", "stH007.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union derived from list of states with restriction facet
     * 'enumeration' with a value of 'CA' instance document has state = 'WA'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stH008() throws Exception {
        checkSignature("stH008.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : atomic. base type definition is complexType
     */
    @Test
    @Tag("negative")
    public void stI004() {
        assertCompilationFails("stI004.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : atomic. derived facet value is outside base facet acceptable
     * restriction.
     */
    @Test
    @Tag("negative")
    public void stI005() {
        assertCompilationFails("stI005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. item type definition refers to complexType
     */
    @Test
    @Tag("negative")
    public void stJ003() {
        assertCompilationFails("stJ003.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. whiteSpace facet
     */
    @Test
    @Tag("negative")
    public void stJ009() {
        assertCompilationFails("stJ009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. maxInclusive facet
     */
    @Test
    @Tag("negative")
    public void stJ010() {
        assertCompilationFails("stJ010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. maxExclusive facet
     */
    @Test
    @Tag("negative")
    public void stJ011() {
        assertCompilationFails("stJ011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. minExclusive facet
     */
    @Test
    @Tag("negative")
    public void stJ012() {
        assertCompilationFails("stJ012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. minInclusive facet
     */
    @Test
    @Tag("negative")
    public void stJ013() {
        assertCompilationFails("stJ013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. precision facet
     */
    @Test
    @Tag("negative")
    public void stJ014() {
        assertCompilationFails("stJ014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. scale facet
     */
    @Test
    @Tag("negative")
    public void stJ015() {
        assertCompilationFails("stJ015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. encoding facet
     */
    @Test
    @Tag("negative")
    public void stJ016() {
        assertCompilationFails("stJ016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. duration facet
     */
    @Test
    @Tag("negative")
    public void stJ017() {
        assertCompilationFails("stJ017.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. period facet
     */
    @Test
    @Tag("negative")
    public void stJ018() {
        assertCompilationFails("stJ018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : list. item type definition refers to listType
     */
    @Test
    @Tag("negative")
    public void stJ019() {
        assertCompilationFails("stJ019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. memberTypes definition refers to union type
     */
    @Test
    @Tag("negative")
    public void stK002() {
        assertCompilationFails("stK002.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. memberTypes definition refers to complexType
     */
    @Test
    @Tag("negative")
    public void stK003() {
        assertCompilationFails("stK003.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. length facet
     */
    @Test
    @Tag("negative")
    public void stK005() {
        assertCompilationFails("stK005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. minLength facet
     */
    @Test
    @Tag("negative")
    public void stK006() {
        assertCompilationFails("stK006.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. maxLength facet
     */
    @Test
    @Tag("negative")
    public void stK007() {
        assertCompilationFails("stK007.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. whiteSpace facet
     */
    @Test
    @Tag("negative")
    public void stK010() {
        assertCompilationFails("stK010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. maxInclusive facet
     */
    @Test
    @Tag("negative")
    public void stK011() {
        assertCompilationFails("stK011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. maxExclusive facet
     */
    @Test
    @Tag("negative")
    public void stK012() {
        assertCompilationFails("stK012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. minExclusive facet
     */
    @Test
    @Tag("negative")
    public void stK013() {
        assertCompilationFails("stK013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. minInclusive facet
     */
    @Test
    @Tag("negative")
    public void stK014() {
        assertCompilationFails("stK014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. precision facet
     */
    @Test
    @Tag("negative")
    public void stK015() {
        assertCompilationFails("stK015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. scale facet
     */
    @Test
    @Tag("negative")
    public void stK016() {
        assertCompilationFails("stK016.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. encoding facet
     */
    @Test
    @Tag("negative")
    public void stK017() {
        assertCompilationFails("stK017.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. duration facet
     */
    @Test
    @Tag("negative")
    public void stK018() {
        assertCompilationFails("stK018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : union. period facet
     */
    @Test
    @Tag("negative")
    public void stK019() {
        assertCompilationFails("stK019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (27)
     */
    @Test
    @Tag("positive")
    public void ste074v() {
        assertCompiles("ste074v.xsd");
    }

    /**
     * Legacy test case: ste074v.v
     */
    @Test
    @Tag("positive")
    public void ste074v_document() throws Exception {
        validDocument("ste074v.xsd", "ste074v.xml", "ste074v-ste074v.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ste074v_validationCheck() throws Exception {
        validationCheck("ste074v.xsd", "ste074v.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (44)
     */
    @Test
    @Tag("positive")
    public void ste098() {
        assertCompiles("ste098.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (45)
     */
    @Test
    @Tag("positive")
    public void ste099() {
        assertCompiles("ste099.xsd");
    }

    /**
     * Legacy test case: ste099.v
     */
    @Test
    @Tag("positive")
    public void ste099_document() throws Exception {
        validDocument("ste099.xsd", "ste099.xml", "ste099-ste099.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ste099_validationCheck() throws Exception {
        validationCheck("ste099.xsd", "ste099.xml");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Union with Fixed Value (46)
     */
    @Test
    @Tag("positive")
    public void ste100() {
        assertCompiles("ste100.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : test circular union
     */
    @Test
    @Tag("positive")
    public void ste110() {
        assertCompiles("stE110.xsd");
    }
}
