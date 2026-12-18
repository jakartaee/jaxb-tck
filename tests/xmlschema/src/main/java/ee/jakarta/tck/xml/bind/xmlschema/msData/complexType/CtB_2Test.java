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

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/complexType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Complex_Type_Definitions">Complex_Type_Definitions</a>
 */
public class CtB_2Test extends MultiSchemaTestSupport {

    public CtB_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.complextype");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB068() throws Exception {
        checkSignature("ctB068.xsd");
    }

    /**
     * Legacy test case: ctB068.v
     */
    @Test
    @Tag("positive")
    public void ctB068_document() throws Exception {
        validDocument("ctB068.xsd", "ctB068.xml", "ctb068-ctB068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB068_validationCheck() throws Exception {
        validationCheck("ctB068.xsd", "ctB068.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB069() throws Exception {
        checkSignature("ctB069.xsd");
    }

    /**
     * Legacy test case: ctB069.v
     */
    @Test
    @Tag("positive")
    public void ctB069_document() throws Exception {
        validDocument("ctB069.xsd", "ctB069.xml", "ctb069-ctB069.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB069_validationCheck() throws Exception {
        validationCheck("ctB069.xsd", "ctB069.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB070() throws Exception {
        checkSignature("ctB070.xsd");
    }

    /**
     * Legacy test case: ctB070.v
     */
    @Test
    @Tag("positive")
    public void ctB070_document() throws Exception {
        validDocument("ctB070.xsd", "ctB070.xml", "ctb070-ctB070.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB070_validationCheck() throws Exception {
        validationCheck("ctB070.xsd", "ctB070.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB071() throws Exception {
        checkSignature("ctB071.xsd");
    }

    /**
     * Legacy test case: ctB071.v
     */
    @Test
    @Tag("positive")
    public void ctB071_document() throws Exception {
        validDocument("ctB071.xsd", "ctB071.xml", "ctb071-ctB071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB071_validationCheck() throws Exception {
        validationCheck("ctB071.xsd", "ctB071.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with choice then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB072() {
        assertCompilationFails("ctB072.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB073() throws Exception {
        checkSignature("ctB073.xsd");
    }

    /**
     * Legacy test case: ctB073.v
     */
    @Test
    @Tag("positive")
    public void ctB073_document() throws Exception {
        validDocument("ctB073.xsd", "ctB073.xml", "ctb073-ctB073.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB073_validationCheck() throws Exception {
        validationCheck("ctB073.xsd", "ctB073.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then annotation
     */
    @Test
    @Tag("negative")
    public void ctB074() {
        assertCompilationFails("ctB074.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB075() {
        assertCompilationFails("ctB075.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB076() {
        assertCompilationFails("ctB076.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then group
     */
    @Test
    @Tag("negative")
    public void ctB077() {
        assertCompilationFails("ctB077.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then all
     */
    @Test
    @Tag("negative")
    public void ctB078() {
        assertCompilationFails("ctB078.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then choice
     */
    @Test
    @Tag("negative")
    public void ctB079() {
        assertCompilationFails("ctB079.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then sequence
     */
    @Test
    @Tag("negative")
    public void ctB080() {
        assertCompilationFails("ctB080.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB081() throws Exception {
        checkSignature("ctB081.xsd");
    }

    /**
     * Legacy test case: ctB081.v
     */
    @Test
    @Tag("positive")
    public void ctB081_document() throws Exception {
        validDocument("ctB081.xsd", "ctB081.xml", "ctb081-ctB081.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB081_validationCheck() throws Exception {
        validationCheck("ctB081.xsd", "ctB081.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB082() throws Exception {
        checkSignature("ctB082.xsd");
    }

    /**
     * Legacy test case: ctB082.v
     */
    @Test
    @Tag("positive")
    public void ctB082_document() throws Exception {
        validDocument("ctB082.xsd", "ctB082.xml", "ctb082-ctB082.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB082_validationCheck() throws Exception {
        validationCheck("ctB082.xsd", "ctB082.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB083() throws Exception {
        checkSignature("ctB083.xsd");
    }

    /**
     * Legacy test case: ctB083.v
     */
    @Test
    @Tag("positive")
    public void ctB083_document() throws Exception {
        validDocument("ctB083.xsd", "ctB083.xml", "ctb083-ctB083.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB083_validationCheck() throws Exception {
        validationCheck("ctB083.xsd", "ctB083.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB084() throws Exception {
        checkSignature("ctB084.xsd");
    }

    /**
     * Legacy test case: ctB084.v
     */
    @Test
    @Tag("positive")
    public void ctB084_document() throws Exception {
        validDocument("ctB084.xsd", "ctB084.xml", "ctb084-ctB084.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB084_validationCheck() throws Exception {
        validationCheck("ctB084.xsd", "ctB084.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB085() throws Exception {
        checkSignature("ctB085.xsd");
    }

    /**
     * Legacy test case: ctB085.v
     */
    @Test
    @Tag("positive")
    public void ctB085_document() throws Exception {
        validDocument("ctB085.xsd", "ctB085.xml", "ctb085-ctB085.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB085_validationCheck() throws Exception {
        validationCheck("ctB085.xsd", "ctB085.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with sequence then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB086() {
        assertCompilationFails("ctB086.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB087() throws Exception {
        checkSignature("ctB087.xsd");
    }

    /**
     * Legacy test case: ctB087.v
     */
    @Test
    @Tag("positive")
    public void ctB087_document() throws Exception {
        validDocument("ctB087.xsd", "ctB087.xml", "ctb087-ctB087.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB087_validationCheck() throws Exception {
        validationCheck("ctB087.xsd", "ctB087.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctB088() {
        assertCompilationFails("ctB088.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB089() {
        assertCompilationFails("ctB089.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB090() {
        assertCompilationFails("ctB090.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then group
     */
    @Test
    @Tag("negative")
    public void ctB091() {
        assertCompilationFails("ctB091.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then all
     */
    @Test
    @Tag("negative")
    public void ctB092() {
        assertCompilationFails("ctB092.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then choice
     */
    @Test
    @Tag("negative")
    public void ctB093() {
        assertCompilationFails("ctB093.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctB094() {
        assertCompilationFails("ctB094.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB095() throws Exception {
        checkSignature("ctB095.xsd");
    }

    /**
     * Legacy test case: ctB095.v
     */
    @Test
    @Tag("positive")
    public void ctB095_document() throws Exception {
        validDocument("ctB095.xsd", "ctB095.xml", "ctb095-ctB095.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB095_validationCheck() throws Exception {
        validationCheck("ctB095.xsd", "ctB095.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB096() throws Exception {
        checkSignature("ctB096.xsd");
    }

    /**
     * Legacy test case: ctB096.v
     */
    @Test
    @Tag("positive")
    public void ctB096_document() throws Exception {
        validDocument("ctB096.xsd", "ctB096.xml", "ctb096-ctB096.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB096_validationCheck() throws Exception {
        validationCheck("ctB096.xsd", "ctB096.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then two attributeGroups
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB097() throws Exception {
        checkSignature("ctB097.xsd");
    }

    /**
     * Legacy test case: ctB097.v
     */
    @Test
    @Tag("positive")
    public void ctB097_document() throws Exception {
        validDocument("ctB097.xsd", "ctB097.xml", "ctb097-ctB097.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB097_validationCheck() throws Exception {
        validationCheck("ctB097.xsd", "ctB097.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB098() throws Exception {
        checkSignature("ctB098.xsd");
    }

    /**
     * Legacy test case: ctB098.v
     */
    @Test
    @Tag("positive")
    public void ctB098_document() throws Exception {
        validDocument("ctB098.xsd", "ctB098.xml", "ctb098-ctB098.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB098_validationCheck() throws Exception {
        validationCheck("ctB098.xsd", "ctB098.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attribute then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB099() {
        assertCompilationFails("ctB099.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB100() throws Exception {
        checkSignature("ctB100.xsd");
    }

    /**
     * Legacy test case: ctB100.v
     */
    @Test
    @Tag("positive")
    public void ctB100_document() throws Exception {
        validDocument("ctB100.xsd", "ctB100.xml", "ctb100-ctB100.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB100_validationCheck() throws Exception {
        validationCheck("ctB100.xsd", "ctB100.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then annotation
     */
    @Test
    @Tag("negative")
    public void ctB101() {
        assertCompilationFails("ctB101.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB102() {
        assertCompilationFails("ctB102.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB103() {
        assertCompilationFails("ctB103.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then group
     */
    @Test
    @Tag("negative")
    public void ctB104() {
        assertCompilationFails("ctB104.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then all
     */
    @Test
    @Tag("negative")
    public void ctB105() {
        assertCompilationFails("ctB105.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then choice
     */
    @Test
    @Tag("negative")
    public void ctB106() {
        assertCompilationFails("ctB106.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then sequence
     */
    @Test
    @Tag("negative")
    public void ctB107() {
        assertCompilationFails("ctB107.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then attribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB108() throws Exception {
        checkSignature("ctB108.xsd");
    }

    /**
     * Legacy test case: ctB108.v
     */
    @Test
    @Tag("positive")
    public void ctB108_document() throws Exception {
        validDocument("ctB108.xsd", "ctB108.xml", "ctb108-ctB108.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB108_validationCheck() throws Exception {
        validationCheck("ctB108.xsd", "ctB108.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then two attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB109() throws Exception {
        checkSignature("ctB109.xsd");
    }

    /**
     * Legacy test case: ctB109.v
     */
    @Test
    @Tag("positive")
    public void ctB109_document() throws Exception {
        validDocument("ctB109.xsd", "ctB109.xml", "ctb109-ctB109.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB109_validationCheck() throws Exception {
        validationCheck("ctB109.xsd", "ctB109.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB110() throws Exception {
        checkSignature("ctB110.xsd");
    }

    /**
     * Legacy test case: ctB110.v
     */
    @Test
    @Tag("positive")
    public void ctB110_document() throws Exception {
        validDocument("ctB110.xsd", "ctB110.xml", "ctb110-ctB110.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB110_validationCheck() throws Exception {
        validationCheck("ctB110.xsd", "ctB110.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB111() throws Exception {
        checkSignature("ctB111.xsd");
    }

    /**
     * Legacy test case: ctB111.v
     */
    @Test
    @Tag("positive")
    public void ctB111_document() throws Exception {
        validDocument("ctB111.xsd", "ctB111.xml", "ctb111-ctB111.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB111_validationCheck() throws Exception {
        validationCheck("ctB111.xsd", "ctB111.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with attributeGroup then two anyAttributes
     */
    @Test
    @Tag("negative")
    public void ctB112() {
        assertCompilationFails("ctB112.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ctB113() throws Exception {
        checkSignature("ctB113.xsd");
    }

    /**
     * Legacy test case: ctB113.v
     */
    @Test
    @Tag("positive")
    public void ctB113_document() throws Exception {
        validDocument("ctB113.xsd", "ctB113.xml", "ctb113-ctB113.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ctB113_validationCheck() throws Exception {
        validationCheck("ctB113.xsd", "ctB113.xml");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then annotation
     */
    @Test
    @Tag("negative")
    public void ctB114() {
        assertCompilationFails("ctB114.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then simpleContent
     */
    @Test
    @Tag("negative")
    public void ctB115() {
        assertCompilationFails("ctB115.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then complexContent
     */
    @Test
    @Tag("negative")
    public void ctB116() {
        assertCompilationFails("ctB116.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then group
     */
    @Test
    @Tag("negative")
    public void ctB117() {
        assertCompilationFails("ctB117.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then all
     */
    @Test
    @Tag("negative")
    public void ctB118() {
        assertCompilationFails("ctB118.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then choice
     */
    @Test
    @Tag("negative")
    public void ctB119() {
        assertCompilationFails("ctB119.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then sequence
     */
    @Test
    @Tag("negative")
    public void ctB120() {
        assertCompilationFails("ctB120.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then attribute
     */
    @Test
    @Tag("negative")
    public void ctB121() {
        assertCompilationFails("ctB121.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then two attributes
     */
    @Test
    @Tag("negative")
    public void ctB122() {
        assertCompilationFails("ctB122.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then attributeGroup
     */
    @Test
    @Tag("negative")
    public void ctB123() {
        assertCompilationFails("ctB123.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then two attributeGroups
     */
    @Test
    @Tag("negative")
    public void ctB124() {
        assertCompilationFails("ctB124.xsd");
    }

    /**
     * TEST :Syntax Checking for top level complexType Declaration : content with anyAttribute then anyAttribute
     */
    @Test
    @Tag("negative")
    public void ctB125() {
        assertCompilationFails("ctB125.xsd");
    }
}
