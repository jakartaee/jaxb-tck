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

package ee.jakarta.tck.xml.bind.schema2java.elemdecl.name.name008.name00803.name00803;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Element names contain digits followed by a non-digit characters. (content tree test)
 *
 * Declare an element with a sequence of three integer elements. Name them
 *         as follows: "aa111a2Aa", "aa22B3c", "aa3-4_".
 *         The document name00803_p.xml sets the elements to 0, 1 and 2 respectively.
 *
 * <p>Migrated from {@code tests/schema2java/structures/ElemDecl/name/name008/name00803/name00803_CTTests.test.xml}.
 */
@Tag("positive")
public class name00803_CTTest extends GeneratedCodeTestSupport {

    public name00803_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.elemdecl.name.name008.name00803.name00803", "name00803.xsd", "name00803.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals name00803_p.xml and expects the returned object
     * to contain elements to be set to 0, 1 and 2 respectively.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        Root root = (Root)unmarshal("name00803_p.xml");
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
     * The test unmarshals name00803_p.xml, sets its elements to
     * values 11, 22, 33 and expects the returned object
     * to contain elements to be set to 11, 22 and 33 respectively.
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        Root root = (Root)unmarshal("name00803_p.xml");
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
     * Validation check of name00803_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_name00803_p() throws Exception {
        validationCheck("name00803_p.xml");
    }
}
