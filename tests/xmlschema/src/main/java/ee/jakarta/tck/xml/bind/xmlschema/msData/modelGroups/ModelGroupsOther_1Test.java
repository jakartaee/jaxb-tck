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
public class ModelGroupsOther_1Test extends MultiSchemaTestSupport {

    public ModelGroupsOther_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgAa001() {
        assertCompilationFails("mgAa001.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgAa002() {
        assertCompilationFails("mgAa002.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = 0
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgAa003() throws Exception {
        checkSignature("mgAa003.xsd");
    }

    /**
     * Legacy test case: mgAa003.v
     */
    @Test
    @Tag("positive")
    public void mgAa003_document() throws Exception {
        validDocument("mgAa003.xsd", "mgAa003.xml", "mgaa003-mgAa003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgAa003_validationCheck() throws Exception {
        validationCheck("mgAa003.xsd", "mgAa003.xml");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = 2
     */
    @Test
    @Tag("negative")
    public void mgAa004() {
        assertCompilationFails("mgAa004.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgAa005() {
        assertCompilationFails("mgAa005.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = 9999999999
     */
    @Test
    @Tag("negative")
    public void mgAa006() {
        assertCompilationFails("mgAa006.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = unbounded
     */
    @Test
    @Tag("negative")
    public void mgAa007() {
        assertCompilationFails("mgAa007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgAa008() {
        assertCompilationFails("mgAa008.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgAa009() {
        assertCompilationFails("mgAa009.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgAb001() {
        assertCompilationFails("mgAb001.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgAb002() {
        assertCompilationFails("mgAb002.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = 0
     */
    @Test
    @Tag("negative")
    public void mgAb003() {
        assertCompilationFails("mgAb003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = 2
     */
    @Test
    @Tag("negative")
    public void mgAb004() {
        assertCompilationFails("mgAb004.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgAb005() {
        assertCompilationFails("mgAb005.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = 9999999999
     */
    @Test
    @Tag("negative")
    public void mgAb006() {
        assertCompilationFails("mgAb006.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = unbounded
     */
    @Test
    @Tag("negative")
    public void mgAb007() {
        assertCompilationFails("mgAb007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgAb008() {
        assertCompilationFails("mgAb008.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: maxOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgAb009() {
        assertCompilationFails("mgAb009.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with no child node
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgB001() throws Exception {
        checkSignature("mgB001.xsd");
    }

    /**
     * Legacy test case: mgB001.v
     */
    @Test
    @Tag("positive")
    public void mgB001_document() throws Exception {
        validDocument("mgB001.xsd", "mgB001.xml", "mgb001-mgB001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgB001_validationCheck() throws Exception {
        validationCheck("mgB001.xsd", "mgB001.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with one annotation only
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgB002() throws Exception {
        checkSignature("mgB002.xsd");
    }

    /**
     * Legacy test case: mgB002.v
     */
    @Test
    @Tag("positive")
    public void mgB002_document() throws Exception {
        validDocument("mgB002.xsd", "mgB002.xml", "mgb002-mgB002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgB002_validationCheck() throws Exception {
        validationCheck("mgB002.xsd", "mgB002.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with two annotation
     */
    @Test
    @Tag("negative")
    public void mgB003() {
        assertCompilationFails("mgB003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with annotation follow by 1 element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgB004() throws Exception {
        checkSignature("mgB004.xsd");
    }

    /**
     * Legacy test case: mgB004.v
     */
    @Test
    @Tag("positive")
    public void mgB004_document() throws Exception {
        validDocument("mgB004.xsd", "mgB004.xml", "mgb004-mgB004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgB004_validationCheck() throws Exception {
        validationCheck("mgB004.xsd", "mgB004.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with one element only
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgB006() throws Exception {
        checkSignature("mgB006.xsd");
    }

    /**
     * Legacy test case: mgB006.v
     */
    @Test
    @Tag("positive")
    public void mgB006_document() throws Exception {
        validDocument("mgB006.xsd", "mgB006.xml", "mgb006-mgB006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgB006_validationCheck() throws Exception {
        validationCheck("mgB006.xsd", "mgB006.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with element follow by annotation
     */
    @Test
    @Tag("negative")
    public void mgB007() {
        assertCompilationFails("mgB007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with childNode other than annotation or element, child node is simpletype
     */
    @Test
    @Tag("negative")
    public void mgB008() {
        assertCompilationFails("mgB008.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with childNode other than annotation or element, child node is group
     */
    @Test
    @Tag("negative")
    public void mgB009() {
        assertCompilationFails("mgB009.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: with childNode other than annotation or element, child node is complexType
     */
    @Test
    @Tag("negative")
    public void mgB010() {
        assertCompilationFails("mgB010.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: check that minOccurs default is 1, elements in instant XML = 0, minOccurs=absent,
     * maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC001() throws Exception {
        checkSignature("mgC001.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: check that minOccurs default is 1, elements in instant XML = 1, minOccurs=absent,
     * maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC002() throws Exception {
        checkSignature("mgC002.xsd");
    }

    /**
     * Legacy test case: mgC002.v
     */
    @Test
    @Tag("positive")
    public void mgC002_document() throws Exception {
        validDocument("mgC002.xsd", "mgC002.xml", "mgc002-mgC002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgC002_validationCheck() throws Exception {
        validationCheck("mgC002.xsd", "mgC002.xml");
    }

    /**
     * TEST :model groups (ALL) : all: check that maxOccurs default is 1, elements in instant XML = 2, minOccurs=absent,
     * maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC003() throws Exception {
        checkSignature("mgC003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs can have value of 0 or 1 max occurs can only have 1 as value,
     * minOccurs=0, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC004() throws Exception {
        checkSignature("mgC004.xsd");
    }

    /**
     * Legacy test case: mgC004.v
     */
    @Test
    @Tag("positive")
    public void mgC004_document() throws Exception {
        validDocument("mgC004.xsd", "mgC004.xml", "mgc004-mgC004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgC004_validationCheck() throws Exception {
        validationCheck("mgC004.xsd", "mgC004.xml");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=0, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC005() throws Exception {
        checkSignature("mgC005.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=1, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC006() throws Exception {
        checkSignature("mgC006.xsd");
    }

    /**
     * Legacy test case: mgC006.v
     */
    @Test
    @Tag("positive")
    public void mgC006_document() throws Exception {
        validDocument("mgC006.xsd", "mgC006.xml", "mgc006-mgC006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgC006_validationCheck() throws Exception {
        validationCheck("mgC006.xsd", "mgC006.xml");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=2, minOccurs=1, maxOccurs=absent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC007() throws Exception {
        checkSignature("mgC007.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs can have value of 0 or 1 max occurs can only have 1 as value,
     * minOccurs=2, maxOccurs=absent
     */
    @Test
    @Tag("negative")
    public void mgC008() {
        assertCompilationFails("mgC008.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: minOccurs can have value of 0 or 1 max occurs can only have 1 as value,
     * minOccurs=absent, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgC009() {
        assertCompilationFails("mgC009.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=0, minOccurs=absent, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC010() throws Exception {
        checkSignature("mgC010.xsd");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=1, minOccurs=absent, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC011() throws Exception {
        checkSignature("mgC011.xsd");
    }

    /**
     * Legacy test case: mgC011.v
     */
    @Test
    @Tag("positive")
    public void mgC011_document() throws Exception {
        validDocument("mgC011.xsd", "mgC011.xml", "mgc011-mgC011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgC011_validationCheck() throws Exception {
        validationCheck("mgC011.xsd", "mgC011.xml");
    }

    /**
     * TEST :model groups (ALL) : all: elements in instant XML=2, minOccurs=absent, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC012() throws Exception {
        checkSignature("mgC012.xsd");
    }

    /**
     * TEST :model groups (ALL) : , minOccurs=absent, maxOccurs=2
     */
    @Test
    @Tag("negative")
    public void mgC013() {
        assertCompilationFails("mgC013.xsd");
    }

    /**
     * TEST :model groups (ALL) : all with default minOccurs and maxOccurs with optional element children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgC014() throws Exception {
        checkSignature("mgC014.xsd");
    }

    /**
     * Legacy test case: mgC014.v
     */
    @Test
    @Tag("positive")
    public void mgC014_document() throws Exception {
        validDocument("mgC014.xsd", "mgC014.xml", "mgc014-mgC014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgC014_validationCheck() throws Exception {
        validationCheck("mgC014.xsd", "mgC014.xml");
    }

    /**
     * TEST :model groups (ALL) : all: with any attribute with no schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgD001() throws Exception {
        checkSignature("mgD001.xsd");
    }

    /**
     * Legacy test case: mgD001.v
     */
    @Test
    @Tag("positive")
    public void mgD001_document() throws Exception {
        validDocument("mgD001.xsd", "mgD001.xml", "mgd001-mgD001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgD001_validationCheck() throws Exception {
        validationCheck("mgD001.xsd", "mgD001.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with any attribute with no schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgD005() throws Exception {
        checkSignature("mgD005.xsd");
    }

    /**
     * Legacy test case: mgD005.v
     */
    @Test
    @Tag("positive")
    public void mgD005_document() throws Exception {
        validDocument("mgD005.xsd", "mgD005.xml", "mgd005-mgD005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgD005_validationCheck() throws Exception {
        validationCheck("mgD005.xsd", "mgD005.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: with any attribute with no schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgD009() throws Exception {
        checkSignature("mgD009.xsd");
    }

    /**
     * Legacy test case: mgD009.v
     */
    @Test
    @Tag("positive")
    public void mgD009_document() throws Exception {
        validDocument("mgD009.xsd", "mgD009.xml", "mgd009-mgD009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgD009_validationCheck() throws Exception {
        validationCheck("mgD009.xsd", "mgD009.xml");
    }

    /**
     * TEST :model groups (ALL) : test using of minOccurs=0 and allowing elements to not exists
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgD013() throws Exception {
        checkSignature("mgD013.xsd");
    }

    /**
     * Legacy test case: mgD013.v
     */
    @Test
    @Tag("positive")
    public void mgD013_document() throws Exception {
        validDocument("mgD013.xsd", "mgD013.xml", "mgd013-mgD013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgD013_validationCheck() throws Exception {
        validationCheck("mgD013.xsd", "mgD013.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgEa001() {
        assertCompilationFails("mgEa001.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgEa002() {
        assertCompilationFails("mgEa002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgEa003() {
        assertCompilationFails("mgEa003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = unbounded
     */
    @Test
    @Tag("negative")
    public void mgEa004() {
        assertCompilationFails("mgEa004.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = 9999999999
     */
    @Test
    @Tag("negative")
    public void mgEa005() {
        assertCompilationFails("mgEa005.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgEa006() {
        assertCompilationFails("mgEa006.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgEa007() {
        assertCompilationFails("mgEa007.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: minOccurs = &amp;
     */
    @Test
    @Tag("negative")
    public void mgEa008() {
        assertCompilationFails("mgEa008.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgEb001() {
        assertCompilationFails("mgEb001.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgEb002() {
        assertCompilationFails("mgEb002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgEb003() {
        assertCompilationFails("mgEb003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgEb004() throws Exception {
        checkSignature("mgEb004.xsd");
    }

    /**
     * Legacy test case: mgEb004.v
     */
    @Test
    @Tag("positive")
    public void mgEb004_document() throws Exception {
        validDocument("mgEb004.xsd", "mgEb004.xml", "mgeb004-mgEb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgEb004_validationCheck() throws Exception {
        validationCheck("mgEb004.xsd", "mgEb004.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = 8
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgEb005() throws Exception {
        checkSignature("mgEb005.xsd");
    }

    /**
     * Legacy test case: mgEb005.v
     */
    @Test
    @Tag("positive")
    public void mgEb005_document() throws Exception {
        validDocument("mgEb005.xsd", "mgEb005.xml", "mgeb005-mgEb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgEb005_validationCheck() throws Exception {
        validationCheck("mgEb005.xsd", "mgEb005.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgEb006() {
        assertCompilationFails("mgEb006.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgEb007() {
        assertCompilationFails("mgEb007.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: maxOccurs = &amp;
     */
    @Test
    @Tag("negative")
    public void mgEb008() {
        assertCompilationFails("mgEb008.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgHa001() {
        assertCompilationFails("mgHa001.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgHa002() {
        assertCompilationFails("mgHa002.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgHa003() {
        assertCompilationFails("mgHa003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = unbounded
     */
    @Test
    @Tag("negative")
    public void mgHa004() {
        assertCompilationFails("mgHa004.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = 9999999999
     */
    @Test
    @Tag("negative")
    public void mgHa005() {
        assertCompilationFails("mgHa005.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgHa006() {
        assertCompilationFails("mgHa006.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgHa007() {
        assertCompilationFails("mgHa007.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: minOccurs = &amp;
     */
    @Test
    @Tag("negative")
    public void mgHa008() {
        assertCompilationFails("mgHa008.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = empty
     */
    @Test
    @Tag("negative")
    public void mgHb001() {
        assertCompilationFails("mgHb001.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = -1
     */
    @Test
    @Tag("negative")
    public void mgHb002() {
        assertCompilationFails("mgHb002.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = *
     */
    @Test
    @Tag("negative")
    public void mgHb003() {
        assertCompilationFails("mgHb003.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = unbounded
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgHb004() throws Exception {
        checkSignature("mgHb004.xsd");
    }

    /**
     * Legacy test case: mgHb004.v
     */
    @Test
    @Tag("positive")
    public void mgHb004_document() throws Exception {
        validDocument("mgHb004.xsd", "mgHb004.xml", "mghb004-mgHb004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgHb004_validationCheck() throws Exception {
        validationCheck("mgHb004.xsd", "mgHb004.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = 5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgHb005() throws Exception {
        checkSignature("mgHb005.xsd");
    }

    /**
     * Legacy test case: mgHb005.v
     */
    @Test
    @Tag("positive")
    public void mgHb005_document() throws Exception {
        validDocument("mgHb005.xsd", "mgHb005.xml", "mghb005-mgHb005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgHb005_validationCheck() throws Exception {
        validationCheck("mgHb005.xsd", "mgHb005.xml");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = a
     */
    @Test
    @Tag("negative")
    public void mgHb006() {
        assertCompilationFails("mgHb006.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = ?
     */
    @Test
    @Tag("negative")
    public void mgHb007() {
        assertCompilationFails("mgHb007.xsd");
    }

    /**
     * TEST :model groups (ALL) : choice: maxOccurs = &amp;
     */
    @Test
    @Tag("negative")
    public void mgHb008() {
        assertCompilationFails("mgHb008.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with NO elements (max=min=absent), 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK001() throws Exception {
        checkSignature("mgK001.xsd");
    }

    /**
     * Legacy test case: mgK001.v
     */
    @Test
    @Tag("positive")
    public void mgK001_document() throws Exception {
        validDocument("mgK001.xsd", "mgK001.xml", "mgk001-mgK001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgK001_validationCheck() throws Exception {
        validationCheck("mgK001.xsd", "mgK001.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with NO elements, 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK002() throws Exception {
        checkSignature("mgK002.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 1 elements, 0 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK003() throws Exception {
        checkSignature("mgK003.xsd");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 1 elements, 1 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK004() throws Exception {
        checkSignature("mgK004.xsd");
    }

    /**
     * Legacy test case: mgK004.v
     */
    @Test
    @Tag("positive")
    public void mgK004_document() throws Exception {
        validDocument("mgK004.xsd", "mgK004.xml", "mgk004-mgK004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgK004_validationCheck() throws Exception {
        validationCheck("mgK004.xsd", "mgK004.xml");
    }

    /**
     * TEST :model groups (ALL) : sequence: with 1 elements, 2 element is in the instant XML doc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgK005() throws Exception {
        checkSignature("mgK005.xsd");
    }
}
