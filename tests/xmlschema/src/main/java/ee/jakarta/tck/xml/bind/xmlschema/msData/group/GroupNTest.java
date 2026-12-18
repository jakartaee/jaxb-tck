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
public class GroupNTest extends MultiSchemaTestSupport {

    public GroupNTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN001v() throws Exception {
        checkSignature("groupN001.xsd");
    }

    /**
     * Legacy test case: groupN001v.v
     */
    @Test
    @Tag("positive")
    public void groupN001v_document() throws Exception {
        validDocument("groupN001.xsd", "groupN001.xml", "groupn001v-groupN001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN001v_validationCheck() throws Exception {
        validationCheck("groupN001.xsd", "groupN001.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN002v() throws Exception {
        checkSignature("groupN002.xsd");
    }

    /**
     * Legacy test case: groupN002v.v
     */
    @Test
    @Tag("positive")
    public void groupN002v_document() throws Exception {
        validDocument("groupN002.xsd", "groupN002.xml", "groupn002v-groupN002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN002v_validationCheck() throws Exception {
        validationCheck("groupN002.xsd", "groupN002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN003v() throws Exception {
        checkSignature("groupN003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN004v() throws Exception {
        checkSignature("groupN004.xsd");
    }

    /**
     * Legacy test case: groupN004v.v
     */
    @Test
    @Tag("positive")
    public void groupN004v_document() throws Exception {
        validDocument("groupN004.xsd", "groupN004.xml", "groupn004v-groupN004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN004v_validationCheck() throws Exception {
        validationCheck("groupN004.xsd", "groupN004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN005v() throws Exception {
        checkSignature("groupN005.xsd");
    }

    /**
     * Legacy test case: groupN005v.v
     */
    @Test
    @Tag("positive")
    public void groupN005v_document() throws Exception {
        validDocument("groupN005.xsd", "groupN005.xml", "groupn005v-groupN005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN005v_validationCheck() throws Exception {
        validationCheck("groupN005.xsd", "groupN005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN006v() throws Exception {
        checkSignature("groupN006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN007v() throws Exception {
        checkSignature("groupN007.xsd");
    }

    /**
     * Legacy test case: groupN007v.v
     */
    @Test
    @Tag("positive")
    public void groupN007v_document() throws Exception {
        validDocument("groupN007.xsd", "groupN007.xml", "groupn007v-groupN007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN007v_validationCheck() throws Exception {
        validationCheck("groupN007.xsd", "groupN007.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN008v() throws Exception {
        checkSignature("groupN008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=0,
     * maxOccurs=999999999
     */
    @Test
    @Tag("positive")
    public void groupN009v() {
        assertCompiles("groupN009.xsd");
    }

    /**
     * Legacy test case: groupN009v.v
     */
    @Test
    @Tag("positive")
    public void groupN009v_document() throws Exception {
        validDocument("groupN009.xsd", "groupN009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN009v_validationCheck() throws Exception {
        validationCheck("groupN009.xsd", "groupN009.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN010v() throws Exception {
        checkSignature("groupN010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN011v() throws Exception {
        checkSignature("groupN011.xsd");
    }

    /**
     * Legacy test case: groupN011v.v
     */
    @Test
    @Tag("positive")
    public void groupN011v_document() throws Exception {
        validDocument("groupN011.xsd", "groupN011.xml", "groupn011v-groupN011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN011v_validationCheck() throws Exception {
        validationCheck("groupN011.xsd", "groupN011.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN012v() throws Exception {
        checkSignature("groupN012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN013v() throws Exception {
        checkSignature("groupN013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN014v() throws Exception {
        checkSignature("groupN014.xsd");
    }

    /**
     * Legacy test case: groupN014v.v
     */
    @Test
    @Tag("positive")
    public void groupN014v_document() throws Exception {
        validDocument("groupN014.xsd", "groupN014.xml", "groupn014v-groupN014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN014v_validationCheck() throws Exception {
        validationCheck("groupN014.xsd", "groupN014.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN015v() throws Exception {
        checkSignature("groupN015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN016v() throws Exception {
        checkSignature("groupN016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN017v() throws Exception {
        checkSignature("groupN017.xsd");
    }

    /**
     * Legacy test case: groupN017v.v
     */
    @Test
    @Tag("positive")
    public void groupN017v_document() throws Exception {
        validDocument("groupN017.xsd", "groupN017.xml", "groupn017v-groupN017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN017v_validationCheck() throws Exception {
        validationCheck("groupN017.xsd", "groupN017.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN018v() throws Exception {
        checkSignature("groupN018.xsd");
    }

    /**
     * Legacy test case: groupN018v.v
     */
    @Test
    @Tag("positive")
    public void groupN018v_document() throws Exception {
        validDocument("groupN018.xsd", "groupN018.xml", "groupn018v-groupN018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN018v_validationCheck() throws Exception {
        validationCheck("groupN018.xsd", "groupN018.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN019v() throws Exception {
        checkSignature("groupN019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupN020() {
        assertCompilationFails("groupN020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupN021v() throws Exception {
        checkSignature("groupN021.xsd");
    }

    /**
     * Legacy test case: groupN021v.v
     */
    @Test
    @Tag("positive")
    public void groupN021v_document() throws Exception {
        validDocument("groupN021.xsd", "groupN021.xml", "groupn021v-groupN021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupN021v_validationCheck() throws Exception {
        validationCheck("groupN021.xsd", "groupN021.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupN022() {
        assertCompilationFails("groupN022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupN023() {
        assertCompilationFails("groupN023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupN024() {
        assertCompilationFails("groupN024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is complexType: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupN025() {
        assertCompilationFails("groupN025.xsd");
    }
}
