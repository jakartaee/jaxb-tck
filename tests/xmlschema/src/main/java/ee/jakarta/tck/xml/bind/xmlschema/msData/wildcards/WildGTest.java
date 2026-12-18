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
public class WildGTest extends MultiSchemaTestSupport {

    public WildGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##any) and instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG001() throws Exception {
        checkSignature("wildG001.xsd");
    }

    /**
     * Legacy test case: wildG001.v
     */
    @Test
    @Tag("positive")
    public void wildG001_document() throws Exception {
        validDocument("wildG001.xsd", "wildG001.xml", "wildg001-wildG001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG001_validationCheck() throws Exception {
        validationCheck("wildG001.xsd", "wildG001.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##any) and instance document has elements from other namespaces
     * besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG002() throws Exception {
        checkSignature("wildG002.xsd");
    }

    /**
     * Legacy test case: wildG002.v
     */
    @Test
    @Tag("positive")
    public void wildG002_document() throws Exception {
        validDocument("wildG002.xsd", "wildG002.xml", "wildg002-wildG002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG002_validationCheck() throws Exception {
        validationCheck(List.of("wildG002.xsd"), "wildG002.xml", "wildG002.xsd", "wildG002a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) and instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG003() throws Exception {
        checkSignature("wildG003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) and instance document has elements from other namespaces
     * besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG004() throws Exception {
        checkSignature("wildG004.xsd");
    }

    /**
     * Legacy test case: wildG004.v
     */
    @Test
    @Tag("positive")
    public void wildG004_document() throws Exception {
        validDocument("wildG004.xsd", "wildG004.xml", "wildg004-wildG004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG004_validationCheck() throws Exception {
        validationCheck(List.of("wildG004.xsd"), "wildG004.xml", "wildG004.xsd", "wildG004a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) and instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG005() throws Exception {
        checkSignature("wildG005.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) and instance document has elements from no namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG006() throws Exception {
        checkSignature("wildG006.xsd");
    }

    /**
     * Legacy test case: wildG006.v
     */
    @Test
    @Tag("positive")
    public void wildG006_document() throws Exception {
        validDocument("wildG006.xsd", "wildG006.xml", "wildg006-wildG006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG006_validationCheck() throws Exception {
        validationCheck(List.of("wildG006.xsd"), "wildG006.xml", "wildG006.xsd", "wildG006.inc");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) and instance document has elements from
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG007() throws Exception {
        checkSignature("wildG007.xsd");
    }

    /**
     * Legacy test case: wildG007.v
     */
    @Test
    @Tag("positive")
    public void wildG007_document() throws Exception {
        validDocument("wildG007.xsd", "wildG007.xml", "wildg007-wildG007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG007_validationCheck() throws Exception {
        validationCheck("wildG007.xsd", "wildG007.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) and instance document has elements from other
     * namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG008() throws Exception {
        checkSignature("wildG008.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) and instance document has
     * elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG009() throws Exception {
        checkSignature("wildG009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) and instance document has
     * elements from both namespaces
     */
    @Test
    @Tag("positive")
    public void wildG010() {
        assertCompiles("wildG010.xsd");
    }

    /**
     * Legacy test case: wildG010.v
     */
    @Test
    @Tag("positive")
    public void wildG010_document() throws Exception {
        validDocument("wildG010.xsd", "wildG010.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG010_validationCheck() throws Exception {
        validationCheck(List.of("wildG010.xsd"), "wildG010.xml", "wildG010.xsd", "wildG010a.imp", "wildG010b.imp");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) and instance document has
     * elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG011() throws Exception {
        checkSignature("wildG011.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG012() throws Exception {
        checkSignature("wildG012.xsd");
    }

    /**
     * Legacy test case: wildG012.v
     */
    @Test
    @Tag("positive")
    public void wildG012_document() throws Exception {
        validDocument("wildG012.xsd", "wildG012.xml", "wildg012-wildG012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG012_validationCheck() throws Exception {
        validationCheck("wildG012.xsd", "wildG012.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) and instance
     * document has elements from the xhtml namespace
     */
    @Test
    @Tag("positive")
    public void wildG013() {
        assertCompiles("wildG013.xsd");
    }

    /**
     * Legacy test case: wildG013.v
     */
    @Test
    @Tag("positive")
    public void wildG013_document() throws Exception {
        validDocument("wildG013.xsd", "wildG013.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG013_validationCheck() throws Exception {
        validationCheck(List.of("wildG013.xsd"), "wildG013.xml", "wildG013.xsd", "wildG013.imp");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG014() throws Exception {
        checkSignature("wildG014.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##any) with schema targetNamespace=http://foobar and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG015() throws Exception {
        checkSignature("wildG015.xsd");
    }

    /**
     * Legacy test case: wildG015.v
     */
    @Test
    @Tag("positive")
    public void wildG015_document() throws Exception {
        validDocument("wildG015.xsd", "wildG015.xml", "wildg015-wildG015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG015_validationCheck() throws Exception {
        validationCheck("wildG015.xsd", "wildG015.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##any) with schema targetNamespace=http://foobar and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG016() throws Exception {
        checkSignature("wildG016.xsd", "wildG016a.xsd");
    }

    /**
     * Legacy test case: wildG016.v
     */
    @Test
    @Tag("positive")
    public void wildG016_document() throws Exception {
        validDocument(List.of("wildG016.xsd", "wildG016a.xsd"), "wildG016.xml", "wildg016-wildG016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG016_validationCheck() throws Exception {
        validationCheck(List.of("wildG016.xsd", "wildG016a.xsd"), "wildG016.xml", "wildG016.xsd", "wildG016a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) with schema targetNamespace=http://foobar and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG017() throws Exception {
        checkSignature("wildG017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) with schema targetNamespace=http://foobar and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG018() throws Exception {
        checkSignature("wildG018.xsd", "wildG018a.xsd");
    }

    /**
     * Legacy test case: wildG018.v
     */
    @Test
    @Tag("positive")
    public void wildG018_document() throws Exception {
        validDocument(List.of("wildG018.xsd", "wildG018a.xsd"), "wildG018.xml", "wildg018-wildG018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG018_validationCheck() throws Exception {
        validationCheck(List.of("wildG018.xsd", "wildG018a.xsd"), "wildG018.xml", "wildG018.xsd", "wildG018a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) with schema targetNamespace=http://foobar and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG019() throws Exception {
        checkSignature("wildG019.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) with schema targetNamespace=http://foobar and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG020() throws Exception {
        checkSignature("wildG020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) with schema targetNamespace=http://foobar and
     * instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG021() throws Exception {
        checkSignature("wildG021.xsd");
    }

    /**
     * Legacy test case: wildG021.v
     */
    @Test
    @Tag("positive")
    public void wildG021_document() throws Exception {
        validDocument("wildG021.xsd", "wildG021.xml", "wildg021-wildG021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG021_validationCheck() throws Exception {
        validationCheck("wildG021.xsd", "wildG021.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) with schema targetNamespace=http://foobar and
     * instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG022() throws Exception {
        checkSignature("wildG022.xsd", "wildG022a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://foobar) with schema targetNamespace=http://foobar and
     * instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG023() throws Exception {
        checkSignature("wildG023.xsd");
    }

    /**
     * Legacy test case: wildG023.v
     */
    @Test
    @Tag("positive")
    public void wildG023_document() throws Exception {
        validDocument("wildG023.xsd", "wildG023.xml", "wildg023-wildG023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG023_validationCheck() throws Exception {
        validationCheck("wildG023.xsd", "wildG023.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://foobar) with schema targetNamespace=http://foobar and
     * instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG024() throws Exception {
        checkSignature("wildG024.xsd", "wildG024a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) with schema targetNamespace=http://foobar and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG025() throws Exception {
        checkSignature("wildG025.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) with schema targetNamespace=http://foobar and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG026() throws Exception {
        checkSignature("wildG026.xsd", "wildG026a.xsd");
    }

    /**
     * Legacy test case: wildG026.v
     */
    @Test
    @Tag("positive")
    public void wildG026_document() throws Exception {
        validDocument(List.of("wildG026.xsd", "wildG026a.xsd"), "wildG026.xml", "wildg026-wildG026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG026_validationCheck() throws Exception {
        validationCheck(List.of("wildG026.xsd", "wildG026a.xsd"), "wildG026.xml", "wildG026.xsd", "wildG026a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) with schema targetNamespace=http://foobar and
     * instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG027() throws Exception {
        checkSignature("wildG027.xsd");
    }

    /**
     * Legacy test case: wildG027.v
     */
    @Test
    @Tag("positive")
    public void wildG027_document() throws Exception {
        validDocument("wildG027.xsd", "wildG027.xml", "wildg027-wildG027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG027_validationCheck() throws Exception {
        validationCheck("wildG027.xsd", "wildG027.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) with schema targetNamespace=http://foobar and
     * instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG028() throws Exception {
        checkSignature("wildG028.xsd", "wildG028a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) with schema targetNamespace=http://foobar and instance
     * document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG029() throws Exception {
        checkSignature("wildG029.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local) with schema targetNamespace=http://foobar and instance
     * document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG030() throws Exception {
        checkSignature("wildG030.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=A B C D E ##local ##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has elements from all of them + bar
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG032() throws Exception {
        checkSignature("wildG032.xsd", "wildG032a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://foobar) with schema targetNamespace=http://foobar
     * and instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG034() throws Exception {
        checkSignature("wildG034.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://www.w3.org/1999/xhtml and instance document has elements from local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG035() throws Exception {
        checkSignature("wildG035.xsd", "wildG035a.xsd");
    }

    /**
     * Legacy test case: wildG035.v
     */
    @Test
    @Tag("positive")
    public void wildG035_document() throws Exception {
        validDocument(List.of("wildG035.xsd", "wildG035a.xsd"), "wildG035.xml", "wildg035-wildG035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG035_validationCheck() throws Exception {
        validationCheck(List.of("wildG035.xsd", "wildG035a.xsd"), "wildG035.xml", "wildG035.xsd", "wildG035a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG036() throws Exception {
        checkSignature("wildG036.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##local http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has elements from the xhtml namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG037() throws Exception {
        checkSignature("wildG037.xsd", "wildG037a.xsd");
    }

    /**
     * Legacy test case: wildG037.v
     */
    @Test
    @Tag("positive")
    public void wildG037_document() throws Exception {
        validDocument(List.of("wildG037.xsd", "wildG037a.xsd"), "wildG037.xml", "wildg037-wildG037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG037_validationCheck() throws Exception {
        validationCheck(List.of("wildG037.xsd", "wildG037a.xsd"), "wildG037.xml", "wildG037.xsd", "wildG037a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has elements from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG038() throws Exception {
        checkSignature("wildG038.xsd");
    }

    /**
     * Legacy test case: wildG038.v
     */
    @Test
    @Tag("positive")
    public void wildG038_document() throws Exception {
        validDocument("wildG038.xsd", "wildG038.xml", "wildg038-wildG038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG038_validationCheck() throws Exception {
        validationCheck("wildG038.xsd", "wildG038.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has elements from other namespaces besides target
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG039() throws Exception {
        checkSignature("wildG039.xsd", "wildG039a.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has elements from the xhtml namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildG040() throws Exception {
        checkSignature("wildG040.xsd");
    }

    /**
     * Legacy test case: wildG040.v
     */
    @Test
    @Tag("positive")
    public void wildG040_document() throws Exception {
        validDocument("wildG040.xsd", "wildG040.xml", "wildg040-wildG040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildG040_validationCheck() throws Exception {
        validationCheck("wildG040.xsd", "wildG040.xml");
    }
}
