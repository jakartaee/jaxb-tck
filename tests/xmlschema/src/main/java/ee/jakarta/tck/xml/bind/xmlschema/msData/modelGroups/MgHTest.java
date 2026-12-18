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
public class MgHTest extends MultiSchemaTestSupport {

    public MgHTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : choice: id, id="foo"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH001() throws Exception {
        checkSignature("mgH001.xsd");
    }

    /**
     * Legacy test case: mgH001.v
     */
    @Test
    @Tag("positive")
    public void mgH001_document() throws Exception {
        validDocument("mgH001.xsd", "mgH001.xml", "mgh001-mgH001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH001_validationCheck() throws Exception {
        validationCheck("mgH001.xsd", "mgH001.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: id, id=""
     */
    @Test
    @Tag("negative")
    public void mgH002() {
        assertCompilationFails("mgH002.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, id="0"
     */
    @Test
    @Tag("negative")
    public void mgH003() {
        assertCompilationFails("mgH003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, id="-1"
     */
    @Test
    @Tag("negative")
    public void mgH004() {
        assertCompilationFails("mgH004.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, id="a:b"
     */
    @Test
    @Tag("negative")
    public void mgH005() {
        assertCompilationFails("mgH005.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from complexType, one from restriction
     */
    @Test
    @Tag("negative")
    public void mgH006() {
        assertCompilationFails("mgH006.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from complexType, one from extension
     */
    @Test
    @Tag("negative")
    public void mgH007() {
        assertCompilationFails("mgH007.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from complexType, one from group
     */
    @Test
    @Tag("negative")
    public void mgH008() {
        assertCompilationFails("mgH008.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from restriction, one from extension
     */
    @Test
    @Tag("negative")
    public void mgH009() {
        assertCompilationFails("mgH009.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from restriction, one from group
     */
    @Test
    @Tag("negative")
    public void mgH010() {
        assertCompilationFails("mgH010.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, one from extension, one from group
     */
    @Test
    @Tag("negative")
    public void mgH011() {
        assertCompilationFails("mgH011.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: id, two 'choice' with same id, both in complexType ( complextype, has an 'all',
     * and a 'group'), the 'group' has an 'all'
     */
    @Test
    @Tag("negative")
    public void mgH012() {
        assertCompilationFails("mgH012.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH013() throws Exception {
        checkSignature("mgH013.xsd");
    }

    /**
     * Legacy test case: mgH013.v
     */
    @Test
    @Tag("positive")
    public void mgH013_document() throws Exception {
        validDocument("mgH013.xsd", "mgH013.xml", "mgh013-mgH013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH013_validationCheck() throws Exception {
        validationCheck("mgH013.xsd", "mgH013.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH014() throws Exception {
        checkSignature("mgH014.xsd");
    }

    /**
     * Legacy test case: mgH014.v
     */
    @Test
    @Tag("positive")
    public void mgH014_document() throws Exception {
        validDocument("mgH014.xsd", "mgH014.xml", "mgh014-mgH014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH014_validationCheck() throws Exception {
        validationCheck("mgH014.xsd", "mgH014.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent extension
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH015() throws Exception {
        checkSignature("mgH015.xsd");
    }

    /**
     * Legacy test case: mgH015.v
     */
    @Test
    @Tag("positive")
    public void mgH015_document() throws Exception {
        validDocument("mgH015.xsd", "mgH015.xml", "mgh015-mgH015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH015_validationCheck() throws Exception {
        validationCheck("mgH015.xsd", "mgH015.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH016() throws Exception {
        checkSignature("mgH016.xsd");
    }

    /**
     * Legacy test case: mgH016.v
     */
    @Test
    @Tag("positive")
    public void mgH016_document() throws Exception {
        validDocument("mgH016.xsd", "mgH016.xml", "mgh016-mgH016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH016_validationCheck() throws Exception {
        validationCheck("mgH016.xsd", "mgH016.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH017() throws Exception {
        checkSignature("mgH017.xsd");
    }

    /**
     * Legacy test case: mgH017.v
     */
    @Test
    @Tag("positive")
    public void mgH017_document() throws Exception {
        validDocument("mgH017.xsd", "mgH017.xml", "mgh017-mgH017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH017_validationCheck() throws Exception {
        validationCheck("mgH017.xsd", "mgH017.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with parent sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgH018() throws Exception {
        checkSignature("mgH018.xsd");
    }

    /**
     * Legacy test case: mgH018.v
     */
    @Test
    @Tag("positive")
    public void mgH018_document() throws Exception {
        validDocument("mgH018.xsd", "mgH018.xml", "mgh018-mgH018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgH018_validationCheck() throws Exception {
        validationCheck("mgH018.xsd", "mgH018.xml");
    }
}
