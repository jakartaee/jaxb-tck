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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/modelGroups/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Model_Groups">Model_Groups</a>
 */
public class MgOTest extends MultiSchemaTestSupport {

    public MgOTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : all has particle with minOccurs=maxOccur = 0
     */
    @Test
    @Tag("negative")
    public void mgO001() {
        assertCompilationFails("mgO001.xsd");
    }

    /**
     * TEST :model groups (ALL) : all has particle with minOccurs=maxOccur = 1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO002() throws Exception {
        checkSignature("mgO002.xsd");
    }

    /**
     * Legacy test case: mgO002.v
     */
    @Test
    @Tag("positive")
    public void mgO002_document() throws Exception {
        validDocument("mgO002.xsd", "mgO002.xml", "mgo002-mgO002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO002_validationCheck() throws Exception {
        validationCheck("mgO002.xsd", "mgO002.xml");
    }

    /**
     * TEST :model groups (ALL) : all has particle with minOccurs=0, maxOccur = 2
     */
    @Test
    @Tag("negative")
    public void mgO003() {
        assertCompilationFails("mgO003.xsd");
    }

    /**
     * TEST :model groups (ALL) : all appear under 'complexType', which is part of a complexType, and particles in all has
     * maxOccurs=minOccurs (0 | 1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO004() throws Exception {
        checkSignature("mgO004.xsd");
    }

    /**
     * Legacy test case: mgO004.v
     */
    @Test
    @Tag("positive")
    public void mgO004_document() throws Exception {
        validDocument("mgO004.xsd", "mgO004.xml", "mgo004-mgO004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO004_validationCheck() throws Exception {
        validationCheck("mgO004.xsd", "mgO004.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', which is part of a complexType and has
     * maxOccurs=minOccurs (0 | 1)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO005() throws Exception {
        checkSignature("mgO005.xsd");
    }

    /**
     * Legacy test case: mgO005.v
     */
    @Test
    @Tag("positive")
    public void mgO005_document() throws Exception {
        validDocument("mgO005.xsd", "mgO005.xml", "mgo005-mgO005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO005_validationCheck() throws Exception {
        validationCheck("mgO005.xsd", "mgO005.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO006() throws Exception {
        checkSignature("mgO006.xsd");
    }

    /**
     * Legacy test case: mgO006.v
     */
    @Test
    @Tag("positive")
    public void mgO006_document() throws Exception {
        validDocument("mgO006.xsd", "mgO006.xml", "mgo006-mgO006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO006_validationCheck() throws Exception {
        validationCheck(List.of("mgO006.xsd"), "mgO006.xml", "mgO006.xsd", "mgO006B.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'extension', whiche is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO007() throws Exception {
        checkSignature("mgO007.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'restriction', which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO008() throws Exception {
        checkSignature("mgO008.xsd");
    }

    /**
     * Legacy test case: mgO008.v
     */
    @Test
    @Tag("positive")
    public void mgO008_document() throws Exception {
        validDocument("mgO008.xsd", "mgO008.xml", "mgo008-mgO008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO008_validationCheck() throws Exception {
        validationCheck("mgO008.xsd", "mgO008.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO009() throws Exception {
        checkSignature("mgO009.xsd");
    }

    /**
     * Legacy test case: mgO009.v
     */
    @Test
    @Tag("positive")
    public void mgO009_document() throws Exception {
        validDocument("mgO009.xsd", "mgO009.xml", "mgo009-mgO009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO009_validationCheck() throws Exception {
        validationCheck("mgO009.xsd", "mgO009.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO010() throws Exception {
        checkSignature("mgO010.xsd");
    }

    /**
     * Legacy test case: mgO010.v
     */
    @Test
    @Tag("positive")
    public void mgO010_document() throws Exception {
        validDocument("mgO010.xsd", "mgO010.xml", "mgo010-mgO010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO010_validationCheck() throws Exception {
        validationCheck("mgO010.xsd", "mgO010.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'complexType', whiche is part of a complexType, and
     * particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO011() throws Exception {
        checkSignature("mgO011.xsd");
    }

    /**
     * Legacy test case: mgO011.v
     */
    @Test
    @Tag("positive")
    public void mgO011_document() throws Exception {
        validDocument("mgO011.xsd", "mgO011.xml", "mgo011-mgO011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO011_validationCheck() throws Exception {
        validationCheck("mgO011.xsd", "mgO011.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is part of a complexType, and particles
     * in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("negative")
    public void mgO012() {
        assertCompilationFails("mgO012.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', whiche is part of a complexType, and
     * particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    public void mgO013() {
        assertCompiles("mgO013.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'extension', whiche is part of a complexType, and
     * particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO014() throws Exception {
        checkSignature("mgO014.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'restriction', whiche is part of a complexType, and
     * particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO015() throws Exception {
        checkSignature("mgO015.xsd");
    }

    /**
     * Legacy test case: mgO015.v
     */
    @Test
    @Tag("positive")
    public void mgO015_document() throws Exception {
        validDocument("mgO015.xsd", "mgO015.xml", "mgo015-mgO015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO015_validationCheck() throws Exception {
        validationCheck("mgO015.xsd", "mgO015.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' with maxOccurs=minOccurs=1, , whiche is part
     * of a complexType, and particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO016() throws Exception {
        checkSignature("mgO016.xsd");
    }

    /**
     * Legacy test case: mgO016.v
     */
    @Test
    @Tag("positive")
    public void mgO016_document() throws Exception {
        validDocument("mgO016.xsd", "mgO016.xml", "mgo016-mgO016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO016_validationCheck() throws Exception {
        validationCheck("mgO016.xsd", "mgO016.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=minOccurs=1 , whiche is part of
     * a complexType, and particles in all has maxOccurs=minOccurs (absent)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO017() throws Exception {
        checkSignature("mgO017.xsd");
    }

    /**
     * Legacy test case: mgO017.v
     */
    @Test
    @Tag("positive")
    public void mgO017_document() throws Exception {
        validDocument("mgO017.xsd", "mgO017.xml", "mgo017-mgO017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO017_validationCheck() throws Exception {
        validationCheck("mgO017.xsd", "mgO017.xml");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'complexType' has minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO018() {
        assertCompilationFails("mgO018.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', all has minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO019() {
        assertCompilationFails("mgO019.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', whiche is part of a complexType, and
     * particles in all has minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO020() {
        assertCompilationFails("mgO020.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'extension', which is part of a complexType, and has minOccurs=0,
     * maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO021() {
        assertCompilationFails("mgO021.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'restriction', which is part of a complexType, and has minOccurs=0,
     * maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO022() {
        assertCompilationFails("mgO022.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' with maxOccurs=minOccurs=1, , whiche is part
     * of a complexType, and particles in all has minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO023() {
        assertCompilationFails("mgO023.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=minOccurs=1 , whiche is part of
     * a complexType, and particles in all has minOccurs=0, maxOccurs=0
     */
    @Test
    @Tag("negative")
    public void mgO024() {
        assertCompilationFails("mgO024.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'complexType', whiche is part of a complexType, and
     * particles in all has minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgO025() {
        assertCompilationFails("mgO025.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is part of a complexType, and particles
     * in all has minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgO026() {
        assertCompilationFails("mgO026.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', which is part of a complexType, and
     * particles in all has minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgO027() {
        assertCompilationFails("mgO027.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'extension', which is part of a complexType, and has minOccurs=0,
     * maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO028() throws Exception {
        checkSignature("mgO028.xsd");
    }

    /**
     * TEST :model groups (ALL) : 'all', appear under 'restriction', which is part of a complexType, and has minOccurs=0,
     * maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO029() throws Exception {
        checkSignature("mgO029.xsd");
    }

    /**
     * Legacy test case: mgO029.v
     */
    @Test
    @Tag("positive")
    public void mgO029_document() throws Exception {
        validDocument("mgO029.xsd", "mgO029.xml", "mgo029-mgO029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO029_validationCheck() throws Exception {
        validationCheck("mgO029.xsd", "mgO029.xml");
    }

    /**
     * TEST :model groups (ALL) : 'all', and has minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO030() throws Exception {
        checkSignature("mgO030.xsd");
    }

    /**
     * Legacy test case: mgO030.v
     */
    @Test
    @Tag("positive")
    public void mgO030_document() throws Exception {
        validDocument("mgO030.xsd", "mgO030.xml", "mgo030-mgO030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO030_validationCheck() throws Exception {
        validationCheck("mgO030.xsd", "mgO030.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=minOccurs=1 , which is part of a
     * complexType, and group ref has minOccurs=0, maxOccurs=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO031() throws Exception {
        checkSignature("mgO031.xsd");
    }

    /**
     * Legacy test case: mgO031.v
     */
    @Test
    @Tag("positive")
    public void mgO031_document() throws Exception {
        validDocument("mgO031.xsd", "mgO031.xml", "mgo031-mgO031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO031_validationCheck() throws Exception {
        validationCheck("mgO031.xsd", "mgO031.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'complexType', whiche is part of a complexType, and
     * particles in all has minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgO032() {
        assertCompilationFails("mgO032.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'schema', whiche is part of a complexType, and particles
     * in all has minOccurs=1, maxOccurs=1
     */
    @Test
    @Tag("negative")
    public void mgO033() {
        assertCompilationFails("mgO033.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'redefine', which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO034() throws Exception {
        checkSignature("mgO034.xsd");
    }

    /**
     * Legacy test case: mgO034.v
     */
    @Test
    @Tag("positive")
    public void mgO034_document() throws Exception {
        validDocument("mgO034.xsd", "mgO034.xml", "mgo034-mgO034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO034_validationCheck() throws Exception {
        validationCheck(List.of("mgO034.xsd"), "mgO034.xml", "mgO034.xsd", "mgO034B.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'extension', which is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO035() throws Exception {
        checkSignature("mgO035.xsd");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'restriction', whiche is part of a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO036() throws Exception {
        checkSignature("mgO036.xsd");
    }

    /**
     * Legacy test case: mgO036.v
     */
    @Test
    @Tag("positive")
    public void mgO036_document() throws Exception {
        validDocument("mgO036.xsd", "mgO036.xml", "mgo036-mgO036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO036_validationCheck() throws Exception {
        validationCheck("mgO036.xsd", "mgO036.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'sequence' with maxOccurs=minOccurs=1, which is part of
     * a complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO037() throws Exception {
        checkSignature("mgO037.xsd");
    }

    /**
     * Legacy test case: mgO037.v
     */
    @Test
    @Tag("positive")
    public void mgO037_document() throws Exception {
        validDocument("mgO037.xsd", "mgO037.xml", "mgo037-mgO037.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO037_validationCheck() throws Exception {
        validationCheck("mgO037.xsd", "mgO037.xml");
    }

    /**
     * TEST :model groups (ALL) : group' with 'all', appear under 'choice' with maxOccurs=minOccurs=1 , which is part of a
     * complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgO038() throws Exception {
        checkSignature("mgO038.xsd");
    }

    /**
     * Legacy test case: mgO038.v
     */
    @Test
    @Tag("positive")
    public void mgO038_document() throws Exception {
        validDocument("mgO038.xsd", "mgO038.xml", "mgo038-mgO038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgO038_validationCheck() throws Exception {
        validationCheck("mgO038.xsd", "mgO038.xml");
    }
}
