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

package ee.jakarta.tck.xml.bind.xmlschema.msData.complexType;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/complexType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class CtLTest extends MultiSchemaTestSupport {

    public CtLTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is empty. instance document element has text
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL001() throws Exception {
        checkSignature("ctL001.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is empty. instance document element has
     * element children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL002() throws Exception {
        checkSignature("ctL002.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is empty. instance document element is empty
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL003() throws Exception {
        checkSignature("ctL003.xsd");
    }

    /**
     * Legacy test case: ctL003.v
     */
    @Test
    @Tag("positive")
    public void ctL003_document() throws Exception {
        validDocument("ctL003.xsd", "ctL003.xml", "ctl003-ctL003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL003_validationCheck() throws Exception {
        validationCheck("ctL003.xsd", "ctL003.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : simpleContent. instance document element has element
     * children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL004() throws Exception {
        checkSignature("ctL004.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document element
     * has element children
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL005() throws Exception {
        checkSignature("ctL005.xsd");
    }

    /**
     * Legacy test case: ctL005.v
     */
    @Test
    @Tag("positive")
    public void ctL005_document() throws Exception {
        validDocument("ctL005.xsd", "ctL005.xml", "ctl005-ctL005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL005_validationCheck() throws Exception {
        validationCheck("ctL005.xsd", "ctL005.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document element
     * has character information
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL006() throws Exception {
        checkSignature("ctL006.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document element
     * only whitespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL007() throws Exception {
        checkSignature("ctL007.xsd");
    }

    /**
     * Legacy test case: ctL007.v
     */
    @Test
    @Tag("positive")
    public void ctL007_document() throws Exception {
        validDocument("ctL007.xsd", "ctL007.xml", "ctl007-ctL007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL007_validationCheck() throws Exception {
        validationCheck("ctL007.xsd", "ctL007.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document elements
     * in same order as type definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL008() throws Exception {
        checkSignature("ctL008.xsd");
    }

    /**
     * Legacy test case: ctL008.v
     */
    @Test
    @Tag("positive")
    public void ctL008_document() throws Exception {
        validDocument("ctL008.xsd", "ctL008.xml", "ctl008-ctL008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL008_validationCheck() throws Exception {
        validationCheck("ctL008.xsd", "ctL008.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document elements
     * are in a different order from type definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL009() throws Exception {
        checkSignature("ctL009.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is element only. instance document element
     * has element children not in schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL010() throws Exception {
        checkSignature("ctL010.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is mixed. instance document elements in same
     * order as type definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL011() throws Exception {
        checkSignature("ctL011.xsd");
    }

    /**
     * Legacy test case: ctL011.v
     */
    @Test
    @Tag("positive")
    public void ctL011_document() throws Exception {
        validDocument("ctL011.xsd", "ctL011.xml", "ctl011-ctL011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL011_validationCheck() throws Exception {
        validationCheck("ctL011.xsd", "ctL011.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content is mixed. instance document elements are in a
     * different order from type definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL012() throws Exception {
        checkSignature("ctL012.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attributes defined. instance document has
     * attributes missing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL013() throws Exception {
        checkSignature("ctL013.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attributes defined. instance document has
     * attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL014() throws Exception {
        checkSignature("ctL014.xsd");
    }

    /**
     * Legacy test case: ctL014.v
     */
    @Test
    @Tag("positive")
    public void ctL014_document() throws Exception {
        validDocument("ctL014.xsd", "ctL014.xml", "ctl014-ctL014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL014_validationCheck() throws Exception {
        validationCheck("ctL014.xsd", "ctL014.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'skip' instance document has attributes missing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL015() throws Exception {
        checkSignature("ctL015.xsd");
    }

    /**
     * Legacy test case: ctL015.v
     */
    @Test
    @Tag("positive")
    public void ctL015_document() throws Exception {
        validDocument("ctL015.xsd", "ctL015.xml", "ctl015-ctL015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL015_validationCheck() throws Exception {
        validationCheck("ctL015.xsd", "ctL015.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'skip' instance document has attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL016() throws Exception {
        checkSignature("ctL016.xsd");
    }

    /**
     * Legacy test case: ctL016.v
     */
    @Test
    @Tag("positive")
    public void ctL016_document() throws Exception {
        validDocument("ctL016.xsd", "ctL016.xml", "ctl016-ctL016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL016_validationCheck() throws Exception {
        validationCheck("ctL016.xsd", "ctL016.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'lax' instance document has attributes missing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL017() throws Exception {
        checkSignature("ctL017.xsd");
    }

    /**
     * Legacy test case: ctL017.v
     */
    @Test
    @Tag("positive")
    public void ctL017_document() throws Exception {
        validDocument("ctL017.xsd", "ctL017.xml", "ctl017-ctL017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL017_validationCheck() throws Exception {
        validationCheck("ctL017.xsd", "ctL017.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'lax' instance document has attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL018() throws Exception {
        checkSignature("ctL018.xsd");
    }

    /**
     * Legacy test case: ctL018.v
     */
    @Test
    @Tag("positive")
    public void ctL018_document() throws Exception {
        validDocument("ctL018.xsd", "ctL018.xml", "ctl018-ctL018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL018_validationCheck() throws Exception {
        validationCheck("ctL018.xsd", "ctL018.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'strict' instance document has attributes missing
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL019() throws Exception {
        checkSignature("ctL019.xsd");
    }

    /**
     * Legacy test case: ctL019.v
     */
    @Test
    @Tag("positive")
    public void ctL019_document() throws Exception {
        validDocument("ctL019.xsd", "ctL019.xml", "ctl019-ctL019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL019_validationCheck() throws Exception {
        validationCheck("ctL019.xsd", "ctL019.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'strict' instance document has attributes but namespace does have definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL020() throws Exception {
        checkSignature("ctL020.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content has attribute wildcard, processContents =
     * 'strict' instance document has attributes and namespace has definition
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL021() throws Exception {
        checkSignature("ctL021.xsd");
    }

    /**
     * Legacy test case: ctL021.v
     */
    @Test
    @Tag("positive")
    public void ctL021_document() throws Exception {
        validDocument("ctL021.xsd", "ctL021.xml", "ctl021-ctL021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL021_validationCheck() throws Exception {
        validationCheck(List.of("ctL021.xsd"), "ctL021.xml", "ctL021.xsd", "ctL021b.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : ability to use abstract complexType as xsi:type using
     * inline schemas
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctL022() throws Exception {
        checkSignature("test67200.xsd");
    }

    /**
     * Legacy test case: ctL022.v
     */
    @Test
    @Tag("positive")
    public void ctL022_document() throws Exception {
        validDocument("test67200.xsd", "test67200.xml", "ctl022-test67200.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctL022_validationCheck() throws Exception {
        validationCheck("test67200.xsd", "test67200.xml");
    }
}
