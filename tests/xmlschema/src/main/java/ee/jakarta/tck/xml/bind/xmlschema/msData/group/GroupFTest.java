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
public class GroupFTest extends MultiSchemaTestSupport {

    public GroupFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF001v() throws Exception {
        checkSignature("groupF001.xsd");
    }

    /**
     * Legacy test case: groupF001v.v
     */
    @Test
    @Tag("positive")
    public void groupF001v_document() throws Exception {
        validDocument("groupF001.xsd", "groupF001.xml", "groupf001v-groupF001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF001v_validationCheck() throws Exception {
        validationCheck("groupF001.xsd", "groupF001.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF002v() throws Exception {
        checkSignature("groupF002.xsd");
    }

    /**
     * Legacy test case: groupF002v.v
     */
    @Test
    @Tag("positive")
    public void groupF002v_document() throws Exception {
        validDocument("groupF002.xsd", "groupF002.xml", "groupf002v-groupF002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF002v_validationCheck() throws Exception {
        validationCheck("groupF002.xsd", "groupF002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF003v() throws Exception {
        checkSignature("groupF003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF004v() throws Exception {
        checkSignature("groupF004.xsd");
    }

    /**
     * Legacy test case: groupF004v.v
     */
    @Test
    @Tag("positive")
    public void groupF004v_document() throws Exception {
        validDocument("groupF004.xsd", "groupF004.xml", "groupf004v-groupF004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF004v_validationCheck() throws Exception {
        validationCheck("groupF004.xsd", "groupF004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF005v() throws Exception {
        checkSignature("groupF005.xsd");
    }

    /**
     * Legacy test case: groupF005v.v
     */
    @Test
    @Tag("positive")
    public void groupF005v_document() throws Exception {
        validDocument("groupF005.xsd", "groupF005.xml", "groupf005v-groupF005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF005v_validationCheck() throws Exception {
        validationCheck("groupF005.xsd", "groupF005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF006v() throws Exception {
        checkSignature("groupF006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF007v() throws Exception {
        checkSignature("groupF007.xsd");
    }

    /**
     * Legacy test case: groupF007v.v
     */
    @Test
    @Tag("positive")
    public void groupF007v_document() throws Exception {
        validDocument("groupF007.xsd", "groupF007.xml", "groupf007v-groupF007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF007v_validationCheck() throws Exception {
        validationCheck("groupF007.xsd", "groupF007.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF008v() throws Exception {
        checkSignature("groupF008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=0,
     * maxOccurs=999999999999999999999
     */
    @Test
    @Tag("positive")
    public void groupF009v() {
        assertCompiles("groupF009.xsd");
    }

    /**
     * Legacy test case: groupF009v.v
     */
    @Test
    @Tag("positive")
    public void groupF009v_document() throws Exception {
        validDocument("groupF009.xsd", "groupF009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF009v_validationCheck() throws Exception {
        validationCheck("groupF009.xsd", "groupF009.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF010v() throws Exception {
        checkSignature("groupF010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF011v() throws Exception {
        checkSignature("groupF011.xsd");
    }

    /**
     * Legacy test case: groupF011v.v
     */
    @Test
    @Tag("positive")
    public void groupF011v_document() throws Exception {
        validDocument("groupF011.xsd", "groupF011.xml", "groupf011v-groupF011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF011v_validationCheck() throws Exception {
        validationCheck("groupF011.xsd", "groupF011.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF012v() throws Exception {
        checkSignature("groupF012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF013v() throws Exception {
        checkSignature("groupF013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF014v() throws Exception {
        checkSignature("groupF014.xsd");
    }

    /**
     * Legacy test case: groupF014v.v
     */
    @Test
    @Tag("positive")
    public void groupF014v_document() throws Exception {
        validDocument("groupF014.xsd", "groupF014.xml", "groupf014v-groupF014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF014v_validationCheck() throws Exception {
        validationCheck("groupF014.xsd", "groupF014.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF015v() throws Exception {
        checkSignature("groupF015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF016v() throws Exception {
        checkSignature("groupF016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF017v() throws Exception {
        checkSignature("groupF017.xsd");
    }

    /**
     * Legacy test case: groupF017v.v
     */
    @Test
    @Tag("positive")
    public void groupF017v_document() throws Exception {
        validDocument("groupF017.xsd", "groupF017.xml", "groupf017v-groupF017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF017v_validationCheck() throws Exception {
        validationCheck("groupF017.xsd", "groupF017.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF018v() throws Exception {
        checkSignature("groupF018.xsd");
    }

    /**
     * Legacy test case: groupF018v.v
     */
    @Test
    @Tag("positive")
    public void groupF018v_document() throws Exception {
        validDocument("groupF018.xsd", "groupF018.xml", "groupf018v-groupF018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF018v_validationCheck() throws Exception {
        validationCheck("groupF018.xsd", "groupF018.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF019v() throws Exception {
        checkSignature("groupF019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupF020() {
        assertCompilationFails("groupF020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupF021v() throws Exception {
        checkSignature("groupF021.xsd");
    }

    /**
     * Legacy test case: groupF021v.v
     */
    @Test
    @Tag("positive")
    public void groupF021v_document() throws Exception {
        validDocument("groupF021.xsd", "groupF021.xml", "groupf021v-groupF021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupF021v_validationCheck() throws Exception {
        validationCheck("groupF021.xsd", "groupF021.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupF022() {
        assertCompilationFails("groupF022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupF023() {
        assertCompilationFails("groupF023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupF024() {
        assertCompilationFails("groupF024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is extension: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupF025() {
        assertCompilationFails("groupF025.xsd");
    }
}
