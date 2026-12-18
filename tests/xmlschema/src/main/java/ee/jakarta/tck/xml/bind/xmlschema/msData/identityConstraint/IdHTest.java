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
public class IdHTest extends MultiSchemaTestSupport {

    public IdHTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector element evaluates to a node-set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH001() throws Exception {
        checkSignature("idH001.xsd");
    }

    /**
     * Legacy test case: idH001.v
     */
    @Test
    @Tag("positive")
    public void idH001_document() throws Exception {
        validDocument("idH001.xsd", "idH001.xml", "idh001-idH001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH001_validationCheck() throws Exception {
        validationCheck("idH001.xsd", "idH001.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field element evaluates to an empty-node
     * set
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH003() throws Exception {
        checkSignature("idH003.xsd");
    }

    /**
     * Legacy test case: idH003.v
     */
    @Test
    @Tag("positive")
    public void idH003_document() throws Exception {
        validDocument("idH003.xsd", "idH003.xml", "idh003-idH003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH003_validationCheck() throws Exception {
        validationCheck("idH003.xsd", "idH003.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field element evaluates to a node-set with
     * only one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH004() throws Exception {
        checkSignature("idH004.xsd");
    }

    /**
     * Legacy test case: idH004.v
     */
    @Test
    @Tag("positive")
    public void idH004_document() throws Exception {
        validDocument("idH004.xsd", "idH004.xml", "idh004-idH004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH004_validationCheck() throws Exception {
        validationCheck("idH004.xsd", "idH004.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field element evaluates to a node-set with
     * more than one member
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH005() throws Exception {
        checkSignature("idH005.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field element evaluates to a node-set with
     * a member that is not a simple type
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH006() throws Exception {
        checkSignature("idH006.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refers to existing key element
     * defined prior to keyref
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH007() throws Exception {
        checkSignature("idH007.xsd");
    }

    /**
     * Legacy test case: idH007.v
     */
    @Test
    @Tag("positive")
    public void idH007_document() throws Exception {
        validDocument("idH007.xsd", "idH007.xml", "idh007-idH007.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH007_validationCheck() throws Exception {
        validationCheck("idH007.xsd", "idH007.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refers to existing key element
     * defined post to keyref
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH008() throws Exception {
        checkSignature("idH008.xsd");
    }

    /**
     * Legacy test case: idH008.v
     */
    @Test
    @Tag("positive")
    public void idH008_document() throws Exception {
        validDocument("idH008.xsd", "idH008.xml", "idh008-idH008.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH008_validationCheck() throws Exception {
        validationCheck("idH008.xsd", "idH008.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refers to unique element
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH009() throws Exception {
        checkSignature("idH009.xsd");
    }

    /**
     * Legacy test case: idH009.v
     */
    @Test
    @Tag("positive")
    public void idH009_document() throws Exception {
        validDocument("idH009.xsd", "idH009.xml", "idh009-idH009.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH009_validationCheck() throws Exception {
        validationCheck("idH009.xsd", "idH009.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refers to unique element whose
     * value is nil
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH010() throws Exception {
        checkSignature("idH010.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refers to a non-existing key
     * element
     */
    @Test
    @Tag("negative")
    public void idH011() {
        assertCompilationFails("idH011.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref fields are defined in a different
     * order than referred key fields
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH012() throws Exception {
        checkSignature("idH012.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref has more field definitions than are
     * defined in referred key fields
     */
    @Test
    @Tag("negative")
    public void idH013() {
        assertCompilationFails("idH013.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref has less field definitions than are
     * defined in referred key fields
     */
    @Test
    @Tag("negative")
    public void idH014() {
        assertCompilationFails("idH014.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, instance member (a)=test, string; instance
     * member (b)='', string defined using default='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH015() throws Exception {
        checkSignature("idH015.xsd");
    }

    /**
     * Legacy test case: idH015.v
     */
    @Test
    @Tag("positive")
    public void idH015_document() throws Exception {
        validDocument("idH015.xsd", "idH015.xml", "idh015-idH015.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH015_validationCheck() throws Exception {
        validationCheck("idH015.xsd", "idH015.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, instance member (a)=test, string; instance
     * member (b)='', string defined using fixed='test'
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH016() throws Exception {
        checkSignature("idH016.xsd");
    }

    /**
     * Legacy test case: idH016.v
     */
    @Test
    @Tag("positive")
    public void idH016_document() throws Exception {
        validDocument("idH016.xsd", "idH016.xml", "idh016-idH016.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH016_validationCheck() throws Exception {
        validationCheck("idH016.xsd", "idH016.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, qualified node set defined with the use of
     * multiple field schema elements pointing to only elements
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH017() throws Exception {
        checkSignature("idH017.xsd");
    }

    /**
     * Legacy test case: idH017.v
     */
    @Test
    @Tag("positive")
    public void idH017_document() throws Exception {
        validDocument("idH017.xsd", "idH017.xml", "idh017-idH017.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH017_validationCheck() throws Exception {
        validationCheck("idH017.xsd", "idH017.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, qualified node set defined with the use of
     * multiple field schema elements pointing to only attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH018() throws Exception {
        checkSignature("idH018.xsd");
    }

    /**
     * Legacy test case: idH018.v
     */
    @Test
    @Tag("positive")
    public void idH018_document() throws Exception {
        validDocument("idH018.xsd", "idH018.xml", "idh018-idH018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH018_validationCheck() throws Exception {
        validationCheck("idH018.xsd", "idH018.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, qualified node set defined with the use of
     * multiple field schema elements pointing to a mix of elements and attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH019() throws Exception {
        checkSignature("idH019.xsd");
    }

    /**
     * Legacy test case: idH019.v
     */
    @Test
    @Tag("positive")
    public void idH019_document() throws Exception {
        validDocument("idH019.xsd", "idH019.xml", "idh019-idH019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH019_validationCheck() throws Exception {
        validationCheck("idH019.xsd", "idH019.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH020() throws Exception {
        checkSignature("idH020.xsd");
    }

    /**
     * Legacy test case: idH020.v
     */
    @Test
    @Tag("positive")
    public void idH020_document() throws Exception {
        validDocument("idH020.xsd", "idH020.xml", "idh020-idH020.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH020_validationCheck() throws Exception {
        validationCheck("idH020.xsd", "idH020.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector points to element outside of
     * targetNamespace in a non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH021() throws Exception {
        checkSignature("idH021.xsd");
    }

    /**
     * Legacy test case: idH021.v
     */
    @Test
    @Tag("positive")
    public void idH021_document() throws Exception {
        validDocument("idH021.xsd", "idH021.xml", "idh021-idH021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH021_validationCheck() throws Exception {
        validationCheck(List.of("idH021.xsd"), "idH021.xml", "idH021.xsd", "idH001.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector points to element from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH022() throws Exception {
        checkSignature("idH022.xsd");
    }

    /**
     * Legacy test case: idH022.v
     */
    @Test
    @Tag("positive")
    public void idH022_document() throws Exception {
        validDocument("idH022.xsd", "idH022.xml", "idh022-idH022.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH022_validationCheck() throws Exception {
        validationCheck(List.of("idH022.xsd"), "idH022.xml", "idH022.xsd", "idH022.imp");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector points to element from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH023() throws Exception {
        checkSignature("idH023.xsd");
    }

    /**
     * Legacy test case: idH023.v
     */
    @Test
    @Tag("positive")
    public void idH023_document() throws Exception {
        validDocument("idH023.xsd", "idH023.xml", "idh023-idH023.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH023_validationCheck() throws Exception {
        validationCheck(List.of("idH023.xsd"), "idH023.xml", "idH023.xsd", "idH023.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, selector points to element redefined by
     * use of substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH024() throws Exception {
        checkSignature("idH024.xsd");
    }

    /**
     * Legacy test case: idH024.v
     */
    @Test
    @Tag("positive")
    public void idH024_document() throws Exception {
        validDocument("idH024.xsd", "idH024.xml", "idh024-idH024.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH024_validationCheck() throws Exception {
        validationCheck("idH024.xsd", "idH024.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to element within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH025() throws Exception {
        checkSignature("idH025.xsd");
    }

    /**
     * Legacy test case: idH025.v
     */
    @Test
    @Tag("positive")
    public void idH025_document() throws Exception {
        validDocument("idH025.xsd", "idH025.xml", "idh025-idH025.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH025_validationCheck() throws Exception {
        validationCheck("idH025.xsd", "idH025.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to element outside
     * targetNamespace in non-imported schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH026() throws Exception {
        checkSignature("idH026.xsd");
    }

    /**
     * Legacy test case: idH026.v
     */
    @Test
    @Tag("positive")
    public void idH026_document() throws Exception {
        validDocument("idH026.xsd", "idH026.xml", "idh026-idH026.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH026_validationCheck() throws Exception {
        validationCheck("idH026.xsd", "idH026.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to element from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH027() throws Exception {
        checkSignature("idH027.xsd");
    }

    /**
     * Legacy test case: idH027.v
     */
    @Test
    @Tag("positive")
    public void idH027_document() throws Exception {
        validDocument("idH027.xsd", "idH027.xml", "idh027-idH027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH027_validationCheck() throws Exception {
        validationCheck(List.of("idH027.xsd"), "idH027.xml", "idH027.xsd", "idH027.imp");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to element from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH028() throws Exception {
        checkSignature("idH028.xsd");
    }

    /**
     * Legacy test case: idH028.v
     */
    @Test
    @Tag("positive")
    public void idH028_document() throws Exception {
        validDocument("idH028.xsd", "idH028.xml", "idh028-idH028.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH028_validationCheck() throws Exception {
        validationCheck(List.of("idH028.xsd"), "idH028.xml", "idH028.xsd", "idH028.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to element redefined by use
     * of substitutionGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH029() throws Exception {
        checkSignature("idH029.xsd");
    }

    /**
     * Legacy test case: idH029.v
     */
    @Test
    @Tag("positive")
    public void idH029_document() throws Exception {
        validDocument("idH029.xsd", "idH029.xml", "idh029-idH029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH029_validationCheck() throws Exception {
        validationCheck("idH029.xsd", "idH029.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to attribute within
     * targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH030() throws Exception {
        checkSignature("idH030.xsd");
    }

    /**
     * Legacy test case: idH030.v
     */
    @Test
    @Tag("positive")
    public void idH030_document() throws Exception {
        validDocument("idH030.xsd", "idH030.xml", "idh030-idH030.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH030_validationCheck() throws Exception {
        validationCheck("idH030.xsd", "idH030.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to attribute from imported
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH031() throws Exception {
        checkSignature("idH031.xsd");
    }

    /**
     * Legacy test case: idH031.v
     */
    @Test
    @Tag("positive")
    public void idH031_document() throws Exception {
        validDocument("idH031.xsd", "idH031.xml", "idh031-idH031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH031_validationCheck() throws Exception {
        validationCheck(List.of("idH031.xsd"), "idH031.xml", "idH031.xsd", "idH031.imp");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to attribute from redefined
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH032() throws Exception {
        checkSignature("idH032.xsd");
    }

    /**
     * Legacy test case: idH032.v
     */
    @Test
    @Tag("positive")
    public void idH032_document() throws Exception {
        validDocument("idH032.xsd", "idH032.xml", "idh032-idH032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH032_validationCheck() throws Exception {
        validationCheck(List.of("idH032.xsd"), "idH032.xml", "idH032.xsd", "idH023.red");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, field points to attribute used only within
     * xsi:type substitution
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idH034() throws Exception {
        checkSignature("idH034.xsd");
    }

    /**
     * Legacy test case: idH034.v
     */
    @Test
    @Tag("positive")
    public void idH034_document() throws Exception {
        validDocument("idH034.xsd", "idH034.xml", "idh034-idH034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idH034_validationCheck() throws Exception {
        validationCheck("idH034.xsd", "idH034.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : keyref category, keyref refering to a keyref object instead
     * of unique or key
     */
    @Test
    @Tag("negative")
    public void idH035() {
        assertCompilationFails("idH035.xsd");
    }
}
