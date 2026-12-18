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
public class MgFTest extends MultiSchemaTestSupport {

    public MgFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : sequence: with no child node
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF001() throws Exception {
        checkSignature("mgF001.xsd");
    }

    /**
     * Legacy test case: mgF001.v
     */
    @Test
    @Tag("positive")
    public void mgF001_document() throws Exception {
        validDocument("mgF001.xsd", "mgF001.xml", "mgf001-mgF001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF001_validationCheck() throws Exception {
        validationCheck("mgF001.xsd", "mgF001.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with one annotation only
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF002() throws Exception {
        checkSignature("mgF002.xsd");
    }

    /**
     * Legacy test case: mgF002.v
     */
    @Test
    @Tag("positive")
    public void mgF002_document() throws Exception {
        validDocument("mgF002.xsd", "mgF002.xml", "mgf002-mgF002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF002_validationCheck() throws Exception {
        validationCheck("mgF002.xsd", "mgF002.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with two annotation
     */
    @Test
    @Tag("negative")
    public void mgF003() {
        assertCompilationFails("mgF003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF004() throws Exception {
        checkSignature("mgF004.xsd");
    }

    /**
     * Legacy test case: mgF004.v
     */
    @Test
    @Tag("positive")
    public void mgF004_document() throws Exception {
        validDocument("mgF004.xsd", "mgF004.xml", "mgf004-mgF004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF004_validationCheck() throws Exception {
        validationCheck("mgF004.xsd", "mgF004.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF005() throws Exception {
        checkSignature("mgF005.xsd");
    }

    /**
     * Legacy test case: mgF005.v
     */
    @Test
    @Tag("positive")
    public void mgF005_document() throws Exception {
        validDocument("mgF005.xsd", "mgF005.xml", "mgf005-mgF005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF005_validationCheck() throws Exception {
        validationCheck("mgF005.xsd", "mgF005.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF006() throws Exception {
        checkSignature("mgF006.xsd");
    }

    /**
     * Legacy test case: mgF006.v
     */
    @Test
    @Tag("positive")
    public void mgF006_document() throws Exception {
        validDocument("mgF006.xsd", "mgF006.xml", "mgf006-mgF006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF006_validationCheck() throws Exception {
        validationCheck("mgF006.xsd", "mgF006.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF007() throws Exception {
        checkSignature("mgF007.xsd");
    }

    /**
     * Legacy test case: mgF007.v
     */
    @Test
    @Tag("positive")
    public void mgF007_document() throws Exception {
        validDocument("mgF007.xsd", "mgF007.xml", "mgf007-mgF007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF007_validationCheck() throws Exception {
        validationCheck("mgF007.xsd", "mgF007.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF008() throws Exception {
        checkSignature("mgF008.xsd");
    }

    /**
     * Legacy test case: mgF008.v
     */
    @Test
    @Tag("positive")
    public void mgF008_document() throws Exception {
        validDocument("mgF008.xsd", "mgF008.xml", "mgf008-mgF008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF008_validationCheck() throws Exception {
        validationCheck("mgF008.xsd", "mgF008.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children annotation, element, group, choice, sequence, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF009() throws Exception {
        checkSignature("mgF009.xsd");
    }

    /**
     * Legacy test case: mgF009.v
     */
    @Test
    @Tag("positive")
    public void mgF009_document() throws Exception {
        validDocument("mgF009.xsd", "mgF009.xml", "mgf009-mgF009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF009_validationCheck() throws Exception {
        validationCheck("mgF009.xsd", "mgF009.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children element, any, sequence, choice, group
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF010() throws Exception {
        checkSignature("mgF010.xsd");
    }

    /**
     * Legacy test case: mgF010.v
     */
    @Test
    @Tag("positive")
    public void mgF010_document() throws Exception {
        validDocument("mgF010.xsd", "mgF010.xml", "mgf010-mgF010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF010_validationCheck() throws Exception {
        validationCheck("mgF010.xsd", "mgF010.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children group, any, choice, element, sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF011() throws Exception {
        checkSignature("mgF011.xsd");
    }

    /**
     * Legacy test case: mgF011.v
     */
    @Test
    @Tag("positive")
    public void mgF011_document() throws Exception {
        validDocument("mgF011.xsd", "mgF011.xml", "mgf011-mgF011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF011_validationCheck() throws Exception {
        validationCheck("mgF011.xsd", "mgF011.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children choice, any, group, sequence, element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF012() throws Exception {
        checkSignature("mgF012.xsd");
    }

    /**
     * Legacy test case: mgF012.v
     */
    @Test
    @Tag("positive")
    public void mgF012_document() throws Exception {
        validDocument("mgF012.xsd", "mgF012.xml", "mgf012-mgF012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF012_validationCheck() throws Exception {
        validationCheck("mgF012.xsd", "mgF012.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children sequence, group, choice, element, any
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF013() throws Exception {
        checkSignature("mgF013.xsd");
    }

    /**
     * Legacy test case: mgF013.v
     */
    @Test
    @Tag("positive")
    public void mgF013_document() throws Exception {
        validDocument("mgF013.xsd", "mgF013.xml", "mgf013-mgF013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF013_validationCheck() throws Exception {
        validationCheck("mgF013.xsd", "mgF013.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children any, sequence, group, element, choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF014() throws Exception {
        checkSignature("mgF014.xsd");
    }

    /**
     * Legacy test case: mgF014.v
     */
    @Test
    @Tag("positive")
    public void mgF014_document() throws Exception {
        validDocument("mgF014.xsd", "mgF014.xml", "mgf014-mgF014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF014_validationCheck() throws Exception {
        validationCheck("mgF014.xsd", "mgF014.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children 4 elements, 4 groups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF015() throws Exception {
        checkSignature("mgF015.xsd");
    }

    /**
     * Legacy test case: mgF015.v
     */
    @Test
    @Tag("positive")
    public void mgF015_document() throws Exception {
        validDocument("mgF015.xsd", "mgF015.xml", "mgf015-mgF015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF015_validationCheck() throws Exception {
        validationCheck("mgF015.xsd", "mgF015.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children 4 groups, 4 choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF016() throws Exception {
        checkSignature("mgF016.xsd");
    }

    /**
     * Legacy test case: mgF016.v
     */
    @Test
    @Tag("positive")
    public void mgF016_document() throws Exception {
        validDocument("mgF016.xsd", "mgF016.xml", "mgf016-mgF016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF016_validationCheck() throws Exception {
        validationCheck("mgF016.xsd", "mgF016.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children 4 choice, 4 sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgF017() throws Exception {
        checkSignature("mgF017.xsd");
    }

    /**
     * Legacy test case: mgF017.v
     */
    @Test
    @Tag("positive")
    public void mgF017_document() throws Exception {
        validDocument("mgF017.xsd", "mgF017.xml", "mgf017-mgF017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF017_validationCheck() throws Exception {
        validationCheck("mgF017.xsd", "mgF017.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children 4 sequence, 4 any
     */
    @Test
    @Tag("positive")
    public void mgF018() {
        assertCompiles("mgF018.xsd");
    }

    /**
     * Legacy test case: mgF018.v
     */
    @Test
    @Tag("positive")
    public void mgF018_document() throws Exception {
        validDocument("mgF018.xsd", "mgF018.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF018_validationCheck() throws Exception {
        validationCheck("mgF018.xsd", "mgF018.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children 4 any, 4 elements
     */
    @Test
    @Tag("positive")
    public void mgF019() {
        assertCompiles("mgF019.xsd");
    }

    /**
     * Legacy test case: mgF019.v
     */
    @Test
    @Tag("positive")
    public void mgF019_document() throws Exception {
        validDocument("mgF019.xsd", "mgF019.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgF019_validationCheck() throws Exception {
        validationCheck("mgF019.xsd", "mgF019.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children element, annotation
     */
    @Test
    @Tag("negative")
    public void mgF020() {
        assertCompilationFails("mgF020.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children group, annotation
     */
    @Test
    @Tag("negative")
    public void mgF021() {
        assertCompilationFails("mgF021.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children choice, annotation
     */
    @Test
    @Tag("negative")
    public void mgF022() {
        assertCompilationFails("mgF022.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with children sequence, annotation
     */
    @Test
    @Tag("negative")
    public void mgF023() {
        assertCompilationFails("mgF023.xsd");
    }
}
