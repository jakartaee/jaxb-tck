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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00118.ad_name00118;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Attribute names contain an uncased letter followed by upper or lower case letter. (content tree test)
 *
 * Declare an element with two attributes of type int. Name them using
 *         Unicode letter #x01BB which is neither upper nor lower.
 *
 *         The document AD_name00118_p.xml sets all the attributes.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00118/AD_name00118_CTTests.test.xml}.
 */
@Tag("positive")
public class AD_name00118_CTTest extends GeneratedCodeTestSupport {

    public AD_name00118_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00118.ad_name00118", "AD_name00118.xsd", "AD_name00118.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals AD_name00118_p.xml and expects the returned object
     * to contain attributes to be set to values specified in the document.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        Root root = (Root)unmarshal("AD_name00118_p.xml");
        String failure = "";

        if (root.getA\u01bbA() != 0) {
            failure += "; root.getA\u01bbA() returns " + root.getA\u01bbA();
        }
        if (root.getB\u01bbB() != 1) {
            failure += "; root.getB\u01bbB() returns " + root.getB\u01bbB();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * General check of the set method.
     *
     * The test unmarshals AD_name00118_p.xml, sets its attributes to
     * some values and expects the returned object
     * to contain attributes to be set to those values.
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        Root root = (Root)unmarshal("AD_name00118_p.xml");
        String failure = "";

        root.setA\u01bbA(10);
        root.setB\u01bbB(20);

        if (root.getA\u01bbA() != 10) {
            failure += "; root.getA\u01bbA() returns " + root.getA\u01bbA();
        }
        if (root.getB\u01bbB() != 20) {
            failure += "; root.getB\u01bbB() returns " + root.getB\u01bbB();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * Validation check of AD_name00118_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_name00118_p() throws Exception {
        validationCheck("AD_name00118_p.xml");
    }
}
