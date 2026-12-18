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

package ee.jakarta.tck.xml.bind.xmlschema.msData.attributeGroup;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/attributeGroup/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#cAttribute_Group_Definitions">cAttribute_Group_Definitions</a>
 */
public class AttgDTest extends MultiSchemaTestSupport {

    public AttgDTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attributegroup");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with annotation
     */
    @Test
    @Tag("positive")
    public void attgD001() {
        assertCompiles("attgD001.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with two annotation
     */
    @Test
    @Tag("negative")
    public void attgD002() {
        assertCompilationFails("attgD002.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with 2000 attribute decl as child, the xml
     * has the 2000 attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD003() throws Exception {
        checkSignature("attgD003.xsd");
    }

    /**
     * Legacy test case: attgD003.v
     */
    @Test
    @Tag("positive")
    public void attgD003_document() throws Exception {
        validDocument("attgD003.xsd", "attgD003.xml", "attgd003-attgD003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD003_validationCheck() throws Exception {
        validationCheck("attgD003.xsd", "attgD003.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with just another attributeGroup, the xml has
     * the attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD004() throws Exception {
        checkSignature("attgD004.xsd");
    }

    /**
     * Legacy test case: attgD004.v
     */
    @Test
    @Tag("positive")
    public void attgD004_document() throws Exception {
        validDocument("attgD004.xsd", "attgD004.xml", "attgd004-attgD004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD004_validationCheck() throws Exception {
        validationCheck("attgD004.xsd", "attgD004.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child in the sequence of ( att, attg,
     * att, attg, att), the xml has the attributes
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD005() throws Exception {
        checkSignature("attgD005.xsd");
    }

    /**
     * Legacy test case: attgD005.v
     */
    @Test
    @Tag("positive")
    public void attgD005_document() throws Exception {
        validDocument("attgD005.xsd", "attgD005.xml", "attgd005-attgD005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD005_validationCheck() throws Exception {
        validationCheck("attgD005.xsd", "attgD005.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with two attribute, same name, same namespace
     */
    @Test
    @Tag("negative")
    public void attgD006() {
        assertCompilationFails("attgD006.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attribute group with two attribute, where the name of one
     * att is same as the ref value of the other
     */
    @Test
    @Tag("negative")
    public void attgD007() {
        assertCompilationFails("attgD007.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with two attribute, same name, same type
     */
    @Test
    @Tag("negative")
    public void attgD008() {
        assertCompilationFails("attgD008.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with two attribute, same name, different type
     */
    @Test
    @Tag("negative")
    public void attgD009() {
        assertCompilationFails("attgD009.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child attribute and attributeGroup which
     * intern reference to different attributeGroup containing attributes and attributeGroup
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD010() throws Exception {
        checkSignature("attgD010.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child attributeGroup that reference to
     * an element
     */
    @Test
    @Tag("negative")
    public void attgD011() {
        assertCompilationFails("attgD011.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child element declaration
     */
    @Test
    @Tag("negative")
    public void attgD012() {
        assertCompilationFails("attgD012.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child attributeGroup that reference to a
     * simpleType
     */
    @Test
    @Tag("negative")
    public void attgD013() {
        assertCompilationFails("attgD013.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup with child attributeGroup that reference to
     * complexType
     */
    @Test
    @Tag("negative")
    public void attgD014() {
        assertCompilationFails("attgD014.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup ( w/ name = foo and containing an
     * attributeGroup with ref = foobar) and attributeGroup (w/ name=foobar and containing an attributeGroup with ref=foo)
     */
    @Test
    @Tag("negative")
    public void attgD015() {
        assertCompilationFails("attgD015.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup that has two attributeGroups, which reference
     * to two different attributeGroups that reference the same attribute
     */
    @Test
    @Tag("negative")
    public void attgD016() {
        assertCompilationFails("attgD016.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : attributeGroup that has two attributeGroups, parent is
     * redefined, attG1 reference a global attributeGroup which define an attribute 'foo', attG2 reference the redefining
     * xsd's attributeGroup 'foo' with same namespace
     */
    @Test
    @Tag("negative")
    public void attgD017() {
        assertCompilationFails("attgD017.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ id)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD018() throws Exception {
        checkSignature("attgD018.xsd");
    }

    /**
     * Legacy test case: attgD018.v
     */
    @Test
    @Tag("positive")
    public void attgD018_document() throws Exception {
        validDocument("attgD018.xsd", "attgD018.xml", "attgd018-attgD018.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD018_validationCheck() throws Exception {
        validationCheck("attgD018.xsd", "attgD018.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ annotation)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD019() throws Exception {
        checkSignature("attgD019.xsd", "attgD019a.xsd");
    }

    /**
     * Legacy test case: attgD019.v
     */
    @Test
    @Tag("positive")
    public void attgD019_document() throws Exception {
        validDocument(List.of("attgD019.xsd", "attgD019a.xsd"), "attgD019.xml", "attgd019-attgD019.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD019_validationCheck() throws Exception {
        validationCheck(List.of("attgD019.xsd", "attgD019a.xsd"), "attgD019.xml", "attgD019.xsd", "attgD019a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ namespace=##any),
     * the xml has the attribute instance with "foo" as its namespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD021() throws Exception {
        checkSignature("attgD021.xsd", "attgD021a.xsd");
    }

    /**
     * Legacy test case: attgD021.v
     */
    @Test
    @Tag("positive")
    public void attgD021_document() throws Exception {
        validDocument(List.of("attgD021.xsd", "attgD021a.xsd"), "attgD021.xml", "attgd021-attgD021.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD021_validationCheck() throws Exception {
        validationCheck(List.of("attgD021.xsd", "attgD021a.xsd"), "attgD021.xml", "attgD021.xsd", "attgD021a.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/
     * namespace=##other), the xml has the attribute instance with namespace same as the targetNamdspace of the xsd
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD023() throws Exception {
        checkSignature("attgD023.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ namespace=##any),
     * the xml has the attribute instance which fall under targetNS, but not defiled in the schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD024() throws Exception {
        checkSignature("attgD024.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/
     * namespace=##local), the xml has the attribute instance which is namespace qualified
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD026() throws Exception {
        checkSignature("attgD026.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ namespace="foo"),
     * the xml has the attribute instance which is of namespace "foo"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD027() throws Exception {
        checkSignature("attgD027.xsd");
    }

    /**
     * Legacy test case: attgD027.v
     */
    @Test
    @Tag("positive")
    public void attgD027_document() throws Exception {
        validDocument("attgD027.xsd", "attgD027.xml", "attgd027-attgD027.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD027_validationCheck() throws Exception {
        validationCheck("attgD027.xsd", "attgD027.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/ namespace="foo"),
     * the xml has the attribute instance which is of namespace "bar"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD028() throws Exception {
        checkSignature("attgD028.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/
     * namespace=##targetNamespace), the xml has the attribute instance which is of namespace targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD029() throws Exception {
        checkSignature("attgD029.xsd");
    }

    /**
     * Legacy test case: attgD029.v
     */
    @Test
    @Tag("positive")
    public void attgD029_document() throws Exception {
        validDocument("attgD029.xsd", "attgD029.xml", "attgd029-attgD029.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD029_validationCheck() throws Exception {
        validationCheck("attgD029.xsd", "attgD029.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : Basic AttributeGroup with anyAttribute (w/
     * namespace=##targetNamespace), the xml has the attribute instance which is of namespace other than targetNamespace
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD030() throws Exception {
        checkSignature("attgD030.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup (w/ namespace=other, processContents=##skip),
     * the xml has the attribute instance which conatins attribute not declared in any schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD031() throws Exception {
        checkSignature("attgD031.xsd");
    }

    /**
     * Legacy test case: attgD031.v
     */
    @Test
    @Tag("positive")
    public void attgD031_document() throws Exception {
        validDocument("attgD031.xsd", "attgD031.xml", "attgd031-attgD031.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD031_validationCheck() throws Exception {
        validationCheck("attgD031.xsd", "attgD031.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup (w/ namespace=other, processContents=##lax),
     * the xml has the attribute instance which conatins valid elements and attribute against schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD032() throws Exception {
        checkSignature("attgD032.xsd");
    }

    /**
     * Legacy test case: attgD032.v
     */
    @Test
    @Tag("positive")
    public void attgD032_document() throws Exception {
        validDocument("attgD032.xsd", "attgD032.xml", "attgd032-attgD032.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD032_validationCheck() throws Exception {
        validationCheck("attgD032.xsd", "attgD032.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup (w/ namespace=other, processContents=##lax),
     * the xml has the attribute instance which conatins invalid attribute against schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD033() throws Exception {
        checkSignature("attgD033.xsd");
    }

    /**
     * Legacy test case: attgD033.v
     */
    @Test
    @Tag("positive")
    public void attgD033_document() throws Exception {
        validDocument("attgD033.xsd", "attgD033.xml", "attgd033-attgD033.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD033_validationCheck() throws Exception {
        validationCheck("attgD033.xsd", "attgD033.xml");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup (w/ namespace=other,
     * processContents=##strict), the xml has the attribute instance which conatins valid elements and attribute against
     * schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD034() throws Exception {
        checkSignature("attgD034.xsd");
    }

    /**
     * Legacy test case: attgD034.v
     */
    @Test
    @Tag("positive")
    public void attgD034_document() throws Exception {
        validDocument("attgD034.xsd", "attgD034.xml", "attgd034-attgD034.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD034_validationCheck() throws Exception {
        validationCheck(List.of("attgD034.xsd"), "attgD034.xml", "attgD034.xsd", "attgD034.inc");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : complexType's AttributeGroup with reference to
     * attributeGroup from 'redefine', where there is an attribute declared as int, with value="37", the xml has the
     * attribute instance which "36"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD035() throws Exception {
        checkSignature("attgD035.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : complexType's AttributeGroup with reference to
     * attributeGroup from 'redefine', where there is an attribute declared as int, with value="37", the xml has the
     * attribute instance which "37"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD036() throws Exception {
        checkSignature("attgD036.xsd");
    }

    /**
     * Legacy test case: attgD036.v
     */
    @Test
    @Tag("positive")
    public void attgD036_document() throws Exception {
        validDocument("attgD036.xsd", "attgD036.xml", "attgd036-attgD036.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void attgD036_validationCheck() throws Exception {
        validationCheck(List.of("attgD036.xsd"), "attgD036.xml", "attgD036.xsd", "attgD036.red");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup with ref="foo" and has attribute decl as
     * child
     */
    @Test
    @Tag("negative")
    public void attgD037() {
        assertCompilationFails("attgD037.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup with ref="foo" and has attributeGroup decl as
     * child
     */
    @Test
    @Tag("negative")
    public void attgD038() {
        assertCompilationFails("attgD038.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup with ref="foo" and has AnyAattribute decl as
     * child
     */
    @Test
    @Tag("negative")
    public void attgD039() {
        assertCompilationFails("attgD039.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup with ref="foo" and has annotation as child
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD040() throws Exception {
        checkSignature("attgD040.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : circular reference, attG A ref to B which ref C which ref
     * back to A
     */
    @Test
    @Tag("negative")
    public void attgD041() {
        assertCompilationFails("attgD041.xsd");
    }

    /**
     * TEST :Syntax Checking for Attribute Declaration (ID) : AttributeGroup (w/ namespace=other,
     * processContents=##strict), the xml has the attribute instance which conatins invalid attribute against schema
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void attgD042() throws Exception {
        checkSignature("attgD042.xsd");
    }
}
