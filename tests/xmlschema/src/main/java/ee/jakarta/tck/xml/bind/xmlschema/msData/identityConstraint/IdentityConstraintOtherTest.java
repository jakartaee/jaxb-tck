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

package ee.jakarta.tck.xml.bind.xmlschema.msData.identityConstraint;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/identityConstraint/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class IdentityConstraintOtherTest extends MultiSchemaTestSupport {

    public IdentityConstraintOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : 70955 - identityConstraint : key attempting to validate
     * missing element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ001() throws Exception {
        checkSignature("idZ001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : 70981 - invalid line numbers in XPath validation errors
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ002() throws Exception {
        checkSignature("idZ002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : 71410 - XSD - Order of elements in content model of
     * XmlSchemaElement
     */
    @Test
    @Tag("negative")
    public void idZ003() {
        assertCompilationFails("idZ003.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : 71477 - XSD IdentityConstraint: placing IC on undeclared
     * element in instance document
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ004() throws Exception {
        checkSignature("idZ004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : test Validation of keys when more than one key is defined
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ005() throws Exception {
        checkSignature("idZ005.xsd");
    }

    /**
     * Legacy test case: idZ005.v
     */
    @Test
    @Tag("positive")
    public void idZ005_document() throws Exception {
        validDocument("idZ005.xsd", "idZ005.xml", "idz005-idZ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idZ005_validationCheck() throws Exception {
        validationCheck("idZ005.xsd", "idZ005.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : test Validation of keys when more than one key is defined
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ006() throws Exception {
        checkSignature("idZ006.xsd");
    }

    /**
     * Legacy test case: idZ006.v
     */
    @Test
    @Tag("positive")
    public void idZ006_document() throws Exception {
        validDocument("idZ006.xsd", "idZ006.xml", "idz006-idZ006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idZ006_validationCheck() throws Exception {
        validationCheck("idZ006.xsd", "idZ006.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Values of simple types derived from built-in types should
     * always be comparable
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ007() throws Exception {
        checkSignature("idZ007.xsd");
    }

    /**
     * Legacy test case: idZ007.v
     */
    @Test
    @Tag("positive")
    public void idZ007_document() throws Exception {
        validDocument("idZ007.xsd", "idZ007.xml", "idz007-idZ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idZ007_validationCheck() throws Exception {
        validationCheck("idZ007.xsd", "idZ007.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : xsd: test keyref with value that does not have a relative
     * key defined.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ008() throws Exception {
        checkSignature("idZ008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : xsd idendity constraint key/keyref is not resolving
     * correctly, wrong namespace is applied to keyref declaration.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ010() throws Exception {
        checkSignature("idZ010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : xsd: multiple instance of an element with attribute typed
     * as xsd:ID and has a default or fixed value set, should error.
     */
    @Test
    @Tag("positive")
    public void idZ011() {
        assertCompiles("idZ011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : xsd: multiple instance of an element with attribute having
     * xs:unique which has a default or fixed value set, should error.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ011_a() throws Exception {
        checkSignature("idZ011_a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : processing default/fixed xsd attributes typed IDREF/IDREFS
     * in the instance document.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ012() throws Exception {
        checkSignature("idZ012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : XSD: test Identity constraint field: evaluate to
     * anyAttribute with lax or skip
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idZ015() throws Exception {
        checkSignature("idZ015.xsd");
    }
}
