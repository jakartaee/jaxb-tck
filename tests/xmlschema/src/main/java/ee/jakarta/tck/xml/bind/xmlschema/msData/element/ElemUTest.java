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
public class ElemUTest extends MultiSchemaTestSupport {

    public ElemUTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.element");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\d"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU001() throws Exception {
        checkSignature("elemU001.xsd");
    }

    /**
     * Legacy test case: elemU001.v
     */
    @Test
    @Tag("positive")
    public void elemU001_document() throws Exception {
        validDocument("elemU001.xsd", "elemU001.xml", "elemu001-elemU001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU001_validationCheck() throws Exception {
        validationCheck("elemU001.xsd", "elemU001.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\s\d"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU002() throws Exception {
        checkSignature("elemU002.xsd");
    }

    /**
     * Legacy test case: elemU002.v
     */
    @Test
    @Tag("positive")
    public void elemU002_document() throws Exception {
        validDocument("elemU002.xsd", "elemU002.xml", "elemu002-elemU002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU002_validationCheck() throws Exception {
        validationCheck("elemU002.xsd", "elemU002.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\s\w"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU003() throws Exception {
        checkSignature("elemU003.xsd");
    }

    /**
     * Legacy test case: elemU003.v
     */
    @Test
    @Tag("positive")
    public void elemU003_document() throws Exception {
        validDocument("elemU003.xsd", "elemU003.xml", "elemu003-elemU003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU003_validationCheck() throws Exception {
        validationCheck("elemU003.xsd", "elemU003.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "Espanñola"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU004() throws Exception {
        checkSignature("elemU004.xsd");
    }

    /**
     * Legacy test case: elemU004.v
     */
    @Test
    @Tag("positive")
    public void elemU004_document() throws Exception {
        validDocument("elemU004.xsd", "elemU004.xml", "elemu004-elemU004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU004_validationCheck() throws Exception {
        validationCheck("elemU004.xsd", "elemU004.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\p{Lu}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU005() throws Exception {
        checkSignature("elemU005.xsd");
    }

    /**
     * Legacy test case: elemU005.v
     */
    @Test
    @Tag("positive")
    public void elemU005_document() throws Exception {
        validDocument("elemU005.xsd", "elemU005.xml", "elemu005-elemU005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU005_validationCheck() throws Exception {
        validationCheck("elemU005.xsd", "elemU005.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\p{IsGreek}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU006() throws Exception {
        checkSignature("elemU006.xsd");
    }

    /**
     * Legacy test case: elemU006.v
     */
    @Test
    @Tag("positive")
    public void elemU006_document() throws Exception {
        validDocument("elemU006.xsd", "elemU006.xml", "elemu006-elemU006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU006_validationCheck() throws Exception {
        validationCheck("elemU006.xsd", "elemU006.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\P{IsGreek}"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU007() throws Exception {
        checkSignature("elemU007.xsd");
    }

    /**
     * Legacy test case: elemU007.v
     */
    @Test
    @Tag("positive")
    public void elemU007_document() throws Exception {
        validDocument("elemU007.xsd", "elemU007.xml", "elemu007-elemU007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU007_validationCheck() throws Exception {
        validationCheck("elemU007.xsd", "elemU007.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "a*x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU008() throws Exception {
        checkSignature("elemU008.xsd");
    }

    /**
     * Legacy test case: elemU008.v
     */
    @Test
    @Tag("positive")
    public void elemU008_document() throws Exception {
        validDocument("elemU008.xsd", "elemU008.xml", "elemu008-elemU008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU008_validationCheck() throws Exception {
        validationCheck("elemU008.xsd", "elemU008.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "a?x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU009() throws Exception {
        checkSignature("elemU009.xsd");
    }

    /**
     * Legacy test case: elemU009.v
     */
    @Test
    @Tag("positive")
    public void elemU009_document() throws Exception {
        validDocument("elemU009.xsd", "elemU009.xml", "elemu009-elemU009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU009_validationCheck() throws Exception {
        validationCheck("elemU009.xsd", "elemU009.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "a+x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU010() throws Exception {
        checkSignature("elemU010.xsd");
    }

    /**
     * Legacy test case: elemU010.v
     */
    @Test
    @Tag("positive")
    public void elemU010_document() throws Exception {
        validDocument("elemU010.xsd", "elemU010.xml", "elemu010-elemU010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU010_validationCheck() throws Exception {
        validationCheck("elemU010.xsd", "elemU010.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "(a|b)+x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU011() throws Exception {
        checkSignature("elemU011.xsd");
    }

    /**
     * Legacy test case: elemU011.v
     */
    @Test
    @Tag("positive")
    public void elemU011_document() throws Exception {
        validDocument("elemU011.xsd", "elemU011.xml", "elemu011-elemU011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU011_validationCheck() throws Exception {
        validationCheck("elemU011.xsd", "elemU011.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "[abcde]x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU012() throws Exception {
        checkSignature("elemU012.xsd");
    }

    /**
     * Legacy test case: elemU012.v
     */
    @Test
    @Tag("positive")
    public void elemU012_document() throws Exception {
        validDocument("elemU012.xsd", "elemU012.xml", "elemu012-elemU012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU012_validationCheck() throws Exception {
        validationCheck("elemU012.xsd", "elemU012.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "[a-e]x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU013() throws Exception {
        checkSignature("elemU013.xsd");
    }

    /**
     * Legacy test case: elemU013.v
     */
    @Test
    @Tag("positive")
    public void elemU013_document() throws Exception {
        validDocument("elemU013.xsd", "elemU013.xml", "elemu013-elemU013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU013_validationCheck() throws Exception {
        validationCheck("elemU013.xsd", "elemU013.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "[-ae]x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU014() throws Exception {
        checkSignature("elemU014.xsd");
    }

    /**
     * Legacy test case: elemU014.v
     */
    @Test
    @Tag("positive")
    public void elemU014_document() throws Exception {
        validDocument("elemU014.xsd", "elemU014.xml", "elemu014-elemU014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU014_validationCheck() throws Exception {
        validationCheck("elemU014.xsd", "elemU014.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "[ae-]x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU015() throws Exception {
        checkSignature("elemU015.xsd");
    }

    /**
     * Legacy test case: elemU015.v
     */
    @Test
    @Tag("positive")
    public void elemU015_document() throws Exception {
        validDocument("elemU015.xsd", "elemU015.xml", "elemu015-elemU015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU015_validationCheck() throws Exception {
        validationCheck("elemU015.xsd", "elemU015.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "[^0-9]x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU017() throws Exception {
        checkSignature("elemU017.xsd");
    }

    /**
     * Legacy test case: elemU017.v
     */
    @Test
    @Tag("positive")
    public void elemU017_document() throws Exception {
        validDocument("elemU017.xsd", "elemU017.xml", "elemu017-elemU017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU017_validationCheck() throws Exception {
        validationCheck("elemU017.xsd", "elemU017.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "\Dx"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU018() throws Exception {
        checkSignature("elemU018.xsd");
    }

    /**
     * Legacy test case: elemU018.v
     */
    @Test
    @Tag("positive")
    public void elemU018_document() throws Exception {
        validDocument("elemU018.xsd", "elemU018.xml", "elemu018-elemU018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU018_validationCheck() throws Exception {
        validationCheck("elemU018.xsd", "elemU018.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * ".x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU019() throws Exception {
        checkSignature("elemU019.xsd");
    }

    /**
     * Legacy test case: elemU019.v
     */
    @Test
    @Tag("positive")
    public void elemU019_document() throws Exception {
        validDocument("elemU019.xsd", "elemU019.xml", "elemu019-elemU019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU019_validationCheck() throws Exception {
        validationCheck("elemU019.xsd", "elemU019.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * ".*abc.*"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU020() throws Exception {
        checkSignature("elemU020.xsd");
    }

    /**
     * Legacy test case: elemU020.v
     */
    @Test
    @Tag("positive")
    public void elemU020_document() throws Exception {
        validDocument("elemU020.xsd", "elemU020.xml", "elemu020-elemU020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU020_validationCheck() throws Exception {
        validationCheck("elemU020.xsd", "elemU020.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "ab{2}x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU021() throws Exception {
        checkSignature("elemU021.xsd");
    }

    /**
     * Legacy test case: elemU021.v
     */
    @Test
    @Tag("positive")
    public void elemU021_document() throws Exception {
        validDocument("elemU021.xsd", "elemU021.xml", "elemu021-elemU021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU021_validationCheck() throws Exception {
        validationCheck("elemU021.xsd", "elemU021.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "ab{2,4}x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU022() throws Exception {
        checkSignature("elemU022.xsd");
    }

    /**
     * Legacy test case: elemU022.v
     */
    @Test
    @Tag("positive")
    public void elemU022_document() throws Exception {
        validDocument("elemU022.xsd", "elemU022.xml", "elemu022-elemU022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU022_validationCheck() throws Exception {
        validationCheck("elemU022.xsd", "elemU022.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "ab{2,}x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU023() throws Exception {
        checkSignature("elemU023.xsd");
    }

    /**
     * Legacy test case: elemU023.v
     */
    @Test
    @Tag("positive")
    public void elemU023_document() throws Exception {
        validDocument("elemU023.xsd", "elemU023.xml", "elemu023-elemU023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU023_validationCheck() throws Exception {
        validationCheck("elemU023.xsd", "elemU023.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "(ab){2}x"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU024() throws Exception {
        checkSignature("elemU024.xsd");
    }

    /**
     * Legacy test case: elemU024.v
     */
    @Test
    @Tag("positive")
    public void elemU024_document() throws Exception {
        validDocument("elemU024.xsd", "elemU024.xml", "elemu024-elemU024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void elemU024_validationCheck() throws Exception {
        validationCheck("elemU024.xsd", "elemU024.xml");
    }

    /**
     * TEST :3.3.2 XML Representation of Element Declaration Schema Components : regular expression: restriction on string
     * "chapter \d"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void elemU025() throws Exception {
        checkSignature("elemU025.xsd");
    }
}
