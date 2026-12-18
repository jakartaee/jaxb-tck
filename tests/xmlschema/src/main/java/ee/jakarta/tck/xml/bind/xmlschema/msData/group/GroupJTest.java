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
public class GroupJTest extends MultiSchemaTestSupport {

    public GroupJTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ001v() throws Exception {
        checkSignature("groupJ001.xsd");
    }

    /**
     * Legacy test case: groupJ001v.v
     */
    @Test
    @Tag("positive")
    public void groupJ001v_document() throws Exception {
        validDocument("groupJ001.xsd", "groupJ001.xml", "groupj001v-groupJ001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ001v_validationCheck() throws Exception {
        validationCheck("groupJ001.xsd", "groupJ001.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ002v() throws Exception {
        checkSignature("groupJ002.xsd");
    }

    /**
     * Legacy test case: groupJ002v.v
     */
    @Test
    @Tag("positive")
    public void groupJ002v_document() throws Exception {
        validDocument("groupJ002.xsd", "groupJ002.xml", "groupj002v-groupJ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ002v_validationCheck() throws Exception {
        validationCheck("groupJ002.xsd", "groupJ002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ003v() throws Exception {
        checkSignature("groupJ003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ004v() throws Exception {
        checkSignature("groupJ004.xsd");
    }

    /**
     * Legacy test case: groupJ004v.v
     */
    @Test
    @Tag("positive")
    public void groupJ004v_document() throws Exception {
        validDocument("groupJ004.xsd", "groupJ004.xml", "groupj004v-groupJ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ004v_validationCheck() throws Exception {
        validationCheck("groupJ004.xsd", "groupJ004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ005v() throws Exception {
        checkSignature("groupJ005.xsd");
    }

    /**
     * Legacy test case: groupJ005v.v
     */
    @Test
    @Tag("positive")
    public void groupJ005v_document() throws Exception {
        validDocument("groupJ005.xsd", "groupJ005.xml", "groupj005v-groupJ005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ005v_validationCheck() throws Exception {
        validationCheck("groupJ005.xsd", "groupJ005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ006v() throws Exception {
        checkSignature("groupJ006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ007v() throws Exception {
        checkSignature("groupJ007.xsd");
    }

    /**
     * Legacy test case: groupJ007v.v
     */
    @Test
    @Tag("positive")
    public void groupJ007v_document() throws Exception {
        validDocument("groupJ007.xsd", "groupJ007.xml", "groupj007v-groupJ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ007v_validationCheck() throws Exception {
        validationCheck("groupJ007.xsd", "groupJ007.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ008v() throws Exception {
        checkSignature("groupJ008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=0, maxOccurs=99999999999
     */
    @Test
    @Tag("positive")
    public void groupJ009v() {
        assertCompiles("groupJ009.xsd");
    }

    /**
     * Legacy test case: groupJ009v.v
     */
    @Test
    @Tag("positive")
    public void groupJ009v_document() throws Exception {
        validDocument("groupJ009.xsd", "groupJ009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ009v_validationCheck() throws Exception {
        validationCheck("groupJ009.xsd", "groupJ009.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ010v() throws Exception {
        checkSignature("groupJ010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ011v() throws Exception {
        checkSignature("groupJ011.xsd");
    }

    /**
     * Legacy test case: groupJ011v.v
     */
    @Test
    @Tag("positive")
    public void groupJ011v_document() throws Exception {
        validDocument("groupJ011.xsd", "groupJ011.xml", "groupj011v-groupJ011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ011v_validationCheck() throws Exception {
        validationCheck("groupJ011.xsd", "groupJ011.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ012v() throws Exception {
        checkSignature("groupJ012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ013v() throws Exception {
        checkSignature("groupJ013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ014v() throws Exception {
        checkSignature("groupJ014.xsd");
    }

    /**
     * Legacy test case: groupJ014v.v
     */
    @Test
    @Tag("positive")
    public void groupJ014v_document() throws Exception {
        validDocument("groupJ014.xsd", "groupJ014.xml", "groupj014v-groupJ014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ014v_validationCheck() throws Exception {
        validationCheck("groupJ014.xsd", "groupJ014.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ015v() throws Exception {
        checkSignature("groupJ015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ016v() throws Exception {
        checkSignature("groupJ016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ017v() throws Exception {
        checkSignature("groupJ017.xsd");
    }

    /**
     * Legacy test case: groupJ017v.v
     */
    @Test
    @Tag("positive")
    public void groupJ017v_document() throws Exception {
        validDocument("groupJ017.xsd", "groupJ017.xml", "groupj017v-groupJ017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ017v_validationCheck() throws Exception {
        validationCheck("groupJ017.xsd", "groupJ017.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ018v() throws Exception {
        checkSignature("groupJ018.xsd");
    }

    /**
     * Legacy test case: groupJ018v.v
     */
    @Test
    @Tag("positive")
    public void groupJ018v_document() throws Exception {
        validDocument("groupJ018.xsd", "groupJ018.xml", "groupj018v-groupJ018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ018v_validationCheck() throws Exception {
        validationCheck("groupJ018.xsd", "groupJ018.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ019v() throws Exception {
        checkSignature("groupJ019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupJ020() {
        assertCompilationFails("groupJ020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupJ021v() throws Exception {
        checkSignature("groupJ021.xsd");
    }

    /**
     * Legacy test case: groupJ021v.v
     */
    @Test
    @Tag("positive")
    public void groupJ021v_document() throws Exception {
        validDocument("groupJ021.xsd", "groupJ021.xml", "groupj021v-groupJ021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupJ021v_validationCheck() throws Exception {
        validationCheck("groupJ021.xsd", "groupJ021.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupJ022() {
        assertCompilationFails("groupJ022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupJ023() {
        assertCompilationFails("groupJ023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupJ024() {
        assertCompilationFails("groupJ024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is sequence: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupJ025() {
        assertCompilationFails("groupJ025.xsd");
    }
}
