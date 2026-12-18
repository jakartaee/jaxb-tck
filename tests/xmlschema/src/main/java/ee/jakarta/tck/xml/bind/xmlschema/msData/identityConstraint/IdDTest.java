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

package ee.jakarta.tck.xml.bind.xmlschema.msData.identityConstraint;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/identityConstraint/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class IdDTest extends MultiSchemaTestSupport {

    public IdDTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with optional attribute id = 'foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD001() throws Exception {
        checkSignature("idD001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with optional attribute id = 'foo123'
     * , another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void idD002() {
        assertCompilationFails("idD002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with optional attribute id = 'foo123'
     * , an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD003() throws Exception {
        checkSignature("idD003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void idD004() {
        assertCompilationFails("idD004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void idD005() {
        assertCompilationFails("idD005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with attribute name = 'fooID'
     */
    @Test
    @Tag("negative")
    public void idD006() {
        assertCompilationFails("idD006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector is defined globally
     */
    @Test
    @Tag("negative")
    public void idD007() {
        assertCompilationFails("idD007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector is a child of unique
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD008() throws Exception {
        checkSignature("idD008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector is a child of key
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD009() throws Exception {
        checkSignature("idD009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector is a child of keyref
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD010() throws Exception {
        checkSignature("idD010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector is a child of element
     */
    @Test
    @Tag("negative")
    public void idD011() {
        assertCompilationFails("idD011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with mandatory attribute xpath = ''
     */
    @Test
    @Tag("negative")
    public void idD012() {
        assertCompilationFails("idD012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with mandatory attribute xpath
     * contains valid Xpath subset
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD013() throws Exception {
        checkSignature("idD013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with mandatory attribute xpath
     * contains invalid Xpath subset
     */
    @Test
    @Tag("negative")
    public void idD014() {
        assertCompilationFails("idD014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector Declaration with attribute of non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD015() throws Exception {
        checkSignature("idD015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of single annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idD016() throws Exception {
        checkSignature("idD016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content with two annotations
     */
    @Test
    @Tag("negative")
    public void idD017() {
        assertCompilationFails("idD017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of selector
     */
    @Test
    @Tag("negative")
    public void idD018() {
        assertCompilationFails("idD018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of selector and field
     */
    @Test
    @Tag("negative")
    public void idD019() {
        assertCompilationFails("idD019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of field
     */
    @Test
    @Tag("negative")
    public void idD020() {
        assertCompilationFails("idD020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of annotation then field
     */
    @Test
    @Tag("negative")
    public void idD021() {
        assertCompilationFails("idD021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of two fields
     */
    @Test
    @Tag("negative")
    public void idD022() {
        assertCompilationFails("idD022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of attribute
     */
    @Test
    @Tag("negative")
    public void idD023() {
        assertCompilationFails("idD023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of element
     */
    @Test
    @Tag("negative")
    public void idD024() {
        assertCompilationFails("idD024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of simpleType
     */
    @Test
    @Tag("negative")
    public void idD025() {
        assertCompilationFails("idD025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of complexType
     */
    @Test
    @Tag("negative")
    public void idD026() {
        assertCompilationFails("idD026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of unique
     */
    @Test
    @Tag("negative")
    public void idD027() {
        assertCompilationFails("idD027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of key
     */
    @Test
    @Tag("negative")
    public void idD028() {
        assertCompilationFails("idD028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of keyref
     */
    @Test
    @Tag("negative")
    public void idD029() {
        assertCompilationFails("idD029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of all
     */
    @Test
    @Tag("negative")
    public void idD030() {
        assertCompilationFails("idD030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of choice
     */
    @Test
    @Tag("negative")
    public void idD031() {
        assertCompilationFails("idD031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of sequence
     */
    @Test
    @Tag("negative")
    public void idD032() {
        assertCompilationFails("idD032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : selector element, content of any
     */
    @Test
    @Tag("negative")
    public void idD033() {
        assertCompilationFails("idD033.xsd");
    }
}
