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

package ee.jakarta.tck.xml.bind.xmlschema.msData.element;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/element/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cElement_Declarations">cElement_Declarations</a>
 */
public class ElemOTest extends MultiSchemaTestSupport {

    public ElemOTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element's ref to an element
     * with abstract=true
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO001() throws Exception {
        checkSignature("elemO001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with simpleType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO002() throws Exception {
        checkSignature("elemO002.xsd");
    }

    /**
     * Legacy test case: elemO002.v
     */
    @Test
    @Tag("positive")
    public void elemO002_document() throws Exception {
        validDocument("elemO002.xsd", "elemO002.xml", "elemo002-elemO002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO002_validationCheck() throws Exception {
        validationCheck("elemO002.xsd", "elemO002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with anonymous
     * simpleType, no type on element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO003() throws Exception {
        checkSignature("elemO003.xsd");
    }

    /**
     * Legacy test case: elemO003.v
     */
    @Test
    @Tag("positive")
    public void elemO003_document() throws Exception {
        validDocument("elemO003.xsd", "elemO003.xml", "elemo003-elemO003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO003_validationCheck() throws Exception {
        validationCheck("elemO003.xsd", "elemO003.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO004() throws Exception {
        checkSignature("elemO004.xsd");
    }

    /**
     * Legacy test case: elemO004.v
     */
    @Test
    @Tag("positive")
    public void elemO004_document() throws Exception {
        validDocument("elemO004.xsd", "elemO004.xml", "elemo004-elemO004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO004_validationCheck() throws Exception {
        validationCheck("elemO004.xsd", "elemO004.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with anonymous
     * complexType, no type on element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO005() throws Exception {
        checkSignature("elemO005.xsd");
    }

    /**
     * Legacy test case: elemO005.v
     */
    @Test
    @Tag("positive")
    public void elemO005_document() throws Exception {
        validDocument("elemO005.xsd", "elemO005.xml", "elemo005-elemO005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO005_validationCheck() throws Exception {
        validationCheck("elemO005.xsd", "elemO005.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * true in xsd andDocument's nil = true in xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO006() throws Exception {
        checkSignature("elemO006.xsd");
    }

    /**
     * Legacy test case: elemO006.v
     */
    @Test
    @Tag("positive")
    public void elemO006_document() throws Exception {
        validDocument("elemO006.xsd", "elemO006.xml", "elemo006-elemO006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO006_validationCheck() throws Exception {
        validationCheck("elemO006.xsd", "elemO006.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * true and Document's null = true but element has content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO007() throws Exception {
        checkSignature("elemO007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * true andDocument's null = false in xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO008() throws Exception {
        checkSignature("elemO008.xsd");
    }

    /**
     * Legacy test case: elemO008.v
     */
    @Test
    @Tag("positive")
    public void elemO008_document() throws Exception {
        validDocument("elemO008.xsd", "elemO008.xml", "elemo008-elemO008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO008_validationCheck() throws Exception {
        validationCheck("elemO008.xsd", "elemO008.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * true
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO009() throws Exception {
        checkSignature("elemO009.xsd");
    }

    /**
     * Legacy test case: elemO009.v
     */
    @Test
    @Tag("positive")
    public void elemO009_document() throws Exception {
        validDocument("elemO009.xsd", "elemO009.xml", "elemo009-elemO009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO009_validationCheck() throws Exception {
        validationCheck("elemO009.xsd", "elemO009.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * false andDocument's null = true in xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO010() throws Exception {
        checkSignature("elemO010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * false andDocument's null = false in xml
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO011() throws Exception {
        checkSignature("elemO011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * false
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemO012() throws Exception {
        checkSignature("elemO012.xsd");
    }

    /**
     * Legacy test case: elemO012.v
     */
    @Test
    @Tag("positive")
    public void elemO012_document() throws Exception {
        validDocument("elemO012.xsd", "elemO012.xml", "elemo012-elemO012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemO012_validationCheck() throws Exception {
        validationCheck("elemO012.xsd", "elemO012.xml");
    }
}
