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

package ee.jakarta.tck.xml.bind.schema_bind.bind_property.name;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization of local attribute's name property. (valid schema with bindinfo)
 *
 * Declare a local attribute. Customize its name property with property
 *         declaration.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_property/name/AD_scope00101m1_Bind1.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class AD_scope00101m1_Bind1Test extends XjcTestSupport {

    public AD_scope00101m1_Bind1Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.name.ad_scope00101m1_bind1", "AD_scope00101m1_Bind1.bind.xsd", "AD_scope00101m1_Bind1.bind.xsd");
    }

    /**
     * <p>Legacy test case: AD_scope00101m1_Bind1
     */
    @Test
    public void AD_scope00101m1_Bind1() throws Exception {
        checkSignature("AD_scope00101m1_Bind1.sig");
    }

    /**
     * Attribute declared with local scope. (valid document)
     *
     * <p>Legacy test case: AD_scope00101m1_Bind1_p
     */
    @Test
    public void AD_scope00101m1_Bind1_p() throws Exception {
        validDocument("AD_scope00101m1_Bind1_p.xml", "ad_scope00101m1_bind1-AD_scope00101m1_Bind1_p.jbx");
    }

    /**
     * Validation check of AD_scope00101m1_Bind1_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_scope00101m1_Bind1_p() throws Exception {
        validationCheck("AD_scope00101m1_Bind1_p.xml");
    }
}
