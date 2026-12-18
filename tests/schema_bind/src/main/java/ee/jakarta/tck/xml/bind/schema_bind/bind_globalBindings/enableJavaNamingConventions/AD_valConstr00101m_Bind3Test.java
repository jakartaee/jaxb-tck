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

package ee.jakarta.tck.xml.bind.schema_bind.bind_globalBindings.enableJavaNamingConventions;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Global customization of enableJavaNamingConventions. (valid schema with bindinfo)
 *
 * Declare an element with two attributes as a content of another
 *         element. Set globalBindings attribute 'enableJavaNamingConventions' to false.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_globalBindings/enableJavaNamingConventions/AD_valConstr00101m_Bind3.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class AD_valConstr00101m_Bind3Test extends XjcTestSupport {

    public AD_valConstr00101m_Bind3Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.enablejavanamingconventions.ad_valconstr00101m_bind3", "AD_valConstr00101m_Bind3.bind.xsd", "AD_valConstr00101m_Bind3.bind.xsd");
    }

    /**
     * <p>Legacy test case: AD_valConstr00101m_Bind3
     */
    @Test
    public void AD_valConstr00101m_Bind3() throws Exception {
        checkSignature("AD_valConstr00101m_Bind3.sig");
    }

    /**
     * General check of binding schema components to java representation. (valid document)
     *
     * <p>Legacy test case: AD_valConstr00101m1_Bind3_p
     */
    @Test
    public void AD_valConstr00101m1_Bind3_p() throws Exception {
        validDocument("AD_valConstr00101m1_p.xml", "ad_valconstr00101m_bind3-AD_valConstr00101m1_p.jbx");
    }

    /**
     * Validation check of AD_valConstr00101m1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_valConstr00101m1_Bind3_p() throws Exception {
        validationCheck("AD_valConstr00101m1_p.xml");
    }

    /**
     * General check of binding schema components to java representation. (invalid document)
     *
     * <p>Legacy test case: AD_valConstr00101m1_Bind3_n
     */
    @Test
    public void AD_valConstr00101m1_Bind3_n() throws Exception {
        invalidDocument("AD_valConstr00101m1_n.xml");
    }
}
