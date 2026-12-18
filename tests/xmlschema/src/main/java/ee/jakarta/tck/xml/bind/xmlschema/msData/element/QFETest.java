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
public class QFETest extends MultiSchemaTestSupport {

    public QFETest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : A1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700a1() throws Exception {
        checkSignature("QFE1700a.xsd");
    }

    /**
     * Legacy test case: QFE1700a1.v
     */
    @Test
    @Tag("positive")
    public void QFE1700a1_document() throws Exception {
        validDocument("QFE1700a.xsd", "QFE1700a1.xml", "qfe1700a1-QFE1700a1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700a1_validationCheck() throws Exception {
        validationCheck("QFE1700a.xsd", "QFE1700a1.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : A2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700a2() throws Exception {
        checkSignature("QFE1700a.xsd");
    }

    /**
     * Legacy test case: QFE1700a2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700a2_document() throws Exception {
        validDocument("QFE1700a.xsd", "QFE1700a2.xml", "qfe1700a2-QFE1700a2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700a2_validationCheck() throws Exception {
        validationCheck("QFE1700a.xsd", "QFE1700a2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : A3:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700a3() throws Exception {
        checkSignature("QFE1700a.xsd");
    }

    /**
     * Legacy test case: QFE1700a3.v
     */
    @Test
    @Tag("positive")
    public void QFE1700a3_document() throws Exception {
        validDocument("QFE1700a.xsd", "QFE1700a3.xml", "qfe1700a3-QFE1700a3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700a3_validationCheck() throws Exception {
        validationCheck("QFE1700a.xsd", "QFE1700a3.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : B1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700b1() throws Exception {
        checkSignature("QFE1700b.xsd");
    }

    /**
     * Legacy test case: QFE1700b1.v
     */
    @Test
    @Tag("positive")
    public void QFE1700b1_document() throws Exception {
        validDocument("QFE1700b.xsd", "QFE1700b1.xml", "qfe1700b1-QFE1700b1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700b1_validationCheck() throws Exception {
        validationCheck("QFE1700b.xsd", "QFE1700b1.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : B2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700b2() throws Exception {
        checkSignature("QFE1700b.xsd");
    }

    /**
     * Legacy test case: QFE1700b2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700b2_document() throws Exception {
        validDocument("QFE1700b.xsd", "QFE1700b2.xml", "qfe1700b2-QFE1700b2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700b2_validationCheck() throws Exception {
        validationCheck("QFE1700b.xsd", "QFE1700b2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : C1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700c1() throws Exception {
        checkSignature("QFE1700c.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : C2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700c2() throws Exception {
        checkSignature("QFE1700c.xsd");
    }

    /**
     * Legacy test case: QFE1700c2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700c2_document() throws Exception {
        validDocument("QFE1700c.xsd", "QFE1700c2.xml", "qfe1700c2-QFE1700c2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700c2_validationCheck() throws Exception {
        validationCheck("QFE1700c.xsd", "QFE1700c2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : D1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700d1() throws Exception {
        checkSignature("QFE1700d.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : E1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700e1() throws Exception {
        checkSignature("QFE1700e.xsd");
    }

    /**
     * Legacy test case: QFE1700e1.v
     */
    @Test
    @Tag("positive")
    public void QFE1700e1_document() throws Exception {
        validDocument("QFE1700e.xsd", "QFE1700e1.xml", "qfe1700e1-QFE1700e1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700e1_validationCheck() throws Exception {
        validationCheck("QFE1700e.xsd", "QFE1700e1.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : E2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700e2() throws Exception {
        checkSignature("QFE1700e.xsd");
    }

    /**
     * Legacy test case: QFE1700e2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700e2_document() throws Exception {
        validDocument("QFE1700e.xsd", "QFE1700e2.xml", "qfe1700e2-QFE1700e2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700e2_validationCheck() throws Exception {
        validationCheck("QFE1700e.xsd", "QFE1700e2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : E3:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700e3() throws Exception {
        checkSignature("QFE1700e.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : F1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700f1() throws Exception {
        checkSignature("QFE1700f.xsd");
    }

    /**
     * Legacy test case: QFE1700f1.v
     */
    @Test
    @Tag("positive")
    public void QFE1700f1_document() throws Exception {
        validDocument("QFE1700f.xsd", "QFE1700f1.xml", "qfe1700f1-QFE1700f1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700f1_validationCheck() throws Exception {
        validationCheck("QFE1700f.xsd", "QFE1700f1.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : F2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700f2() throws Exception {
        checkSignature("QFE1700f.xsd");
    }

    /**
     * Legacy test case: QFE1700f2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700f2_document() throws Exception {
        validDocument("QFE1700f.xsd", "QFE1700f2.xml", "qfe1700f2-QFE1700f2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700f2_validationCheck() throws Exception {
        validationCheck("QFE1700f.xsd", "QFE1700f2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : F3:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700f3() throws Exception {
        checkSignature("QFE1700f.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : G1:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700g1() throws Exception {
        checkSignature("QFE1700g.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : G2:XmlValidation for xsi:nil="false" even
     * though processContents="skip"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QFE1700g2() throws Exception {
        checkSignature("QFE1700g.xsd");
    }

    /**
     * Legacy test case: QFE1700g2.v
     */
    @Test
    @Tag("positive")
    public void QFE1700g2_document() throws Exception {
        validDocument("QFE1700g.xsd", "QFE1700g2.xml", "qfe1700g2-QFE1700g2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QFE1700g2_validationCheck() throws Exception {
        validationCheck("QFE1700g.xsd", "QFE1700g2.xml");
    }
}
