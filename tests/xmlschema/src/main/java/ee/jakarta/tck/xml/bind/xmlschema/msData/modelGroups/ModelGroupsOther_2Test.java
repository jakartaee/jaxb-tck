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

package ee.jakarta.tck.xml.bind.xmlschema.msData.modelGroups;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/modelGroups/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Model_Groups">Model_Groups</a>
 */
public class ModelGroupsOther_2Test extends MultiSchemaTestSupport {

    public ModelGroupsOther_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 2 elements, only the 1st element is specified in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK006() throws Exception {
        checkSignature("mgK006.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 2 elements, the elements are not in the defined order
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK007() throws Exception {
        checkSignature("mgK007.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 2 elements, 3 elements is specified in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK008() throws Exception {
        checkSignature("mgK008.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 5 elements, all elements appeared and are in defined order
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK009() throws Exception {
        checkSignature("mgK009.xsd");
    }

    /**
     * Legacy test case: mgK009.v
     */
    @Test
    @Tag("positive")
    public void mgK009_document() throws Exception {
        validDocument("mgK009.xsd", "mgK009.xml", "mgk009-mgK009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgK009_validationCheck() throws Exception {
        validationCheck("mgK009.xsd", "mgK009.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 5 elements, the last 2 elements are not in the defined order
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK010() throws Exception {
        checkSignature("mgK010.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with NO elements (max=min=absent), 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL001() throws Exception {
        checkSignature("mgL001.xsd");
    }

    /**
     * Legacy test case: mgL001.v
     */
    @Test
    @Tag("positive")
    public void mgL001_document() throws Exception {
        validDocument("mgL001.xsd", "mgL001.xml", "mgl001-mgL001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgL001_validationCheck() throws Exception {
        validationCheck("mgL001.xsd", "mgL001.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with NO elements, 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL002() throws Exception {
        checkSignature("mgL002.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with 1 elements, 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL003() throws Exception {
        checkSignature("mgL003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with 1 elements, 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL004() throws Exception {
        checkSignature("mgL004.xsd");
    }

    /**
     * Legacy test case: mgL004.v
     */
    @Test
    @Tag("positive")
    public void mgL004_document() throws Exception {
        validDocument("mgL004.xsd", "mgL004.xml", "mgl004-mgL004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgL004_validationCheck() throws Exception {
        validationCheck("mgL004.xsd", "mgL004.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with 1 elements, 2 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL005() throws Exception {
        checkSignature("mgL005.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with 2 elements, 1 element in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL006() throws Exception {
        checkSignature("mgL006.xsd");
    }

    /**
     * Legacy test case: mgL006.v
     */
    @Test
    @Tag("positive")
    public void mgL006_document() throws Exception {
        validDocument("mgL006.xsd", "mgL006.xml", "mgl006-mgL006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgL006_validationCheck() throws Exception {
        validationCheck("mgL006.xsd", "mgL006.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with 2 elements, 2 element in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL007() throws Exception {
        checkSignature("mgL007.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with 5 elements, 0 element in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL008() throws Exception {
        checkSignature("mgL008.xsd");
    }

    /**
     * Legacy test case: mgL008.v
     */
    @Test
    @Tag("positive")
    public void mgL008_document() throws Exception {
        validDocument("mgL008.xsd", "mgL008.xml", "mgl008-mgL008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgL008_validationCheck() throws Exception {
        validationCheck("mgL008.xsd", "mgL008.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with 5 elements, 1 element in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL009() throws Exception {
        checkSignature("mgL009.xsd");
    }

    /**
     * Legacy test case: mgL009.v
     */
    @Test
    @Tag("positive")
    public void mgL009_document() throws Exception {
        validDocument("mgL009.xsd", "mgL009.xml", "mgl009-mgL009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgL009_validationCheck() throws Exception {
        validationCheck("mgL009.xsd", "mgL009.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with 5 elements, an undefined element in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgL010() throws Exception {
        checkSignature("mgL010.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with no elements 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM002() throws Exception {
        checkSignature("mgM002.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 1 elements 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM003() throws Exception {
        checkSignature("mgM003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 1 elements 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM004() throws Exception {
        checkSignature("mgM004.xsd");
    }

    /**
     * Legacy test case: mgM004.v
     */
    @Test
    @Tag("positive")
    public void mgM004_document() throws Exception {
        validDocument("mgM004.xsd", "mgM004.xml", "mgm004-mgM004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgM004_validationCheck() throws Exception {
        validationCheck("mgM004.xsd", "mgM004.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with 1 elements 2 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM005() throws Exception {
        checkSignature("mgM005.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM006() throws Exception {
        checkSignature("mgM006.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM007() throws Exception {
        checkSignature("mgM007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements 2 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM008() throws Exception {
        checkSignature("mgM008.xsd");
    }

    /**
     * Legacy test case: mgM008.v
     */
    @Test
    @Tag("positive")
    public void mgM008_document() throws Exception {
        validDocument("mgM008.xsd", "mgM008.xml", "mgm008-mgM008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgM008_validationCheck() throws Exception {
        validationCheck("mgM008.xsd", "mgM008.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements 2 element in different order is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM009() throws Exception {
        checkSignature("mgM009.xsd");
    }

    /**
     * Legacy test case: mgM009.v
     */
    @Test
    @Tag("positive")
    public void mgM009_document() throws Exception {
        validDocument("mgM009.xsd", "mgM009.xml", "mgm009-mgM009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgM009_validationCheck() throws Exception {
        validationCheck("mgM009.xsd", "mgM009.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements instant doc has all the element plus some other element from other
     * namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM010() throws Exception {
        checkSignature("mgM010.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 5 elements instant doc has all the element in reverse order
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM011() throws Exception {
        checkSignature("mgM011.xsd");
    }

    /**
     * Legacy test case: mgM011.v
     */
    @Test
    @Tag("positive")
    public void mgM011_document() throws Exception {
        validDocument("mgM011.xsd", "mgM011.xml", "mgm011-mgM011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgM011_validationCheck() throws Exception {
        validationCheck("mgM011.xsd", "mgM011.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements instant doc has an element that is not local or global to the
     * declaring element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM012() throws Exception {
        checkSignature("mgM012.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements instant doc has a global element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM013() throws Exception {
        checkSignature("mgM013.xsd");
    }

    /**
     * Legacy test case: mgM013.v
     */
    @Test
    @Tag("positive")
    public void mgM013_document() throws Exception {
        validDocument("mgM013.xsd", "mgM013.xml", "mgm013-mgM013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgM013_validationCheck() throws Exception {
        validationCheck("mgM013.xsd", "mgM013.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with 2 elements instant doc has the same element twice.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgM014() throws Exception {
        checkSignature("mgM014.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, more than one child sequences, each of them again have more than one
     * sequence child node, instant XML conform to the declaration
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN001() throws Exception {
        checkSignature("mgN001.xsd");
    }

    /**
     * Legacy test case: mgN001.v
     */
    @Test
    @Tag("positive")
    public void mgN001_document() throws Exception {
        validDocument("mgN001.xsd", "mgN001.xml", "mgn001-mgN001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgN001_validationCheck() throws Exception {
        validationCheck("mgN001.xsd", "mgN001.xml");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, more than one child sequences, each of them again have more than one
     * sequence child node, instant XML doesn't conform to the declaration
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN002() throws Exception {
        checkSignature("mgN002.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, the instant XML has element that are of same local name but
     * different namespace URI than in the element decl
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN003() throws Exception {
        checkSignature("mgN003.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child ( no elements ), in the instant XML
     * document, the sequence appear as (F1, E1, E2, F2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN004() throws Exception {
        checkSignature("mgN004.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, there is no element specified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN005() throws Exception {
        checkSignature("mgN005.xsd");
    }

    /**
     * Legacy test case: mgN005.v
     */
    @Test
    @Tag("positive")
    public void mgN005_document() throws Exception {
        validDocument("mgN005.xsd", "mgN005.xml", "mgn005-mgN005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgN005_validationCheck() throws Exception {
        validationCheck("mgN005.xsd", "mgN005.xml");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, the sequence appear as (E1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN006() throws Exception {
        checkSignature("mgN006.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, the sequence appear as (E1, F1, E2, F2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN007() throws Exception {
        checkSignature("mgN007.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, the sequence appear as (E1, F2, F1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN008() throws Exception {
        checkSignature("mgN008.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, the sequence appear as (F1, F2, E1, E2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN009() throws Exception {
        checkSignature("mgN009.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence as child (E1,E2) (F1,F2), in the instant XML
     * document, the sequence appear as (F1, E1, E2, F2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN010() throws Exception {
        checkSignature("mgN010.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (C1 | C2),
     * in the instant XML document ( E1, F2, C2, D2)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN011() throws Exception {
        checkSignature("mgN011.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (D1 | D2),
     * in the instant XML document ( E1, E2, F1, F2, C1, D1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN012() throws Exception {
        checkSignature("mgN012.xsd");
    }

    /**
     * Legacy test case: mgN012.v
     */
    @Test
    @Tag("positive")
    public void mgN012_document() throws Exception {
        validDocument("mgN012.xsd", "mgN012.xml", "mgn012-mgN012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgN012_validationCheck() throws Exception {
        validationCheck("mgN012.xsd", "mgN012.xml");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (D1 | D2),
     * in the instant XML document ( C1, D1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN013() throws Exception {
        checkSignature("mgN013.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (D1 | D2),
     * in the instant XML document ( C1, F1, D1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN014() throws Exception {
        checkSignature("mgN014.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (D1 | D2),
     * in the instant XML document (D1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN015() throws Exception {
        checkSignature("mgN015.xsd");
    }

    /**
     * TEST :model groups (ALL) : parent is sequence, has 2 sequence (E1, E2) (F1,F2), and 2 choice (C1 | C2) (D1 | D2),
     * in the instant XML document ( no element )
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgN016() throws Exception {
        checkSignature("mgN016.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'complexType', and has minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP039() {
        assertCompilationFails("mgP039.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is part of a complexType, and particles
     * in all has minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP040() {
        assertCompilationFails("mgP040.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', whiche is part of a complexType, and
     * particles in all has minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP041() {
        assertCompilationFails("mgP041.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'extension', which is part of a complexType, and has minOccurs=1,
     * maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP042() {
        assertCompilationFails("mgP042.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'restriction', whiche is part of a complexType, and
     * particles in all has minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP043() {
        assertCompilationFails("mgP043.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is part of a complexType, and particles
     * in all has minOccurs=2, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP049() {
        assertCompilationFails("mgP049.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', whiche is part of a complexType, and
     * particles in all has minOccurs=2, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgP050() {
        assertCompilationFails("mgP050.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' with maxOccurs=0, minOccurs=1,
     */
    @Test
    @Tag("negative")
    public void mgP055() {
        assertCompilationFails("mgP055.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=0, minOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgP056() {
        assertCompilationFails("mgP056.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is NOT part of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP057() {
        assertCompilationFails("mgP057.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', whiche is NOT part of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP058() {
        assertCompilationFails("mgP058.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'extension', whiche is NOT part of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP059() {
        assertCompilationFails("mgP059.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'restriction', whiche is NOT part of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP060() {
        assertCompilationFails("mgP060.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' with maxOccurs=minOccurs=1 , whiche is NOT
     * part of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP061() {
        assertCompilationFails("mgP061.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=minOccurs=1 , whiche is NOT part
     * of a complexType
     */
    @Test
    @Tag("negative")
    public void mgP062() {
        assertCompilationFails("mgP062.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), both under all
     */
    @Test
    @Tag("negative")
    public void mgR001() {
        assertCompilationFails("mgR001.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), both under sequence
     */
    @Test
    @Tag("negative")
    public void mgR002() {
        assertCompilationFails("mgR002.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), both under choice
     */
    @Test
    @Tag("negative")
    public void mgR003() {
        assertCompilationFails("mgR003.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'sequence' inside 'all'
     */
    @Test
    @Tag("negative")
    public void mgR004() {
        assertCompilationFails("mgR004.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'choice' inside 'all'
     */
    @Test
    @Tag("negative")
    public void mgR005() {
        assertCompilationFails("mgR005.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'choice' inside 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR006() {
        assertCompilationFails("mgR006.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'sequence' inside 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR007() {
        assertCompilationFails("mgR007.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'choice' inside 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR008() {
        assertCompilationFails("mgR008.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'sequence' inside 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR009() {
        assertCompilationFails("mgR009.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'sequence' inside 'sequence' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgR010() {
        assertCompilationFails("mgR010.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'choice' inside 'sequence' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgR011() {
        assertCompilationFails("mgR011.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'sequence' inside 'choice' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgR012() {
        assertCompilationFails("mgR012.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'all', one
     * under 'choice' inside 'choice' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgR013() {
        assertCompilationFails("mgR013.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'sequence' inside 'sequence' of 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR014() {
        assertCompilationFails("mgR014.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'choice' inside 'sequence' of 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR015() {
        assertCompilationFails("mgR015.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'sequence' inside 'choice' of 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR016() {
        assertCompilationFails("mgR016.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'sequence',
     * one under 'choice' inside 'choice' of 'sequence'
     */
    @Test
    @Tag("negative")
    public void mgR017() {
        assertCompilationFails("mgR017.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'sequence' inside 'sequence' of 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR018() {
        assertCompilationFails("mgR018.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'choice' inside 'sequence' of 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR019() {
        assertCompilationFails("mgR019.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'sequence' inside 'choice' of 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR020() {
        assertCompilationFails("mgR020.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one under 'choice' inside 'sequence' of 'choice'
     */
    @Test
    @Tag("negative")
    public void mgR021() {
        assertCompilationFails("mgR021.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (different type), one under 'choice',
     * one is from substitution group
     */
    @Test
    @Tag("negative")
    public void mgR022() {
        assertCompilationFails("mgR022.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence must be deterministic:(a (bc | bd))
     */
    @Test
    @Tag("negative")
    public void mgS002() {
        assertCompilationFails("mgS002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence must be deterministic:(a | ab)
     */
    @Test
    @Tag("negative")
    public void mgS003() {
        assertCompilationFails("mgS003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence must be deterministic:((ab) | ( a | b))
     */
    @Test
    @Tag("negative")
    public void mgS004() {
        assertCompilationFails("mgS004.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence must be deterministic:((a, b) | ( ab | b))
     */
    @Test
    @Tag("negative")
    public void mgS005() {
        assertCompilationFails("mgS005.xsd");
    }

    /**
     * TEST :model groups (ALL) : XSD: handling of ALL schema element when ALL has minOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgZ001() throws Exception {
        checkSignature("mgZ001.xsd");
    }

    /**
     * TEST :model groups (ALL) : xs:all in an extended particle should be allowed if the contentType of the base
     * complexType is EMPTY
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgZ002() throws Exception {
        checkSignature("mgZ002.xsd");
    }

    /**
     * TEST :model groups (ALL) : test derivation by ext. with all with base=empty content
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgZ003() throws Exception {
        checkSignature("mgZ003.xsd");
    }

    /**
     * Legacy test case: mgZ003.v
     */
    @Test
    @Tag("positive")
    public void mgZ003_document() throws Exception {
        validDocument("mgZ003.xsd", "mgZ003.xml", "mgz003-mgZ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgZ003_validationCheck() throws Exception {
        validationCheck("mgZ003.xsd", "mgZ003.xml");
    }

    /**
     * TEST :model groups (ALL) : test occurence range of xs:choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgZ004() throws Exception {
        checkSignature("mgZ004.xsd");
    }

    /**
     * Legacy test case: mgZ004.v
     */
    @Test
    @Tag("positive")
    public void mgZ004_document() throws Exception {
        validDocument("mgZ004.xsd", "mgZ004.xml", "mgz004-mgZ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgZ004_validationCheck() throws Exception {
        validationCheck("mgZ004.xsd", "mgZ004.xml");
    }

    /**
     * TEST :model groups (ALL) : XSD: valid schema with ambigous schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgZ005() throws Exception {
        checkSignature("mgZ005.xsd");
    }
}
