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
public class GroupHTest extends MultiSchemaTestSupport {

    public GroupHTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.group");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH001v() throws Exception {
        checkSignature("groupH001.xsd");
    }

    /**
     * Legacy test case: groupH001v.v
     */
    @Test
    @Tag("positive")
    public void groupH001v_document() throws Exception {
        validDocument("groupH001.xsd", "groupH001.xml", "grouph001v-groupH001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH001v_validationCheck() throws Exception {
        validationCheck("groupH001.xsd", "groupH001.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH002v() throws Exception {
        checkSignature("groupH002.xsd");
    }

    /**
     * Legacy test case: groupH002v.v
     */
    @Test
    @Tag("positive")
    public void groupH002v_document() throws Exception {
        validDocument("groupH002.xsd", "groupH002.xml", "grouph002v-groupH002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH002v_validationCheck() throws Exception {
        validationCheck("groupH002.xsd", "groupH002.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH003v() throws Exception {
        checkSignature("groupH003.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH004v() throws Exception {
        checkSignature("groupH004.xsd");
    }

    /**
     * Legacy test case: groupH004v.v
     */
    @Test
    @Tag("positive")
    public void groupH004v_document() throws Exception {
        validDocument("groupH004.xsd", "groupH004.xml", "grouph004v-groupH004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH004v_validationCheck() throws Exception {
        validationCheck("groupH004.xsd", "groupH004.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH005v() throws Exception {
        checkSignature("groupH005.xsd");
    }

    /**
     * Legacy test case: groupH005v.v
     */
    @Test
    @Tag("positive")
    public void groupH005v_document() throws Exception {
        validDocument("groupH005.xsd", "groupH005.xml", "grouph005v-groupH005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH005v_validationCheck() throws Exception {
        validationCheck("groupH005.xsd", "groupH005.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH006v() throws Exception {
        checkSignature("groupH006.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupH007v() {
        assertCompilationFails("groupH007.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH008v() throws Exception {
        checkSignature("groupH008.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=0,
     * maxOccurs=999999999999999
     */
    @Test
    @Tag("positive")
    public void groupH009v() {
        assertCompiles("groupH009.xsd");
    }

    /**
     * Legacy test case: groupH009v.v
     */
    @Test
    @Tag("positive")
    public void groupH009v_document() throws Exception {
        validDocument("groupH009.xsd", "groupH009.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH009v_validationCheck() throws Exception {
        validationCheck("groupH009.xsd", "groupH009.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH010v() throws Exception {
        checkSignature("groupH010.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH011v() throws Exception {
        checkSignature("groupH011.xsd");
    }

    /**
     * Legacy test case: groupH011v.v
     */
    @Test
    @Tag("positive")
    public void groupH011v_document() throws Exception {
        validDocument("groupH011.xsd", "groupH011.xml", "grouph011v-groupH011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH011v_validationCheck() throws Exception {
        validationCheck("groupH011.xsd", "groupH011.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH012v() throws Exception {
        checkSignature("groupH012.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH013v() throws Exception {
        checkSignature("groupH013.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH014v() throws Exception {
        checkSignature("groupH014.xsd");
    }

    /**
     * Legacy test case: groupH014v.v
     */
    @Test
    @Tag("positive")
    public void groupH014v_document() throws Exception {
        validDocument("groupH014.xsd", "groupH014.xml", "grouph014v-groupH014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH014v_validationCheck() throws Exception {
        validationCheck("groupH014.xsd", "groupH014.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH015v() throws Exception {
        checkSignature("groupH015.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH016v() throws Exception {
        checkSignature("groupH016.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH017v() throws Exception {
        checkSignature("groupH017.xsd");
    }

    /**
     * Legacy test case: groupH017v.v
     */
    @Test
    @Tag("positive")
    public void groupH017v_document() throws Exception {
        validDocument("groupH017.xsd", "groupH017.xml", "grouph017v-groupH017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH017v_validationCheck() throws Exception {
        validationCheck("groupH017.xsd", "groupH017.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH018v() throws Exception {
        checkSignature("groupH018.xsd");
    }

    /**
     * Legacy test case: groupH018v.v
     */
    @Test
    @Tag("positive")
    public void groupH018v_document() throws Exception {
        validDocument("groupH018.xsd", "groupH018.xml", "grouph018v-groupH018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void groupH018v_validationCheck() throws Exception {
        validationCheck("groupH018.xsd", "groupH018.xml");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void groupH019v() throws Exception {
        checkSignature("groupH019.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupH020() {
        assertCompilationFails("groupH020.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void groupH021v() {
        assertCompilationFails("groupH021.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void groupH022() {
        assertCompilationFails("groupH022.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void groupH023() {
        assertCompilationFails("groupH023.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupH024() {
        assertCompilationFails("groupH024.xsd");
    }

    /**
     * TEST :Syntax Checking (id, ref) : parent is restriction: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void groupH025() {
        assertCompilationFails("groupH025.xsd");
    }
}
