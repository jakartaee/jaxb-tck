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
public class SchemaOther_1Test extends MultiSchemaTestSupport {

    public SchemaOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.schema");
    }

    /**
     * TEST :schema collection and schema location : Schema Collection: (A,a.xsd), SchemaLocation: (B,b.xsd),
     * NoNSSchemaLocation: c.xsd
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schA1() throws Exception {
        checkSignature("schA1_a.xsd");
    }

    /**
     * Legacy test case: schA1.v
     */
    @Test
    @Tag("positive")
    public void schA1_document() throws Exception {
        validDocument("schA1_a.xsd", "schA1.xml", "scha1-schA1.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schA1_validationCheck() throws Exception {
        validationCheck(List.of("schA1_a.xsd"), "schA1.xml", "schA1_a.xsd", "schA1_b.xsd", "schA1_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema Collection:(A,a.xsd), SchemaLocation: (A,b.xsd),
     * NoNSSchemaLocation:, expected: the xml instance must conform to (A,a.xsd), the inline schemaLocation (A,b.xsd) is
     * ignored.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schA2() throws Exception {
        checkSignature("schA2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema Collection:(A,a.xsd), SchemaLocation:, NoNSSchemaLocation:,
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schA3() throws Exception {
        checkSignature("schA3_a.xsd");
    }

    /**
     * Legacy test case: schA3.v
     */
    @Test
    @Tag("positive")
    public void schA3_document() throws Exception {
        validDocument("schA3_a.xsd", "schA3.xml", "scha3-schA3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schA3_validationCheck() throws Exception {
        validationCheck("schA3_a.xsd", "schA3.xml");
    }

    /**
     * TEST :schema collection and schema location : Schema Collection:(A,a.xsd), SchemaLocation:(A,c.xsd)(B,b.xsd),
     * NoNSSchemaLocation: The instance xml conform to (A,a.xsd)(B,b.xsd)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schA7() throws Exception {
        checkSignature("schA7_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test the ID attribute on include, by setting duplicated id
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schB1() throws Exception {
        checkSignature("schB1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test the ID attribute on include, by setting duplicated id
     */
    @Test
    @Tag("negative")
    public void schB1i() {
        assertCompilationFails("schB1i.xsd");
    }

    /**
     * TEST :schema collection and schema location : test the annotation child node of include
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schB2() throws Exception {
        checkSignature("schB2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : single include
     */
    @Test
    @Tag("negative")
    public void schB3() {
        assertCompilationFails("schB3.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema Location resolved to not-wf XML, test the resolution of
     * schemaLoction on include (SRC 1)
     */
    @Test
    @Tag("negative")
    public void schB4() {
        assertCompilationFails("schB4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema Location resolved to wf XML but not a schema, test the
     * resolution of schemaLoction on include (SRC 1)
     */
    @Test
    @Tag("negative")
    public void schB5() {
        assertCompilationFails("schB5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema Location resolved to invalid URL, test the resolution of
     * schemaLoction on include (SRC 1)
     */
    @Test
    @Tag("positive")
    public void schB8() {
        assertCompiles("schB8.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD A include XSD B, A's ns="", B's ns="A", test the namespace of
     * include (4.2.1) (SRC 2)
     */
    @Test
    @Tag("negative")
    public void schC2() {
        assertCompilationFails("schC2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD A include XSD B, A's ns="", B's ns="", test the namespace of
     * include (4.2.1) (SRC 2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schC3() throws Exception {
        checkSignature("schC3_a.xsd");
    }

    /**
     * Legacy test case: schC3.v
     */
    @Test
    @Tag("positive")
    public void schC3_document() throws Exception {
        validDocument("schC3_a.xsd", "schC3.xml", "schc3-schC3.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schC3_validationCheck() throws Exception {
        validationCheck(List.of("schC3_a.xsd"), "schC3.xml", "schC3_a.xsd", "schC3_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD A include XSD B, A's ns="A", B's ns="A", test the namespace of
     * include (4.2.1) (SRC 2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schC4() throws Exception {
        checkSignature("schC4_a.xsd");
    }

    /**
     * Legacy test case: schC4.v
     */
    @Test
    @Tag("positive")
    public void schC4_document() throws Exception {
        validDocument("schC4_a.xsd", "schC4.xml", "schc4-schC4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schC4_validationCheck() throws Exception {
        validationCheck(List.of("schC4_a.xsd"), "schC4.xml", "schC4_a.xsd", "schC4_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD A include XSD B, A's ns="A", B's ns="B", test the namespace of
     * include (4.2.1) (SRC 2)
     */
    @Test
    @Tag("negative")
    public void schC5() {
        assertCompilationFails("schC5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : validate instance against 'chameleon' include schema (2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schD10() throws Exception {
        checkSignature("schD10_a.xsd");
    }

    /**
     * Legacy test case: schD10.v
     */
    @Test
    @Tag("positive")
    public void schD10_document() throws Exception {
        validDocument("schD10_a.xsd", "schD10.xml", "schd10-schD10.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schD10_validationCheck() throws Exception {
        validationCheck(List.of("schD10_a.xsd"), "schD10.xml", "schD10_a.xsd", "schD10_b.xsd", "schD10_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : test union type in a chameleon schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schD11() throws Exception {
        checkSignature("schD11a.xsd");
    }

    /**
     * TEST :schema collection and schema location : A include B and C, A's ns="A", B's ns="A", C's ns="A", type ref from
     * A to B and C, B to A and C, C to A and B
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schD5() throws Exception {
        checkSignature("schD5_a.xsd");
    }

    /**
     * Legacy test case: schD5.v
     */
    @Test
    @Tag("positive")
    public void schD5_document() throws Exception {
        validDocument("schD5_a.xsd", "schD5.xml", "schd5-schD5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schD5_validationCheck() throws Exception {
        validationCheck(List.of("schD5_a.xsd"), "schD5.xml", "schD5_a.xsd", "schD5_b.xsd", "schD5_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : A includes B and C, B is bogus URL, C is valid XSD, test that there
     * is no error and C is included.
     */
    @Test
    @Tag("positive")
    public void schD7() {
        assertCompiles("schD7_a.xsd");
    }

    /**
     * Legacy test case: schD7.v
     */
    @Test
    @Tag("positive")
    public void schD7_document() throws Exception {
        validDocument("schD7_a.xsd", "schD7.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schD7_validationCheck() throws Exception {
        validationCheck(List.of("schD7_a.xsd"), "schD7.xml", "schD7_a.xsd", "schD7_c.xsd");
    }

    /**
     * TEST :schema collection and schema location : schemaLocation on include should not give error for unable to resolve
     * the path file://.
     */
    @Test
    @Tag("positive")
    public void schD8() {
        assertCompiles("schD8.xsd");
    }

    /**
     * TEST :schema collection and schema location : test ID attribute on import, by setting duplicated id
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schE1() throws Exception {
        checkSignature("schE1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : import's Schema location resolved to a valid URL to a bogus XSD.
     */
    @Test
    @Tag("negative")
    public void schE10() {
        assertCompilationFails("schE10.xsd");
    }

    /**
     * TEST :schema collection and schema location : test ID attribute on import, by setting duplicated id
     */
    @Test
    @Tag("negative")
    public void schE1i() {
        assertCompilationFails("schE1i.xsd");
    }

    /**
     * TEST :schema collection and schema location : test the annotation child node of include
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schE2() throws Exception {
        checkSignature("schE2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : import namespace="foo"
     */
    @Test
    @Tag("positive")
    public void schE4() {
        assertCompiles("schE4.xsd");
    }

    /**
     * Legacy test case: schE4.v
     */
    @Test
    @Tag("positive")
    public void schE4_document() throws Exception {
        validDocument("schE4.xsd", "schE4.xml", "sche4-schE4.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schE4_validationCheck() throws Exception {
        validationCheck("schE4.xsd", "schE4.xml");
    }

    /**
     * TEST :schema collection and schema location : Schema location resolved to not-wf XML
     */
    @Test
    @Tag("negative")
    public void schE5() {
        assertCompilationFails("schE5.xsd");
    }

    /**
     * TEST :schema collection and schema location : Schema location resolved to wf XML but not a schema
     */
    @Test
    @Tag("negative")
    public void schE6() {
        assertCompilationFails("schE6.xsd");
    }

    /**
     * TEST :schema collection and schema location : import's Schema location resolved to invalid URL.
     */
    @Test
    @Tag("positive")
    public void schE9() {
        assertCompiles("schE9.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X import XSD Y, X's ns="A", Y's ns="", test the namespace of
     * import
     */
    @Test
    @Tag("positive")
    public void schF1() {
        assertCompiles("schF1_a.xsd");
    }

    /**
     * Legacy test case: schF1.v
     */
    @Test
    @Tag("positive")
    public void schF1_document() throws Exception {
        validDocument("schF1_a.xsd", "schF1.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schF1_validationCheck() throws Exception {
        validationCheck(List.of("schF1_a.xsd"), "schF1.xml", "schF1_a.xsd", "schF1_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X import XSD Y, X's ns="", Y's ns="A", test the namespace of
     * import
     */
    @Test
    @Tag("positive")
    public void schF2() {
        assertCompiles("schF2_a.xsd");
    }

    /**
     * Legacy test case: schF2.v
     */
    @Test
    @Tag("positive")
    public void schF2_document() throws Exception {
        validDocument("schF2_a.xsd", "schF2.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schF2_validationCheck() throws Exception {
        validationCheck(List.of("schF2_a.xsd"), "schF2.xml", "schF2_a.xsd", "schF2_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X import XSD Y, X's ns="", Y's ns="", test the namespace of
     * import
     */
    @Test
    @Tag("negative")
    public void schF3() {
        assertCompilationFails("schF3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X import XSD Y, X's ns="A", Y's ns="A", test the namespace of
     * import
     */
    @Test
    @Tag("negative")
    public void schF4() {
        assertCompilationFails("schF4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X import XSD Y, X's ns="A", Y's ns="B", test the namespace of
     * import
     */
    @Test
    @Tag("positive")
    public void schF5() {
        assertCompiles("schF5_a.xsd");
    }

    /**
     * Legacy test case: schF5.v
     */
    @Test
    @Tag("positive")
    public void schF5_document() throws Exception {
        validDocument("schF5_a.xsd", "schF5.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void schF5_validationCheck() throws Exception {
        validationCheck(List.of("schF5_a.xsd"), "schF5.xml", "schF5_a.xsd", "schF5_b.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD: test namespace on the xs:import statement does not match the one
     * in the imported schema.
     */
    @Test
    @Tag("negative")
    public void schF6() {
        assertCompilationFails("schF6_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test ID in redefine
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schH1() throws Exception {
        checkSignature("schH1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test annotation as child of redefine
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void schH2() throws Exception {
        checkSignature("schH2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : single 'redefine'
     */
    @Test
    @Tag("negative")
    public void schH3() {
        assertCompilationFails("schH3.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine namespace="foo"
     */
    @Test
    @Tag("negative")
    public void schH4() {
        assertCompilationFails("schH4_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : SchemaLocation resolved to not-wf XML
     */
    @Test
    @Tag("negative")
    public void schH5() {
        assertCompilationFails("schH5.xsd");
    }

    /**
     * TEST :schema collection and schema location : SchemaLocation resolved to wf XML but not a schema,(SRC 2)
     */
    @Test
    @Tag("negative")
    public void schH6() {
        assertCompilationFails("schH6.xsd");
    }

    /**
     * TEST :schema collection and schema location : SchemaLocation resolved to invalid URL, redefine has only annotation
     */
    @Test
    @Tag("positive")
    public void schH9() {
        assertCompiles("schH9.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X redefine XSD Y, X's ns="", Y's ns="A", test the namespace of
     * redefine
     */
    @Test
    @Tag("negative")
    public void schI2() {
        assertCompilationFails("schI2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : XSD X redefine XSD Y, X's ns="A", Y's ns="B", test the namespace of
     * redefine
     */
    @Test
    @Tag("negative")
    public void schI5() {
        assertCompilationFails("schI5_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test simpleType as child of redefine, type definition that NOT uses
     * themselves as base type definition
     */
    @Test
    @Tag("negative")
    public void schJ2() {
        assertCompilationFails("schJ2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test simpleType as child of redefine, type definition that have no
     * base type definition
     */
    @Test
    @Tag("negative")
    public void schJ3() {
        assertCompilationFails("schJ3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test complexType as child of redefine, type definition that NOT uses
     * themselves as base type definition
     */
    @Test
    @Tag("negative")
    public void schK2() {
        assertCompilationFails("schK2_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test complexType as child of redefine, type definition that have no
     * base type definition
     */
    @Test
    @Tag("negative")
    public void schK3() {
        assertCompilationFails("schK3_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test group as child of redefine, group (all, sequence, choice) is a
     * subset of their original def
     */
    @Test
    @Tag("negative")
    public void schL1() {
        assertCompilationFails("schL1_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : redefine of an invalid redefine itself, should throw an error
     */
    @Test
    @Tag("negative")
    public void schL10() {
        assertCompilationFails("schL10_a.xsd");
    }

    /**
     * TEST :schema collection and schema location : test group as child of redefine, group (all, sequence, choice), all,
     * is a superset of their original def by self referencing This violate the content of 'all', because it does not
     * allow 'group' as child.
     */
    @Test
    @Tag("negative")
    public void schL3() {
        assertCompilationFails("schL3_a.xsd");
    }
}
