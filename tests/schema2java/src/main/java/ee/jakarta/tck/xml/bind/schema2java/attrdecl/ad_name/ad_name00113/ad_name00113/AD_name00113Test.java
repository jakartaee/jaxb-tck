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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00113.ad_name00113;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Attribute names contain digits followed by a non-digit characters. (valid schema)
 *
 * Declare an element with three attributes of type int. Name them as follows:
 *         "aa111a2Aa", "aa22B3c", "aa3-4_".
 *         The document AD_name00113_p.xml sets the attributes to 0, 1 and 2 respectively.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00113/AD_name00113.test.xml}.
 */
@Tag("positive")
public class AD_name00113Test extends XjcTestSupport {

    public AD_name00113Test() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00113.ad_name00113", "AD_name00113.xsd", "AD_name00113.xsd");
    }

    /**
     * <p>Legacy test case: AD_name00113
     */
    @Test
    public void AD_name00113() throws Exception {
        checkSignature("AD_name00113.sig");
    }

    /**
     * General check of using attributes with digits followed by a non-digit characters. (valid document)
     *
     * <p>Legacy test case: AD_name00113_p
     */
    @Test
    public void AD_name00113_p() throws Exception {
        validDocument("AD_name00113_p.xml", "ad_name00113-AD_name00113_p.jbx");
    }

    /**
     * Validation check of AD_name00113_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_name00113_p() throws Exception {
        validationCheck("AD_name00113_p.xml");
    }
}
