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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.fixedAttributeAsConstantProperty;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Global customization of binding fixed attributes. (valid schema with bindinfo)
 *
 * Declare two attributes with fixed property.
 *         Set globalBindings attribute 'fixedAttributeAsConstantProperty' to true.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/fixedAttributeAsConstantProperty/AD_valConstr00101m_Bind.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class AD_valConstr00101m_BindTest extends XjcTestSupport {

    public AD_valConstr00101m_BindTest() {
        super("ee.jakarta.tck.xml.bind.schema_bind.fixedattributeasconstantproperty.ad_valconstr00101m_bind", "AD_valConstr00101m_Bind.bind.xsd", "AD_valConstr00101m_Bind.bind.xsd");
    }

    /**
     * <p>Legacy test case: AD_valConstr00101m_Bind
     */
    @Test
    public void AD_valConstr00101m_Bind() throws Exception {
        checkSignature("AD_valConstr00101m_Bind.sig");
    }

    /**
     * General check of binding attribute to fixed property. (valid document)
     *
     * <p>Legacy test case: AD_valConstr00101m1_Bind_p
     */
    @Test
    public void AD_valConstr00101m1_Bind_p() throws Exception {
        validDocument("AD_valConstr00101m1_p.xml", "ad_valconstr00101m_bind-AD_valConstr00101m1_p.jbx");
    }

    /**
     * Validation check of AD_valConstr00101m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_valConstr00101m1_Bind_p() throws Exception {
        validationCheck("AD_valConstr00101m1_p.xml");
    }

    /**
     * General check of binding attribute to fixed property. (invalid document)
     *
     * <p>Legacy test case: AD_valConstr00101m1_Bind_n
     */
    @Test
    public void AD_valConstr00101m1_Bind_n() throws Exception {
        invalidDocument("AD_valConstr00101m1_n.xml");
    }
}
