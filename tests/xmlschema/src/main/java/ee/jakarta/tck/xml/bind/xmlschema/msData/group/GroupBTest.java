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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/group/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cModel_Group_Definitions">cModel_Group_Definitions</a>
 */
public class GroupBTest extends MultiSchemaTestSupport {

    public GroupBTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: (ref is not allowed on top level), parent is schema, ref='global group'
     */
    @Test
    @Tag("negative")
    public void groupB001() {
        assertCompilationFails("groupB001.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is extension, ref='global group'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB002v() throws Exception {
        checkSignature("groupB002.xsd");
    }

    /**
     * Legacy test case: groupB002v.v
     */
    @Test
    @Tag("positive")
    public void groupB002v_document() throws Exception {
        validDocument("groupB002.xsd", "groupB002.xml", "groupb002v-groupB002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB002v_validationCheck() throws Exception {
        validationCheck("groupB002.xsd", "groupB002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is restriction, ref='global group'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB003v() throws Exception {
        checkSignature("groupB003.xsd");
    }

    /**
     * Legacy test case: groupB003v.v
     */
    @Test
    @Tag("positive")
    public void groupB003v_document() throws Exception {
        validDocument("groupB003.xsd", "groupB003.xml", "groupb003v-groupB003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB003v_validationCheck() throws Exception {
        validationCheck("groupB003.xsd", "groupB003.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is sequence, ref='global group'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB004v() throws Exception {
        checkSignature("groupB004.xsd");
    }

    /**
     * Legacy test case: groupB004v.v
     */
    @Test
    @Tag("positive")
    public void groupB004v_document() throws Exception {
        validDocument("groupB004.xsd", "groupB004.xml", "groupb004v-groupB004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB004v_validationCheck() throws Exception {
        validationCheck("groupB004.xsd", "groupB004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is choice, ref='global group'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB005v() throws Exception {
        checkSignature("groupB005.xsd");
    }

    /**
     * Legacy test case: groupB005v.v
     */
    @Test
    @Tag("positive")
    public void groupB005v_document() throws Exception {
        validDocument("groupB005.xsd", "groupB005.xml", "groupb005v-groupB005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB005v_validationCheck() throws Exception {
        validationCheck("groupB005.xsd", "groupB005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is complexType, ref='global group'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB006v() throws Exception {
        checkSignature("groupB006.xsd");
    }

    /**
     * Legacy test case: groupB006v.v
     */
    @Test
    @Tag("positive")
    public void groupB006v_document() throws Exception {
        validDocument("groupB006.xsd", "groupB006.xml", "groupb006v-groupB006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB006v_validationCheck() throws Exception {
        validationCheck("groupB006.xsd", "groupB006.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: (ref is not allowed on top level), parent is redefine, ref='global
     * group'
     */
    @Test
    @Tag("negative")
    public void groupB007() {
        assertCompilationFails("groupB007.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is extension, ref='global attributeGroup'
     */
    @Test
    @Tag("negative")
    public void groupB008() {
        assertCompilationFails("groupB008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is extension, ref='global group from imported xsd"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB009v() throws Exception {
        checkSignature("groupB009.xsd");
    }

    /**
     * Legacy test case: groupB009v.v
     */
    @Test
    @Tag("positive")
    public void groupB009v_document() throws Exception {
        validDocument("groupB009.xsd", "groupB009.xml", "groupb009v-groupB009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB009v_validationCheck() throws Exception {
        validationCheck(List.of("groupB009.xsd"), "groupB009.xml", "groupB009.xsd", "groupB009.imp");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is extension, ref='global group from included xsd"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB010v() throws Exception {
        checkSignature("groupB010.xsd");
    }

    /**
     * Legacy test case: groupB010v.v
     */
    @Test
    @Tag("positive")
    public void groupB010v_document() throws Exception {
        validDocument("groupB010.xsd", "groupB010.xml", "groupb010v-groupB010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupB010v_validationCheck() throws Exception {
        validationCheck(List.of("groupB010.xsd"), "groupB010.xml", "groupB010.xsd", "groupB010.imp");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref:, parent is extension, ref='global complexType'
     */
    @Test
    @Tag("negative")
    public void groupB011() {
        assertCompilationFails("groupB011.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: circular ref is not allowed out side of redefine, parent is sequence,
     * ref='the root parent group's name'
     */
    @Test
    @Tag("negative")
    public void groupB012() {
        assertCompilationFails("groupB012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: circular ref is not allowed out side of redefine, parent is choice,
     * ref='the root parent group's name'
     */
    @Test
    @Tag("negative")
    public void groupB013() {
        assertCompilationFails("groupB013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: circular ref is not allowed out side of redefine, parent is extension,
     * ref='the root parent group's name'
     */
    @Test
    @Tag("negative")
    public void groupB014() {
        assertCompilationFails("groupB014.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: circular ref is not allowed out side of redefine, parent is
     * restriction, ref='the root parent group's name'
     */
    @Test
    @Tag("negative")
    public void groupB015() {
        assertCompilationFails("groupB015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: circular ref is not allowed out side of redefine, parent is
     * restriction, reference a global group 'A', which has a choice that reference another globle group 'B', which as a
     * sequence that reference 'A'
     */
    @Test
    @Tag("negative")
    public void groupB016() {
        assertCompilationFails("groupB016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test ref: reference a global group to restrict another complex type (a,b) to (a),
     * parent is restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB017() throws Exception {
        checkSignature("groupB017.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test that circular reference is allowed in redefines
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupB018() throws Exception {
        checkSignature("groupB018.xsd");
    }
}
