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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/wildcards/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Wildcards">Wildcards</a>
 */
public class WildOTest extends MultiSchemaTestSupport {

    public WildOTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcards");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##any) and instance document has attributes from
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO001() throws Exception {
        checkSignature("wildO001.xsd");
    }

    /**
     * Legacy test case: wildO001.v
     */
    @Test
    @Tag("positive")
    public void wildO001_document() throws Exception {
        validDocument("wildO001.xsd", "wildO001.xml", "wildo001-wildO001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO001_validationCheck() throws Exception {
        validationCheck("wildO001.xsd", "wildO001.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##other) and instance document has attributes from
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO003() throws Exception {
        checkSignature("wildO003.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##local) and instance document has attributes from other
     * namespaces besides local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO006() throws Exception {
        checkSignature("wildO006.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##targetNamespace) and instance document has attributes
     * from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO007() throws Exception {
        checkSignature("wildO007.xsd");
    }

    /**
     * Legacy test case: wildO007.v
     */
    @Test
    @Tag("positive")
    public void wildO007_document() throws Exception {
        validDocument("wildO007.xsd", "wildO007.xml", "wildo007-wildO007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO007_validationCheck() throws Exception {
        validationCheck("wildO007.xsd", "wildO007.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##local http://www.w3.org/1999/xhtml) and instance
     * document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO009() throws Exception {
        checkSignature("wildO009.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) and
     * instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO012() throws Exception {
        checkSignature("wildO012.xsd");
    }

    /**
     * Legacy test case: wildO012.v
     */
    @Test
    @Tag("positive")
    public void wildO012_document() throws Exception {
        validDocument("wildO012.xsd", "wildO012.xml", "wildo012-wildO012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO012_validationCheck() throws Exception {
        validationCheck("wildO012.xsd", "wildO012.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##any) with schema targetNamespace=http://foobar and
     * instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO015() throws Exception {
        checkSignature("wildO015.xsd");
    }

    /**
     * Legacy test case: wildO015.v
     */
    @Test
    @Tag("positive")
    public void wildO015_document() throws Exception {
        validDocument("wildO015.xsd", "wildO015.xml", "wildo015-wildO015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO015_validationCheck() throws Exception {
        validationCheck("wildO015.xsd", "wildO015.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##other) with schema targetNamespace=http://foobar and
     * instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO017() throws Exception {
        checkSignature("wildO017.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##local) with schema targetNamespace=http://foobar and
     * instance document has attributes from other namespaces besides local
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO020() throws Exception {
        checkSignature("wildO020.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##targetNamespace) with schema
     * targetNamespace=http://foobar and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO021() throws Exception {
        checkSignature("wildO021.xsd");
    }

    /**
     * Legacy test case: wildO021.v
     */
    @Test
    @Tag("positive")
    public void wildO021_document() throws Exception {
        validDocument("wildO021.xsd", "wildO021.xml", "wildo021-wildO021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO021_validationCheck() throws Exception {
        validationCheck("wildO021.xsd", "wildO021.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=http://foobar) with schema targetNamespace=http://foobar
     * and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO023() throws Exception {
        checkSignature("wildO023.xsd");
    }

    /**
     * Legacy test case: wildO023.v
     */
    @Test
    @Tag("positive")
    public void wildO023_document() throws Exception {
        validDocument("wildO023.xsd", "wildO023.xml", "wildo023-wildO023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO023_validationCheck() throws Exception {
        validationCheck("wildO023.xsd", "wildO023.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##other) with schema targetNamespace=http://foobar and instance
     * document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO025() throws Exception {
        checkSignature("wildO025.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=##targetNamespace) with schema targetNamespace=http://foobar and
     * instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO027() throws Exception {
        checkSignature("wildO027.xsd");
    }

    /**
     * Legacy test case: wildO027.v
     */
    @Test
    @Tag("positive")
    public void wildO027_document() throws Exception {
        validDocument("wildO027.xsd", "wildO027.xml", "wildo027-wildO027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO027_validationCheck() throws Exception {
        validationCheck("wildO027.xsd", "wildO027.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANY (w/ namespace=http://foobar) with schema targetNamespace=http://foobar and
     * instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO031() throws Exception {
        checkSignature("wildO031.xsd");
    }

    /**
     * Legacy test case: wildO031.v
     */
    @Test
    @Tag("positive")
    public void wildO031_document() throws Exception {
        validDocument("wildO031.xsd", "wildO031.xml", "wildo031-wildO031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO031_validationCheck() throws Exception {
        validationCheck("wildO031.xsd", "wildO031.xml");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##local http://www.w3.org/1999/xhtml) with schema
     * targetNamespace=http://foobar and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO035() throws Exception {
        checkSignature("wildO035.xsd");
    }

    /**
     * TEST :Syntax Validation - any : ANYAttribute (w/ namespace=##targetNamespace http://www.w3.org/1999/xhtml) with
     * schema targetNamespace=http://foobar and instance document has attributes from targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void wildO038() throws Exception {
        checkSignature("wildO038.xsd");
    }

    /**
     * Legacy test case: wildO038.v
     */
    @Test
    @Tag("positive")
    public void wildO038_document() throws Exception {
        validDocument("wildO038.xsd", "wildO038.xml", "wildo038-wildO038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void wildO038_validationCheck() throws Exception {
        validationCheck("wildO038.xsd", "wildO038.xml");
    }
}
