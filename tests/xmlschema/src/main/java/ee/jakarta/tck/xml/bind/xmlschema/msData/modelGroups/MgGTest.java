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
public class MgGTest extends MultiSchemaTestSupport {

    public MgGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : sequence: check that maxOccurs default is 1, minOccurs=2, maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void mgG002() {
        assertCompilationFails("mgG002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: check that minOccurs default is 1, elements in instant XML = 0,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG003() throws Exception {
        checkSignature("mgG003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: check that minOccurs default is 1, elements in instant XML = 1,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG004() throws Exception {
        checkSignature("mgG004.xsd");
    }

    /**
     * Legacy test case: mgG004.v
     */
    @Test
    @Tag("positive")
    public void mgG004_document() throws Exception {
        validDocument("mgG004.xsd", "mgG004.xml", "mgg004-mgG004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG004_validationCheck() throws Exception {
        validationCheck("mgG004.xsd", "mgG004.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: check that maxOccurs default is 1, elements in instant XML = 2,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG005() throws Exception {
        checkSignature("mgG005.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG006() throws Exception {
        checkSignature("mgG006.xsd");
    }

    /**
     * Legacy test case: mgG006.v
     */
    @Test
    @Tag("positive")
    public void mgG006_document() throws Exception {
        validDocument("mgG006.xsd", "mgG006.xml", "mgg006-mgG006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG006_validationCheck() throws Exception {
        validationCheck("mgG006.xsd", "mgG006.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG007() throws Exception {
        checkSignature("mgG007.xsd");
    }

    /**
     * Legacy test case: mgG007.v
     */
    @Test
    @Tag("positive")
    public void mgG007_document() throws Exception {
        validDocument("mgG007.xsd", "mgG007.xml", "mgg007-mgG007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG007_validationCheck() throws Exception {
        validationCheck("mgG007.xsd", "mgG007.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG008() throws Exception {
        checkSignature("mgG008.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG009() throws Exception {
        checkSignature("mgG009.xsd");
    }

    /**
     * Legacy test case: mgG009.v
     */
    @Test
    @Tag("positive")
    public void mgG009_document() throws Exception {
        validDocument("mgG009.xsd", "mgG009.xml", "mgg009-mgG009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG009_validationCheck() throws Exception {
        validationCheck("mgG009.xsd", "mgG009.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG010() throws Exception {
        checkSignature("mgG010.xsd");
    }

    /**
     * Legacy test case: mgG010.v
     */
    @Test
    @Tag("positive")
    public void mgG010_document() throws Exception {
        validDocument("mgG010.xsd", "mgG010.xml", "mgg010-mgG010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG010_validationCheck() throws Exception {
        validationCheck("mgG010.xsd", "mgG010.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG011() throws Exception {
        checkSignature("mgG011.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG012() throws Exception {
        checkSignature("mgG012.xsd");
    }

    /**
     * Legacy test case: mgG012.v
     */
    @Test
    @Tag("positive")
    public void mgG012_document() throws Exception {
        validDocument("mgG012.xsd", "mgG012.xml", "mgg012-mgG012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG012_validationCheck() throws Exception {
        validationCheck("mgG012.xsd", "mgG012.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG013() throws Exception {
        checkSignature("mgG013.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=0, maxOccurs=999999999
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG014() throws Exception {
        checkSignature("mgG014.xsd");
    }

    /**
     * Legacy test case: mgG014.v
     */
    @Test
    @Tag("positive")
    public void mgG014_document() throws Exception {
        validDocument("mgG014.xsd", "mgG014.xml", "mgg014-mgG014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG014_validationCheck() throws Exception {
        validationCheck("mgG014.xsd", "mgG014.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG015() throws Exception {
        checkSignature("mgG015.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG016() throws Exception {
        checkSignature("mgG016.xsd");
    }

    /**
     * Legacy test case: mgG016.v
     */
    @Test
    @Tag("positive")
    public void mgG016_document() throws Exception {
        validDocument("mgG016.xsd", "mgG016.xml", "mgg016-mgG016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG016_validationCheck() throws Exception {
        validationCheck("mgG016.xsd", "mgG016.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG017() throws Exception {
        checkSignature("mgG017.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG018() throws Exception {
        checkSignature("mgG018.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG019() throws Exception {
        checkSignature("mgG019.xsd");
    }

    /**
     * Legacy test case: mgG019.v
     */
    @Test
    @Tag("positive")
    public void mgG019_document() throws Exception {
        validDocument("mgG019.xsd", "mgG019.xml", "mgg019-mgG019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG019_validationCheck() throws Exception {
        validationCheck("mgG019.xsd", "mgG019.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG020() throws Exception {
        checkSignature("mgG020.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG021() throws Exception {
        checkSignature("mgG021.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG022() throws Exception {
        checkSignature("mgG022.xsd");
    }

    /**
     * Legacy test case: mgG022.v
     */
    @Test
    @Tag("positive")
    public void mgG022_document() throws Exception {
        validDocument("mgG022.xsd", "mgG022.xml", "mgg022-mgG022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG022_validationCheck() throws Exception {
        validationCheck("mgG022.xsd", "mgG022.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG023() throws Exception {
        checkSignature("mgG023.xsd");
    }

    /**
     * Legacy test case: mgG023.v
     */
    @Test
    @Tag("positive")
    public void mgG023_document() throws Exception {
        validDocument("mgG023.xsd", "mgG023.xml", "mgg023-mgG023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG023_validationCheck() throws Exception {
        validationCheck("mgG023.xsd", "mgG023.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG024() throws Exception {
        checkSignature("mgG024.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void mgG025() {
        assertCompilationFails("mgG025.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgG026() throws Exception {
        checkSignature("mgG026.xsd");
    }

    /**
     * Legacy test case: mgG026.v
     */
    @Test
    @Tag("positive")
    public void mgG026_document() throws Exception {
        validDocument("mgG026.xsd", "mgG026.xml", "mgg026-mgG026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgG026_validationCheck() throws Exception {
        validationCheck("mgG026.xsd", "mgG026.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgG027() {
        assertCompilationFails("mgG027.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgG028() {
        assertCompilationFails("mgG028.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void mgG029() {
        assertCompilationFails("mgG029.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void mgG030() {
        assertCompilationFails("mgG030.xsd");
    }
}
