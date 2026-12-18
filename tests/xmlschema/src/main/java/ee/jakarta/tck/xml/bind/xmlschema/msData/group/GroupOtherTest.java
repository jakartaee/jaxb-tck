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
public class GroupOtherTest extends MultiSchemaTestSupport {

    public GroupOtherTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id: two global groups with same id
     */
    @Test
    @Tag("negative")
    public void groupA003() {
        assertCompilationFails("groupA003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id: two groups with same id, one from global, one inside a complexType
     */
    @Test
    @Tag("negative")
    public void groupA004() {
        assertCompilationFails("groupA004.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id: two groups with same id, one from complexType, one inside choice
     */
    @Test
    @Tag("negative")
    public void groupA005() {
        assertCompilationFails("groupA005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id: two groups with same id, one from imported xsd and the other from
     * included xsd
     */
    @Test
    @Tag("negative")
    public void groupA008() {
        assertCompilationFails("groupA008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id:, id=''
     */
    @Test
    @Tag("negative")
    public void groupA009() {
        assertCompilationFails("groupA009.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id:, id='1'
     */
    @Test
    @Tag("negative")
    public void groupA010() {
        assertCompilationFails("groupA010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test id:, id='a:b'
     */
    @Test
    @Tag("negative")
    public void groupA012() {
        assertCompilationFails("groupA012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: two global groups with same name
     */
    @Test
    @Tag("negative")
    public void groupC001() {
        assertCompilationFails("groupC001.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: group without an name
     */
    @Test
    @Tag("negative")
    public void groupC002() {
        assertCompilationFails("groupC002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: two groups with same name, one from global one from redefine
     */
    @Test
    @Tag("negative")
    public void groupC003() {
        assertCompilationFails("groupC003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: name attribute is only allowed in toplevel, parent is extension
     */
    @Test
    @Tag("negative")
    public void groupC004() {
        assertCompilationFails("groupC004.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: name attribute is only allowed in toplevel, parent is restriction
     */
    @Test
    @Tag("negative")
    public void groupC005() {
        assertCompilationFails("groupC005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: name attribute is only allowed in toplevel, parent is sequence
     */
    @Test
    @Tag("negative")
    public void groupC006() {
        assertCompilationFails("groupC006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: name attribute is only allowed in toplevel, parent is choice
     */
    @Test
    @Tag("negative")
    public void groupC007() {
        assertCompilationFails("groupC007.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name: name attribute is only allowed in toplevel, parent is complexType
     */
    @Test
    @Tag("negative")
    public void groupC008() {
        assertCompilationFails("groupC008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name:, name=''
     */
    @Test
    @Tag("negative")
    public void groupC009() {
        assertCompilationFails("groupC009.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name:, name='1'
     */
    @Test
    @Tag("negative")
    public void groupC010() {
        assertCompilationFails("groupC010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name:, name='xmlns'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupC011() throws Exception {
        checkSignature("groupC011.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test name:, name='a:b'
     */
    @Test
    @Tag("negative")
    public void groupC012() {
        assertCompilationFails("groupC012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test particles: parent is schema can't have minOccurs, minOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupD001() {
        assertCompilationFails("groupD001.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test particles: parent is redefine can't have minOccurs, minOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupD002() {
        assertCompilationFails("groupD002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test particles: parent is schema can't have maxOccurs, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupD003() {
        assertCompilationFails("groupD003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : Test particles: parent is redefine can't have maxOccurs, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupD004() {
        assertCompilationFails("groupD004.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: check that maxOccurs default is 1, minOccurs=2,
     * maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void groupE002() {
        assertCompilationFails("groupE002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: check that minOccurs default is 1, elements in instant XML =
     * 0, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupE003v() throws Exception {
        checkSignature("groupE003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: check that minOccurs default is 1, elements in instant XML =
     * 1, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupE004v() throws Exception {
        checkSignature("groupE004.xsd");
    }

    /**
     * Legacy test case: groupE004v.v
     */
    @Test
    @Tag("positive")
    public void groupE004v_document() throws Exception {
        validDocument("groupE004.xsd", "groupE004.xml", "groupe004v-groupE004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupE004v_validationCheck() throws Exception {
        validationCheck("groupE004.xsd", "groupE004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: check that maxOccurs default is 1, elements in instant XML =
     * 2, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupE005v() throws Exception {
        checkSignature("groupE005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: check that maxOccurs default is 1, minOccurs=2,
     * maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void groupG002() {
        assertCompilationFails("groupG002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: check that minOccurs default is 1, elements in instant XML
     * = 0, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupG003v() throws Exception {
        checkSignature("groupG003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: check that minOccurs default is 1, elements in instant XML
     * = 1, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupG004v() throws Exception {
        checkSignature("groupG004.xsd");
    }

    /**
     * Legacy test case: groupG004v.v
     */
    @Test
    @Tag("positive")
    public void groupG004v_document() throws Exception {
        validDocument("groupG004.xsd", "groupG004.xml", "groupg004v-groupG004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupG004v_validationCheck() throws Exception {
        validationCheck("groupG004.xsd", "groupG004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: check that maxOccurs default is 1, elements in instant XML
     * = 2, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupG005v() throws Exception {
        checkSignature("groupG005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: check that maxOccurs default is 1, minOccurs=2,
     * maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void groupI002() {
        assertCompilationFails("groupI002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: check that minOccurs default is 1, elements in instant XML =
     * 0, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupI003v() throws Exception {
        checkSignature("groupI003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: check that minOccurs default is 1, elements in instant XML =
     * 1, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupI004v() throws Exception {
        checkSignature("groupI004.xsd");
    }

    /**
     * Legacy test case: groupI004v.v
     */
    @Test
    @Tag("positive")
    public void groupI004v_document() throws Exception {
        validDocument("groupI004.xsd", "groupI004.xml", "groupi004v-groupI004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupI004v_validationCheck() throws Exception {
        validationCheck("groupI004.xsd", "groupI004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: check that maxOccurs default is 1, elements in instant XML =
     * 2, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupI005v() throws Exception {
        checkSignature("groupI005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: check that maxOccurs default is 1, minOccurs=2,
     * maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void groupK002() {
        assertCompilationFails("groupK002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: check that minOccurs default is 1, elements in instant XML = 0,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupK003v() throws Exception {
        checkSignature("groupK003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: check that minOccurs default is 1, elements in instant XML = 1,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupK004v() throws Exception {
        checkSignature("groupK004.xsd");
    }

    /**
     * Legacy test case: groupK004v.v
     */
    @Test
    @Tag("positive")
    public void groupK004v_document() throws Exception {
        validDocument("groupK004.xsd", "groupK004.xml", "groupk004v-groupK004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupK004v_validationCheck() throws Exception {
        validationCheck("groupK004.xsd", "groupK004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: check that maxOccurs default is 1, elements in instant XML = 2,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupK005v() throws Exception {
        checkSignature("groupK005.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: check that maxOccurs default is 1, minOccurs=2,
     * maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void groupM002() {
        assertCompilationFails("groupM002.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: check that minOccurs default is 1, elements in instant XML
     * = 0, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupM003v() throws Exception {
        checkSignature("groupM003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: check that minOccurs default is 1, elements in instant XML
     * = 1, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupM004v() throws Exception {
        checkSignature("groupM004.xsd");
    }

    /**
     * Legacy test case: groupM004v.v
     */
    @Test
    @Tag("positive")
    public void groupM004v_document() throws Exception {
        validDocument("groupM004.xsd", "groupM004.xml", "groupm004v-groupM004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupM004v_validationCheck() throws Exception {
        validationCheck("groupM004.xsd", "groupM004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: check that maxOccurs default is 1, elements in instant XML
     * = 2, minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupM005v() throws Exception {
        checkSignature("groupM005.xsd");
    }
}
