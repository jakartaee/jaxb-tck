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
public class IdL_2Test extends MultiSchemaTestSupport {

    public IdL_2Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.identityconstraint");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL051() throws Exception {
        checkSignature("idL051.xsd");
    }

    /**
     * Legacy test case: idL051.v
     */
    @Test
    @Tag("positive")
    public void idL051_document() throws Exception {
        validDocument("idL051.xsd", "idL051.xml", "idl051-idL051.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL051_validationCheck() throws Exception {
        validationCheck("idL051.xsd", "idL051.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field xpath='.' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL052() throws Exception {
        checkSignature("idL052.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field xpath='qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL053() throws Exception {
        checkSignature("idL053.xsd");
    }

    /**
     * Legacy test case: idL053.v
     */
    @Test
    @Tag("positive")
    public void idL053_document() throws Exception {
        validDocument("idL053.xsd", "idL053.xml", "idl053-idL053.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL053_validationCheck() throws Exception {
        validationCheck("idL053.xsd", "idL053.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='child::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL054() throws Exception {
        checkSignature("idL054.xsd");
    }

    /**
     * Legacy test case: idL054.v
     */
    @Test
    @Tag("positive")
    public void idL054_document() throws Exception {
        validDocument("idL054.xsd", "idL054.xml", "idl054-idL054.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL054_validationCheck() throws Exception {
        validationCheck("idL054.xsd", "idL054.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='.//qname' , selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL055() throws Exception {
        checkSignature("idL055.xsd");
    }

    /**
     * Legacy test case: idL055.v
     */
    @Test
    @Tag("positive")
    public void idL055_document() throws Exception {
        validDocument("idL055.xsd", "idL055.xml", "idl055-idL055.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL055_validationCheck() throws Exception {
        validationCheck("idL055.xsd", "idL055.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field xpath='qname'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL056() throws Exception {
        checkSignature("idL056.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field
     * xpath='.//qname' , selector contains qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL057() throws Exception {
        checkSignature("idL057.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL058() throws Exception {
        checkSignature("idL058.xsd");
    }

    /**
     * Legacy test case: idL058.v
     */
    @Test
    @Tag("positive")
    public void idL058_document() throws Exception {
        validDocument("idL058.xsd", "idL058.xml", "idl058-idL058.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL058_validationCheck() throws Exception {
        validationCheck("idL058.xsd", "idL058.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL059() throws Exception {
        checkSignature("idL059.xsd");
    }

    /**
     * Legacy test case: idL059.v
     */
    @Test
    @Tag("positive")
    public void idL059_document() throws Exception {
        validDocument("idL059.xsd", "idL059.xml", "idl059-idL059.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL059_validationCheck() throws Exception {
        validationCheck("idL059.xsd", "idL059.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='child::*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL060() throws Exception {
        checkSignature("idL060.xsd");
    }

    /**
     * Legacy test case: idL060.v
     */
    @Test
    @Tag("positive")
    public void idL060_document() throws Exception {
        validDocument("idL060.xsd", "idL060.xml", "idl060-idL060.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL060_validationCheck() throws Exception {
        validationCheck("idL060.xsd", "idL060.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field xpath='*' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL061() throws Exception {
        checkSignature("idL061.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field xpath='*' ,
     * selector contains .//qname
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL062() throws Exception {
        checkSignature("idL062.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL063() throws Exception {
        checkSignature("idL063.xsd");
    }

    /**
     * Legacy test case: idL063.v
     */
    @Test
    @Tag("positive")
    public void idL063_document() throws Exception {
        validDocument("idL063.xsd", "idL063.xml", "idl063-idL063.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL063_validationCheck() throws Exception {
        validationCheck("idL063.xsd", "idL063.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='child::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL064() throws Exception {
        checkSignature("idL064.xsd");
    }

    /**
     * Legacy test case: idL064.v
     */
    @Test
    @Tag("positive")
    public void idL064_document() throws Exception {
        validDocument("idL064.xsd", "idL064.xml", "idl064-idL064.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL064_validationCheck() throws Exception {
        validationCheck("idL064.xsd", "idL064.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field
     * xpath='ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL065() throws Exception {
        checkSignature("idL065.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL066() throws Exception {
        checkSignature("idL066.xsd");
    }

    /**
     * Legacy test case: idL066.v
     */
    @Test
    @Tag("positive")
    public void idL066_document() throws Exception {
        validDocument("idL066.xsd", "idL066.xml", "idl066-idL066.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL066_validationCheck() throws Exception {
        validationCheck("idL066.xsd", "idL066.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='attribute::qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL067() throws Exception {
        checkSignature("idL067.xsd");
    }

    /**
     * Legacy test case: idL067.v
     */
    @Test
    @Tag("positive")
    public void idL067_document() throws Exception {
        validDocument("idL067.xsd", "idL067.xml", "idl067-idL067.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL067_validationCheck() throws Exception {
        validationCheck("idL067.xsd", "idL067.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='attribute::qname' , selector contains .//qname1/qname2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL068() throws Exception {
        checkSignature("idL068.xsd");
    }

    /**
     * Legacy test case: idL068.v
     */
    @Test
    @Tag("positive")
    public void idL068_document() throws Exception {
        validDocument("idL068.xsd", "idL068.xml", "idl068-idL068.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL068_validationCheck() throws Exception {
        validationCheck("idL068.xsd", "idL068.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field
     * xpath='&#64;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL069() throws Exception {
        checkSignature("idL069.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field xpath='&#64;*'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL070() throws Exception {
        checkSignature("idL070.xsd");
    }

    /**
     * Legacy test case: idL070.v
     */
    @Test
    @Tag("positive")
    public void idL070_document() throws Exception {
        validDocument("idL070.xsd", "idL070.xml", "idl070-idL070.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL070_validationCheck() throws Exception {
        validationCheck("idL070.xsd", "idL070.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='attribute::*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL071() throws Exception {
        checkSignature("idL071.xsd");
    }

    /**
     * Legacy test case: idL071.v
     */
    @Test
    @Tag("positive")
    public void idL071_document() throws Exception {
        validDocument("idL071.xsd", "idL071.xml", "idl071-idL071.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL071_validationCheck() throws Exception {
        validationCheck("idL071.xsd", "idL071.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field
     * xpath='&#64;*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL072() throws Exception {
        checkSignature("idL072.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL073() throws Exception {
        checkSignature("idL073.xsd");
    }

    /**
     * Legacy test case: idL073.v
     */
    @Test
    @Tag("positive")
    public void idL073_document() throws Exception {
        validDocument("idL073.xsd", "idL073.xml", "idl073-idL073.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL073_validationCheck() throws Exception {
        validationCheck("idL073.xsd", "idL073.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test valid XML for keyref definition, field
     * xpath='attribute::ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL074() throws Exception {
        checkSignature("idL074.xsd");
    }

    /**
     * Legacy test case: idL074.v
     */
    @Test
    @Tag("positive")
    public void idL074_document() throws Exception {
        validDocument("idL074.xsd", "idL074.xml", "idl074-idL074.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL074_validationCheck() throws Exception {
        validationCheck("idL074.xsd", "idL074.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test invalid XML for keyref definition, field
     * xpath='&#64;ncname:*' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL075() throws Exception {
        checkSignature("idL075.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='. ; qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL076() throws Exception {
        checkSignature("idL076.xsd");
    }

    /**
     * Legacy test case: idL076.v
     */
    @Test
    @Tag("positive")
    public void idL076_document() throws Exception {
        validDocument("idL076.xsd", "idL076.xml", "idl076-idL076.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL076_validationCheck() throws Exception {
        validationCheck("idL076.xsd", "idL076.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='. ; qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL077() throws Exception {
        checkSignature("idL077.xsd");
    }

    /**
     * Legacy test case: idL077.v
     */
    @Test
    @Tag("positive")
    public void idL077_document() throws Exception {
        validDocument("idL077.xsd", "idL077.xml", "idl077-idL077.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL077_validationCheck() throws Exception {
        validationCheck("idL077.xsd", "idL077.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='qname ; qname1'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL078() throws Exception {
        checkSignature("idL078.xsd");
    }

    /**
     * Legacy test case: idL078.v
     */
    @Test
    @Tag("positive")
    public void idL078_document() throws Exception {
        validDocument("idL078.xsd", "idL078.xml", "idl078-idL078.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL078_validationCheck() throws Exception {
        validationCheck("idL078.xsd", "idL078.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='qname ; qname1'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL079() throws Exception {
        checkSignature("idL079.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='* ; qname' ,
     * selector contains *, keyref with field="*". Should fail because it allow only single node.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL080() throws Exception {
        checkSignature("idL080.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='* ; qname' ,
     * selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL081() throws Exception {
        checkSignature("idL081.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='ncname:* ;
     * qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL082() throws Exception {
        checkSignature("idL082.xsd");
    }

    /**
     * Legacy test case: idL082.v
     */
    @Test
    @Tag("positive")
    public void idL082_document() throws Exception {
        validDocument("idL082.xsd", "idL082.xml", "idl082-idL082.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL082_validationCheck() throws Exception {
        validationCheck("idL082.xsd", "idL082.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='ncname:* ;
     * qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL083() throws Exception {
        checkSignature("idL083.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;qname ;
     * qname1' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL084() throws Exception {
        checkSignature("idL084.xsd");
    }

    /**
     * Legacy test case: idL084.v
     */
    @Test
    @Tag("positive")
    public void idL084_document() throws Exception {
        validDocument("idL084.xsd", "idL084.xml", "idl084-idL084.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL084_validationCheck() throws Exception {
        validationCheck("idL084.xsd", "idL084.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;qname ;
     * qname1' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL085() throws Exception {
        checkSignature("idL085.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;* ; qname'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL086() throws Exception {
        checkSignature("idL086.xsd");
    }

    /**
     * Legacy test case: idL086.v
     */
    @Test
    @Tag("positive")
    public void idL086_document() throws Exception {
        validDocument("idL086.xsd", "idL086.xml", "idl086-idL086.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL086_validationCheck() throws Exception {
        validationCheck("idL086.xsd", "idL086.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;* ; qname'
     * , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL087() throws Exception {
        checkSignature("idL087.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;ncname:* ;
     * qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL088() throws Exception {
        checkSignature("idL088.xsd");
    }

    /**
     * Legacy test case: idL088.v
     */
    @Test
    @Tag("positive")
    public void idL088_document() throws Exception {
        validDocument("idL088.xsd", "idL088.xml", "idl088-idL088.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL088_validationCheck() throws Exception {
        validationCheck("idL088.xsd", "idL088.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test multiple field statements field xpath='&#64;ncname:*
     * ;qname' , selector contains *
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL089() throws Exception {
        checkSignature("idL089.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='.' , selector
     * contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL090() throws Exception {
        checkSignature("idL090.xsd");
    }

    /**
     * Legacy test case: idL090.v
     */
    @Test
    @Tag("positive")
    public void idL090_document() throws Exception {
        validDocument("idL090.xsd", "idL090.xml", "idl090-idL090.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL090_validationCheck() throws Exception {
        validationCheck("idL090.xsd", "idL090.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='.' , selector
     * contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL091() throws Exception {
        checkSignature("idL091.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='qname' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL092() throws Exception {
        checkSignature("idL092.xsd");
    }

    /**
     * Legacy test case: idL092.v
     */
    @Test
    @Tag("positive")
    public void idL092_document() throws Exception {
        validDocument("idL092.xsd", "idL092.xml", "idl092-idL092.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL092_validationCheck() throws Exception {
        validationCheck("idL092.xsd", "idL092.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='qname' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL093() throws Exception {
        checkSignature("idL093.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='*' , selector
     * contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL094() throws Exception {
        checkSignature("idL094.xsd");
    }

    /**
     * Legacy test case: idL094.v
     */
    @Test
    @Tag("positive")
    public void idL094_document() throws Exception {
        validDocument("idL094.xsd", "idL094.xml", "idl094-idL094.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL094_validationCheck() throws Exception {
        validationCheck("idL094.xsd", "idL094.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='*' , selector
     * contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL095() throws Exception {
        checkSignature("idL095.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='ncname:*' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL096() throws Exception {
        checkSignature("idL096.xsd");
    }

    /**
     * Legacy test case: idL096.v
     */
    @Test
    @Tag("positive")
    public void idL096_document() throws Exception {
        validDocument("idL096.xsd", "idL096.xml", "idl096-idL096.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL096_validationCheck() throws Exception {
        validationCheck("idL096.xsd", "idL096.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='ncname:*' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL097() throws Exception {
        checkSignature("idL097.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='&#64;qname' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL098() throws Exception {
        checkSignature("idL098.xsd");
    }

    /**
     * Legacy test case: idL098.v
     */
    @Test
    @Tag("positive")
    public void idL098_document() throws Exception {
        validDocument("idL098.xsd", "idL098.xml", "idl098-idL098.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL098_validationCheck() throws Exception {
        validationCheck("idL098.xsd", "idL098.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='&#64;qname' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL099() throws Exception {
        checkSignature("idL099.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='&#64;*' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL100() throws Exception {
        checkSignature("idL100.xsd");
    }

    /**
     * Legacy test case: idL100.v
     */
    @Test
    @Tag("positive")
    public void idL100_document() throws Exception {
        validDocument("idL100.xsd", "idL100.xml", "idl100-idL100.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL100_validationCheck() throws Exception {
        validationCheck("idL100.xsd", "idL100.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field xpath='&#64;*' ,
     * selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL101() throws Exception {
        checkSignature("idL101.xsd");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field
     * xpath='&#64;ncname:*' , selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL102() throws Exception {
        checkSignature("idL102.xsd");
    }

    /**
     * Legacy test case: idL102.v
     */
    @Test
    @Tag("positive")
    public void idL102_document() throws Exception {
        validDocument("idL102.xsd", "idL102.xml", "idl102-idL102.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void idL102_validationCheck() throws Exception {
        validationCheck("idL102.xsd", "idL102.xml");
    }

    /**
     * TEST :Identity-constraint Definition Schema Component : Test for path | path of selector field
     * xpath='&#64;ncname:*' , selector contains qname | qname1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void idL103() throws Exception {
        checkSignature("idL103.xsd");
    }
}
