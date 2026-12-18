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
public class MgETest extends MultiSchemaTestSupport {

    public MgETest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, id="foo"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgE001() throws Exception {
        checkSignature("mgE001.xsd");
    }

    /**
     * Legacy test case: mgE001.v
     */
    @Test
    @Tag("positive")
    public void mgE001_document() throws Exception {
        validDocument("mgE001.xsd", "mgE001.xml", "mge001-mgE001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE001_validationCheck() throws Exception {
        validationCheck("mgE001.xsd", "mgE001.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, id=""
     */
    @Test
    @Tag("negative")
    public void mgE002() {
        assertCompilationFails("mgE002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, id="0"
     */
    @Test
    @Tag("negative")
    public void mgE003() {
        assertCompilationFails("mgE003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, id="-1"
     */
    @Test
    @Tag("negative")
    public void mgE004() {
        assertCompilationFails("mgE004.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, id="a:b"
     */
    @Test
    @Tag("negative")
    public void mgE005() {
        assertCompilationFails("mgE005.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from complexType, one from restriction
     */
    @Test
    @Tag("negative")
    public void mgE006() {
        assertCompilationFails("mgE006.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from complexType, one from extension
     */
    @Test
    @Tag("negative")
    public void mgE007() {
        assertCompilationFails("mgE007.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from complexType, one from group
     */
    @Test
    @Tag("negative")
    public void mgE008() {
        assertCompilationFails("mgE008.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from restriction, one from extension
     */
    @Test
    @Tag("negative")
    public void mgE009() {
        assertCompilationFails("mgE009.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from restriction, one from group
     */
    @Test
    @Tag("negative")
    public void mgE010() {
        assertCompilationFails("mgE010.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, one from extension, one from group
     */
    @Test
    @Tag("negative")
    public void mgE011() {
        assertCompilationFails("mgE011.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: id, two 'sequence' with same id, both in complexType ( complextype, has an
     * 'all', and a 'group'), the 'group' has an 'all'
     */
    @Test
    @Tag("negative")
    public void mgE012() {
        assertCompilationFails("mgE012.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgE013() throws Exception {
        checkSignature("mgE013.xsd");
    }

    /**
     * Legacy test case: mgE013.v
     */
    @Test
    @Tag("positive")
    public void mgE013_document() throws Exception {
        validDocument("mgE013.xsd", "mgE013.xml", "mge013-mgE013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE013_validationCheck() throws Exception {
        validationCheck("mgE013.xsd", "mgE013.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent restriction
     */
    @Test
    @Tag("positive")
    public void mgE014() {
        assertCompiles("mgE014.xsd");
    }

    /**
     * Legacy test case: mgE014.v
     */
    @Test
    @Tag("positive")
    public void mgE014_document() throws Exception {
        validDocument("mgE014.xsd", "mgE014.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE014_validationCheck() throws Exception {
        validationCheck("mgE014.xsd", "mgE014.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgE015() throws Exception {
        checkSignature("mgE015.xsd");
    }

    /**
     * Legacy test case: mgE015.v
     */
    @Test
    @Tag("positive")
    public void mgE015_document() throws Exception {
        validDocument("mgE015.xsd", "mgE015.xml", "mge015-mgE015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE015_validationCheck() throws Exception {
        validationCheck("mgE015.xsd", "mgE015.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent group
     */
    @Test
    @Tag("positive")
    public void mgE016() {
        assertCompiles("mgE016.xsd");
    }

    /**
     * Legacy test case: mgE016.v
     */
    @Test
    @Tag("positive")
    public void mgE016_document() throws Exception {
        validDocument("mgE016.xsd", "mgE016.xml", "mge016-mgE016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE016_validationCheck() throws Exception {
        validationCheck("mgE016.xsd", "mgE016.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgE017() throws Exception {
        checkSignature("mgE017.xsd");
    }

    /**
     * Legacy test case: mgE017.v
     */
    @Test
    @Tag("positive")
    public void mgE017_document() throws Exception {
        validDocument("mgE017.xsd", "mgE017.xml", "mge017-mgE017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE017_validationCheck() throws Exception {
        validationCheck("mgE017.xsd", "mgE017.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with parent sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgE018() throws Exception {
        checkSignature("mgE018.xsd");
    }

    /**
     * Legacy test case: mgE018.v
     */
    @Test
    @Tag("positive")
    public void mgE018_document() throws Exception {
        validDocument("mgE018.xsd", "mgE018.xml", "mge018-mgE018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgE018_validationCheck() throws Exception {
        validationCheck("mgE018.xsd", "mgE018.xml");
    }
}
