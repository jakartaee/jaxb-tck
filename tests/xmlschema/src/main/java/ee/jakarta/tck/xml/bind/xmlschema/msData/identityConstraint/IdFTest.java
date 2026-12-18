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
public class IdFTest extends MultiSchemaTestSupport {

    public IdFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector element evaluates to a node-set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF001() throws Exception {
        checkSignature("idF001.xsd");
    }

    /**
     * Legacy test case: idF001.v
     */
    @Test
    @Tag("positive")
    public void idF001_document() throws Exception {
        validDocument("idF001.xsd", "idF001.xml", "idf001-idF001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF001_validationCheck() throws Exception {
        validationCheck("idF001.xsd", "idF001.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field element evaluates to an empty-node
     * set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF003() throws Exception {
        checkSignature("idF003.xsd");
    }

    /**
     * Legacy test case: idF003.v
     */
    @Test
    @Tag("positive")
    public void idF003_document() throws Exception {
        validDocument("idF003.xsd", "idF003.xml", "idf003-idF003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF003_validationCheck() throws Exception {
        validationCheck("idF003.xsd", "idF003.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field element evaluates to a node-set with
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF004() throws Exception {
        checkSignature("idF004.xsd");
    }

    /**
     * Legacy test case: idF004.v
     */
    @Test
    @Tag("positive")
    public void idF004_document() throws Exception {
        validDocument("idF004.xsd", "idF004.xml", "idf004-idF004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF004_validationCheck() throws Exception {
        validationCheck("idF004.xsd", "idF004.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field element evaluates to a node-set with
     * more than one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF005() throws Exception {
        checkSignature("idF005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field element evaluates to a node-set with
     * a member that is not a simple type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF006() throws Exception {
        checkSignature("idF006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, all qualified node set members are unique
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF007() throws Exception {
        checkSignature("idF007.xsd");
    }

    /**
     * Legacy test case: idF007.v
     */
    @Test
    @Tag("positive")
    public void idF007_document() throws Exception {
        validDocument("idF007.xsd", "idF007.xml", "idf007-idF007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF007_validationCheck() throws Exception {
        validationCheck("idF007.xsd", "idF007.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, not all qualified node set members are
     * unique
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF008() throws Exception {
        checkSignature("idF008.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, qualified node set contains members with
     * an element declaration whose {nillable} is true.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF009() throws Exception {
        checkSignature("idF009.xsd");
    }

    /**
     * Legacy test case: idF009.v
     */
    @Test
    @Tag("positive")
    public void idF009_document() throws Exception {
        validDocument("idF009.xsd", "idF009.xml", "idf009-idF009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF009_validationCheck() throws Exception {
        validationCheck("idF009.xsd", "idF009.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=3.0, number; instance
     * member (b)=3, number
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF010() throws Exception {
        checkSignature("idF010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=3.0, string; instance
     * member (b)=3, string
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF011() throws Exception {
        checkSignature("idF011.xsd");
    }

    /**
     * Legacy test case: idF011.v
     */
    @Test
    @Tag("positive")
    public void idF011_document() throws Exception {
        validDocument("idF011.xsd", "idF011.xml", "idf011-idF011.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF011_validationCheck() throws Exception {
        validationCheck("idF011.xsd", "idF011.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=1, boolean; instance
     * member (b)=1, number
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF012() throws Exception {
        checkSignature("idF012.xsd");
    }

    /**
     * Legacy test case: idF012.v
     */
    @Test
    @Tag("positive")
    public void idF012_document() throws Exception {
        validDocument("idF012.xsd", "idF012.xml", "idf012-idF012.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF012_validationCheck() throws Exception {
        validationCheck("idF012.xsd", "idF012.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=1, float; instance
     * member (b)=1, decimal
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF013() throws Exception {
        checkSignature("idF013.xsd");
    }

    /**
     * Legacy test case: idF013.v
     */
    @Test
    @Tag("positive")
    public void idF013_document() throws Exception {
        validDocument("idF013.xsd", "idF013.xml", "idf013-idF013.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF013_validationCheck() throws Exception {
        validationCheck("idF013.xsd", "idF013.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=1, float; instance
     * member (b)=1, unsignedByte
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF014() throws Exception {
        checkSignature("idF014.xsd");
    }

    /**
     * Legacy test case: idF014.v
     */
    @Test
    @Tag("positive")
    public void idF014_document() throws Exception {
        validDocument("idF014.xsd", "idF014.xml", "idf014-idF014.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF014_validationCheck() throws Exception {
        validationCheck("idF014.xsd", "idF014.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=1, decimal; instance
     * member (b)=1, unsignedByte
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF015() throws Exception {
        checkSignature("idF015.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=test, string; instance
     * member (b)='', string defined using default='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF016() throws Exception {
        checkSignature("idF016.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=test, string; instance
     * member (b)='', string defined using fixed='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF017() throws Exception {
        checkSignature("idF017.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, instance member (a)=nil, string; instance
     * member (b)=nil
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF018() throws Exception {
        checkSignature("idF018.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, qualified node set defined with the use of
     * multiple field schema elements pointing to only elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF019() throws Exception {
        checkSignature("idF019.xsd");
    }

    /**
     * Legacy test case: idF019.v
     */
    @Test
    @Tag("positive")
    public void idF019_document() throws Exception {
        validDocument("idF019.xsd", "idF019.xml", "idf019-idF019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF019_validationCheck() throws Exception {
        validationCheck("idF019.xsd", "idF019.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, qualified node set defined with the use of
     * multiple field schema elements pointing to only attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF020() throws Exception {
        checkSignature("idF020.xsd");
    }

    /**
     * Legacy test case: idF020.v
     */
    @Test
    @Tag("positive")
    public void idF020_document() throws Exception {
        validDocument("idF020.xsd", "idF020.xml", "idf020-idF020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF020_validationCheck() throws Exception {
        validationCheck("idF020.xsd", "idF020.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, qualified node set defined with the use of
     * multiple field schema elements pointing to a mix of elements and attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF021() throws Exception {
        checkSignature("idF021.xsd");
    }

    /**
     * Legacy test case: idF021.v
     */
    @Test
    @Tag("positive")
    public void idF021_document() throws Exception {
        validDocument("idF021.xsd", "idF021.xml", "idf021-idF021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF021_validationCheck() throws Exception {
        validationCheck("idF021.xsd", "idF021.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF022() throws Exception {
        checkSignature("idF022.xsd");
    }

    /**
     * Legacy test case: idF022.v
     */
    @Test
    @Tag("positive")
    public void idF022_document() throws Exception {
        validDocument("idF022.xsd", "idF022.xml", "idf022-idF022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF022_validationCheck() throws Exception {
        validationCheck("idF022.xsd", "idF022.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector points to element outside of
     * targetNamespace in a non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF023() throws Exception {
        checkSignature("idF023.xsd");
    }

    /**
     * Legacy test case: idF023.v
     */
    @Test
    @Tag("positive")
    public void idF023_document() throws Exception {
        validDocument("idF023.xsd", "idF023.xml", "idf023-idF023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF023_validationCheck() throws Exception {
        validationCheck("idF023.xsd", "idF023.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector points to element from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF024() throws Exception {
        checkSignature("idF024.xsd");
    }

    /**
     * Legacy test case: idF024.v
     */
    @Test
    @Tag("positive")
    public void idF024_document() throws Exception {
        validDocument("idF024.xsd", "idF024.xml", "idf024-idF024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF024_validationCheck() throws Exception {
        validationCheck(List.of("idF024.xsd"), "idF024.xml", "idF024.xsd", "idF024a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector points to element from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF025() throws Exception {
        checkSignature("idF025.xsd");
    }

    /**
     * Legacy test case: idF025.v
     */
    @Test
    @Tag("positive")
    public void idF025_document() throws Exception {
        validDocument("idF025.xsd", "idF025.xml", "idf025-idF025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF025_validationCheck() throws Exception {
        validationCheck(List.of("idF025.xsd"), "idF025.xml", "idF025.xsd", "idF025.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, selector points to element redefined by
     * use of substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF026() throws Exception {
        checkSignature("idF026.xsd");
    }

    /**
     * Legacy test case: idF026.v
     */
    @Test
    @Tag("positive")
    public void idF026_document() throws Exception {
        validDocument("idF026.xsd", "idF026.xml", "idf026-idF026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF026_validationCheck() throws Exception {
        validationCheck("idF026.xsd", "idF026.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF027() throws Exception {
        checkSignature("idF027.xsd");
    }

    /**
     * Legacy test case: idF027.v
     */
    @Test
    @Tag("positive")
    public void idF027_document() throws Exception {
        validDocument("idF027.xsd", "idF027.xml", "idf027-idF027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF027_validationCheck() throws Exception {
        validationCheck("idF027.xsd", "idF027.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to element outside
     * targetNamespace in non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF028() throws Exception {
        checkSignature("idF028.xsd");
    }

    /**
     * Legacy test case: idF028.v
     */
    @Test
    @Tag("positive")
    public void idF028_document() throws Exception {
        validDocument("idF028.xsd", "idF028.xml", "idf028-idF028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF028_validationCheck() throws Exception {
        validationCheck("idF028.xsd", "idF028.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to element from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF029() throws Exception {
        checkSignature("idF029.xsd");
    }

    /**
     * Legacy test case: idF029.v
     */
    @Test
    @Tag("positive")
    public void idF029_document() throws Exception {
        validDocument("idF029.xsd", "idF029.xml", "idf029-idF029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF029_validationCheck() throws Exception {
        validationCheck(List.of("idF029.xsd"), "idF029.xml", "idF029.xsd", "idF029a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to element from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF030() throws Exception {
        checkSignature("idF030.xsd");
    }

    /**
     * Legacy test case: idF030.v
     */
    @Test
    @Tag("positive")
    public void idF030_document() throws Exception {
        validDocument("idF030.xsd", "idF030.xml", "idf030-idF030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF030_validationCheck() throws Exception {
        validationCheck(List.of("idF030.xsd"), "idF030.xml", "idF030.xsd", "idF030.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to element redefined by use
     * of substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF031() throws Exception {
        checkSignature("idF031.xsd");
    }

    /**
     * Legacy test case: idF031.v
     */
    @Test
    @Tag("positive")
    public void idF031_document() throws Exception {
        validDocument("idF031.xsd", "idF031.xml", "idf031-idF031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF031_validationCheck() throws Exception {
        validationCheck("idF031.xsd", "idF031.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to attribute within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF032() throws Exception {
        checkSignature("idF032.xsd");
    }

    /**
     * Legacy test case: idF032.v
     */
    @Test
    @Tag("positive")
    public void idF032_document() throws Exception {
        validDocument("idF032.xsd", "idF032.xml", "idf032-idF032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF032_validationCheck() throws Exception {
        validationCheck("idF032.xsd", "idF032.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to attribute from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF033() throws Exception {
        checkSignature("idF033.xsd");
    }

    /**
     * Legacy test case: idF033.v
     */
    @Test
    @Tag("positive")
    public void idF033_document() throws Exception {
        validDocument("idF033.xsd", "idF033.xml", "idf033-idF033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF033_validationCheck() throws Exception {
        validationCheck(List.of("idF033.xsd"), "idF033.xml", "idF033.xsd", "idF033a.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to attribute from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF034() throws Exception {
        checkSignature("idF034.xsd");
    }

    /**
     * Legacy test case: idF034.v
     */
    @Test
    @Tag("positive")
    public void idF034_document() throws Exception {
        validDocument("idF034.xsd", "idF034.xml", "idf034-idF034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF034_validationCheck() throws Exception {
        validationCheck(List.of("idF034.xsd"), "idF034.xml", "idF034.xsd", "idF034.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to attribute outside
     * targetNamespace in non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF035() throws Exception {
        checkSignature("idF035.xsd");
    }

    /**
     * Legacy test case: idF035.v
     */
    @Test
    @Tag("positive")
    public void idF035_document() throws Exception {
        validDocument("idF035.xsd", "idF035.xml", "idf035-idF035.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF035_validationCheck() throws Exception {
        validationCheck("idF035.xsd", "idF035.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : unique category, field points to attribute used only within
     * xsi:type substitution
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idF036() throws Exception {
        checkSignature("idF036.xsd");
    }

    /**
     * Legacy test case: idF036.v
     */
    @Test
    @Tag("positive")
    public void idF036_document() throws Exception {
        validDocument("idF036.xsd", "idF036.xml", "idf036-idF036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idF036_validationCheck() throws Exception {
        validationCheck("idF036.xsd", "idF036.xml");
    }
}
