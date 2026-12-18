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

package ee.jakarta.tck.xml.bind.xmlschema.msData.schema;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/schema/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Schemas">Schemas</a>
 */
public class SchemaOther_2Test extends MultiSchemaTestSupport {

    public SchemaOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.schema");
    }

    /**
     * TEST :schema collection and schema location : test group as child of redefine, group all is is the same set of
     * their original def by redeclaring all items from the original, but in different order
     */
    @Test
    @Tag("negative")
    public void schL5() {
        assertCompilationFails("schL5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test group as child of redefine, group sequence is the same set of
     * their original def by redeclaring all items from the original, but in different order
     */
    @Test
    @Tag("negative")
    public void schL6() {
        assertCompilationFails("schL6_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test group as child of redefine, group is a superset of the original
     * def by redeclaring all items from the original and additional ones
     */
    @Test
    @Tag("negative")
    public void schL8() {
        assertCompilationFails("schL8_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : fixed and default constraints check in attributeGroup
     * redefine(invalid)
     */
    @Test
    @Tag("negative")
    public void schM10() {
        assertCompilationFails("schM10_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test attributeGroup as child of redefine, attribute group is a
     * superset of the original def by redeclaring all items from the original and additional ones
     */
    @Test
    @Tag("negative")
    public void schM3() {
        assertCompilationFails("schM3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test attributeGroup as child of redefine, attribute group is the same
     * as the original def by redeclaring all items from the original, but in different order
     */
    @Test
    @Tag("negative")
    public void schM4() {
        assertCompilationFails("schM4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine of an invalid redefine itself, should throw an error
     */
    @Test
    @Tag("negative")
    public void schM5() {
        assertCompilationFails("schM5.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine of att group with self ref with duplicate attribute
     */
    @Test
    @Tag("negative")
    public void schM8() {
        assertCompilationFails("schM8_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : duplicate element in a redefine
     */
    @Test
    @Tag("negative")
    public void schN10() {
        assertCompilationFails("schN10_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : chameleon redefine(valid)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schN11() throws Exception {
        checkSignature("schN11_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : chameleon redefine(invalid)
     */
    @Test
    @Tag("negative")
    public void schN12() {
        assertCompilationFails("schN12_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: components in a chameleon redefine should be ported into the
     * namespace of the redefining schema(invalid)
     */
    @Test
    @Tag("negative")
    public void schN13i() {
        assertCompilationFails("schN13a_i.xsd");
    }

    /**
     * TEST :schema collection and schema location : schema include xsdA (ns=same) and xsdB (ns=""), both xsdA and xsdB
     * has redefine of the same item from xsdC
     */
    @Test
    @Tag("negative")
    public void schN4() {
        assertCompilationFails("schN4.xsd");
    }

    /**
     * TEST :schema collection and schema location : schema include xsdA (ns=same) and xsdB (ns=""), xsdA: redefine a
     * group to be a subset of itself, xsdB: redefine the same group to be a superset of itself
     */
    @Test
    @Tag("negative")
    public void schN5() {
        assertCompilationFails("schN5.xsd");
    }

    /**
     * TEST :schema collection and schema location : schema import xsdA (ns=A) and xsdB (ns=B), xsdA: redefine a group to
     * be a subset of itself, xsdB: redefine the same group to be a superset of itself
     */
    @Test
    @Tag("negative")
    public void schN6() {
        assertCompilationFails("schN6.xsd");
    }

    /**
     * TEST :schema collection and schema location : schema import xsdA (ns=A) and xsdB (ns=A), xsdA: redefine a group to
     * be a subset of itself, xsdB: redefine a group to be a superset of itself
     */
    @Test
    @Tag("negative")
    public void schN7() {
        assertCompilationFails("schN7.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine, test that v2.xsd possess all global schema items (the one
     * that are not in redefined) from v1.xsd, X's ns="A", Y's ns="A", from example from spec, (SRC 4.1)
     */
    @Test
    @Tag("negative")
    public void schO2() {
        assertCompilationFails("schO2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a simpleType, which has an extension, (SRC 5)
     */
    @Test
    @Tag("negative")
    public void schP1() {
        assertCompilationFails("schP1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a complexType, which has a restriction, (SRC 5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schP2() throws Exception {
        checkSignature("schP2_a.xsd");
    }

    /**
     * Legacy test case: schP2.v
     */
    @Test
    @Tag("positive")
    public void schP2_document() throws Exception {
        validDocument("schP2_a.xsd", "schP2.xml", "schp2-schP2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schP2_validationCheck() throws Exception {
        validationCheck(List.of("schP2_a.xsd"), "schP2.xml", "schP2_a.xsd", "schP2_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a simpleType, which has a restriction, the base name is
     * not the same as its own , (SRC 5)
     */
    @Test
    @Tag("negative")
    public void schP3() {
        assertCompilationFails("schP3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a complexType, which has an extension, (SRC 5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schQ1() throws Exception {
        checkSignature("schQ1_a.xsd");
    }

    /**
     * Legacy test case: schQ1.v
     */
    @Test
    @Tag("positive")
    public void schQ1_document() throws Exception {
        validDocument("schQ1_a.xsd", "schQ1.xml", "schq1-schQ1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schQ1_validationCheck() throws Exception {
        validationCheck(List.of("schQ1_a.xsd"), "schQ1.xml", "schQ1_a.xsd", "schQ1_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a complexType, which has an extension, the base name is
     * not the same as its own , (SRC 5)
     */
    @Test
    @Tag("negative")
    public void schQ2() {
        assertCompilationFails("schQ2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a complexType, which has a restriction, (SRC 5)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schQ3() throws Exception {
        checkSignature("schQ3_a.xsd");
    }

    /**
     * Legacy test case: schQ3.v
     */
    @Test
    @Tag("positive")
    public void schQ3_document() throws Exception {
        validDocument("schQ3_a.xsd", "schQ3.xml", "schq3-schQ3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schQ3_validationCheck() throws Exception {
        validationCheck(List.of("schQ3_a.xsd"), "schQ3.xml", "schQ3_a.xsd", "schQ3_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a complexType, which has a restriction, the base name
     * is not the same as its own , (SRC 5)
     */
    @Test
    @Tag("negative")
    public void schQ4() {
        assertCompilationFails("schQ4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a group, which has a group ref to itself in the middle,
     * group min,maxOccurs is absent, (SRC 6.1.2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schR2() throws Exception {
        checkSignature("schR2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a group, which has a group ref to itself in the middle,
     * group minOccurs=0, (SRC 6.1.2)
     */
    @Test
    @Tag("negative")
    public void schR3() {
        assertCompilationFails("schR3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a group, which has a group ref to itself in the middle,
     * group maxOccurs=2, (SRC 6.1.2)
     */
    @Test
    @Tag("negative")
    public void schR4() {
        assertCompilationFails("schR4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a group, has a group ref to a different name than its
     * own, (SRC 6.1.1)
     */
    @Test
    @Tag("negative")
    public void schR5() {
        assertCompilationFails("schR5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a group, group's name is not resolved to a model group
     * in redefined xsd, (SRC 6.2.1)
     */
    @Test
    @Tag("negative")
    public void schS1() {
        assertCompilationFails("schS1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with an attributeGroup, attribute group's name is not
     * resolved to a model group in redefined xsd, (SRC 7.2.1)
     */
    @Test
    @Tag("negative")
    public void schT1() {
        assertCompilationFails("schT1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with an attributeGroup, attribute group's content items are
     * a subset of the redefined group, test that attribute uses are not inherited. base attriburte with effective value
     * absent, but redefining attribute has fixed="bar" , (SRC 7.2.2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schT10() throws Exception {
        checkSignature("schT10_a.xsd");
    }

    /**
     * Legacy test case: schT10.v
     */
    @Test
    @Tag("positive")
    public void schT10_document() throws Exception {
        validDocument("schT10_a.xsd", "schT10.xml", "scht10-schT10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schT10_validationCheck() throws Exception {
        validationCheck(List.of("schT10_a.xsd"), "schT10.xml", "schT10_a.xsd", "schT10_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with an attributeGroup, have 2 self reference in the
     * redefining attributeGroup, (SRC 7.2.1)
     */
    @Test
    @Tag("negative")
    public void schT2() {
        assertCompilationFails("schT2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a attributeGroup, attribute group's content items are a
     * subset of the redefined group, (SRC 7.2.2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schT3() throws Exception {
        checkSignature("schT3_a.xsd");
    }

    /**
     * Legacy test case: schT3.v
     */
    @Test
    @Tag("positive")
    public void schT3_document() throws Exception {
        validDocument("schT3_a.xsd", "schT3.xml", "scht3-schT3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schT3_validationCheck() throws Exception {
        validationCheck(List.of("schT3_a.xsd"), "schT3.xml", "schT3_a.xsd", "schT3_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with an attributeGroup, attribute group's content items are
     * a subset of the redefined group, test that attribute uses are not inherited. Have a use=optional on redefined
     * attriubte, but have use=required in redefining attribute, and instance xml has no attribute, (SRC 7.2.2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schT6() throws Exception {
        checkSignature("schT6_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine with a attributeGroup, attribute group's content items are a
     * subset of the redefined group, test that attribute uses are not inherited. Have a default="foo" in redefined
     * attriubte, but redefining attribute has default="bar", the actual value of the instance should have 'bar' as the
     * default attribute value (SRC 7.2.2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schT9() throws Exception {
        checkSignature("schT9_a.xsd");
    }

    /**
     * Legacy test case: schT9.v
     */
    @Test
    @Tag("positive")
    public void schT9_document() throws Exception {
        validDocument("schT9_a.xsd", "schT9.xml", "scht9-schT9.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schT9_validationCheck() throws Exception {
        validationCheck(List.of("schT9_a.xsd"), "schT9.xml", "schT9_a.xsd", "schT9_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : Circulcar redefines handeling (1)
     */
    @Test
    @Tag("positive")
    public void schU1() {
        assertCompiles("schU1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Circulcar redefines handeling (2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schU2() throws Exception {
        checkSignature("schU2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Circulcar redefines handeling (3)
     */
    @Test
    @Tag("positive")
    public void schU3() {
        assertCompiles("schU3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Circulcar redefines handeling (4)
     */
    @Test
    @Tag("positive")
    public void schU4() {
        assertCompiles("schU4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Circulcar redefines handeling (5)
     */
    @Test
    @Tag("positive")
    public void schU5() {
        assertCompiles("schU5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : invalid localElement attributes. Test for 'abstract'
     */
    @Test
    @Tag("negative")
    public void schZ001_78029_a() {
        assertCompilationFails("78029a.xsd");
    }

    /**
     * TEST :schema collection and schema location : invalid localElement attributes. Test for 'final'
     */
    @Test
    @Tag("negative")
    public void schZ002_78029_b() {
        assertCompilationFails("78029b.xsd");
    }

    /**
     * TEST :schema collection and schema location : invalid localElement attributes. Test for 'substitutionGroup'
     */
    @Test
    @Tag("negative")
    public void schZ003_78029_c() {
        assertCompilationFails("78029c.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd: it is invalid to reference from a schema that is not directly
     * imported.
     */
    @Test
    @Tag("positive")
    public void schZ004() {
        assertCompiles("schZ004.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd: it is invalid to reference from a schema that is not directly
     * imported.
     */
    @Test
    @Tag("positive")
    public void schZ005() {
        assertCompiles("schZ005.xsd");
    }

    /**
     * TEST :schema collection and schema location : test redefine with schemaLocation pointing to itself
     */
    @Test
    @Tag("negative")
    public void schZ006() {
        assertCompilationFails("schZ006.xsd");
    }

    /**
     * TEST :schema collection and schema location : multipe redefine elements in a schema.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schZ007() throws Exception {
        checkSignature("schZ007.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd: import of the namespace without schemaLocation should work when
     * the schema is alread loaded in the cache.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schZ008() throws Exception {
        checkSignature("schZ008_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: Adding all the schemas in a diamond import scenario
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schZ009() throws Exception {
        checkSignature("schZ009a.xsd", "schZ009b.xsd", "schZ009c.xsd", "schZ009d.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd:import allows import of the targetNamespace.
     */
    @Test
    @Tag("negative")
    public void schZ010() {
        assertCompilationFails("schZ010.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test when a component is seen in schema whose namespace is not
     * imported
     */
    @Test
    @Tag("negative")
    public void schZ011_a() {
        assertCompilationFails("schZ011_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test when a component is seen in schema whose namespace is not
     * imported
     */
    @Test
    @Tag("negative")
    public void schZ011_b() {
        assertCompilationFails("schZ011_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test when a component is seen in schema whose namespace is not
     * imported
     */
    @Test
    @Tag("negative")
    public void schZ011_c() {
        assertCompilationFails("schZ011_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test when a component is seen in schema whose namespace is not
     * imported
     */
    @Test
    @Tag("negative")
    public void schZ011_d() {
        assertCompilationFails("schZ011_d.xsd");
    }

    /**
     * TEST :schema collection and schema location : comparison of file urls to be case insensitive while adding multiple
     * schemas
     */
    @Test
    @Tag("positive")
    public void schZ012_a() {
        assertCompiles("schZ012_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : comparison of file urls to be case insensitive while adding multiple
     * schemas
     */
    @Test
    @Tag("positive")
    public void schZ012_b() {
        assertCompiles("schZ012_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : comparison of file urls to be case insensitive while adding multiple
     * schemas
     */
    @Test
    @Tag("positive")
    public void schZ012_c() {
        assertCompiles("schZ012_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd import : main schema had a redefine statement
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schZ013() throws Exception {
        checkSignature("schZ013a.xsd", "schZ013b.xsd");
    }

    /**
     * TEST :schema collection and schema location : xsd: empty string value of namespace is not allowed for
     * targetNamespace attribute
     */
    @Test
    @Tag("positive")
    @Tag("empty_output")
    public void schZ014_b() {
        assertNoSources("schZ014_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test schemaLocation=""
     */
    @Test
    @Tag("positive")
    public void schZ015() {
        assertCompiles("schZ015.xsd");
    }
}
