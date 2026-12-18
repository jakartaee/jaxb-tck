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

package ee.jakarta.tck.xml.bind.xmlschema.msData.group;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/group/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cModel_Group_Definitions">cModel_Group_Definitions</a>
 */
public class GroupOTest extends MultiSchemaTestSupport {

    public GroupOTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation, one annotation as child node
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO001() throws Exception {
        checkSignature("groupO001.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation, two annotation as child nodes
     */
    @Test
    @Tag("negative")
    public void groupO002() {
        assertCompilationFails("groupO002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation must be the first node if present, two children,
     * sequence follow by annotation
     */
    @Test
    @Tag("negative")
    public void groupO003() {
        assertCompilationFails("groupO003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO004v() throws Exception {
        checkSignature("groupO004.xsd");
    }

    /**
     * Legacy test case: groupO004v.v
     */
    @Test
    @Tag("positive")
    public void groupO004v_document() throws Exception {
        validDocument("groupO004.xsd", "groupO004.xml", "groupo004v-groupO004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupO004v_validationCheck() throws Exception {
        validationCheck("groupO004.xsd", "groupO004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: (xml instant is invalid) annotation follow by all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO005v() throws Exception {
        checkSignature("groupO005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO006v() throws Exception {
        checkSignature("groupO006.xsd");
    }

    /**
     * Legacy test case: groupO006v.v
     */
    @Test
    @Tag("positive")
    public void groupO006v_document() throws Exception {
        validDocument("groupO006.xsd", "groupO006.xml", "groupo006v-groupO006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupO006v_validationCheck() throws Exception {
        validationCheck("groupO006.xsd", "groupO006.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: (xml instant is invalid) annotation follow by choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO007v() throws Exception {
        checkSignature("groupO007.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO008v() throws Exception {
        checkSignature("groupO008.xsd");
    }

    /**
     * Legacy test case: groupO008v.v
     */
    @Test
    @Tag("positive")
    public void groupO008v_document() throws Exception {
        validDocument("groupO008.xsd", "groupO008.xml", "groupo008v-groupO008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupO008v_validationCheck() throws Exception {
        validationCheck("groupO008.xsd", "groupO008.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: (xml instant is invalid) annotation follow by sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO009v() throws Exception {
        checkSignature("groupO009.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by element
     */
    @Test
    @Tag("negative")
    public void groupO010() {
        assertCompilationFails("groupO010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by complexType
     */
    @Test
    @Tag("negative")
    public void groupO011() {
        assertCompilationFails("groupO011.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by simpleType
     */
    @Test
    @Tag("negative")
    public void groupO012() {
        assertCompilationFails("groupO012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: annotation follow by attribute decl
     */
    @Test
    @Tag("negative")
    public void groupO013() {
        assertCompilationFails("groupO013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: child node is a sequence with a child group, which has another
     * sequence with a child group, which has another choice with a child group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupO014() throws Exception {
        checkSignature("groupO014.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), all follow by choice
     */
    @Test
    @Tag("negative")
    public void groupO015() {
        assertCompilationFails("groupO015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), all follow by sequence
     */
    @Test
    @Tag("negative")
    public void groupO016() {
        assertCompilationFails("groupO016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), choice follow by
     * sequence
     */
    @Test
    @Tag("negative")
    public void groupO017() {
        assertCompilationFails("groupO017.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), sequence follow by all
     */
    @Test
    @Tag("negative")
    public void groupO018() {
        assertCompilationFails("groupO018.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), choice follow by all
     */
    @Test
    @Tag("negative")
    public void groupO019() {
        assertCompilationFails("groupO019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), all follow by all
     */
    @Test
    @Tag("negative")
    public void groupO020() {
        assertCompilationFails("groupO020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), choice follow by
     * choice
     */
    @Test
    @Tag("negative")
    public void groupO021() {
        assertCompilationFails("groupO021.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test content: only one is allow (all | choice | sequence), sequence follow by
     * sequence
     */
    @Test
    @Tag("negative")
    public void groupO022() {
        assertCompilationFails("groupO022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test parent: parent is simpleType
     */
    @Test
    @Tag("negative")
    public void groupO023() {
        assertCompilationFails("groupO023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test parent: parent is element
     */
    @Test
    @Tag("negative")
    public void groupO024() {
        assertCompilationFails("groupO024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test parent: parent is attributeGroup
     */
    @Test
    @Tag("negative")
    public void groupO025() {
        assertCompilationFails("groupO025.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test parent: parent is any
     */
    @Test
    @Tag("negative")
    public void groupO026() {
        assertCompilationFails("groupO026.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test parent: parent is group
     */
    @Test
    @Tag("negative")
    public void groupO027() {
        assertCompilationFails("groupO027.xsd");
    }
}
