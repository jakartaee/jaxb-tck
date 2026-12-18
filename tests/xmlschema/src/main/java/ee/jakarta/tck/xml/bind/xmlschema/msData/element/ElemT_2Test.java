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
public class ElemT_2Test extends MultiSchemaTestSupport {

    public ElemT_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="extension",
     * and instant XMLhas xsi:type=union of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT040() throws Exception {
        checkSignature("elemT040.xsd");
    }

    /**
     * Legacy test case: elemT040.v
     */
    @Test
    @Tag("positive")
    public void elemT040_document() throws Exception {
        validDocument("elemT040.xsd", "elemT040.xml", "elemt040-elemT040.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT040_validationCheck() throws Exception {
        validationCheck("elemT040.xsd", "elemT040.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="extension",
     * and instant XMLhas xsi:type=union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT041() throws Exception {
        checkSignature("elemT041.xsd");
    }

    /**
     * Legacy test case: elemT041.v
     */
    @Test
    @Tag("positive")
    public void elemT041_document() throws Exception {
        validDocument("elemT041.xsd", "elemT041.xml", "elemt041-elemT041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT041_validationCheck() throws Exception {
        validationCheck("elemT041.xsd", "elemT041.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="extension",
     * and instant XMLhas xsi:type=List of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT042() throws Exception {
        checkSignature("elemT042.xsd");
    }

    /**
     * Legacy test case: elemT042.v
     */
    @Test
    @Tag("positive")
    public void elemT042_document() throws Exception {
        validDocument("elemT042.xsd", "elemT042.xml", "elemt042-elemT042.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT042_validationCheck() throws Exception {
        validationCheck("elemT042.xsd", "elemT042.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="extension",
     * and instant XMLhas xsi:type=List of the Union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT043() throws Exception {
        checkSignature("elemT043.xsd");
    }

    /**
     * Legacy test case: elemT043.v
     */
    @Test
    @Tag("positive")
    public void elemT043_document() throws Exception {
        validDocument("elemT043.xsd", "elemT043.xml", "elemt043-elemT043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT043_validationCheck() throws Exception {
        validationCheck("elemT043.xsd", "elemT043.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT044() throws Exception {
        checkSignature("elemT044.xsd");
    }

    /**
     * Legacy test case: elemT044.v
     */
    @Test
    @Tag("positive")
    public void elemT044_document() throws Exception {
        validDocument("elemT044.xsd", "elemT044.xml", "elemt044-elemT044.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT044_validationCheck() throws Exception {
        validationCheck("elemT044.xsd", "elemT044.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=B (a different type)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT045() throws Exception {
        checkSignature("elemT045.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT046() throws Exception {
        checkSignature("elemT046.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=base of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT047() throws Exception {
        checkSignature("elemT047.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=Union of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT048() throws Exception {
        checkSignature("elemT048.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=Union of A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT049() throws Exception {
        checkSignature("elemT049.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=list of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT050() throws Exception {
        checkSignature("elemT050.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=simpleType A, block="#all",
     * and instant XMLhas xsi:type=list of the Union A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT051() throws Exception {
        checkSignature("elemT051.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A, block="#all",
     * and instant XMLhas xsi:type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT052() throws Exception {
        checkSignature("elemT052.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=complexType A, block="#all",
     * and instant XMLhas xsi:type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT053() throws Exception {
        checkSignature("elemT053.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="#all", and
     * instant XMLhas xsi:type=union of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT054() throws Exception {
        checkSignature("elemT054.xsd");
    }

    /**
     * Legacy test case: elemT054.v
     */
    @Test
    @Tag("positive")
    public void elemT054_document() throws Exception {
        validDocument("elemT054.xsd", "elemT054.xml", "elemt054-elemT054.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT054_validationCheck() throws Exception {
        validationCheck("elemT054.xsd", "elemT054.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="#all", and
     * instant XMLhas xsi:type=union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT055() throws Exception {
        checkSignature("elemT055.xsd");
    }

    /**
     * Legacy test case: elemT055.v
     */
    @Test
    @Tag("positive")
    public void elemT055_document() throws Exception {
        validDocument("elemT055.xsd", "elemT055.xml", "elemt055-elemT055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT055_validationCheck() throws Exception {
        validationCheck("elemT055.xsd", "elemT055.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="#all", and
     * instant XMLhas xsi:type=List of simpleType A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT056() throws Exception {
        checkSignature("elemT056.xsd");
    }

    /**
     * Legacy test case: elemT056.v
     */
    @Test
    @Tag("positive")
    public void elemT056_document() throws Exception {
        validDocument("elemT056.xsd", "elemT056.xml", "elemt056-elemT056.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT056_validationCheck() throws Exception {
        validationCheck("elemT056.xsd", "elemT056.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=ur-Type, block="#all", and
     * instant XMLhas xsi:type=List of the Union of simpleType A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT057() throws Exception {
        checkSignature("elemT057.xsd");
    }

    /**
     * Legacy test case: elemT057.v
     */
    @Test
    @Tag("positive")
    public void elemT057_document() throws Exception {
        validDocument("elemT057.xsd", "elemT057.xml", "elemt057-elemT057.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT057_validationCheck() throws Exception {
        validationCheck("elemT057.xsd", "elemT057.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : several elements with different blocks
     * and valid instance
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT058() throws Exception {
        checkSignature("elemT058.xsd");
    }

    /**
     * Legacy test case: elemT058.v
     */
    @Test
    @Tag("positive")
    public void elemT058_document() throws Exception {
        validDocument("elemT058.xsd", "elemT058.xml", "elemt058-elemT058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT058_validationCheck() throws Exception {
        validationCheck("elemT058.xsd", "elemT058.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="#all", and instant
     * XMLhas xsi:type=a substitution group with type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT059() throws Exception {
        checkSignature("elemT059.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="#all", and instant
     * XMLhas xsi:type=a substitution group with type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT060() throws Exception {
        checkSignature("elemT060.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="#all", and instant
     * XMLhas xsi:type=a substitution group with ur-type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT061() throws Exception {
        checkSignature("elemT061.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="restriction", and
     * instant XMLhas xsi:type=a substitution group with type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT062() throws Exception {
        checkSignature("elemT062.xsd");
    }

    /**
     * Legacy test case: elemT062.v
     */
    @Test
    @Tag("positive")
    public void elemT062_document() throws Exception {
        validDocument("elemT062.xsd", "elemT062.xml", "elemt062-elemT062.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT062_validationCheck() throws Exception {
        validationCheck("elemT062.xsd", "elemT062.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="restriction", and
     * instant XMLhas xsi:type=a substitution group with type=restriction of A (this is valid because block is not
     * substitution)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT063() throws Exception {
        checkSignature("elemT063.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="restriction", and
     * instant XMLhas xsi:type=a substitution group with ur-type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT064() throws Exception {
        checkSignature("elemT064.xsd");
    }

    /**
     * Legacy test case: elemT064.v
     */
    @Test
    @Tag("positive")
    public void elemT064_document() throws Exception {
        validDocument("elemT064.xsd", "elemT064.xml", "elemt064-elemT064.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT064_validationCheck() throws Exception {
        validationCheck("elemT064.xsd", "elemT064.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="extension", and
     * instant XMLhas xsi:type=a substitution group with type=extension of A (this is valid because block is not
     * substitution)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT065() throws Exception {
        checkSignature("elemT065.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="extension", and
     * instant XMLhas xsi:type=a substitution group with type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT066() throws Exception {
        checkSignature("elemT066.xsd");
    }

    /**
     * Legacy test case: elemT066.v
     */
    @Test
    @Tag("positive")
    public void elemT066_document() throws Exception {
        validDocument("elemT066.xsd", "elemT066.xml", "elemt066-elemT066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT066_validationCheck() throws Exception {
        validationCheck("elemT066.xsd", "elemT066.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="extension", and
     * instant XMLhas xsi:type=a substitution group with ur-type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT067() throws Exception {
        checkSignature("elemT067.xsd");
    }

    /**
     * Legacy test case: elemT067.v
     */
    @Test
    @Tag("positive")
    public void elemT067_document() throws Exception {
        validDocument("elemT067.xsd", "elemT067.xml", "elemt067-elemT067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT067_validationCheck() throws Exception {
        validationCheck("elemT067.xsd", "elemT067.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="substitution", and
     * instant XMLhas xsi:type=a substitution group with type=extension of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT068() throws Exception {
        checkSignature("elemT068.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="substitution", and
     * instant XMLhas xsi:type=a substitution group with type=restriction of A
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT069() throws Exception {
        checkSignature("elemT069.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=A, block="substitution", and
     * instant XMLhas xsi:type=a substitution group with ur-type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT070() throws Exception {
        checkSignature("elemT070.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=Union-A, block=absent, and
     * instant XMLhas xsi:type=A type derived from a type in the Union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT071() throws Exception {
        checkSignature("elemT071.xsd");
    }

    /**
     * Legacy test case: elemT071.v
     */
    @Test
    @Tag("positive")
    public void elemT071_document() throws Exception {
        validDocument("elemT071.xsd", "elemT071.xml", "elemt071-elemT071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT071_validationCheck() throws Exception {
        validationCheck("elemT071.xsd", "elemT071.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=Union-AB, block=absent, and
     * instant XMLhas xsi:type=A type derived from a type in the Union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT072() throws Exception {
        checkSignature("elemT072.xsd");
    }

    /**
     * Legacy test case: elemT072.v
     */
    @Test
    @Tag("positive")
    public void elemT072_document() throws Exception {
        validDocument("elemT072.xsd", "elemT072.xml", "elemt072-elemT072.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT072_validationCheck() throws Exception {
        validationCheck("elemT072.xsd", "elemT072.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=Union-AB, block=extension,
     * and instant XMLhas xsi:type=A type derived from a type in the Union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT073() throws Exception {
        checkSignature("elemT073.xsd");
    }

    /**
     * Legacy test case: elemT073.v
     */
    @Test
    @Tag("positive")
    public void elemT073_document() throws Exception {
        validDocument("elemT073.xsd", "elemT073.xml", "elemt073-elemT073.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemT073_validationCheck() throws Exception {
        validationCheck("elemT073.xsd", "elemT073.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element type=Union-AB, block=restriction,
     * and instant XMLhas xsi:type=A type derived from a type in the Union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemT074() throws Exception {
        checkSignature("elemT074.xsd");
    }
}
