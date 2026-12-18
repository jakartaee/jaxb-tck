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

package ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00111.ad_name00111;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * Attribute names contain several punctuation characters. (content tree test)
 *
 * Declare an element with several attributes. Name the attributes
 *         using 7 punctuation characters:
 *         hyphen ('-', &#92;u002D, HYPHEN-MINUS), period ('.', &#92;u002E, FULL STOP),
 *         underscore ('_', &#92;u005F, LOW LINE),
 *         dot ('.', &#92;u00B7, MIDDLE DOT), &#92;u0387, GREEK ANO TELEIA,
 *         &#92;u06DD, ARABIC END OF AYAH and &#92;u06DE, ARABIC START OF RUB EL HIZB.
 *         The document AD_name00111_p.xml sets the attributes to 0, 1, 2, ..., 6 respectively.
 *
 * <p>Migrated from {@code tests/schema2java/structures/AttrDecl/AD_name/AD_name00111/AD_name00111_CTTests.test.xml}.
 */
@Tag("positive")
public class AD_name00111_CTTest extends GeneratedCodeTestSupport {

    public AD_name00111_CTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.attrdecl.ad_name.ad_name00111.ad_name00111", "AD_name00111.xsd", "AD_name00111.xsd");
    }

    /**
     * General check of the get method.
     *
     * The test unmarshals AD_name00111_p.xml and expects the returned object
     * to contain attributes to be set to 0, 1, 2, ..., 6 respectively.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        Root root = (Root)unmarshal("AD_name00111_p.xml");
        String failure = "";

        if (root.getAA() != 0) {
            failure += "; root.getAA() returns " + root.getAA();
        }
        if (root.getBB() != 1) {
            failure += "; root.getBB() returns " + root.getBB();
        }
        if (root.getCC() != 2) {
            failure += "; root.getCC() returns " + root.getCC();
        }
        if (root.getDD() != 3) {
            failure += "; root.getDD() returns " + root.getDD();
        }
        if (root.getEE() != 4) {
            failure += "; root.getEE() returns " + root.getEE();
        }
        if (root.getFF() != 5) {
            failure += "; root.getFF() returns " + root.getFF();
        }
        if (root.getGG() != 6) {
            failure += "; root.getGG() returns " + root.getGG();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * General check of the set method.
     *
     * The test unmarshals AD_name00111_p.xml, set its attributes to
     * values 11, 22, ..., 77 and expects the returned object
     * to contain attributes to be set to 11, 22, ..., 77 respectively.
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        Root root = (Root)unmarshal("AD_name00111_p.xml");
        String failure = "";

        root.setAA(11);
        root.setBB(22);
        root.setCC(33);
        root.setDD(44);
        root.setEE(55);
        root.setFF(66);
        root.setGG(77);

        if (root.getAA() != 11) {
            failure += "; root.getAA() returns " + root.getAA();
        }
        if (root.getBB() != 22) {
            failure += "; root.getBB() returns " + root.getBB();
        }
        if (root.getCC() != 33) {
            failure += "; root.getCC() returns " + root.getCC();
        }
        if (root.getDD() != 44) {
            failure += "; root.getDD() returns " + root.getDD();
        }
        if (root.getEE() != 55) {
            failure += "; root.getEE() returns " + root.getEE();
        }
        if (root.getFF() != 66) {
            failure += "; root.getFF() returns " + root.getFF();
        }
        if (root.getGG() != 77) {
            failure += "; root.getGG() returns " + root.getGG();
        }

        if (failure.length() == 0) {
            return;
        }

        throw new AssertionFailedError(failure.substring(2));
    }

    /**
     * Validation check of AD_name00111_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_AD_name00111_p() throws Exception {
        validationCheck("AD_name00111_p.xml");
    }
}
