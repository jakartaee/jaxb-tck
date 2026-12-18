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

package ee.jakarta.tck.xml.bind.schema_bind.bind_property.fixedAttributeAsConstantProperty;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization of binding fixed attributes. (valid schema with bindinfo)
 *
 * Declare two attributes 'number' and 'price' with fixed property.
 *         Set property attribute 'fixedAttributeAsConstantProperty' of 'price' to true.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_property/fixedAttributeAsConstantProperty/AD_valConstr00101m_Bind4.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class AD_valConstr00101m_Bind4Test extends XjcTestSupport {

    public AD_valConstr00101m_Bind4Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.fixedattributeasconstantproperty.ad_valconstr00101m_bind4", "AD_valConstr00101m_Bind4.bind.xsd", "AD_valConstr00101m_Bind4.bind.xsd");
    }

    /**
     * <p>Legacy test case: AD_valConstr00101m_Bind4
     */
    @Test
    public void AD_valConstr00101m_Bind4() throws Exception {
        checkSignature("AD_valConstr00101m_Bind4.sig");
    }

    /**
     * General check of binding attribute to fixed property. (valid document)
     *
     * <p>Legacy test case: AD_valConstr00101m_Bind4_p
     */
    @Test
    public void AD_valConstr00101m_Bind4_p() throws Exception {
        validDocument("AD_valConstr00101m_Bind4_p.xml", "ad_valconstr00101m_bind4-AD_valConstr00101m_Bind4_p.jbx");
    }

    /**
     * Validation check of AD_valConstr00101m_Bind4_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_valConstr00101m_Bind4_p() throws Exception {
        validationCheck("AD_valConstr00101m_Bind4_p.xml");
    }

    /**
     * General check of binding attribute to fixed property. (invalid document)
     *
     * <p>Legacy test case: AD_valConstr00101m_Bind4_n
     */
    @Test
    public void AD_valConstr00101m_Bind4_n() throws Exception {
        invalidDocument("AD_valConstr00101m_Bind4_n.xml");
    }
}
