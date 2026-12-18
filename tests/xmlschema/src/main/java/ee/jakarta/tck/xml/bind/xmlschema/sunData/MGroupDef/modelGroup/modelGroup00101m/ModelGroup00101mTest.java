/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.MGroupDef.modelGroup.modelGroup00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/MGroupDef/modelGroup/modelGroup00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cModel_Group_Definitions">cModel_Group_Definitions</a>
 */
public class ModelGroup00101mTest extends MultiSchemaTestSupport {

    public ModelGroup00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.mgroupdef.modelgroup.modelgroup00101m");
    }

    /**
     * A model group is &lt;all&gt; (valid schema)
     *
     * <p>A model group which is the {term} of a particle corresponding to the &lt;all&gt;, &lt;choice&gt; or
     * &lt;sequence&gt; among the [children].
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void modelgroup00101m1() throws Exception {
        checkSignature("modelGroup00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void modelgroup00101m1_document() throws Exception {
        validDocument("modelGroup00101m1.xsd", "modelGroup00101m1_p.xml", "modelgroup00101m1-modelGroup00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void modelgroup00101m1_validationCheck() throws Exception {
        validationCheck("modelGroup00101m1.xsd", "modelGroup00101m1_p.xml");
    }

    /**
     * A model group is &lt;choice&gt; (valid schema)
     *
     * <p>A model group which is the {term} of a particle corresponding to the &lt;all&gt;, &lt;choice&gt; or
     * &lt;sequence&gt; among the [children].
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void modelgroup00101m2() throws Exception {
        checkSignature("modelGroup00101m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void modelgroup00101m2_document() throws Exception {
        validDocument("modelGroup00101m2.xsd", "modelGroup00101m2_p.xml", "modelgroup00101m2-modelGroup00101m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void modelgroup00101m2_validationCheck() throws Exception {
        validationCheck("modelGroup00101m2.xsd", "modelGroup00101m2_p.xml");
    }

    /**
     * A model group is &lt;sequence&gt; (valid schema)
     *
     * <p>A model group which is the {term} of a particle corresponding to the &lt;all&gt;, &lt;choice&gt; or
     * &lt;sequence&gt; among the [children].
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void modelgroup00101m3() throws Exception {
        checkSignature("modelGroup00101m3.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void modelgroup00101m3_document() throws Exception {
        validDocument("modelGroup00101m3.xsd", "modelGroup00101m3_p.xml", "modelgroup00101m3-modelGroup00101m3_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void modelgroup00101m3_validationCheck() throws Exception {
        validationCheck("modelGroup00101m3.xsd", "modelGroup00101m3_p.xml");
    }
}
