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
public class IdETest extends MultiSchemaTestSupport {

    public IdETest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with optional attribute id = 'foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE001() throws Exception {
        checkSignature("idE001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with optional attribute id = 'foo123' ,
     * another object with an ID ='foo123'
     */
    @Test
    @Tag("negative")
    public void idE002() {
        assertCompilationFails("idE002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with optional attribute id = 'foo123' ,
     * an included object with and ID='foo123'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE003() throws Exception {
        checkSignature("idE003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with optional attribute id = ''
     */
    @Test
    @Tag("negative")
    public void idE004() {
        assertCompilationFails("idE004.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with optional attribute id = '123'
     */
    @Test
    @Tag("negative")
    public void idE005() {
        assertCompilationFails("idE005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with attribute name = 'fooID'
     */
    @Test
    @Tag("negative")
    public void idE006() {
        assertCompilationFails("idE006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field is defined globally
     */
    @Test
    @Tag("negative")
    public void idE007() {
        assertCompilationFails("idE007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field is a child of unique
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE008() throws Exception {
        checkSignature("idE008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field is a child of key
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE009() throws Exception {
        checkSignature("idE009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field is a child of keyref
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE010() throws Exception {
        checkSignature("idE010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field is a child of element
     */
    @Test
    @Tag("negative")
    public void idE011() {
        assertCompilationFails("idE011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with mandatory attribute xpath = ''
     */
    @Test
    @Tag("negative")
    public void idE012() {
        assertCompilationFails("idE012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with mandatory attribute xpath contains
     * valid Xpath subset
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE013() throws Exception {
        checkSignature("idE013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with mandatory attribute xpath contains
     * invalid Xpath subset
     */
    @Test
    @Tag("negative")
    public void idE014() {
        assertCompilationFails("idE014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field Declaration with attribute of non-schema namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE015() throws Exception {
        checkSignature("idE015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of single annotation
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idE016() throws Exception {
        checkSignature("idE016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content with two annotations
     */
    @Test
    @Tag("negative")
    public void idE017() {
        assertCompilationFails("idE017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of selector
     */
    @Test
    @Tag("negative")
    public void idE018() {
        assertCompilationFails("idE018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of selector and field
     */
    @Test
    @Tag("negative")
    public void idE019() {
        assertCompilationFails("idE019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of field
     */
    @Test
    @Tag("negative")
    public void idE020() {
        assertCompilationFails("idE020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of annotation then field
     */
    @Test
    @Tag("negative")
    public void idE021() {
        assertCompilationFails("idE021.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of two fields
     */
    @Test
    @Tag("negative")
    public void idE022() {
        assertCompilationFails("idE022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of attribute
     */
    @Test
    @Tag("negative")
    public void idE023() {
        assertCompilationFails("idE023.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of element
     */
    @Test
    @Tag("negative")
    public void idE024() {
        assertCompilationFails("idE024.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of simpleType
     */
    @Test
    @Tag("negative")
    public void idE025() {
        assertCompilationFails("idE025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of complexType
     */
    @Test
    @Tag("negative")
    public void idE026() {
        assertCompilationFails("idE026.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of unique
     */
    @Test
    @Tag("negative")
    public void idE027() {
        assertCompilationFails("idE027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of key
     */
    @Test
    @Tag("negative")
    public void idE028() {
        assertCompilationFails("idE028.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of keyref
     */
    @Test
    @Tag("negative")
    public void idE029() {
        assertCompilationFails("idE029.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of all
     */
    @Test
    @Tag("negative")
    public void idE030() {
        assertCompilationFails("idE030.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of choice
     */
    @Test
    @Tag("negative")
    public void idE031() {
        assertCompilationFails("idE031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of sequence
     */
    @Test
    @Tag("negative")
    public void idE032() {
        assertCompilationFails("idE032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : field element, content of any
     */
    @Test
    @Tag("negative")
    public void idE033() {
        assertCompilationFails("idE033.xsd");
    }
}
