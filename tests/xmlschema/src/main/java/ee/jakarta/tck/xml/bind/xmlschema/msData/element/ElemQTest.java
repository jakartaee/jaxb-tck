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

package ee.jakarta.tck.xml.bind.xmlschema.msData.element;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/element/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cElement_Declarations">cElement_Declarations</a>
 */
public class ElemQTest extends MultiSchemaTestSupport {

    public ElemQTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with just annotation
     */
    @Test
    @Tag("positive")
    public void elemQ001() {
        assertCompiles("elemQ001.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with annotation and type
     */
    @Test
    @Tag("positive")
    public void elemQ002() {
        assertCompiles("elemQ002.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with annotation and simpleType
     */
    @Test
    @Tag("positive")
    public void elemQ003() {
        assertCompiles("elemQ003.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with simpleType and annotation
     */
    @Test
    @Tag("negative")
    public void elemQ004() {
        assertCompilationFails("elemQ004.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with annotation and complexType
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ005() throws Exception {
        checkSignature("elemQ005.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Element with complexType and annotation
     */
    @Test
    @Tag("negative")
    public void elemQ006() {
        assertCompilationFails("elemQ006.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default minOccurs and no
     * occurences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ007() throws Exception {
        checkSignature("elemQ007.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default maxOccurs and 1
     * occurrence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ008() throws Exception {
        checkSignature("elemQ008.xsd");
    }

    /**
     * Legacy test case: elemQ008.v
     */
    @Test
    @Tag("positive")
    public void elemQ008_document() throws Exception {
        validDocument("elemQ008.xsd", "elemQ008.xml", "elemq008-elemQ008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ008_validationCheck() throws Exception {
        validationCheck("elemQ008.xsd", "elemQ008.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default maxOccurs and 2
     * occurrences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ009() throws Exception {
        checkSignature("elemQ009.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and no
     * occurences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ010() throws Exception {
        checkSignature("elemQ010.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and 1
     * occurrence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ011() throws Exception {
        checkSignature("elemQ011.xsd");
    }

    /**
     * Legacy test case: elemQ011.v
     */
    @Test
    @Tag("positive")
    public void elemQ011_document() throws Exception {
        validDocument("elemQ011.xsd", "elemQ011.xml", "elemq011-elemQ011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ011_validationCheck() throws Exception {
        validationCheck("elemQ011.xsd", "elemQ011.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and 2
     * occurrences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ012() throws Exception {
        checkSignature("elemQ012.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and maxOccurs
     * = 2 and 2 occurrences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ013() throws Exception {
        checkSignature("elemQ013.xsd");
    }

    /**
     * Legacy test case: elemQ013.v
     */
    @Test
    @Tag("positive")
    public void elemQ013_document() throws Exception {
        validDocument("elemQ013.xsd", "elemQ013.xml", "elemq013-elemQ013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ013_validationCheck() throws Exception {
        validationCheck("elemQ013.xsd", "elemQ013.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and maxOccurs
     * = 2 and 3 occurrences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ014() throws Exception {
        checkSignature("elemQ014.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with minOccurs = 1 and maxOccurs
     * = unbounded and 3 occurrences
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ015() throws Exception {
        checkSignature("elemQ015.xsd");
    }

    /**
     * Legacy test case: elemQ015.v
     */
    @Test
    @Tag("positive")
    public void elemQ015_document() throws Exception {
        validDocument("elemQ015.xsd", "elemQ015.xml", "elemq015-elemQ015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ015_validationCheck() throws Exception {
        validationCheck("elemQ015.xsd", "elemQ015.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with element with nillable =
     * true and fixed=Hello
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ016() throws Exception {
        checkSignature("elemQ016.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with fixed=Hello andDocument
     * contains Hello
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ017() throws Exception {
        checkSignature("elemQ017.xsd");
    }

    /**
     * Legacy test case: elemQ017.v
     */
    @Test
    @Tag("positive")
    public void elemQ017_document() throws Exception {
        validDocument("elemQ017.xsd", "elemQ017.xml", "elemq017-elemQ017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ017_validationCheck() throws Exception {
        validationCheck("elemQ017.xsd", "elemQ017.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with fixed=Hello andDocument
     * contains Hello World!
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ018() throws Exception {
        checkSignature("elemQ018.xsd");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with fixed=Hello andDocument
     * contains nothing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ019() throws Exception {
        checkSignature("elemQ019.xsd");
    }

    /**
     * Legacy test case: elemQ019.v
     */
    @Test
    @Tag("positive")
    public void elemQ019_document() throws Exception {
        validDocument("elemQ019.xsd", "elemQ019.xml", "elemq019-elemQ019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ019_validationCheck() throws Exception {
        validationCheck("elemQ019.xsd", "elemQ019.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default=Hello andDocument
     * contains Hello
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ020() throws Exception {
        checkSignature("elemQ020.xsd");
    }

    /**
     * Legacy test case: elemQ020.v
     */
    @Test
    @Tag("positive")
    public void elemQ020_document() throws Exception {
        validDocument("elemQ020.xsd", "elemQ020.xml", "elemq020-elemQ020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ020_validationCheck() throws Exception {
        validationCheck("elemQ020.xsd", "elemQ020.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default=Hello andDocument
     * contains Hello World!
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ021() throws Exception {
        checkSignature("elemQ021.xsd");
    }

    /**
     * Legacy test case: elemQ021.v
     */
    @Test
    @Tag("positive")
    public void elemQ021_document() throws Exception {
        validDocument("elemQ021.xsd", "elemQ021.xml", "elemq021-elemQ021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ021_validationCheck() throws Exception {
        validationCheck("elemQ021.xsd", "elemQ021.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : Document with default=Hello andDocument
     * contains nothing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemQ022() throws Exception {
        checkSignature("elemQ022.xsd");
    }

    /**
     * Legacy test case: elemQ022.v
     */
    @Test
    @Tag("positive")
    public void elemQ022_document() throws Exception {
        validDocument("elemQ022.xsd", "elemQ022.xml", "elemq022-elemQ022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemQ022_validationCheck() throws Exception {
        validationCheck("elemQ022.xsd", "elemQ022.xml");
    }
}
