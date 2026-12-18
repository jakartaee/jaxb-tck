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
public class IdL_1Test extends MultiSchemaTestSupport {

    public IdL_1Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL001() throws Exception {
        checkSignature("idL001.xsd");
    }

    /**
     * Legacy test case: idL001.v
     */
    @Test
    @Tag("positive")
    public void idL001_document() throws Exception {
        validDocument("idL001.xsd", "idL001.xml", "idl001-idL001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL001_validationCheck() throws Exception {
        validationCheck("idL001.xsd", "idL001.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL002() throws Exception {
        checkSignature("idL002.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field xpath='qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL003() throws Exception {
        checkSignature("idL003.xsd");
    }

    /**
     * Legacy test case: idL003.v
     */
    @Test
    @Tag("positive")
    public void idL003_document() throws Exception {
        validDocument("idL003.xsd", "idL003.xml", "idl003-idL003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL003_validationCheck() throws Exception {
        validationCheck("idL003.xsd", "idL003.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='child::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL004() throws Exception {
        checkSignature("idL004.xsd");
    }

    /**
     * Legacy test case: idL004.v
     */
    @Test
    @Tag("positive")
    public void idL004_document() throws Exception {
        validDocument("idL004.xsd", "idL004.xml", "idl004-idL004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL004_validationCheck() throws Exception {
        validationCheck("idL004.xsd", "idL004.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='.//qname' , selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL005() throws Exception {
        checkSignature("idL005.xsd");
    }

    /**
     * Legacy test case: idL005.v
     */
    @Test
    @Tag("positive")
    public void idL005_document() throws Exception {
        validDocument("idL005.xsd", "idL005.xml", "idl005-idL005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL005_validationCheck() throws Exception {
        validationCheck("idL005.xsd", "idL005.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field xpath='qname'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL006() throws Exception {
        checkSignature("idL006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field
     * xpath='.//qname' , selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL007() throws Exception {
        checkSignature("idL007.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL008() throws Exception {
        checkSignature("idL008.xsd");
    }

    /**
     * Legacy test case: idL008.v
     */
    @Test
    @Tag("positive")
    public void idL008_document() throws Exception {
        validDocument("idL008.xsd", "idL008.xml", "idl008-idL008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL008_validationCheck() throws Exception {
        validationCheck("idL008.xsd", "idL008.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL009() throws Exception {
        checkSignature("idL009.xsd");
    }

    /**
     * Legacy test case: idL009.v
     */
    @Test
    @Tag("positive")
    public void idL009_document() throws Exception {
        validDocument("idL009.xsd", "idL009.xml", "idl009-idL009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL009_validationCheck() throws Exception {
        validationCheck("idL009.xsd", "idL009.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='child::*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL010() throws Exception {
        checkSignature("idL010.xsd");
    }

    /**
     * Legacy test case: idL010.v
     */
    @Test
    @Tag("positive")
    public void idL010_document() throws Exception {
        validDocument("idL010.xsd", "idL010.xml", "idl010-idL010.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL010_validationCheck() throws Exception {
        validationCheck("idL010.xsd", "idL010.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL011() throws Exception {
        checkSignature("idL011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL012() throws Exception {
        checkSignature("idL012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL013() throws Exception {
        checkSignature("idL013.xsd");
    }

    /**
     * Legacy test case: idL013.v
     */
    @Test
    @Tag("positive")
    public void idL013_document() throws Exception {
        validDocument("idL013.xsd", "idL013.xml", "idl013-idL013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL013_validationCheck() throws Exception {
        validationCheck("idL013.xsd", "idL013.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='child::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL014() throws Exception {
        checkSignature("idL014.xsd");
    }

    /**
     * Legacy test case: idL014.v
     */
    @Test
    @Tag("positive")
    public void idL014_document() throws Exception {
        validDocument("idL014.xsd", "idL014.xml", "idl014-idL014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL014_validationCheck() throws Exception {
        validationCheck("idL014.xsd", "idL014.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field
     * xpath='ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL015() throws Exception {
        checkSignature("idL015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL016() throws Exception {
        checkSignature("idL016.xsd");
    }

    /**
     * Legacy test case: idL016.v
     */
    @Test
    @Tag("positive")
    public void idL016_document() throws Exception {
        validDocument("idL016.xsd", "idL016.xml", "idl016-idL016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL016_validationCheck() throws Exception {
        validationCheck("idL016.xsd", "idL016.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='attribute::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL017() throws Exception {
        checkSignature("idL017.xsd");
    }

    /**
     * Legacy test case: idL017.v
     */
    @Test
    @Tag("positive")
    public void idL017_document() throws Exception {
        validDocument("idL017.xsd", "idL017.xml", "idl017-idL017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL017_validationCheck() throws Exception {
        validationCheck("idL017.xsd", "idL017.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='attribute::qname' , selector contains .//qname1/qname2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL018() throws Exception {
        checkSignature("idL018.xsd");
    }

    /**
     * Legacy test case: idL018.v
     */
    @Test
    @Tag("positive")
    public void idL018_document() throws Exception {
        validDocument("idL018.xsd", "idL018.xml", "idl018-idL018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL018_validationCheck() throws Exception {
        validationCheck("idL018.xsd", "idL018.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field
     * xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL019() throws Exception {
        checkSignature("idL019.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field xpath='&#64;*'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL020() throws Exception {
        checkSignature("idL020.xsd");
    }

    /**
     * Legacy test case: idL020.v
     */
    @Test
    @Tag("positive")
    public void idL020_document() throws Exception {
        validDocument("idL020.xsd", "idL020.xml", "idl020-idL020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL020_validationCheck() throws Exception {
        validationCheck("idL020.xsd", "idL020.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='attribute::*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL021() throws Exception {
        checkSignature("idL021.xsd");
    }

    /**
     * Legacy test case: idL021.v
     */
    @Test
    @Tag("positive")
    public void idL021_document() throws Exception {
        validDocument("idL021.xsd", "idL021.xml", "idl021-idL021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL021_validationCheck() throws Exception {
        validationCheck("idL021.xsd", "idL021.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field
     * xpath='&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL022() throws Exception {
        checkSignature("idL022.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL023() throws Exception {
        checkSignature("idL023.xsd");
    }

    /**
     * Legacy test case: idL023.v
     */
    @Test
    @Tag("positive")
    public void idL023_document() throws Exception {
        validDocument("idL023.xsd", "idL023.xml", "idl023-idL023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL023_validationCheck() throws Exception {
        validationCheck("idL023.xsd", "idL023.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for unique definition, field
     * xpath='attribute::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL024() throws Exception {
        checkSignature("idL024.xsd");
    }

    /**
     * Legacy test case: idL024.v
     */
    @Test
    @Tag("positive")
    public void idL024_document() throws Exception {
        validDocument("idL024.xsd", "idL024.xml", "idl024-idL024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL024_validationCheck() throws Exception {
        validationCheck("idL024.xsd", "idL024.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for unique definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL025() throws Exception {
        checkSignature("idL025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL026() throws Exception {
        checkSignature("idL026.xsd");
    }

    /**
     * Legacy test case: idL026.v
     */
    @Test
    @Tag("positive")
    public void idL026_document() throws Exception {
        validDocument("idL026.xsd", "idL026.xml", "idl026-idL026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL026_validationCheck() throws Exception {
        validationCheck("idL026.xsd", "idL026.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL027() throws Exception {
        checkSignature("idL027.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL028() throws Exception {
        checkSignature("idL028.xsd");
    }

    /**
     * Legacy test case: idL028.v
     */
    @Test
    @Tag("positive")
    public void idL028_document() throws Exception {
        validDocument("idL028.xsd", "idL028.xml", "idl028-idL028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL028_validationCheck() throws Exception {
        validationCheck("idL028.xsd", "idL028.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='child::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL029() throws Exception {
        checkSignature("idL029.xsd");
    }

    /**
     * Legacy test case: idL029.v
     */
    @Test
    @Tag("positive")
    public void idL029_document() throws Exception {
        validDocument("idL029.xsd", "idL029.xml", "idl029-idL029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL029_validationCheck() throws Exception {
        validationCheck("idL029.xsd", "idL029.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='.//qname' ,
     * selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL030() throws Exception {
        checkSignature("idL030.xsd");
    }

    /**
     * Legacy test case: idL030.v
     */
    @Test
    @Tag("positive")
    public void idL030_document() throws Exception {
        validDocument("idL030.xsd", "idL030.xml", "idl030-idL030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL030_validationCheck() throws Exception {
        validationCheck("idL030.xsd", "idL030.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL031() throws Exception {
        checkSignature("idL031.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='.//qname'
     * , selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL032() throws Exception {
        checkSignature("idL032.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL033() throws Exception {
        checkSignature("idL033.xsd");
    }

    /**
     * Legacy test case: idL033.v
     */
    @Test
    @Tag("positive")
    public void idL033_document() throws Exception {
        validDocument("idL033.xsd", "idL033.xml", "idl033-idL033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL033_validationCheck() throws Exception {
        validationCheck("idL033.xsd", "idL033.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL034() throws Exception {
        checkSignature("idL034.xsd");
    }

    /**
     * Legacy test case: idL034.v
     */
    @Test
    @Tag("positive")
    public void idL034_document() throws Exception {
        validDocument("idL034.xsd", "idL034.xml", "idl034-idL034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL034_validationCheck() throws Exception {
        validationCheck("idL034.xsd", "idL034.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='child::*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL035() throws Exception {
        checkSignature("idL035.xsd");
    }

    /**
     * Legacy test case: idL035.v
     */
    @Test
    @Tag("positive")
    public void idL035_document() throws Exception {
        validDocument("idL035.xsd", "idL035.xml", "idl035-idL035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL035_validationCheck() throws Exception {
        validationCheck("idL035.xsd", "idL035.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL036() throws Exception {
        checkSignature("idL036.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL037() throws Exception {
        checkSignature("idL037.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='ncname:*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL038() throws Exception {
        checkSignature("idL038.xsd");
    }

    /**
     * Legacy test case: idL038.v
     */
    @Test
    @Tag("positive")
    public void idL038_document() throws Exception {
        validDocument("idL038.xsd", "idL038.xml", "idl038-idL038.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL038_validationCheck() throws Exception {
        validationCheck("idL038.xsd", "idL038.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='child::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL039() throws Exception {
        checkSignature("idL039.xsd");
    }

    /**
     * Legacy test case: idL039.v
     */
    @Test
    @Tag("positive")
    public void idL039_document() throws Exception {
        validDocument("idL039.xsd", "idL039.xml", "idl039-idL039.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL039_validationCheck() throws Exception {
        validationCheck("idL039.xsd", "idL039.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='ncname:*'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL040() throws Exception {
        checkSignature("idL040.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='&#64;qname'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL041() throws Exception {
        checkSignature("idL041.xsd");
    }

    /**
     * Legacy test case: idL041.v
     */
    @Test
    @Tag("positive")
    public void idL041_document() throws Exception {
        validDocument("idL041.xsd", "idL041.xml", "idl041-idL041.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL041_validationCheck() throws Exception {
        validationCheck("idL041.xsd", "idL041.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='attribute::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL042() throws Exception {
        checkSignature("idL042.xsd");
    }

    /**
     * Legacy test case: idL042.v
     */
    @Test
    @Tag("positive")
    public void idL042_document() throws Exception {
        validDocument("idL042.xsd", "idL042.xml", "idl042-idL042.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL042_validationCheck() throws Exception {
        validationCheck("idL042.xsd", "idL042.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='attribute::qname' , selector contains .//qname1/qname2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL043() throws Exception {
        checkSignature("idL043.xsd");
    }

    /**
     * Legacy test case: idL043.v
     */
    @Test
    @Tag("positive")
    public void idL043_document() throws Exception {
        validDocument("idL043.xsd", "idL043.xml", "idl043-idL043.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL043_validationCheck() throws Exception {
        validationCheck("idL043.xsd", "idL043.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field
     * xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL044() throws Exception {
        checkSignature("idL044.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field xpath='&#64;*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL045() throws Exception {
        checkSignature("idL045.xsd");
    }

    /**
     * Legacy test case: idL045.v
     */
    @Test
    @Tag("positive")
    public void idL045_document() throws Exception {
        validDocument("idL045.xsd", "idL045.xml", "idl045-idL045.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL045_validationCheck() throws Exception {
        validationCheck("idL045.xsd", "idL045.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='attribute::*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL046() throws Exception {
        checkSignature("idL046.xsd");
    }

    /**
     * Legacy test case: idL046.v
     */
    @Test
    @Tag("positive")
    public void idL046_document() throws Exception {
        validDocument("idL046.xsd", "idL046.xml", "idl046-idL046.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL046_validationCheck() throws Exception {
        validationCheck("idL046.xsd", "idL046.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field xpath='&#64;*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL047() throws Exception {
        checkSignature("idL047.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL048() throws Exception {
        checkSignature("idL048.xsd");
    }

    /**
     * Legacy test case: idL048.v
     */
    @Test
    @Tag("positive")
    public void idL048_document() throws Exception {
        validDocument("idL048.xsd", "idL048.xml", "idl048-idL048.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL048_validationCheck() throws Exception {
        validationCheck("idL048.xsd", "idL048.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for key definition, field
     * xpath='attribute::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL049() throws Exception {
        checkSignature("idL049.xsd");
    }

    /**
     * Legacy test case: idL049.v
     */
    @Test
    @Tag("positive")
    public void idL049_document() throws Exception {
        validDocument("idL049.xsd", "idL049.xml", "idl049-idL049.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL049_validationCheck() throws Exception {
        validationCheck("idL049.xsd", "idL049.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for key definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL050() throws Exception {
        checkSignature("idL050.xsd");
    }
}
