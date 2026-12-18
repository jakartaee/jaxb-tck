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
public class IdKTest extends MultiSchemaTestSupport {

    public IdKTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute refers to a key
     * locating an element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK001() throws Exception {
        checkSignature("idK001.xsd");
    }

    /**
     * Legacy test case: idK001.v
     */
    @Test
    @Tag("positive")
    public void idK001_document() throws Exception {
        validDocument("idK001.xsd", "idK001.xml", "idk001-idK001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK001_validationCheck() throws Exception {
        validationCheck("idK001.xsd", "idK001.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute refers to a unique
     * locating an element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK002() throws Exception {
        checkSignature("idK002.xsd");
    }

    /**
     * Legacy test case: idK002.v
     */
    @Test
    @Tag("positive")
    public void idK002_document() throws Exception {
        validDocument("idK002.xsd", "idK002.xml", "idk002-idK002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK002_validationCheck() throws Exception {
        validationCheck("idK002.xsd", "idK002.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute subject to
     * normalization refers to a key locating an element that is not normalized , prenormalization values are the same
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK003() throws Exception {
        checkSignature("idK003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute subject to
     * normalization refers to a key locating an element that is not normalized , postnormalization values are the same
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK004() throws Exception {
        checkSignature("idK004.xsd");
    }

    /**
     * Legacy test case: idK004.v
     */
    @Test
    @Tag("positive")
    public void idK004_document() throws Exception {
        validDocument("idK004.xsd", "idK004.xml", "idk004-idK004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK004_validationCheck() throws Exception {
        validationCheck("idK004.xsd", "idK004.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an element refers to a key locating
     * an attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK005() throws Exception {
        checkSignature("idK005.xsd");
    }

    /**
     * Legacy test case: idK005.v
     */
    @Test
    @Tag("positive")
    public void idK005_document() throws Exception {
        validDocument("idK005.xsd", "idK005.xml", "idk005-idK005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK005_validationCheck() throws Exception {
        validationCheck("idK005.xsd", "idK005.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an element refers to a unique
     * locating an attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK006() throws Exception {
        checkSignature("idK006.xsd");
    }

    /**
     * Legacy test case: idK006.v
     */
    @Test
    @Tag("positive")
    public void idK006_document() throws Exception {
        validDocument("idK006.xsd", "idK006.xml", "idk006-idK006.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK006_validationCheck() throws Exception {
        validationCheck("idK006.xsd", "idK006.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute refers to a key
     * locating an attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK007() throws Exception {
        checkSignature("idK007.xsd");
    }

    /**
     * Legacy test case: idK007.v
     */
    @Test
    @Tag("positive")
    public void idK007_document() throws Exception {
        validDocument("idK007.xsd", "idK007.xml", "idk007-idK007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK007_validationCheck() throws Exception {
        validationCheck("idK007.xsd", "idK007.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an attribute refers to a unique
     * locating an attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK008() throws Exception {
        checkSignature("idK008.xsd");
    }

    /**
     * Legacy test case: idK008.v
     */
    @Test
    @Tag("positive")
    public void idK008_document() throws Exception {
        validDocument("idK008.xsd", "idK008.xml", "idk008-idK008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK008_validationCheck() throws Exception {
        validationCheck("idK008.xsd", "idK008.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an element refers to a key locating
     * an element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK009() throws Exception {
        checkSignature("idK009.xsd");
    }

    /**
     * Legacy test case: idK009.v
     */
    @Test
    @Tag("positive")
    public void idK009_document() throws Exception {
        validDocument("idK009.xsd", "idK009.xml", "idk009-idK009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK009_validationCheck() throws Exception {
        validationCheck("idK009.xsd", "idK009.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref fields locating an element refers to a unique
     * locating an element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK010() throws Exception {
        checkSignature("idK010.xsd");
    }

    /**
     * Legacy test case: idK010.v
     */
    @Test
    @Tag("positive")
    public void idK010_document() throws Exception {
        validDocument("idK010.xsd", "idK010.xml", "idk010-idK010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK010_validationCheck() throws Exception {
        validationCheck("idK010.xsd", "idK010.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : constraint locating an element that is of
     * complexType/simpleContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK011() throws Exception {
        checkSignature("idK011.xsd");
    }

    /**
     * Legacy test case: idK011.v
     */
    @Test
    @Tag("positive")
    public void idK011_document() throws Exception {
        validDocument("idK011.xsd", "idK011.xml", "idk011-idK011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK011_validationCheck() throws Exception {
        validationCheck("idK011.xsd", "idK011.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : constraint locating an element that is of
     * complexType/complexContent
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK012() throws Exception {
        checkSignature("idK012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : constraint locating an element that is of
     * simpleType/restriction
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK013() throws Exception {
        checkSignature("idK013.xsd");
    }

    /**
     * Legacy test case: idK013.v
     */
    @Test
    @Tag("positive")
    public void idK013_document() throws Exception {
        validDocument("idK013.xsd", "idK013.xml", "idk013-idK013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK013_validationCheck() throws Exception {
        validationCheck("idK013.xsd", "idK013.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : constraint locating an element that is of simpleType/list
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK014() throws Exception {
        checkSignature("idK014.xsd");
    }

    /**
     * Legacy test case: idK014.v
     */
    @Test
    @Tag("positive")
    public void idK014_document() throws Exception {
        validDocument("idK014.xsd", "idK014.xml", "idk014-idK014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK014_validationCheck() throws Exception {
        validationCheck("idK014.xsd", "idK014.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : constraint locating an element that is of simpleType/union
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK015() throws Exception {
        checkSignature("idK015.xsd");
    }

    /**
     * Legacy test case: idK015.v
     */
    @Test
    @Tag("positive")
    public void idK015_document() throws Exception {
        validDocument("idK015.xsd", "idK015.xml", "idk015-idK015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK015_validationCheck() throws Exception {
        validationCheck("idK015.xsd", "idK015.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keys and keyref defined locally outside of each other's
     * scope
     */
    @Test
    @Tag("negative")
    public void idK016() {
        assertCompilationFails("idK016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref defined locally within key scope
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idK017() throws Exception {
        checkSignature("idK017.xsd");
    }

    /**
     * Legacy test case: idK017.v
     */
    @Test
    @Tag("positive")
    public void idK017_document() throws Exception {
        validDocument("idK017.xsd", "idK017.xml", "idk017-idK017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idK017_validationCheck() throws Exception {
        validationCheck("idK017.xsd", "idK017.xml");
    }
}
