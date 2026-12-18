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
public class MgATest extends MultiSchemaTestSupport {

    public MgATest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : all: id, id="foo"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgA001() throws Exception {
        checkSignature("mgA001.xsd");
    }

    /**
     * Legacy test case: mgA001.v
     */
    @Test
    @Tag("positive")
    public void mgA001_document() throws Exception {
        validDocument("mgA001.xsd", "mgA001.xml", "mga001-mgA001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgA001_validationCheck() throws Exception {
        validationCheck("mgA001.xsd", "mgA001.xml");
    }

    /**
     * TEST :model groups (ALL) : all: id, id=""
     */
    @Test
    @Tag("negative")
    public void mgA002() {
        assertCompilationFails("mgA002.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, id="0"
     */
    @Test
    @Tag("negative")
    public void mgA003() {
        assertCompilationFails("mgA003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, id="-999"
     */
    @Test
    @Tag("negative")
    public void mgA004() {
        assertCompilationFails("mgA004.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, id="a:b"
     */
    @Test
    @Tag("negative")
    public void mgA005() {
        assertCompilationFails("mgA005.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from complexType, one from restriction
     */
    @Test
    @Tag("negative")
    public void mgA006() {
        assertCompilationFails("mgA006.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from complexType, one from extension
     */
    @Test
    @Tag("negative")
    public void mgA007() {
        assertCompilationFails("mgA007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from complexType, one from group
     */
    @Test
    @Tag("negative")
    public void mgA008() {
        assertCompilationFails("mgA008.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from restriction, one from extension
     */
    @Test
    @Tag("negative")
    public void mgA009() {
        assertCompilationFails("mgA009.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from restriction, one from group
     */
    @Test
    @Tag("negative")
    public void mgA010() {
        assertCompilationFails("mgA010.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, one from extension, one from group
     */
    @Test
    @Tag("negative")
    public void mgA011() {
        assertCompilationFails("mgA011.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: id, two 'all' with same id, both in complexType ( complextype, has an 'all', and a
     * 'group'), the 'group' has an 'all'
     */
    @Test
    @Tag("negative")
    public void mgA012() {
        assertCompilationFails("mgA012.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with name as attribute
     */
    @Test
    @Tag("negative")
    public void mgA013() {
        assertCompilationFails("mgA013.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with parent complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgA014() throws Exception {
        checkSignature("mgA014.xsd");
    }

    /**
     * Legacy test case: mgA014.v
     */
    @Test
    @Tag("positive")
    public void mgA014_document() throws Exception {
        validDocument("mgA014.xsd", "mgA014.xml", "mga014-mgA014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgA014_validationCheck() throws Exception {
        validationCheck("mgA014.xsd", "mgA014.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with parent restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgA015() throws Exception {
        checkSignature("mgA015.xsd");
    }

    /**
     * Legacy test case: mgA015.v
     */
    @Test
    @Tag("positive")
    public void mgA015_document() throws Exception {
        validDocument("mgA015.xsd", "mgA015.xml", "mga015-mgA015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgA015_validationCheck() throws Exception {
        validationCheck("mgA015.xsd", "mgA015.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with parent extension
     */
    @Test
    @Tag("negative")
    public void mgA016() {
        assertCompilationFails("mgA016.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with parent group
     */
    @Test
    @Tag("positive")
    public void mgA017() {
        assertCompiles("mgA017.xsd");
    }

    /**
     * Legacy test case: mgA017.v
     */
    @Test
    @Tag("positive")
    public void mgA017_document() throws Exception {
        validDocument("mgA017.xsd", "mgA017.xml", "mga017-mgA017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgA017_validationCheck() throws Exception {
        validationCheck("mgA017.xsd", "mgA017.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with parent choice
     */
    @Test
    @Tag("negative")
    public void mgA018() {
        assertCompilationFails("mgA018.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with parent sequence
     */
    @Test
    @Tag("negative")
    public void mgA019() {
        assertCompilationFails("mgA019.xsd");
    }

    /**
     * TEST :model groups (ALL) : all can only be root
     */
    @Test
    @Tag("negative")
    public void mgA020() {
        assertCompilationFails("mgA020.xsd");
    }
}
