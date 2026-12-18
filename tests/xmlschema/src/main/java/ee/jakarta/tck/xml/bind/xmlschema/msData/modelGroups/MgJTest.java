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
public class MgJTest extends MultiSchemaTestSupport {

    public MgJTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : choice: check that maxOccurs default is 1, minOccurs=2, maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void mgJ002() {
        assertCompilationFails("mgJ002.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: check that minOccurs default is 1, elements in instant XML = 0,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ003() throws Exception {
        checkSignature("mgJ003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: check that minOccurs default is 1, elements in instant XML = 1,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ004() throws Exception {
        checkSignature("mgJ004.xsd");
    }

    /**
     * Legacy test case: mgJ004.v
     */
    @Test
    @Tag("positive")
    public void mgJ004_document() throws Exception {
        validDocument("mgJ004.xsd", "mgJ004.xml", "mgj004-mgJ004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ004_validationCheck() throws Exception {
        validationCheck("mgJ004.xsd", "mgJ004.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: check that maxOccurs default is 1, elements in instant XML = 2,
     * minOccurs=absent, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ005() throws Exception {
        checkSignature("mgJ005.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ006() throws Exception {
        checkSignature("mgJ006.xsd");
    }

    /**
     * Legacy test case: mgJ006.v
     */
    @Test
    @Tag("positive")
    public void mgJ006_document() throws Exception {
        validDocument("mgJ006.xsd", "mgJ006.xml", "mgj006-mgJ006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ006_validationCheck() throws Exception {
        validationCheck("mgJ006.xsd", "mgJ006.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ007() throws Exception {
        checkSignature("mgJ007.xsd");
    }

    /**
     * Legacy test case: mgJ007.v
     */
    @Test
    @Tag("positive")
    public void mgJ007_document() throws Exception {
        validDocument("mgJ007.xsd", "mgJ007.xml", "mgj007-mgJ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ007_validationCheck() throws Exception {
        validationCheck("mgJ007.xsd", "mgJ007.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=2, minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ008() throws Exception {
        checkSignature("mgJ008.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ009() throws Exception {
        checkSignature("mgJ009.xsd");
    }

    /**
     * Legacy test case: mgJ009.v
     */
    @Test
    @Tag("positive")
    public void mgJ009_document() throws Exception {
        validDocument("mgJ009.xsd", "mgJ009.xml", "mgj009-mgJ009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ009_validationCheck() throws Exception {
        validationCheck("mgJ009.xsd", "mgJ009.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ010() throws Exception {
        checkSignature("mgJ010.xsd");
    }

    /**
     * Legacy test case: mgJ010.v
     */
    @Test
    @Tag("positive")
    public void mgJ010_document() throws Exception {
        validDocument("mgJ010.xsd", "mgJ010.xml", "mgj010-mgJ010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ010_validationCheck() throws Exception {
        validationCheck("mgJ010.xsd", "mgJ010.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=2, minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ011() throws Exception {
        checkSignature("mgJ011.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ012() throws Exception {
        checkSignature("mgJ012.xsd");
    }

    /**
     * Legacy test case: mgJ012.v
     */
    @Test
    @Tag("positive")
    public void mgJ012_document() throws Exception {
        validDocument("mgJ012.xsd", "mgJ012.xml", "mgj012-mgJ012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ012_validationCheck() throws Exception {
        validationCheck("mgJ012.xsd", "mgJ012.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ013() throws Exception {
        checkSignature("mgJ013.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=0, maxOccurs=999999999
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ014() throws Exception {
        checkSignature("mgJ014.xsd");
    }

    /**
     * Legacy test case: mgJ014.v
     */
    @Test
    @Tag("positive")
    public void mgJ014_document() throws Exception {
        validDocument("mgJ014.xsd", "mgJ014.xml", "mgj014-mgJ014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ014_validationCheck() throws Exception {
        validationCheck("mgJ014.xsd", "mgJ014.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ015() throws Exception {
        checkSignature("mgJ015.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ016() throws Exception {
        checkSignature("mgJ016.xsd");
    }

    /**
     * Legacy test case: mgJ016.v
     */
    @Test
    @Tag("positive")
    public void mgJ016_document() throws Exception {
        validDocument("mgJ016.xsd", "mgJ016.xml", "mgj016-mgJ016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ016_validationCheck() throws Exception {
        validationCheck("mgJ016.xsd", "mgJ016.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ017() throws Exception {
        checkSignature("mgJ017.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ018() throws Exception {
        checkSignature("mgJ018.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ019() throws Exception {
        checkSignature("mgJ019.xsd");
    }

    /**
     * Legacy test case: mgJ019.v
     */
    @Test
    @Tag("positive")
    public void mgJ019_document() throws Exception {
        validDocument("mgJ019.xsd", "mgJ019.xml", "mgj019-mgJ019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ019_validationCheck() throws Exception {
        validationCheck("mgJ019.xsd", "mgJ019.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=2, minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ020() throws Exception {
        checkSignature("mgJ020.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=0, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ021() throws Exception {
        checkSignature("mgJ021.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=1, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ022() throws Exception {
        checkSignature("mgJ022.xsd");
    }

    /**
     * Legacy test case: mgJ022.v
     */
    @Test
    @Tag("positive")
    public void mgJ022_document() throws Exception {
        validDocument("mgJ022.xsd", "mgJ022.xml", "mgj022-mgJ022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ022_validationCheck() throws Exception {
        validationCheck("mgJ022.xsd", "mgJ022.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=2, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ023() throws Exception {
        checkSignature("mgJ023.xsd");
    }

    /**
     * Legacy test case: mgJ023.v
     */
    @Test
    @Tag("positive")
    public void mgJ023_document() throws Exception {
        validDocument("mgJ023.xsd", "mgJ023.xml", "mgj023-mgJ023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ023_validationCheck() throws Exception {
        validationCheck("mgJ023.xsd", "mgJ023.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=3, minOccurs=1, maxOccurs=2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ024() throws Exception {
        checkSignature("mgJ024.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: unbounded is not allowed as minOccurs, minOccurs=unbounded
     */
    @Test
    @Tag("negative")
    public void mgJ025() {
        assertCompilationFails("mgJ025.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: elements in instant XML=3, maxOccurs=unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgJ026() throws Exception {
        checkSignature("mgJ026.xsd");
    }

    /**
     * Legacy test case: mgJ026.v
     */
    @Test
    @Tag("positive")
    public void mgJ026_document() throws Exception {
        validDocument("mgJ026.xsd", "mgJ026.xml", "mgj026-mgJ026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgJ026_validationCheck() throws Exception {
        validationCheck("mgJ026.xsd", "mgJ026.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs=2, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgJ027() {
        assertCompilationFails("mgJ027.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs=1, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgJ028() {
        assertCompilationFails("mgJ028.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs=-1
     */
    @Test
    @Tag("negative")
    public void mgJ029() {
        assertCompilationFails("mgJ029.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs=-1
     */
    @Test
    @Tag("negative")
    public void mgJ030() {
        assertCompilationFails("mgJ030.xsd");
    }
}
