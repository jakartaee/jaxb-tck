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
public class MgQTest extends MultiSchemaTestSupport {

    public MgQTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.modelgroups");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), both under all
     */
    @Test
    @Tag("negative")
    public void mgQ001() {
        assertCompilationFails("mgQ001.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), both under sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ002() throws Exception {
        checkSignature("mgQ002.xsd");
    }

    /**
     * Legacy test case: mgQ002.v
     */
    @Test
    @Tag("positive")
    public void mgQ002_document() throws Exception {
        validDocument("mgQ002.xsd", "mgQ002.xml", "mgq002-mgQ002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ002_validationCheck() throws Exception {
        validationCheck("mgQ002.xsd", "mgQ002.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), both under choice
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ003() throws Exception {
        checkSignature("mgQ003.xsd");
    }

    /**
     * Legacy test case: mgQ003.v
     */
    @Test
    @Tag("positive")
    public void mgQ003_document() throws Exception {
        validDocument("mgQ003.xsd", "mgQ003.xml", "mgq003-mgQ003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ003_validationCheck() throws Exception {
        validationCheck("mgQ003.xsd", "mgQ003.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'sequence' inside 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ004() {
        assertCompilationFails("mgQ004.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'choice' inside 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ005() {
        assertCompilationFails("mgQ005.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'choice' inside 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ006() throws Exception {
        checkSignature("mgQ006.xsd");
    }

    /**
     * Legacy test case: mgQ006.v
     */
    @Test
    @Tag("positive")
    public void mgQ006_document() throws Exception {
        validDocument("mgQ006.xsd", "mgQ006.xml", "mgq006-mgQ006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ006_validationCheck() throws Exception {
        validationCheck("mgQ006.xsd", "mgQ006.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'sequence' inside 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ007() throws Exception {
        checkSignature("mgQ007.xsd");
    }

    /**
     * Legacy test case: mgQ007.v
     */
    @Test
    @Tag("positive")
    public void mgQ007_document() throws Exception {
        validDocument("mgQ007.xsd", "mgQ007.xml", "mgq007-mgQ007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ007_validationCheck() throws Exception {
        validationCheck("mgQ007.xsd", "mgQ007.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one
     * under 'choice' inside 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ008() throws Exception {
        checkSignature("mgQ008.xsd");
    }

    /**
     * Legacy test case: mgQ008.v
     */
    @Test
    @Tag("positive")
    public void mgQ008_document() throws Exception {
        validDocument("mgQ008.xsd", "mgQ008.xml", "mgq008-mgQ008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ008_validationCheck() throws Exception {
        validationCheck("mgQ008.xsd", "mgQ008.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one
     * under 'sequence' inside 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ009() throws Exception {
        checkSignature("mgQ009.xsd");
    }

    /**
     * Legacy test case: mgQ009.v
     */
    @Test
    @Tag("positive")
    public void mgQ009_document() throws Exception {
        validDocument("mgQ009.xsd", "mgQ009.xml", "mgq009-mgQ009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ009_validationCheck() throws Exception {
        validationCheck("mgQ009.xsd", "mgQ009.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'sequence' inside 'sequence' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ010() {
        assertCompilationFails("mgQ010.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'choice' inside 'sequence' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ011() {
        assertCompilationFails("mgQ011.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'sequence' inside 'choice' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ012() {
        assertCompilationFails("mgQ012.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'all', one under
     * 'choice' inside 'choice' of 'all'
     */
    @Test
    @Tag("negative")
    public void mgQ013() {
        assertCompilationFails("mgQ013.xsd");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'sequence' inside 'sequence' of 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ014() throws Exception {
        checkSignature("mgQ014.xsd");
    }

    /**
     * Legacy test case: mgQ014.v
     */
    @Test
    @Tag("positive")
    public void mgQ014_document() throws Exception {
        validDocument("mgQ014.xsd", "mgQ014.xml", "mgq014-mgQ014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ014_validationCheck() throws Exception {
        validationCheck("mgQ014.xsd", "mgQ014.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'choice' inside 'sequence' of 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ015() throws Exception {
        checkSignature("mgQ015.xsd");
    }

    /**
     * Legacy test case: mgQ015.v
     */
    @Test
    @Tag("positive")
    public void mgQ015_document() throws Exception {
        validDocument("mgQ015.xsd", "mgQ015.xml", "mgq015-mgQ015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ015_validationCheck() throws Exception {
        validationCheck("mgQ015.xsd", "mgQ015.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'sequence' inside 'choice' of 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ016() throws Exception {
        checkSignature("mgQ016.xsd");
    }

    /**
     * Legacy test case: mgQ016.v
     */
    @Test
    @Tag("positive")
    public void mgQ016_document() throws Exception {
        validDocument("mgQ016.xsd", "mgQ016.xml", "mgq016-mgQ016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ016_validationCheck() throws Exception {
        validationCheck("mgQ016.xsd", "mgQ016.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'sequence', one
     * under 'choice' inside 'choice' of 'sequence'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ017() throws Exception {
        checkSignature("mgQ017.xsd");
    }

    /**
     * Legacy test case: mgQ017.v
     */
    @Test
    @Tag("positive")
    public void mgQ017_document() throws Exception {
        validDocument("mgQ017.xsd", "mgQ017.xml", "mgq017-mgQ017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ017_validationCheck() throws Exception {
        validationCheck("mgQ017.xsd", "mgQ017.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one
     * under 'sequence' inside 'sequence' of 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ018() throws Exception {
        checkSignature("mgQ018.xsd");
    }

    /**
     * Legacy test case: mgQ018.v
     */
    @Test
    @Tag("positive")
    public void mgQ018_document() throws Exception {
        validDocument("mgQ018.xsd", "mgQ018.xml", "mgq018-mgQ018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ018_validationCheck() throws Exception {
        validationCheck("mgQ018.xsd", "mgQ018.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one
     * under 'choice' inside 'sequence' of 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ019() throws Exception {
        checkSignature("mgQ019.xsd");
    }

    /**
     * Legacy test case: mgQ019.v
     */
    @Test
    @Tag("positive")
    public void mgQ019_document() throws Exception {
        validDocument("mgQ019.xsd", "mgQ019.xml", "mgq019-mgQ019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ019_validationCheck() throws Exception {
        validationCheck("mgQ019.xsd", "mgQ019.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one
     * under 'sequence' inside 'choice' of 'choice'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void mgQ020() throws Exception {
        checkSignature("mgQ020.xsd");
    }

    /**
     * Legacy test case: mgQ020.v
     */
    @Test
    @Tag("positive")
    public void mgQ020_document() throws Exception {
        validDocument("mgQ020.xsd", "mgQ020.xml", "mgq020-mgQ020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void mgQ020_validationCheck() throws Exception {
        validationCheck("mgQ020.xsd", "mgQ020.xml");
    }

    /**
     * TEST :model groups (ALL) : 2 particles with idendical element declarations (same type), one under 'choice', one is
     * from sequence, model is non-deterministic
     */
    @Test
    @Tag("negative")
    public void mgQ021() {
        assertCompilationFails("mgQ021.xsd");
    }
}
