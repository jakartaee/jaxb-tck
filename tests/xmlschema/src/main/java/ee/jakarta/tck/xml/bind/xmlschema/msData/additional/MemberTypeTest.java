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

package ee.jakarta.tck.xml.bind.xmlschema.msData.additional;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/additional/jaxb}.
 */
public class MemberTypeTest extends MultiSchemaTestSupport {

    public MemberTypeTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.additional");
    }

    /**
     * TEST :Adhoc XSD: : Element : membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType001() throws Exception {
        checkSignature("memberType001.xsd");
    }

    /**
     * Legacy test case: memberType001.v
     */
    @Test
    @Tag("positive")
    public void memberType001_document() throws Exception {
        validDocument("memberType001.xsd", "memberType001.xml", "membertype001-memberType001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType001_validationCheck() throws Exception {
        validationCheck("memberType001.xsd", "memberType001.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType002() throws Exception {
        checkSignature("memberType001.xsd");
    }

    /**
     * Legacy test case: memberType002.v
     */
    @Test
    @Tag("positive")
    public void memberType002_document() throws Exception {
        validDocument("memberType001.xsd", "memberType002.xml", "membertype002-memberType002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType002_validationCheck() throws Exception {
        validationCheck("memberType001.xsd", "memberType002.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attribute: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType003() throws Exception {
        checkSignature("memberType002.xsd");
    }

    /**
     * Legacy test case: memberType003.v
     */
    @Test
    @Tag("positive")
    public void memberType003_document() throws Exception {
        validDocument("memberType002.xsd", "memberType003.xml", "membertype003-memberType003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType003_validationCheck() throws Exception {
        validationCheck("memberType002.xsd", "memberType003.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element with default value: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType004() throws Exception {
        checkSignature("memberType003.xsd");
    }

    /**
     * Legacy test case: memberType004.v
     */
    @Test
    @Tag("positive")
    public void memberType004_document() throws Exception {
        validDocument("memberType003.xsd", "memberType004.xml", "membertype004-memberType004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType004_validationCheck() throws Exception {
        validationCheck("memberType003.xsd", "memberType004.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attribute with default value: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType005() throws Exception {
        checkSignature("memberType004.xsd");
    }

    /**
     * Legacy test case: memberType005.v
     */
    @Test
    @Tag("positive")
    public void memberType005_document() throws Exception {
        validDocument("memberType004.xsd", "memberType005.xml", "membertype005-memberType005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType005_validationCheck() throws Exception {
        validationCheck("memberType004.xsd", "memberType005.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element with xsi:type: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType006() throws Exception {
        checkSignature("memberType001.xsd");
    }

    /**
     * Legacy test case: memberType006.v
     */
    @Test
    @Tag("positive")
    public void memberType006_document() throws Exception {
        validDocument("memberType001.xsd", "memberType006.xml", "membertype006-memberType006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType006_validationCheck() throws Exception {
        validationCheck("memberType001.xsd", "memberType006.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element with xsi:type: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType007() throws Exception {
        checkSignature("memberType001.xsd");
    }

    /**
     * Legacy test case: memberType007.v
     */
    @Test
    @Tag("positive")
    public void memberType007_document() throws Exception {
        validDocument("memberType001.xsd", "memberType007.xml", "membertype007-memberType007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType007_validationCheck() throws Exception {
        validationCheck("memberType001.xsd", "memberType007.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element with default value and xsi:type: membertype of union(bool,int,string)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType008() throws Exception {
        checkSignature("memberType003.xsd");
    }

    /**
     * Legacy test case: memberType008.v
     */
    @Test
    @Tag("positive")
    public void memberType008_document() throws Exception {
        validDocument("memberType003.xsd", "memberType008.xml", "membertype008-memberType008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType008_validationCheck() throws Exception {
        validationCheck("memberType003.xsd", "memberType008.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element of union of user defined typees(mybool,myint,mystring)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType021() throws Exception {
        checkSignature("memberType021.xsd");
    }

    /**
     * Legacy test case: memberType021.v
     */
    @Test
    @Tag("positive")
    public void memberType021_document() throws Exception {
        validDocument("memberType021.xsd", "memberType021.xml", "membertype021-memberType021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType021_validationCheck() throws Exception {
        validationCheck("memberType021.xsd", "memberType021.xml");
    }

    /**
     * TEST :Adhoc XSD: : Element of union of user defined typees(mybool,myint,mystring) with default value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType022() throws Exception {
        checkSignature("memberType022.xsd");
    }

    /**
     * Legacy test case: memberType022.v
     */
    @Test
    @Tag("positive")
    public void memberType022_document() throws Exception {
        validDocument("memberType022.xsd", "memberType022.xml", "membertype022-memberType022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType022_validationCheck() throws Exception {
        validationCheck("memberType022.xsd", "memberType022.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attribute of union of user defined typees(mybool,myint,mystring)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType023() throws Exception {
        checkSignature("memberType023.xsd");
    }

    /**
     * Legacy test case: memberType023.v
     */
    @Test
    @Tag("positive")
    public void memberType023_document() throws Exception {
        validDocument("memberType023.xsd", "memberType023.xml", "membertype023-memberType023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType023_validationCheck() throws Exception {
        validationCheck("memberType023.xsd", "memberType023.xml");
    }

    /**
     * TEST :Adhoc XSD: : Attribute of union of user defined typees(mybool,myint,mystring) with default value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void memberType024() throws Exception {
        checkSignature("memberType024.xsd");
    }

    /**
     * Legacy test case: memberType024.v
     */
    @Test
    @Tag("positive")
    public void memberType024_document() throws Exception {
        validDocument("memberType024.xsd", "memberType024.xml", "membertype024-memberType024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void memberType024_validationCheck() throws Exception {
        validationCheck("memberType024.xsd", "memberType024.xml");
    }
}
