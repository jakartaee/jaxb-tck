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
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Attribute names contain digits followed by a non-digit characters. (content tree test)
 *
 * Declare an element with three attributes of type int. Name them as follows:
 *         "aa111a2Aa", "aa22B3c", "aa3-4_".
 *         The document AD_name00113_p.xml sets the attributes to 0, 1 and 2 respectively.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00113/AD_name00113_CTTests.test.xml}.
 */
@Tag("positive")
public class AD_name00113_CTTest extends GeneratedCodeTestSupport {

    public AD_name00113_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00113.ad_name00113", "AD_name00113.xsd", "AD_name00113.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals AD_name00113_p.xml and expects the returned object
     * to contain attributes to be set to 0, 1 and 2 respectively.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        Root root = (Root)unmarshal("AD_name00113_p.xml");
        String failure = "";

        if (root.getAa111A2Aa() != 0) {
            failure += "; root.getAa111A2Aa() returns " + root.getAa111A2Aa();
        }
        if (root.getAa22B3C() != 1) {
            failure += "; root.getAa22B3C() returns " + root.getAa22B3C();
        }
        if (root.getAa34() != 2) {
            failure += "; root.getAa34() returns " + root.getAa34();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * General check of the set method.
     *
     * The test unmarshals AD_name00113_p.xml, sets its attributes to
     * values 11, 22, 33 and expects the returned object
     * to contain attributes to be set to 11, 22 and 33 respectively.
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        Root root = (Root)unmarshal("AD_name00113_p.xml");
        String failure = "";

        root.setAa111A2Aa(11);
        root.setAa22B3C(22);
        root.setAa34(33);

        if (root.getAa111A2Aa() != 11) {
            failure += "; root.getAa111A2Aa() returns " + root.getAa111A2Aa();
        }
        if (root.getAa22B3C() != 22) {
            failure += "; root.getAa22B3C() returns " + root.getAa22B3C();
        }
        if (root.getAa34() != 33) {
            failure += "; root.getAa34() returns " + root.getAa34();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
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
