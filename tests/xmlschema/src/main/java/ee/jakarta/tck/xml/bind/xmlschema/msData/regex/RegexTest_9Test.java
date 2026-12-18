/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

package ee.jakarta.tck.xml.bind.xmlschema.msData.regex;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/regex/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-2-20041028/datatypes.html#regexs">regexs</a>
 */
public class RegexTest_9Test extends MultiSchemaTestSupport {

    public RegexTest_9Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_430
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_430() throws Exception {
        checkSignature("RegexTest_430.xsd");
    }

    /**
     * TEST :branch : RegexTest_433
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_433() throws Exception {
        checkSignature("RegexTest_433.xsd");
    }

    /**
     * TEST :branch : RegexTest_434
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_434() throws Exception {
        checkSignature("RegexTest_434.xsd");
    }

    /**
     * TEST :branch : RegexTest_438
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_438() throws Exception {
        checkSignature("RegexTest_438.xsd");
    }

    /**
     * TEST :branch : RegexTest_439
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_439() throws Exception {
        checkSignature("RegexTest_439.xsd");
    }

    /**
     * TEST :branch : RegexTest_44
     */
    @Test
    @Tag("positive")
    public void RegexTest_44() {
        assertCompiles("RegexTest_44.xsd");
    }

    /**
     * TEST :branch : RegexTest_440
     */
    @Test
    @Tag("positive")
    public void RegexTest_440() {
        assertCompiles("RegexTest_440.xsd");
    }

    /**
     * TEST :branch : RegexTest_441
     */
    @Test
    @Tag("positive")
    public void RegexTest_441() {
        assertCompiles("RegexTest_441.xsd");
    }

    /**
     * TEST :branch : RegexTest_442
     */
    @Test
    @Tag("positive")
    public void RegexTest_442() {
        assertCompiles("RegexTest_442.xsd");
    }

    /**
     * TEST :branch : RegexTest_443
     */
    @Test
    @Tag("positive")
    public void RegexTest_443() {
        assertCompiles("RegexTest_443.xsd");
    }

    /**
     * TEST :branch : RegexTest_448
     */
    @Test
    @Tag("positive")
    public void RegexTest_448() {
        assertCompiles("RegexTest_448.xsd");
    }

    /**
     * TEST :branch : RegexTest_449
     */
    @Test
    @Tag("positive")
    public void RegexTest_449() {
        assertCompiles("RegexTest_449.xsd");
    }

    /**
     * TEST :branch : RegexTest_45
     */
    @Test
    @Tag("positive")
    public void RegexTest_45() {
        assertCompiles("RegexTest_45.xsd");
    }

    /**
     * TEST :branch : RegexTest_450
     */
    @Test
    @Tag("positive")
    public void RegexTest_450() {
        assertCompiles("RegexTest_450.xsd");
    }

    /**
     * TEST :branch : RegexTest_451
     */
    @Test
    @Tag("positive")
    public void RegexTest_451() {
        assertCompiles("RegexTest_451.xsd");
    }

    /**
     * TEST :branch : RegexTest_458
     */
    @Test
    @Tag("positive")
    public void RegexTest_458() {
        assertCompiles("RegexTest_458.xsd");
    }

    /**
     * TEST :branch : RegexTest_459
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_459() throws Exception {
        checkSignature("RegexTest_459.xsd");
    }

    /**
     * TEST :branch : RegexTest_46
     */
    @Test
    @Tag("positive")
    public void RegexTest_46() {
        assertCompiles("RegexTest_46.xsd");
    }

    /**
     * TEST :branch : RegexTest_460
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_460() throws Exception {
        checkSignature("RegexTest_460.xsd");
    }

    /**
     * TEST :branch : RegexTest_461
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_461() throws Exception {
        checkSignature("RegexTest_461.xsd");
    }

    /**
     * TEST :branch : RegexTest_462
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_462() throws Exception {
        checkSignature("RegexTest_462.xsd");
    }

    /**
     * TEST :branch : RegexTest_464
     */
    @Test
    @Tag("positive")
    public void RegexTest_464() {
        assertCompiles("RegexTest_464.xsd");
    }

    /**
     * Legacy test case: RegexTest_464.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_464_document() throws Exception {
        validDocument("RegexTest_464.xsd", "RegexTest_464.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_464_validationCheck() throws Exception {
        validationCheck("RegexTest_464.xsd", "RegexTest_464.xml");
    }

    /**
     * TEST :branch : RegexTest_465
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_465() throws Exception {
        checkSignature("RegexTest_465.xsd");
    }

    /**
     * TEST :branch : RegexTest_466
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_466() throws Exception {
        checkSignature("RegexTest_466.xsd");
    }

    /**
     * TEST :branch : RegexTest_467
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_467() throws Exception {
        checkSignature("RegexTest_467.xsd");
    }

    /**
     * TEST :branch : RegexTest_468
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_468() throws Exception {
        checkSignature("RegexTest_468.xsd");
    }

    /**
     * TEST :branch : RegexTest_469
     */
    @Test
    @Tag("positive")
    public void RegexTest_469() {
        assertCompiles("RegexTest_469.xsd");
    }

    /**
     * TEST :branch : RegexTest_47
     */
    @Test
    @Tag("positive")
    public void RegexTest_47() {
        assertCompiles("RegexTest_47.xsd");
    }

    /**
     * TEST :branch : RegexTest_470
     */
    @Test
    @Tag("positive")
    public void RegexTest_470() {
        assertCompiles("RegexTest_470.xsd");
    }

    /**
     * TEST :branch : RegexTest_471
     */
    @Test
    @Tag("positive")
    public void RegexTest_471() {
        assertCompiles("RegexTest_471.xsd");
    }

    /**
     * TEST :branch : RegexTest_472
     */
    @Test
    @Tag("positive")
    public void RegexTest_472() {
        assertCompiles("RegexTest_472.xsd");
    }

    /**
     * TEST :branch : RegexTest_473
     */
    @Test
    @Tag("positive")
    public void RegexTest_473() {
        assertCompiles("RegexTest_473.xsd");
    }

    /**
     * TEST :branch : RegexTest_474
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_474() throws Exception {
        checkSignature("RegexTest_474.xsd");
    }

    /**
     * TEST :branch : RegexTest_475
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_475() throws Exception {
        checkSignature("RegexTest_475.xsd");
    }

    /**
     * TEST :branch : RegexTest_476
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_476() throws Exception {
        checkSignature("RegexTest_476.xsd");
    }

    /**
     * TEST :branch : RegexTest_477
     */
    @Test
    @Tag("positive")
    public void RegexTest_477() {
        assertCompiles("RegexTest_477.xsd");
    }

    /**
     * TEST :branch : RegexTest_478
     */
    @Test
    @Tag("positive")
    public void RegexTest_478() {
        assertCompiles("RegexTest_478.xsd");
    }

    /**
     * Legacy test case: RegexTest_478.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_478_document() throws Exception {
        validDocument("RegexTest_478.xsd", "RegexTest_478.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_478_validationCheck() throws Exception {
        validationCheck("RegexTest_478.xsd", "RegexTest_478.xml");
    }

    /**
     * TEST :branch : RegexTest_479
     */
    @Test
    @Tag("positive")
    public void RegexTest_479() {
        assertCompiles("RegexTest_479.xsd");
    }

    /**
     * TEST :branch : RegexTest_48
     */
    @Test
    @Tag("positive")
    public void RegexTest_48() {
        assertCompiles("RegexTest_48.xsd");
    }

    /**
     * TEST :branch : RegexTest_480
     */
    @Test
    @Tag("positive")
    public void RegexTest_480() {
        assertCompiles("RegexTest_480.xsd");
    }

    /**
     * TEST :branch : RegexTest_481
     */
    @Test
    @Tag("positive")
    public void RegexTest_481() {
        assertCompiles("RegexTest_481.xsd");
    }

    /**
     * TEST :branch : RegexTest_482
     */
    @Test
    @Tag("positive")
    public void RegexTest_482() {
        assertCompiles("RegexTest_482.xsd");
    }

    /**
     * Legacy test case: RegexTest_482.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_482_document() throws Exception {
        validDocument("RegexTest_482.xsd", "RegexTest_482.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_482_validationCheck() throws Exception {
        validationCheck("RegexTest_482.xsd", "RegexTest_482.xml");
    }

    /**
     * TEST :branch : RegexTest_483
     */
    @Test
    @Tag("positive")
    public void RegexTest_483() {
        assertCompiles("RegexTest_483.xsd");
    }

    /**
     * Legacy test case: RegexTest_483.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_483_document() throws Exception {
        validDocument("RegexTest_483.xsd", "RegexTest_483.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_483_validationCheck() throws Exception {
        validationCheck("RegexTest_483.xsd", "RegexTest_483.xml");
    }

    /**
     * TEST :branch : RegexTest_484
     */
    @Test
    @Tag("positive")
    public void RegexTest_484() {
        assertCompiles("RegexTest_484.xsd");
    }

    /**
     * TEST :branch : RegexTest_487
     */
    @Test
    @Tag("positive")
    public void RegexTest_487() {
        assertCompiles("RegexTest_487.xsd");
    }

    /**
     * TEST :branch : RegexTest_488
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_488() throws Exception {
        checkSignature("RegexTest_488.xsd");
    }

    /**
     * TEST :branch : RegexTest_489
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_489() throws Exception {
        checkSignature("RegexTest_489.xsd");
    }

    /**
     * TEST :branch : RegexTest_49
     */
    @Test
    @Tag("positive")
    public void RegexTest_49() {
        assertCompiles("RegexTest_49.xsd");
    }

    /**
     * TEST :branch : RegexTest_491
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_491() throws Exception {
        checkSignature("RegexTest_491.xsd");
    }

    /**
     * TEST :branch : RegexTest_492
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_492() throws Exception {
        checkSignature("RegexTest_492.xsd");
    }

    /**
     * TEST :branch : RegexTest_493
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_493() throws Exception {
        checkSignature("RegexTest_493.xsd");
    }

    /**
     * TEST :branch : RegexTest_494
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_494() throws Exception {
        checkSignature("RegexTest_494.xsd");
    }

    /**
     * TEST :branch : RegexTest_495
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_495() throws Exception {
        checkSignature("RegexTest_495.xsd");
    }

    /**
     * Legacy test case: RegexTest_495.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_495_document() throws Exception {
        validDocument("RegexTest_495.xsd", "RegexTest_495.xml", "regextest_495-RegexTest_495.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_495_validationCheck() throws Exception {
        validationCheck("RegexTest_495.xsd", "RegexTest_495.xml");
    }

    /**
     * TEST :branch : RegexTest_496
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_496() throws Exception {
        checkSignature("RegexTest_496.xsd");
    }

    /**
     * TEST :branch : RegexTest_497
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_497() throws Exception {
        checkSignature("RegexTest_497.xsd");
    }

    /**
     * TEST :branch : RegexTest_498
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_498() throws Exception {
        checkSignature("RegexTest_498.xsd");
    }

    /**
     * TEST :branch : RegexTest_499
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_499() throws Exception {
        checkSignature("RegexTest_499.xsd");
    }

    /**
     * TEST :branch : RegexTest_5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_5() throws Exception {
        checkSignature("RegexTest_5.xsd");
    }

    /**
     * Legacy test case: RegexTest_5.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_5_document() throws Exception {
        validDocument("RegexTest_5.xsd", "RegexTest_5.xml", "regextest_5-RegexTest_5.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_5_validationCheck() throws Exception {
        validationCheck("RegexTest_5.xsd", "RegexTest_5.xml");
    }

    /**
     * TEST :branch : RegexTest_50
     */
    @Test
    @Tag("positive")
    public void RegexTest_50() {
        assertCompiles("RegexTest_50.xsd");
    }

    /**
     * TEST :branch : RegexTest_500
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_500() throws Exception {
        checkSignature("RegexTest_500.xsd");
    }

    /**
     * TEST :branch : RegexTest_501
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_501() throws Exception {
        checkSignature("RegexTest_501.xsd");
    }

    /**
     * TEST :branch : RegexTest_502
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_502() throws Exception {
        checkSignature("RegexTest_502.xsd");
    }

    /**
     * TEST :branch : RegexTest_503
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_503() throws Exception {
        checkSignature("RegexTest_503.xsd");
    }

    /**
     * TEST :branch : RegexTest_504
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_504() throws Exception {
        checkSignature("RegexTest_504.xsd");
    }

    /**
     * TEST :branch : RegexTest_506
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_506() throws Exception {
        checkSignature("RegexTest_506.xsd");
    }

    /**
     * TEST :branch : RegexTest_508
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_508() throws Exception {
        checkSignature("RegexTest_508.xsd");
    }

    /**
     * TEST :branch : RegexTest_51
     */
    @Test
    @Tag("positive")
    public void RegexTest_51() {
        assertCompiles("RegexTest_51.xsd");
    }

    /**
     * TEST :branch : RegexTest_513
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_513() throws Exception {
        checkSignature("RegexTest_513.xsd");
    }

    /**
     * Legacy test case: RegexTest_513.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_513_document() throws Exception {
        validDocument("RegexTest_513.xsd", "RegexTest_513.xml", "regextest_513-RegexTest_513.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_513_validationCheck() throws Exception {
        validationCheck("RegexTest_513.xsd", "RegexTest_513.xml");
    }

    /**
     * TEST :branch : RegexTest_514
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_514() throws Exception {
        checkSignature("RegexTest_514.xsd");
    }

    /**
     * TEST :branch : RegexTest_515
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_515() throws Exception {
        checkSignature("RegexTest_515.xsd");
    }

    /**
     * Legacy test case: RegexTest_515.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_515_document() throws Exception {
        validDocument("RegexTest_515.xsd", "RegexTest_515.xml", "regextest_515-RegexTest_515.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_515_validationCheck() throws Exception {
        validationCheck("RegexTest_515.xsd", "RegexTest_515.xml");
    }

    /**
     * TEST :branch : RegexTest_516
     */
    @Test
    @Tag("positive")
    public void RegexTest_516() {
        assertCompiles("RegexTest_516.xsd");
    }

    /**
     * Legacy test case: RegexTest_516.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_516_document() throws Exception {
        validDocument("RegexTest_516.xsd", "RegexTest_516.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_516_validationCheck() throws Exception {
        validationCheck("RegexTest_516.xsd", "RegexTest_516.xml");
    }

    /**
     * TEST :branch : RegexTest_517
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_517() throws Exception {
        checkSignature("RegexTest_517.xsd");
    }

    /**
     * Legacy test case: RegexTest_517.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_517_document() throws Exception {
        validDocument("RegexTest_517.xsd", "RegexTest_517.xml", "regextest_517-RegexTest_517.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_517_validationCheck() throws Exception {
        validationCheck("RegexTest_517.xsd", "RegexTest_517.xml");
    }

    /**
     * TEST :branch : RegexTest_518
     */
    @Test
    @Tag("positive")
    public void RegexTest_518() {
        assertCompiles("RegexTest_518.xsd");
    }

    /**
     * Legacy test case: RegexTest_518.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_518_document() throws Exception {
        validDocument("RegexTest_518.xsd", "RegexTest_518.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_518_validationCheck() throws Exception {
        validationCheck("RegexTest_518.xsd", "RegexTest_518.xml");
    }

    /**
     * TEST :branch : RegexTest_519
     */
    @Test
    @Tag("positive")
    public void RegexTest_519() {
        assertCompiles("RegexTest_519.xsd");
    }

    /**
     * Legacy test case: RegexTest_519.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_519_document() throws Exception {
        validDocument("RegexTest_519.xsd", "RegexTest_519.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_519_validationCheck() throws Exception {
        validationCheck("RegexTest_519.xsd", "RegexTest_519.xml");
    }

    /**
     * TEST :branch : RegexTest_52
     */
    @Test
    @Tag("positive")
    public void RegexTest_52() {
        assertCompiles("RegexTest_52.xsd");
    }

    /**
     * TEST :branch : RegexTest_520
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_520() throws Exception {
        checkSignature("RegexTest_520.xsd");
    }
}
