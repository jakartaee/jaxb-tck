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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/element/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cElement_Declarations">cElement_Declarations</a>
 */
public class ElemZTest extends MultiSchemaTestSupport {

    public ElemZTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : 81682 - Element with xsi:nil value set to
     * true and xsi:type value
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ001() throws Exception {
        checkSignature("elemZ001.xsd");
    }

    /**
     * Legacy test case: elemZ001.v
     */
    @Test
    @Tag("positive")
    public void elemZ001_document() throws Exception {
        validDocument("elemZ001.xsd", "elemZ001.xml", "elemz001-elemZ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ001_validationCheck() throws Exception {
        validationCheck("elemZ001.xsd", "elemZ001.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : 67493 - xsd: xsi:type should allowed
     * predefined types as valid value.
     */
    @Test
    @Tag("positive")
    public void elemZ002() {
        assertCompiles("elemZ002.xsd");
    }

    /**
     * Legacy test case: elemZ002.v
     */
    @Test
    @Tag("positive")
    public void elemZ002_document() throws Exception {
        validDocument("elemZ002.xsd", "elemZ002.xml", "elemz002-elemZ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ002_validationCheck() throws Exception {
        validationCheck("elemZ002.xsd", "elemZ002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : 72898 - subsitutionGroup with deep chains
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ003() throws Exception {
        checkSignature("elemZ003.xsd");
    }

    /**
     * Legacy test case: elemZ003.v
     */
    @Test
    @Tag("positive")
    public void elemZ003_document() throws Exception {
        validDocument("elemZ003.xsd", "elemZ003.xml", "elemz003-elemZ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ003_validationCheck() throws Exception {
        validationCheck("elemZ003.xsd", "elemZ003.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : test maxOccurs to take values more than
     * int (2147483647)
     */
    @Test
    @Tag("positive")
    public void elemZ004() {
        assertCompiles("elemZ004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : validation of number data types for
     * top-level element declarations
     */
    @Test
    @Tag("positive")
    public void elemZ005() {
        assertCompiles("elemZ005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : xsd: [import] it is invalid to reference
     * from a schema that is not directly imported.
     */
    @Test
    @Tag("positive")
    public void elemZ006() {
        assertCompiles("elemZ006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : xsd: [include] it is invalid to reference
     * from a schema that is not directly imported.
     */
    @Test
    @Tag("positive")
    public void elemZ007() {
        assertCompiles("elemZ007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Components in A may be indirectly using
     * components from C. Lets assume that a type declared in B derives from one in C (which is possible because B imports
     * C). Document A can declare elements using that type because it includes B. Such use obviously involves information
     * from the base type in C as will as the explicit reference in B.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ008() throws Exception {
        checkSignature("elemZ008.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Components in A may be indirectly using
     * components from C. Lets assume that a type declared in B derives from one in C (which is possible because B imports
     * C). Document A can declare elements using that type because it includes B. Such use obviously involves information
     * from the base type in C as will as the explicit reference in B.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ009() throws Exception {
        checkSignature("elemZ009.xsd");
    }

    /**
     * Legacy test case: elemZ009.v
     */
    @Test
    @Tag("positive")
    public void elemZ009_document() throws Exception {
        validDocument("elemZ009.xsd", "elemZ009.xml", "elemz009-elemZ009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ009_validationCheck() throws Exception {
        validationCheck(List.of("elemZ009.xsd"), "elemZ009.xml", "elemZ009.xsd", "elemZ009_a.xsd", "elemZ009_b.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Components in A may be indirectly using
     * components from C. Lets assume that a type declared in B derives from one in C (which is possible because B imports
     * C). Document A can declare elements using that type because it includes B. Such use obviously involves information
     * from the base type in C as will as the explicit reference in B.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ010() throws Exception {
        checkSignature("elemZ010.xsd");
    }

    /**
     * Legacy test case: elemZ010.v
     */
    @Test
    @Tag("positive")
    public void elemZ010_document() throws Exception {
        validDocument("elemZ010.xsd", "elemZ010.xml", "elemz010-elemZ010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ010_validationCheck() throws Exception {
        validationCheck(List.of("elemZ010.xsd"),
                "elemZ010.xml", "elemZ010.xsd", "elemZ010_a.xsd", "elemZ010_b.xsd", "elemZ010_c.xsd", "elemZ010_d.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Substitution group affects local
     * element declarations
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ011() throws Exception {
        checkSignature("elemZ011.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: when element with invalid default
     * value that has substitution group whose head also has invalid default
     */
    @Test
    @Tag("negative")
    public void elemZ012() {
        assertCompilationFails("elemZ012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : xsi:type references and namespace alias
     * for parent element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ014() throws Exception {
        checkSignature("elemZ014.xsd");
    }

    /**
     * Legacy test case: elemZ014.v
     */
    @Test
    @Tag("positive")
    public void elemZ014_document() throws Exception {
        validDocument("elemZ014.xsd", "elemZ014.xml", "elemz014-elemZ014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ014_validationCheck() throws Exception {
        validationCheck("elemZ014.xsd", "elemZ014.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : 86614 xsd: uniqueness idendity constraint
     * when using xsi:type to change the type of an element.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ015() throws Exception {
        checkSignature("elemZ015.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : xsd: element with childNodes typed=ID,
     * dupe ID should be invalid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ016() throws Exception {
        checkSignature("elemZ016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Schema with deep nested nodes (&gt;14
     * nested levels)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ018() throws Exception {
        checkSignature("elemZ018.xsd");
    }

    /**
     * Legacy test case: elemZ018.v
     */
    @Test
    @Tag("positive")
    public void elemZ018_document() throws Exception {
        validDocument("elemZ018.xsd", "elemZ018.xml", "elemz018-elemZ018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ018_validationCheck() throws Exception {
        validationCheck("elemZ018.xsd", "elemZ018.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Namespace URIs should not be
     * canonicalized if they are GUIDs, XDR uses this GUID for datatype declarations
     */
    @Test
    @Tag("positive")
    public void elemZ019() {
        assertCompiles("elemZ019.xsd");
    }

    /**
     * Legacy test case: elemZ019.v
     */
    @Test
    @Tag("positive")
    public void elemZ019_document() throws Exception {
        validDocument("elemZ019.xsd", "elemZ019.xml", "elemz019-elemZ019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ019_validationCheck() throws Exception {
        validationCheck("elemZ019.xsd", "elemZ019.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : xsd: when substitutionGroup exists, we
     * shold not change content model as if it is a choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ020() throws Exception {
        checkSignature("elemZ020.xsd");
    }

    /**
     * Legacy test case: elemZ020.v
     */
    @Test
    @Tag("positive")
    public void elemZ020_document() throws Exception {
        validDocument("elemZ020.xsd", "elemZ020.xml", "elemz020-elemZ020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ020_validationCheck() throws Exception {
        validationCheck("elemZ020.xsd", "elemZ020.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021a() throws Exception {
        checkSignature("test115044_1.xsd");
    }

    /**
     * Legacy test case: elemZ021a.v
     */
    @Test
    @Tag("positive")
    public void elemZ021a_document() throws Exception {
        validDocument("test115044_1.xsd", "test115044_a.xml", "elemz021a-test115044_a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ021a_validationCheck() throws Exception {
        validationCheck("test115044_1.xsd", "test115044_a.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021b() throws Exception {
        checkSignature("test115044_1.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (3)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021c() throws Exception {
        checkSignature("test115044_2.xsd");
    }

    /**
     * Legacy test case: elemZ021c.v
     */
    @Test
    @Tag("positive")
    public void elemZ021c_document() throws Exception {
        validDocument("test115044_2.xsd", "test115044_a.xml", "elemz021c-test115044_a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ021c_validationCheck() throws Exception {
        validationCheck("test115044_2.xsd", "test115044_a.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (4)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021d() throws Exception {
        checkSignature("test115044_2.xsd");
    }

    /**
     * Legacy test case: elemZ021d.v
     */
    @Test
    @Tag("positive")
    public void elemZ021d_document() throws Exception {
        validDocument("test115044_2.xsd", "test115044_b.xml", "elemz021d-test115044_b.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ021d_validationCheck() throws Exception {
        validationCheck("test115044_2.xsd", "test115044_b.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021e() throws Exception {
        checkSignature("test115044_3.xsd");
    }

    /**
     * Legacy test case: elemZ021e.v
     */
    @Test
    @Tag("positive")
    public void elemZ021e_document() throws Exception {
        validDocument("test115044_3.xsd", "test115044_a.xml", "elemz021e-test115044_a.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ021e_validationCheck() throws Exception {
        validationCheck(List.of("test115044_3.xsd"), "test115044_a.xml", "test115044_3.xsd", "test115044_inc.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (6)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021f() throws Exception {
        checkSignature("test115044_3.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name (7)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ021g() throws Exception {
        checkSignature("test115044_4.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Wildcard prohibited element through
     * a substitutionGroup
     */
    @Test
    @Tag("positive")
    public void elemZ022a() {
        assertCompiles("test115478.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Wildcard prohibited element through
     * a substitutionGroup(2)
     */
    @Test
    @Tag("positive")
    public void elemZ022b() {
        assertCompiles("test115478_b.xsd");
    }

    /**
     * Legacy test case: elemZ022b.v
     */
    @Test
    @Tag("positive")
    public void elemZ022b_document() throws Exception {
        validDocument("test115478_b.xsd", "test115478_b.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ022b_validationCheck() throws Exception {
        validationCheck(List.of("test115478_b.xsd"), "test115478_b.xml", "test115478_b.xsd", "test115478_b_imp.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: member of substitutionGroup and
     * local particle with the same qualified name
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ023() throws Exception {
        checkSignature("elemZ023.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: derivaton by restriction when
     * derived particle is a substitution group head
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ025() throws Exception {
        checkSignature("elemZ025.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: derivaton by restriction when base
     * is a substitution group head
     */
    @Test
    @Tag("negative")
    public void elemZ026() {
        assertCompilationFails("elemZ026.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: valid substitutionGroup restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ027_a() throws Exception {
        checkSignature("elemZ027a.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: valid substitutionGroup restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ027_b() throws Exception {
        checkSignature("elemZ027b.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: no substitutionGroup members should
     * be added if head element has block="substitution"
     */
    @Test
    @Tag("negative")
    public void elemZ027_c() {
        assertCompilationFails("elemZ027c.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Order independent checking for
     * substitution group choice restrictions(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ027_e() throws Exception {
        checkSignature("elemZ027e.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: Order independent checking for
     * substitution group choice restrictions(2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ027_f() throws Exception {
        checkSignature("elemZ027f.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemZ028a() throws Exception {
        checkSignature("elemZ028a.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(2)
     */
    @Test
    @Tag("negative")
    public void elemZ028b() {
        assertCompilationFails("elemZ028b.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(3)
     */
    @Test
    @Tag("positive")
    public void elemZ028c() {
        assertCompiles("elemZ028c.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(4)
     */
    @Test
    @Tag("positive")
    public void elemZ028d() {
        assertCompiles("elemZ028d.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(5)
     */
    @Test
    @Tag("negative")
    public void elemZ028e() {
        assertCompilationFails("elemZ028e.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(6)
     */
    @Test
    @Tag("positive")
    public void elemZ028f1() {
        assertCompiles("elemZ028f.xsd");
    }

    /**
     * Legacy test case: elemZ028f1.v
     */
    @Test
    @Tag("positive")
    public void elemZ028f1_document() throws Exception {
        validDocument("elemZ028f.xsd", "elemZ028f1.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ028f1_validationCheck() throws Exception {
        validationCheck("elemZ028f.xsd", "elemZ028f1.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(7)
     */
    @Test
    @Tag("positive")
    public void elemZ028f2() {
        assertCompiles("elemZ028f.xsd");
    }

    /**
     * Legacy test case: elemZ028f2.v
     */
    @Test
    @Tag("positive")
    public void elemZ028f2_document() throws Exception {
        validDocument("elemZ028f.xsd", "elemZ028f2.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ028f2_validationCheck() throws Exception {
        validationCheck("elemZ028f.xsd", "elemZ028f2.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Derivation involving more than one
     * substitution group head in a choice(8)
     */
    @Test
    @Tag("positive")
    public void elemZ028f3() {
        assertCompiles("elemZ028f.xsd");
    }

    /**
     * Legacy test case: elemZ028f3.v
     */
    @Test
    @Tag("positive")
    public void elemZ028f3_document() throws Exception {
        validDocument("elemZ028f.xsd", "elemZ028f3.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ028f3_validationCheck() throws Exception {
        validationCheck("elemZ028f.xsd", "elemZ028f3.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: an element can have a default value
     * constraints and xsi:nil=true
     */
    @Test
    @Tag("positive")
    public void elemZ029() {
        assertCompiles("elemZ029.xsd");
    }

    /**
     * Legacy test case: elemZ029.v
     */
    @Test
    @Tag("positive")
    public void elemZ029_document() throws Exception {
        validDocument("elemZ029.xsd", "elemZ029.xml", "elemz029-elemZ029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemZ029_validationCheck() throws Exception {
        validationCheck("elemZ029.xsd", "elemZ029.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: empty value of the id attribute
     * should not be allowed
     */
    @Test
    @Tag("negative")
    public void elemZ030() {
        assertCompilationFails("elemZ030.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: minOccurs and maxOccurs should be
     * stored as Decimal and not Int32
     */
    @Test
    @Tag("positive")
    public void elemZ031() {
        assertCompiles("elemZ031.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: attribute and element declarations
     * can not have a value constraint if it type is ID
     */
    @Test
    @Tag("negative")
    public void elemZ032a() {
        assertCompilationFails("elemZ032a.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : XSD: attribute and element declarations
     * can not have a value constraint if it type is derived from ID
     */
    @Test
    @Tag("negative")
    public void elemZ032b() {
        assertCompilationFails("elemZ032b.xsd");
    }
}
