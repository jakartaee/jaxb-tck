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

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/identityConstraint/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class IdGTest extends MultiSchemaTestSupport {

    public IdGTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector element evaluates to a node-set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG001() throws Exception {
        checkSignature("idG001.xsd");
    }

    /**
     * Legacy test case: idG001.v
     */
    @Test
    @Tag("positive")
    public void idG001_document() throws Exception {
        validDocument("idG001.xsd", "idG001.xml", "idg001-idG001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG001_validationCheck() throws Exception {
        validationCheck("idG001.xsd", "idG001.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field element evaluates to an empty-node set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG003() throws Exception {
        checkSignature("idG003.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field element evaluates to a node-set with
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG004() throws Exception {
        checkSignature("idG004.xsd");
    }

    /**
     * Legacy test case: idG004.v
     */
    @Test
    @Tag("positive")
    public void idG004_document() throws Exception {
        validDocument("idG004.xsd", "idG004.xml", "idg004-idG004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG004_validationCheck() throws Exception {
        validationCheck("idG004.xsd", "idG004.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field element evaluates to a node-set with
     * more than one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG005() throws Exception {
        checkSignature("idG005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field element evaluates to a node-set with a
     * member that is not a simple type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG006() throws Exception {
        checkSignature("idG006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, all target node set members exist in
     * qualified node set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG007() throws Exception {
        checkSignature("idG007.xsd");
    }

    /**
     * Legacy test case: idG007.v
     */
    @Test
    @Tag("positive")
    public void idG007_document() throws Exception {
        validDocument("idG007.xsd", "idG007.xml", "idg007-idG007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG007_validationCheck() throws Exception {
        validationCheck("idG007.xsd", "idG007.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, some target node set members do not exist in
     * qualified node set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG008() throws Exception {
        checkSignature("idG008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, qualified node set contains members with an
     * element declaration whose {nillable} is true.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG009() throws Exception {
        checkSignature("idG009.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, qualified node set contains members are that
     * are not unique.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG010() throws Exception {
        checkSignature("idG010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, instance member (a)=test, string; instance
     * member (b)='', string defined using default='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG011() throws Exception {
        checkSignature("idG011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, instance member (a)=test, string; instance
     * member (b)='', string defined using fixed='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG012() throws Exception {
        checkSignature("idG012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, qualified node set defined with the use of
     * multiple field schema elements pointing to only elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG013() throws Exception {
        checkSignature("idG013.xsd");
    }

    /**
     * Legacy test case: idG013.v
     */
    @Test
    @Tag("positive")
    public void idG013_document() throws Exception {
        validDocument("idG013.xsd", "idG013.xml", "idg013-idG013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG013_validationCheck() throws Exception {
        validationCheck("idG013.xsd", "idG013.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, qualified node set defined with the use of
     * multiple field schema elements pointing to only attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG014() throws Exception {
        checkSignature("idG014.xsd");
    }

    /**
     * Legacy test case: idG014.v
     */
    @Test
    @Tag("positive")
    public void idG014_document() throws Exception {
        validDocument("idG014.xsd", "idG014.xml", "idg014-idG014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG014_validationCheck() throws Exception {
        validationCheck("idG014.xsd", "idG014.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, qualified node set defined with the use of
     * multiple field schema elements pointing to a mix of elements and attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG015() throws Exception {
        checkSignature("idG015.xsd");
    }

    /**
     * Legacy test case: idG015.v
     */
    @Test
    @Tag("positive")
    public void idG015_document() throws Exception {
        validDocument("idG015.xsd", "idG015.xml", "idg015-idG015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG015_validationCheck() throws Exception {
        validationCheck("idG015.xsd", "idG015.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG016() throws Exception {
        checkSignature("idG016.xsd");
    }

    /**
     * Legacy test case: idG016.v
     */
    @Test
    @Tag("positive")
    public void idG016_document() throws Exception {
        validDocument("idG016.xsd", "idG016.xml", "idg016-idG016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG016_validationCheck() throws Exception {
        validationCheck("idG016.xsd", "idG016.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector points to element outside of
     * targetNamespace in a non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG017() throws Exception {
        checkSignature("idG017.xsd");
    }

    /**
     * Legacy test case: idG017.v
     */
    @Test
    @Tag("positive")
    public void idG017_document() throws Exception {
        validDocument("idG017.xsd", "idG017.xml", "idg017-idG017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG017_validationCheck() throws Exception {
        validationCheck("idG017.xsd", "idG017.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector points to element from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG018() throws Exception {
        checkSignature("idG018.xsd");
    }

    /**
     * Legacy test case: idG018.v
     */
    @Test
    @Tag("positive")
    public void idG018_document() throws Exception {
        validDocument("idG018.xsd", "idG018.xml", "idg018-idG018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG018_validationCheck() throws Exception {
        validationCheck(List.of("idG018.xsd"), "idG018.xml", "idG018.xsd", "idG018a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector points to element from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG019() throws Exception {
        checkSignature("idG019.xsd");
    }

    /**
     * Legacy test case: idG019.v
     */
    @Test
    @Tag("positive")
    public void idG019_document() throws Exception {
        validDocument("idG019.xsd", "idG019.xml", "idg019-idG019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG019_validationCheck() throws Exception {
        validationCheck(List.of("idG019.xsd"), "idG019.xml", "idG019.xsd", "idG019.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, selector points to element redefined by use
     * of substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG020() throws Exception {
        checkSignature("idG020.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG021() throws Exception {
        checkSignature("idG021.xsd");
    }

    /**
     * Legacy test case: idG021.v
     */
    @Test
    @Tag("positive")
    public void idG021_document() throws Exception {
        validDocument("idG021.xsd", "idG021.xml", "idg021-idG021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG021_validationCheck() throws Exception {
        validationCheck("idG021.xsd", "idG021.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to element outside
     * targetNamespace in non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG022() throws Exception {
        checkSignature("idG022.xsd");
    }

    /**
     * Legacy test case: idG022.v
     */
    @Test
    @Tag("positive")
    public void idG022_document() throws Exception {
        validDocument("idG022.xsd", "idG022.xml", "idg022-idG022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG022_validationCheck() throws Exception {
        validationCheck("idG022.xsd", "idG022.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to element from imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG023() throws Exception {
        checkSignature("idG023.xsd");
    }

    /**
     * Legacy test case: idG023.v
     */
    @Test
    @Tag("positive")
    public void idG023_document() throws Exception {
        validDocument("idG023.xsd", "idG023.xml", "idg023-idG023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG023_validationCheck() throws Exception {
        validationCheck(List.of("idG023.xsd"), "idG023.xml", "idG023.xsd", "idG023a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to element from redefined schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG024() throws Exception {
        checkSignature("idG024.xsd");
    }

    /**
     * Legacy test case: idG024.v
     */
    @Test
    @Tag("positive")
    public void idG024_document() throws Exception {
        validDocument("idG024.xsd", "idG024.xml", "idg024-idG024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG024_validationCheck() throws Exception {
        validationCheck(List.of("idG024.xsd"), "idG024.xml", "idG024.xsd", "idG024.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to element redefined by use of
     * substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG025() throws Exception {
        checkSignature("idG025.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to attribute within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG026() throws Exception {
        checkSignature("idG026.xsd");
    }

    /**
     * Legacy test case: idG026.v
     */
    @Test
    @Tag("positive")
    public void idG026_document() throws Exception {
        validDocument("idG026.xsd", "idG026.xml", "idg026-idG026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG026_validationCheck() throws Exception {
        validationCheck("idG026.xsd", "idG026.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to attribute from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG027() throws Exception {
        checkSignature("idG027.xsd");
    }

    /**
     * Legacy test case: idG027.v
     */
    @Test
    @Tag("positive")
    public void idG027_document() throws Exception {
        validDocument("idG027.xsd", "idG027.xml", "idg027-idG027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG027_validationCheck() throws Exception {
        validationCheck(List.of("idG027.xsd"), "idG027.xml", "idG027.xsd", "idG027a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to attribute from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG028() throws Exception {
        checkSignature("idG028.xsd");
    }

    /**
     * Legacy test case: idG028.v
     */
    @Test
    @Tag("positive")
    public void idG028_document() throws Exception {
        validDocument("idG028.xsd", "idG028.xml", "idg028-idG028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG028_validationCheck() throws Exception {
        validationCheck(List.of("idG028.xsd"), "idG028.xml", "idG028.xsd", "idG028.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to attribute outside
     * targetNamespace in non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG029() throws Exception {
        checkSignature("idG029.xsd");
    }

    /**
     * Legacy test case: idG029.v
     */
    @Test
    @Tag("positive")
    public void idG029_document() throws Exception {
        validDocument("idG029.xsd", "idG029.xml", "idg029-idG029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG029_validationCheck() throws Exception {
        validationCheck("idG029.xsd", "idG029.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : key category, field points to attribute used only within
     * xsi:type substitution
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idG030() throws Exception {
        checkSignature("idG030.xsd");
    }

    /**
     * Legacy test case: idG030.v
     */
    @Test
    @Tag("positive")
    public void idG030_document() throws Exception {
        validDocument("idG030.xsd", "idG030.xml", "idg030-idG030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idG030_validationCheck() throws Exception {
        validationCheck("idG030.xsd", "idG030.xml");
    }
}
