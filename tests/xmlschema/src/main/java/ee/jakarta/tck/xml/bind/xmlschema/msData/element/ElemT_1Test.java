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
public class ElemT_1Test extends MultiSchemaTestSupport {

    public ElemT_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with
     * block=restriction and a subsitution of a derivation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT001() throws Exception {
        checkSignature("elemT001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with
     * block=restriction and a subsitution of a derivation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT002() throws Exception {
        checkSignature("elemT002.xsd");
    }

    /**
     * Legacy test case: elemT002.v
     */
    @Test
    @Tag("positive")
    public void elemT002_document() throws Exception {
        validDocument("elemT002.xsd", "elemT002.xml", "elemt002-elemT002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT002_validationCheck() throws Exception {
        validationCheck("elemT002.xsd", "elemT002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with
     * block=extension and a subsitution of a derivation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT003() throws Exception {
        checkSignature("elemT003.xsd");
    }

    /**
     * Legacy test case: elemT003.v
     */
    @Test
    @Tag("positive")
    public void elemT003_document() throws Exception {
        validDocument("elemT003.xsd", "elemT003.xml", "elemt003-elemT003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT003_validationCheck() throws Exception {
        validationCheck("elemT003.xsd", "elemT003.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with
     * block=extension and a subsitution of a derivation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT004() throws Exception {
        checkSignature("elemT004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with block="#all"
     * and a subsitution of a derivation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT005() throws Exception {
        checkSignature("elemT005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with block="#all"
     * and a subsitution of a derivation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT006() throws Exception {
        checkSignature("elemT006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with block="" and a
     * subsitution of a derivation by restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT007() throws Exception {
        checkSignature("elemT007.xsd");
    }

    /**
     * Legacy test case: elemT007.v
     */
    @Test
    @Tag("positive")
    public void elemT007_document() throws Exception {
        validDocument("elemT007.xsd", "elemT007.xml", "elemt007-elemT007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT007_validationCheck() throws Exception {
        validationCheck("elemT007.xsd", "elemT007.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with Element with block="" and a
     * subsitution of a derivation by extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT008() throws Exception {
        checkSignature("elemT008.xsd");
    }

    /**
     * Legacy test case: elemT008.v
     */
    @Test
    @Tag("positive")
    public void elemT008_document() throws Exception {
        validDocument("elemT008.xsd", "elemT008.xml", "elemt008-elemT008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT008_validationCheck() throws Exception {
        validationCheck("elemT008.xsd", "elemT008.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block="list"
     */
    @Test
    @Tag("negative")
    public void elemT009() {
        assertCompilationFails("elemT009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block="union"
     */
    @Test
    @Tag("negative")
    public void elemT010() {
        assertCompilationFails("elemT010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : schema with blockDefault="#all" and a
     * list used in instant XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT011() throws Exception {
        checkSignature("elemT011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with block="#all" and a union
     * used in instant XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT012() throws Exception {
        checkSignature("elemT012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : schame with blockDefault="#all" and a
     * union used in instant XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT013() throws Exception {
        checkSignature("elemT013.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : schema with block="#all" and, element
     * with block="", a union used in instant XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT014() throws Exception {
        checkSignature("elemT014.xsd");
    }

    /**
     * Legacy test case: elemT014.v
     */
    @Test
    @Tag("positive")
    public void elemT014_document() throws Exception {
        validDocument("elemT014.xsd", "elemT014.xml", "elemt014-elemT014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT014_validationCheck() throws Exception {
        validationCheck("elemT014.xsd", "elemT014.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : schema with block="#all" and, element
     * with block="", a list used in instant XML
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT015() throws Exception {
        checkSignature("elemT015.xsd");
    }

    /**
     * Legacy test case: elemT015.v
     */
    @Test
    @Tag("positive")
    public void elemT015_document() throws Exception {
        validDocument("elemT015.xsd", "elemT015.xml", "elemt015-elemT015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT015_validationCheck() throws Exception {
        validationCheck("elemT015.xsd", "elemT015.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT016() throws Exception {
        checkSignature("elemT016.xsd");
    }

    /**
     * Legacy test case: elemT016.v
     */
    @Test
    @Tag("positive")
    public void elemT016_document() throws Exception {
        validDocument("elemT016.xsd", "elemT016.xml", "elemt016-elemT016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT016_validationCheck() throws Exception {
        validationCheck("elemT016.xsd", "elemT016.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=B (a different type)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT017() throws Exception {
        checkSignature("elemT017.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT018() throws Exception {
        checkSignature("elemT018.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=base of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT019() throws Exception {
        checkSignature("elemT019.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=Union of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT020() throws Exception {
        checkSignature("elemT020.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=Union of A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT021() throws Exception {
        checkSignature("elemT021.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=list of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT022() throws Exception {
        checkSignature("elemT022.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="restriction", and instant XMLhas xsi:type=list of the Union A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT023() throws Exception {
        checkSignature("elemT023.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A,
     * block="restriction", and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT024() throws Exception {
        checkSignature("elemT024.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A,
     * block="restriction", and instant XMLhas xsi:type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT025() throws Exception {
        checkSignature("elemT025.xsd");
    }

    /**
     * Legacy test case: elemT025.v
     */
    @Test
    @Tag("positive")
    public void elemT025_document() throws Exception {
        validDocument("elemT025.xsd", "elemT025.xml", "elemt025-elemT025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT025_validationCheck() throws Exception {
        validationCheck("elemT025.xsd", "elemT025.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type,
     * block="restriction", and instant XMLhas xsi:type=union of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT026() throws Exception {
        checkSignature("elemT026.xsd");
    }

    /**
     * Legacy test case: elemT026.v
     */
    @Test
    @Tag("positive")
    public void elemT026_document() throws Exception {
        validDocument("elemT026.xsd", "elemT026.xml", "elemt026-elemT026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT026_validationCheck() throws Exception {
        validationCheck("elemT026.xsd", "elemT026.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type,
     * block="restriction", and instant XMLhas xsi:type=union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT027() throws Exception {
        checkSignature("elemT027.xsd");
    }

    /**
     * Legacy test case: elemT027.v
     */
    @Test
    @Tag("positive")
    public void elemT027_document() throws Exception {
        validDocument("elemT027.xsd", "elemT027.xml", "elemt027-elemT027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT027_validationCheck() throws Exception {
        validationCheck("elemT027.xsd", "elemT027.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type,
     * block="restriction", and instant XMLhas xsi:type=List of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT028() throws Exception {
        checkSignature("elemT028.xsd");
    }

    /**
     * Legacy test case: elemT028.v
     */
    @Test
    @Tag("positive")
    public void elemT028_document() throws Exception {
        validDocument("elemT028.xsd", "elemT028.xml", "elemt028-elemT028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT028_validationCheck() throws Exception {
        validationCheck("elemT028.xsd", "elemT028.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type,
     * block="restriction", and instant XMLhas xsi:type=List of the Union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT029() throws Exception {
        checkSignature("elemT029.xsd");
    }

    /**
     * Legacy test case: elemT029.v
     */
    @Test
    @Tag("positive")
    public void elemT029_document() throws Exception {
        validDocument("elemT029.xsd", "elemT029.xml", "elemt029-elemT029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT029_validationCheck() throws Exception {
        validationCheck("elemT029.xsd", "elemT029.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT030() throws Exception {
        checkSignature("elemT030.xsd");
    }

    /**
     * Legacy test case: elemT030.v
     */
    @Test
    @Tag("positive")
    public void elemT030_document() throws Exception {
        validDocument("elemT030.xsd", "elemT030.xml", "elemt030-elemT030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT030_validationCheck() throws Exception {
        validationCheck("elemT030.xsd", "elemT030.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=B (a different type)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT031() throws Exception {
        checkSignature("elemT031.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT032() throws Exception {
        checkSignature("elemT032.xsd");
    }

    /**
     * Legacy test case: elemT032.v
     */
    @Test
    @Tag("positive")
    public void elemT032_document() throws Exception {
        validDocument("elemT032.xsd", "elemT032.xml", "elemt032-elemT032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT032_validationCheck() throws Exception {
        validationCheck("elemT032.xsd", "elemT032.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=base of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT033() throws Exception {
        checkSignature("elemT033.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=Union of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT034() throws Exception {
        checkSignature("elemT034.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=Union of A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT035() throws Exception {
        checkSignature("elemT035.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=list of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT036() throws Exception {
        checkSignature("elemT036.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A,
     * block="extension", and instant XMLhas xsi:type=list of the Union A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT037() throws Exception {
        checkSignature("elemT037.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A,
     * block="extension", and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT038() throws Exception {
        checkSignature("elemT038.xsd");
    }

    /**
     * Legacy test case: elemT038.v
     */
    @Test
    @Tag("positive")
    public void elemT038_document() throws Exception {
        validDocument("elemT038.xsd", "elemT038.xml", "elemt038-elemT038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT038_validationCheck() throws Exception {
        validationCheck("elemT038.xsd", "elemT038.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A,
     * block="extension", and instant XMLhas xsi:type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT039() throws Exception {
        checkSignature("elemT039.xsd");
    }
}
