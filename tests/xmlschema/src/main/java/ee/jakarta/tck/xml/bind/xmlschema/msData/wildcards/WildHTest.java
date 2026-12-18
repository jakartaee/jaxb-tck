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

package ee.jakarta.tck.xml.bind.xmlschema.msData.wildcards;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/wildcards/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Wildcards">Wildcards</a>
 */
public class WildHTest extends MultiSchemaTestSupport {

    public WildHTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=strict and namespace=##targetNamespace) with schema
     * targetNamespace=http://www.w3.org/1999/xhtml and instance document has undeclared elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH001() throws Exception {
        checkSignature("wildH001.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=strict and namespace=##targetNamespace) with schema
     * targetNamespace=http://www.w3.org/1999/xhtml and instance document has elements from other namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH002() throws Exception {
        checkSignature("wildH002.xsd", "wildH002a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=lax and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH003() throws Exception {
        checkSignature("wildH003.xsd");
    }

    /**
     * Legacy test case: wildH003.v
     */
    @Test
    @Tag("positive")
    public void wildH003_document() throws Exception {
        validDocument("wildH003.xsd", "wildH003.xml", "wildh003-wildH003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH003_validationCheck() throws Exception {
        validationCheck("wildH003.xsd", "wildH003.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=lax and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has undeclared elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH004() throws Exception {
        checkSignature("wildH004.xsd");
    }

    /**
     * Legacy test case: wildH004.v
     */
    @Test
    @Tag("positive")
    public void wildH004_document() throws Exception {
        validDocument("wildH004.xsd", "wildH004.xml", "wildh004-wildH004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH004_validationCheck() throws Exception {
        validationCheck("wildH004.xsd", "wildH004.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=skip and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has undeclared elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH005() throws Exception {
        checkSignature("wildH005.xsd");
    }

    /**
     * Legacy test case: wildH005.v
     */
    @Test
    @Tag("positive")
    public void wildH005_document() throws Exception {
        validDocument("wildH005.xsd", "wildH005.xml", "wildh005-wildH005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH005_validationCheck() throws Exception {
        validationCheck("wildH005.xsd", "wildH005.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ processContents=skip and namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has elements from other namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH006() throws Exception {
        checkSignature("wildH006.xsd", "wildH006a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and declared element,
     * processContents=strict)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH007() throws Exception {
        checkSignature("wildH007.xsd");
    }

    /**
     * Legacy test case: wildH007.v
     */
    @Test
    @Tag("positive")
    public void wildH007_document() throws Exception {
        validDocument("wildH007.xsd", "wildH007.xml", "wildh007-wildH007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH007_validationCheck() throws Exception {
        validationCheck(List.of("wildH007.xsd"), "wildH007.xml", "wildH007.xsd", "wildH007a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and undeclared element,
     * processContents=strict)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH008() throws Exception {
        checkSignature("wildH008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and declared element,
     * processContents=lax)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH009() throws Exception {
        checkSignature("wildH009.xsd", "wildH009a.xsd");
    }

    /**
     * Legacy test case: wildH009.v
     */
    @Test
    @Tag("positive")
    public void wildH009_document() throws Exception {
        validDocument(List.of("wildH009.xsd", "wildH009a.xsd"), "wildH009.xml", "wildh009-wildH009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH009_validationCheck() throws Exception {
        validationCheck(List.of("wildH009.xsd", "wildH009a.xsd"), "wildH009.xml", "wildH009.xsd", "wildH009a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and undeclared element,
     * processContents=lax)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH010() throws Exception {
        checkSignature("wildH010.xsd");
    }

    /**
     * Legacy test case: wildH010.v
     */
    @Test
    @Tag("positive")
    public void wildH010_document() throws Exception {
        validDocument("wildH010.xsd", "wildH010.xml", "wildh010-wildH010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH010_validationCheck() throws Exception {
        validationCheck("wildH010.xsd", "wildH010.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and declared element,
     * processContents=skip)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH011() throws Exception {
        checkSignature("wildH011.xsd");
    }

    /**
     * Legacy test case: wildH011.v
     */
    @Test
    @Tag("positive")
    public void wildH011_document() throws Exception {
        validDocument("wildH011.xsd", "wildH011.xml", "wildh011-wildH011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH011_validationCheck() throws Exception {
        validationCheck(List.of("wildH011.xsd"), "wildH011.xml", "wildH011.xsd", "wildH011a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://www.w3.org/1999/xhtml and undeclared element,
     * processContents=skip)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildH012() throws Exception {
        checkSignature("wildH012.xsd");
    }

    /**
     * Legacy test case: wildH012.v
     */
    @Test
    @Tag("positive")
    public void wildH012_document() throws Exception {
        validDocument("wildH012.xsd", "wildH012.xml", "wildh012-wildH012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildH012_validationCheck() throws Exception {
        validationCheck("wildH012.xsd", "wildH012.xml");
    }
}
