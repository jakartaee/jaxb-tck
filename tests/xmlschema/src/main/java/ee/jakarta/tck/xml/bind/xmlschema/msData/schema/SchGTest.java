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
public class SchGTest extends MultiSchemaTestSupport {

    public SchGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.schema");
    }

    /**
     * TEST :schema collection and schema location : A import B, B import C, A's ns="A", B's ns="B", C's ns="C"
     */
    @Test
    @Tag("positive")
    public void schG1() {
        assertCompiles("schG1_a.xsd");
    }

    /**
     * Legacy test case: schG1.v
     */
    @Test
    @Tag("positive")
    public void schG1_document() throws Exception {
        validDocument("schG1_a.xsd", "schG1.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG1_validationCheck() throws Exception {
        validationCheck(List.of("schG1_a.xsd"), "schG1.xml", "schG1_a.xsd", "schG1_b.xsd", "schG1_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, A's ns="A", B's ns="", import ns="B" if namespace present
     * it must be the same as targetNamespace of the imported xsd.
     */
    @Test
    @Tag("negative")
    public void schG10() {
        assertCompilationFails("schG10_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, B import C, A's ns="A", B's ns="B", C's ns="A", (A and C
     * have confilcting decl)
     */
    @Test
    @Tag("negative")
    public void schG11() {
        assertCompilationFails("schG11_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, B import C, A's ns="A", B's ns="B", C's ns="B", All
     * declaration in B and C should be available to validation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schG12() throws Exception {
        checkSignature("schG12_a.xsd");
    }

    /**
     * Legacy test case: schG12.v
     */
    @Test
    @Tag("positive")
    public void schG12_document() throws Exception {
        validDocument("schG12_a.xsd", "schG12.xml", "schg12-schG12.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG12_validationCheck() throws Exception {
        validationCheck(List.of("schG12_a.xsd"), "schG12.xml", "schG12_a.xsd", "schG12_b.xsd", "schG12_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, B ihas no target NS but 'import' has NS.
     */
    @Test
    @Tag("negative")
    public void schG13() {
        assertCompilationFails("schG13.xsd");
    }

    /**
     * TEST :schema collection and schema location : B added; A imports B but with bad schemaLocation, B should still be
     * imported.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schG14() throws Exception {
        checkSignature("schG14a.xsd", "schG14.xsd");
    }

    /**
     * TEST :schema collection and schema location : test importing schemas that make a circular reference
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schG15() throws Exception {
        checkSignature("schG15_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, B import C, A's ns="A", B's ns="", C's ns="C"
     */
    @Test
    @Tag("positive")
    public void schG2() {
        assertCompiles("schG2_a.xsd");
    }

    /**
     * Legacy test case: schG2.v
     */
    @Test
    @Tag("positive")
    public void schG2_document() throws Exception {
        validDocument("schG2_a.xsd", "schG2.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG2_validationCheck() throws Exception {
        validationCheck(List.of("schG2_a.xsd"), "schG2.xml", "schG2_a.xsd", "schG2_b.xsd", "schG1_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B, B import C, A's ns="A", B's ns="B", C's ns="A", (A and C
     * have no confilcting decl)
     */
    @Test
    @Tag("positive")
    public void schG3() {
        assertCompiles("schG3_a.xsd");
    }

    /**
     * Legacy test case: schG3.v
     */
    @Test
    @Tag("positive")
    public void schG3_document() throws Exception {
        validDocument("schG3_a.xsd", "schG3.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG3_validationCheck() throws Exception {
        validationCheck(List.of("schG3_a.xsd"), "schG3.xml", "schG3_a.xsd", "schG3_b.xsd", "schG3_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B and C, A's ns="A", B's ns="B", C's ns="C"
     */
    @Test
    @Tag("positive")
    public void schG4() {
        assertCompiles("schG4_a.xsd");
    }

    /**
     * Legacy test case: schG4.v
     */
    @Test
    @Tag("positive")
    public void schG4_document() throws Exception {
        validDocument("schG4_a.xsd", "schG4.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG4_validationCheck() throws Exception {
        validationCheck(List.of("schG4_a.xsd"), "schG4.xml", "schG4_a.xsd", "schG4_b.xsd", "schG4_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B and C, A's ns="A", B's ns="B", C's ns="B", (B and C have
     * no confilcting decl)
     */
    @Test
    @Tag("positive")
    public void schG5() {
        assertCompiles("schG5_a.xsd");
    }

    /**
     * Legacy test case: schG5.v
     */
    @Test
    @Tag("positive")
    public void schG5_document() throws Exception {
        validDocument("schG5_a.xsd", "schG5.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG5_validationCheck() throws Exception {
        validationCheck(List.of("schG5_a.xsd"), "schG5.xml", "schG5_a.xsd", "schG5_b.xsd", "schG5_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B and C, A's ns="A", B's ns="B", C's ns="B", (B and C have
     * confilcting decl)
     */
    @Test
    @Tag("negative")
    public void schG6() {
        assertCompilationFails("schG6_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : A imports B and B and C, B imports C and D, C imports D and A,
     * multiple import of the same XSD is ok
     */
    @Test
    @Tag("positive")
    public void schG7() {
        assertCompiles("schG7_a.xsd");
    }

    /**
     * Legacy test case: schG7.v
     */
    @Test
    @Tag("positive")
    public void schG7_document() throws Exception {
        validDocument("schG7_a.xsd", "schG7.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG7_validationCheck() throws Exception {
        validationCheck(List.of("schG7_a.xsd"),
                "schG7.xml", "schG7_a.xsd", "schG7_b.xsd", "schG7_c.xsd", "schG7_d.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B and C, B is bogus URL, C is valid XSD, test that there is
     * no error and C is imported.
     */
    @Test
    @Tag("positive")
    public void schG8() {
        assertCompiles("schG8_a.xsd");
    }

    /**
     * Legacy test case: schG8.v
     */
    @Test
    @Tag("positive")
    public void schG8_document() throws Exception {
        validDocument("schG8_a.xsd", "schG8.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schG8_validationCheck() throws Exception {
        validationCheck(List.of("schG8_a.xsd"), "schG8.xml", "schG8_a.xsd", "schG8_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A import B and D, B import C, A's ns="A", B's ns="B", C's ns="A", D's
     * ns=D A has type ref to BCD, B has type ref to ACD, C has type ref to ABD
     */
    @Test
    @Tag("positive")
    public void schG9() {
        assertCompiles("schG9_a.xsd");
    }
}
