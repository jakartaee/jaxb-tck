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
public class GroupLTest extends MultiSchemaTestSupport {

    public GroupLTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL001v() throws Exception {
        checkSignature("groupL001.xsd");
    }

    /**
     * Legacy test case: groupL001v.v
     */
    @Test
    @Tag("positive")
    public void groupL001v_document() throws Exception {
        validDocument("groupL001.xsd", "groupL001.xml", "groupl001v-groupL001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL001v_validationCheck() throws Exception {
        validationCheck("groupL001.xsd", "groupL001.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL002v() throws Exception {
        checkSignature("groupL002.xsd");
    }

    /**
     * Legacy test case: groupL002v.v
     */
    @Test
    @Tag("positive")
    public void groupL002v_document() throws Exception {
        validDocument("groupL002.xsd", "groupL002.xml", "groupl002v-groupL002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL002v_validationCheck() throws Exception {
        validationCheck("groupL002.xsd", "groupL002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL003v() throws Exception {
        checkSignature("groupL003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL004v() throws Exception {
        checkSignature("groupL004.xsd");
    }

    /**
     * Legacy test case: groupL004v.v
     */
    @Test
    @Tag("positive")
    public void groupL004v_document() throws Exception {
        validDocument("groupL004.xsd", "groupL004.xml", "groupl004v-groupL004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL004v_validationCheck() throws Exception {
        validationCheck("groupL004.xsd", "groupL004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL005v() throws Exception {
        checkSignature("groupL005.xsd");
    }

    /**
     * Legacy test case: groupL005v.v
     */
    @Test
    @Tag("positive")
    public void groupL005v_document() throws Exception {
        validDocument("groupL005.xsd", "groupL005.xml", "groupl005v-groupL005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL005v_validationCheck() throws Exception {
        validationCheck("groupL005.xsd", "groupL005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL006v() throws Exception {
        checkSignature("groupL006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL007() throws Exception {
        checkSignature("groupL007.xsd");
    }

    /**
     * Legacy test case: groupL007.v
     */
    @Test
    @Tag("positive")
    public void groupL007_document() throws Exception {
        validDocument("groupL007.xsd", "groupL007.xml", "groupl007-groupL007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL007_validationCheck() throws Exception {
        validationCheck("groupL007.xsd", "groupL007.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL008v() throws Exception {
        checkSignature("groupL008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=0, maxOccurs=999999999
     */
    @Test
    @Tag("positive")
    public void groupL009v() {
        assertCompiles("groupL009.xsd");
    }

    /**
     * Legacy test case: groupL009v.v
     */
    @Test
    @Tag("positive")
    public void groupL009v_document() throws Exception {
        validDocument("groupL009.xsd", "groupL009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL009v_validationCheck() throws Exception {
        validationCheck("groupL009.xsd", "groupL009.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL010v() throws Exception {
        checkSignature("groupL010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL011v() throws Exception {
        checkSignature("groupL011.xsd");
    }

    /**
     * Legacy test case: groupL011v.v
     */
    @Test
    @Tag("positive")
    public void groupL011v_document() throws Exception {
        validDocument("groupL011.xsd", "groupL011.xml", "groupl011v-groupL011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL011v_validationCheck() throws Exception {
        validationCheck("groupL011.xsd", "groupL011.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL012v() throws Exception {
        checkSignature("groupL012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL013v() throws Exception {
        checkSignature("groupL013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL014v() throws Exception {
        checkSignature("groupL014.xsd");
    }

    /**
     * Legacy test case: groupL014v.v
     */
    @Test
    @Tag("positive")
    public void groupL014v_document() throws Exception {
        validDocument("groupL014.xsd", "groupL014.xml", "groupl014v-groupL014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL014v_validationCheck() throws Exception {
        validationCheck("groupL014.xsd", "groupL014.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL015v() throws Exception {
        checkSignature("groupL015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL016v() throws Exception {
        checkSignature("groupL016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL017v() throws Exception {
        checkSignature("groupL017.xsd");
    }

    /**
     * Legacy test case: groupL017v.v
     */
    @Test
    @Tag("positive")
    public void groupL017v_document() throws Exception {
        validDocument("groupL017.xsd", "groupL017.xml", "groupl017v-groupL017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL017v_validationCheck() throws Exception {
        validationCheck("groupL017.xsd", "groupL017.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL018v() throws Exception {
        checkSignature("groupL018.xsd");
    }

    /**
     * Legacy test case: groupL018v.v
     */
    @Test
    @Tag("positive")
    public void groupL018v_document() throws Exception {
        validDocument("groupL018.xsd", "groupL018.xml", "groupl018v-groupL018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL018v_validationCheck() throws Exception {
        validationCheck("groupL018.xsd", "groupL018.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL019v() throws Exception {
        checkSignature("groupL019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupL020() {
        assertCompilationFails("groupL020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupL021v() throws Exception {
        checkSignature("groupL021.xsd");
    }

    /**
     * Legacy test case: groupL021v.v
     */
    @Test
    @Tag("positive")
    public void groupL021v_document() throws Exception {
        validDocument("groupL021.xsd", "groupL021.xml", "groupl021v-groupL021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupL021v_validationCheck() throws Exception {
        validationCheck("groupL021.xsd", "groupL021.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupL022() {
        assertCompilationFails("groupL022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupL023() {
        assertCompilationFails("groupL023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupL024() {
        assertCompilationFails("groupL024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is choice: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupL025() {
        assertCompilationFails("groupL025.xsd");
    }
}
