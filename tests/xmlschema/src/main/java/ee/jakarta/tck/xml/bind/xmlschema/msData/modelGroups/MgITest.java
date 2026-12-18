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
public class MgITest extends MultiSchemaTestSupport {

    public MgITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : choice: with no child node
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI001() throws Exception {
        checkSignature("mgI001.xsd");
    }

    /**
     * Legacy test case: mgI001.v
     */
    @Test
    @Tag("positive")
    public void mgI001_document() throws Exception {
        validDocument("mgI001.xsd", "mgI001.xml", "mgi001-mgI001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI001_validationCheck() throws Exception {
        validationCheck("mgI001.xsd", "mgI001.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with one annotation only
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI002() throws Exception {
        checkSignature("mgI002.xsd");
    }

    /**
     * Legacy test case: mgI002.v
     */
    @Test
    @Tag("positive")
    public void mgI002_document() throws Exception {
        validDocument("mgI002.xsd", "mgI002.xml", "mgi002-mgI002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI002_validationCheck() throws Exception {
        validationCheck("mgI002.xsd", "mgI002.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with two annotation
     */
    @Test
    @Tag("negative")
    public void mgI003() {
        assertCompilationFails("mgI003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI004() throws Exception {
        checkSignature("mgI004.xsd");
    }

    /**
     * Legacy test case: mgI004.v
     */
    @Test
    @Tag("positive")
    public void mgI004_document() throws Exception {
        validDocument("mgI004.xsd", "mgI004.xml", "mgi004-mgI004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI004_validationCheck() throws Exception {
        validationCheck("mgI004.xsd", "mgI004.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI005() throws Exception {
        checkSignature("mgI005.xsd");
    }

    /**
     * Legacy test case: mgI005.v
     */
    @Test
    @Tag("positive")
    public void mgI005_document() throws Exception {
        validDocument("mgI005.xsd", "mgI005.xml", "mgi005-mgI005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI005_validationCheck() throws Exception {
        validationCheck("mgI005.xsd", "mgI005.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI006() throws Exception {
        checkSignature("mgI006.xsd");
    }

    /**
     * Legacy test case: mgI006.v
     */
    @Test
    @Tag("positive")
    public void mgI006_document() throws Exception {
        validDocument("mgI006.xsd", "mgI006.xml", "mgi006-mgI006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI006_validationCheck() throws Exception {
        validationCheck("mgI006.xsd", "mgI006.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI007() throws Exception {
        checkSignature("mgI007.xsd");
    }

    /**
     * Legacy test case: mgI007.v
     */
    @Test
    @Tag("positive")
    public void mgI007_document() throws Exception {
        validDocument("mgI007.xsd", "mgI007.xml", "mgi007-mgI007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI007_validationCheck() throws Exception {
        validationCheck("mgI007.xsd", "mgI007.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI008() throws Exception {
        checkSignature("mgI008.xsd");
    }

    /**
     * Legacy test case: mgI008.v
     */
    @Test
    @Tag("positive")
    public void mgI008_document() throws Exception {
        validDocument("mgI008.xsd", "mgI008.xml", "mgi008-mgI008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI008_validationCheck() throws Exception {
        validationCheck("mgI008.xsd", "mgI008.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children annotation, element, group, choice, sequence, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI009() throws Exception {
        checkSignature("mgI009.xsd");
    }

    /**
     * Legacy test case: mgI009.v
     */
    @Test
    @Tag("positive")
    public void mgI009_document() throws Exception {
        validDocument("mgI009.xsd", "mgI009.xml", "mgi009-mgI009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI009_validationCheck() throws Exception {
        validationCheck("mgI009.xsd", "mgI009.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children element, any, sequence, choice, group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI010() throws Exception {
        checkSignature("mgI010.xsd");
    }

    /**
     * Legacy test case: mgI010.v
     */
    @Test
    @Tag("positive")
    public void mgI010_document() throws Exception {
        validDocument("mgI010.xsd", "mgI010.xml", "mgi010-mgI010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI010_validationCheck() throws Exception {
        validationCheck("mgI010.xsd", "mgI010.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children group, any, choice, element, sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI011() throws Exception {
        checkSignature("mgI011.xsd");
    }

    /**
     * Legacy test case: mgI011.v
     */
    @Test
    @Tag("positive")
    public void mgI011_document() throws Exception {
        validDocument("mgI011.xsd", "mgI011.xml", "mgi011-mgI011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI011_validationCheck() throws Exception {
        validationCheck("mgI011.xsd", "mgI011.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children choice, any, group, sequence, element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI012() throws Exception {
        checkSignature("mgI012.xsd");
    }

    /**
     * Legacy test case: mgI012.v
     */
    @Test
    @Tag("positive")
    public void mgI012_document() throws Exception {
        validDocument("mgI012.xsd", "mgI012.xml", "mgi012-mgI012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI012_validationCheck() throws Exception {
        validationCheck("mgI012.xsd", "mgI012.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children sequence, group, choice, element, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI013() throws Exception {
        checkSignature("mgI013.xsd");
    }

    /**
     * Legacy test case: mgI013.v
     */
    @Test
    @Tag("positive")
    public void mgI013_document() throws Exception {
        validDocument("mgI013.xsd", "mgI013.xml", "mgi013-mgI013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI013_validationCheck() throws Exception {
        validationCheck("mgI013.xsd", "mgI013.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children any, sequence, group, element, choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI014() throws Exception {
        checkSignature("mgI014.xsd");
    }

    /**
     * Legacy test case: mgI014.v
     */
    @Test
    @Tag("positive")
    public void mgI014_document() throws Exception {
        validDocument("mgI014.xsd", "mgI014.xml", "mgi014-mgI014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI014_validationCheck() throws Exception {
        validationCheck("mgI014.xsd", "mgI014.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children 4 elements, 4 groups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI015() throws Exception {
        checkSignature("mgI015.xsd");
    }

    /**
     * Legacy test case: mgI015.v
     */
    @Test
    @Tag("positive")
    public void mgI015_document() throws Exception {
        validDocument("mgI015.xsd", "mgI015.xml", "mgi015-mgI015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI015_validationCheck() throws Exception {
        validationCheck("mgI015.xsd", "mgI015.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children 4 groups, 4 choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI016() throws Exception {
        checkSignature("mgI016.xsd");
    }

    /**
     * Legacy test case: mgI016.v
     */
    @Test
    @Tag("positive")
    public void mgI016_document() throws Exception {
        validDocument("mgI016.xsd", "mgI016.xml", "mgi016-mgI016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI016_validationCheck() throws Exception {
        validationCheck("mgI016.xsd", "mgI016.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children 4 choice, 4 sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgI017() throws Exception {
        checkSignature("mgI017.xsd");
    }

    /**
     * Legacy test case: mgI017.v
     */
    @Test
    @Tag("positive")
    public void mgI017_document() throws Exception {
        validDocument("mgI017.xsd", "mgI017.xml", "mgi017-mgI017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI017_validationCheck() throws Exception {
        validationCheck("mgI017.xsd", "mgI017.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children 4 sequence, 4 any
     */
    @Test
    @Tag("positive")
    public void mgI018() {
        assertCompiles("mgI018.xsd");
    }

    /**
     * Legacy test case: mgI018.v
     */
    @Test
    @Tag("positive")
    public void mgI018_document() throws Exception {
        validDocument("mgI018.xsd", "mgI018.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI018_validationCheck() throws Exception {
        validationCheck("mgI018.xsd", "mgI018.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children 4 any, 4 elements
     */
    @Test
    @Tag("positive")
    public void mgI019() {
        assertCompiles("mgI019.xsd");
    }

    /**
     * Legacy test case: mgI019.v
     */
    @Test
    @Tag("positive")
    public void mgI019_document() throws Exception {
        validDocument("mgI019.xsd", "mgI019.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgI019_validationCheck() throws Exception {
        validationCheck("mgI019.xsd", "mgI019.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with children element, annotation
     */
    @Test
    @Tag("negative")
    public void mgI020() {
        assertCompilationFails("mgI020.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with children group, annotation
     */
    @Test
    @Tag("negative")
    public void mgI021() {
        assertCompilationFails("mgI021.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with children choice, annotation
     */
    @Test
    @Tag("negative")
    public void mgI022() {
        assertCompilationFails("mgI022.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: with children sequence, annotation
     */
    @Test
    @Tag("negative")
    public void mgI023() {
        assertCompilationFails("mgI023.xsd");
    }
}
