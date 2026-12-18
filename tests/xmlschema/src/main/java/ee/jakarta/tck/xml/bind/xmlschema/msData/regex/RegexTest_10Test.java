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
public class RegexTest_10Test extends MultiSchemaTestSupport {

    public RegexTest_10Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_521
     */
    @Test
    @Tag("positive")
    public void RegexTest_521() {
        assertCompiles("RegexTest_521.xsd");
    }

    /**
     * TEST :branch : RegexTest_522
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_522() throws Exception {
        checkSignature("RegexTest_522.xsd");
    }

    /**
     * Legacy test case: RegexTest_522.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_522_document() throws Exception {
        validDocument("RegexTest_522.xsd", "RegexTest_522.xml", "regextest_522-RegexTest_522.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_522_validationCheck() throws Exception {
        validationCheck("RegexTest_522.xsd", "RegexTest_522.xml");
    }

    /**
     * TEST :branch : RegexTest_523
     */
    @Test
    @Tag("positive")
    public void RegexTest_523() {
        assertCompiles("RegexTest_523.xsd");
    }

    /**
     * TEST :branch : RegexTest_524
     */
    @Test
    @Tag("positive")
    public void RegexTest_524() {
        assertCompiles("RegexTest_524.xsd");
    }

    /**
     * Legacy test case: RegexTest_524.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_524_document() throws Exception {
        validDocument("RegexTest_524.xsd", "RegexTest_524.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_524_validationCheck() throws Exception {
        validationCheck("RegexTest_524.xsd", "RegexTest_524.xml");
    }

    /**
     * TEST :branch : RegexTest_525
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_525() throws Exception {
        checkSignature("RegexTest_525.xsd");
    }

    /**
     * Legacy test case: RegexTest_525.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_525_document() throws Exception {
        validDocument("RegexTest_525.xsd", "RegexTest_525.xml", "regextest_525-RegexTest_525.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_525_validationCheck() throws Exception {
        validationCheck("RegexTest_525.xsd", "RegexTest_525.xml");
    }

    /**
     * TEST :branch : RegexTest_528
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_528() throws Exception {
        checkSignature("RegexTest_528.xsd");
    }

    /**
     * TEST :branch : RegexTest_529
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_529() throws Exception {
        checkSignature("RegexTest_529.xsd");
    }

    /**
     * TEST :branch : RegexTest_53
     */
    @Test
    @Tag("positive")
    public void RegexTest_53() {
        assertCompiles("RegexTest_53.xsd");
    }

    /**
     * TEST :branch : RegexTest_530
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_530() throws Exception {
        checkSignature("RegexTest_530.xsd");
    }

    /**
     * Legacy test case: RegexTest_530.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_530_document() throws Exception {
        validDocument("RegexTest_530.xsd", "RegexTest_530.xml", "regextest_530-RegexTest_530.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_530_validationCheck() throws Exception {
        validationCheck("RegexTest_530.xsd", "RegexTest_530.xml");
    }

    /**
     * TEST :branch : RegexTest_531
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_531() throws Exception {
        checkSignature("RegexTest_531.xsd");
    }

    /**
     * TEST :branch : RegexTest_532
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_532() throws Exception {
        checkSignature("RegexTest_532.xsd");
    }

    /**
     * TEST :branch : RegexTest_533
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_533() throws Exception {
        checkSignature("RegexTest_533.xsd");
    }

    /**
     * TEST :branch : RegexTest_535
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_535() throws Exception {
        checkSignature("RegexTest_535.xsd");
    }

    /**
     * Legacy test case: RegexTest_535.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_535_document() throws Exception {
        validDocument("RegexTest_535.xsd", "RegexTest_535.xml", "regextest_535-RegexTest_535.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_535_validationCheck() throws Exception {
        validationCheck("RegexTest_535.xsd", "RegexTest_535.xml");
    }

    /**
     * TEST :branch : RegexTest_536
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_536() throws Exception {
        checkSignature("RegexTest_536.xsd");
    }

    /**
     * TEST :branch : RegexTest_537
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_537() throws Exception {
        checkSignature("RegexTest_537.xsd");
    }

    /**
     * TEST :branch : RegexTest_538
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_538() throws Exception {
        checkSignature("RegexTest_538.xsd");
    }

    /**
     * TEST :branch : RegexTest_539
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_539() throws Exception {
        checkSignature("RegexTest_539.xsd");
    }

    /**
     * TEST :branch : RegexTest_54
     */
    @Test
    @Tag("positive")
    public void RegexTest_54() {
        assertCompiles("RegexTest_54.xsd");
    }

    /**
     * TEST :branch : RegexTest_540
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_540() throws Exception {
        checkSignature("RegexTest_540.xsd");
    }

    /**
     * TEST :branch : RegexTest_541
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_541() throws Exception {
        checkSignature("RegexTest_541.xsd");
    }

    /**
     * TEST :branch : RegexTest_542
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_542() throws Exception {
        checkSignature("RegexTest_542.xsd");
    }

    /**
     * TEST :branch : RegexTest_543
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_543() throws Exception {
        checkSignature("RegexTest_543.xsd");
    }

    /**
     * TEST :branch : RegexTest_544
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_544() throws Exception {
        checkSignature("RegexTest_544.xsd");
    }

    /**
     * TEST :branch : RegexTest_545
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_545() throws Exception {
        checkSignature("RegexTest_545.xsd");
    }

    /**
     * TEST :branch : RegexTest_546
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_546() throws Exception {
        checkSignature("RegexTest_546.xsd");
    }

    /**
     * TEST :branch : RegexTest_547
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_547() throws Exception {
        checkSignature("RegexTest_547.xsd");
    }

    /**
     * TEST :branch : RegexTest_548
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_548() throws Exception {
        checkSignature("RegexTest_548.xsd");
    }

    /**
     * TEST :branch : RegexTest_549
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_549() throws Exception {
        checkSignature("RegexTest_549.xsd");
    }

    /**
     * TEST :branch : RegexTest_55
     */
    @Test
    @Tag("positive")
    public void RegexTest_55() {
        assertCompiles("RegexTest_55.xsd");
    }

    /**
     * TEST :branch : RegexTest_550
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_550() throws Exception {
        checkSignature("RegexTest_550.xsd");
    }

    /**
     * TEST :branch : RegexTest_551
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_551() throws Exception {
        checkSignature("RegexTest_551.xsd");
    }

    /**
     * TEST :branch : RegexTest_552
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_552() throws Exception {
        checkSignature("RegexTest_552.xsd");
    }

    /**
     * TEST :branch : RegexTest_553
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_553() throws Exception {
        checkSignature("RegexTest_553.xsd");
    }

    /**
     * TEST :branch : RegexTest_554
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_554() throws Exception {
        checkSignature("RegexTest_554.xsd");
    }

    /**
     * TEST :branch : RegexTest_555
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_555() throws Exception {
        checkSignature("RegexTest_555.xsd");
    }

    /**
     * TEST :branch : RegexTest_556
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_556() throws Exception {
        checkSignature("RegexTest_556.xsd");
    }

    /**
     * TEST :branch : RegexTest_557
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_557() throws Exception {
        checkSignature("RegexTest_557.xsd");
    }

    /**
     * TEST :branch : RegexTest_558
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_558() throws Exception {
        checkSignature("RegexTest_558.xsd");
    }

    /**
     * TEST :branch : RegexTest_559
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_559() throws Exception {
        checkSignature("RegexTest_559.xsd");
    }

    /**
     * TEST :branch : RegexTest_56
     */
    @Test
    @Tag("positive")
    public void RegexTest_56() {
        assertCompiles("RegexTest_56.xsd");
    }

    /**
     * TEST :branch : RegexTest_560
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_560() throws Exception {
        checkSignature("RegexTest_560.xsd");
    }

    /**
     * TEST :branch : RegexTest_561
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_561() throws Exception {
        checkSignature("RegexTest_561.xsd");
    }

    /**
     * TEST :branch : RegexTest_562
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_562() throws Exception {
        checkSignature("RegexTest_562.xsd");
    }

    /**
     * TEST :branch : RegexTest_563
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_563() throws Exception {
        checkSignature("RegexTest_563.xsd");
    }

    /**
     * TEST :branch : RegexTest_564
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_564() throws Exception {
        checkSignature("RegexTest_564.xsd");
    }

    /**
     * TEST :branch : RegexTest_565
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_565() throws Exception {
        checkSignature("RegexTest_565.xsd");
    }

    /**
     * TEST :branch : RegexTest_566
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_566() throws Exception {
        checkSignature("RegexTest_566.xsd");
    }

    /**
     * TEST :branch : RegexTest_567
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_567() throws Exception {
        checkSignature("RegexTest_567.xsd");
    }

    /**
     * TEST :branch : RegexTest_568
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_568() throws Exception {
        checkSignature("RegexTest_568.xsd");
    }

    /**
     * TEST :branch : RegexTest_569
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_569() throws Exception {
        checkSignature("RegexTest_569.xsd");
    }

    /**
     * TEST :branch : RegexTest_57
     */
    @Test
    @Tag("positive")
    public void RegexTest_57() {
        assertCompiles("RegexTest_57.xsd");
    }

    /**
     * Legacy test case: RegexTest_57.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_57_document() throws Exception {
        validDocument("RegexTest_57.xsd", "RegexTest_57.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_57_validationCheck() throws Exception {
        validationCheck("RegexTest_57.xsd", "RegexTest_57.xml");
    }

    /**
     * TEST :branch : RegexTest_570
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_570() throws Exception {
        checkSignature("RegexTest_570.xsd");
    }

    /**
     * TEST :branch : RegexTest_571
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_571() throws Exception {
        checkSignature("RegexTest_571.xsd");
    }

    /**
     * TEST :branch : RegexTest_572
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_572() throws Exception {
        checkSignature("RegexTest_572.xsd");
    }

    /**
     * TEST :branch : RegexTest_573
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_573() throws Exception {
        checkSignature("RegexTest_573.xsd");
    }

    /**
     * TEST :branch : RegexTest_574
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_574() throws Exception {
        checkSignature("RegexTest_574.xsd");
    }

    /**
     * TEST :branch : RegexTest_575
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_575() throws Exception {
        checkSignature("RegexTest_575.xsd");
    }

    /**
     * TEST :branch : RegexTest_576
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_576() throws Exception {
        checkSignature("RegexTest_576.xsd");
    }

    /**
     * TEST :branch : RegexTest_577
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_577() throws Exception {
        checkSignature("RegexTest_577.xsd");
    }

    /**
     * TEST :branch : RegexTest_578
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_578() throws Exception {
        checkSignature("RegexTest_578.xsd");
    }

    /**
     * TEST :branch : RegexTest_579
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_579() throws Exception {
        checkSignature("RegexTest_579.xsd");
    }

    /**
     * TEST :branch : RegexTest_58
     */
    @Test
    @Tag("positive")
    public void RegexTest_58() {
        assertCompiles("RegexTest_58.xsd");
    }

    /**
     * Legacy test case: RegexTest_58.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_58_document() throws Exception {
        validDocument("RegexTest_58.xsd", "RegexTest_58.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_58_validationCheck() throws Exception {
        validationCheck("RegexTest_58.xsd", "RegexTest_58.xml");
    }

    /**
     * TEST :branch : RegexTest_580
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_580() throws Exception {
        checkSignature("RegexTest_580.xsd");
    }

    /**
     * TEST :branch : RegexTest_581
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_581() throws Exception {
        checkSignature("RegexTest_581.xsd");
    }

    /**
     * TEST :branch : RegexTest_582
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_582() throws Exception {
        checkSignature("RegexTest_582.xsd");
    }

    /**
     * TEST :branch : RegexTest_583
     */
    @Test
    @Tag("negative")
    public void RegexTest_583() {
        assertCompilationFails("RegexTest_583.xsd");
    }

    /**
     * TEST :branch : RegexTest_584
     */
    @Test
    @Tag("negative")
    public void RegexTest_584() {
        assertCompilationFails("RegexTest_584.xsd");
    }

    /**
     * TEST :branch : RegexTest_585
     */
    @Test
    @Tag("negative")
    public void RegexTest_585() {
        assertCompilationFails("RegexTest_585.xsd");
    }

    /**
     * TEST :branch : RegexTest_586
     */
    @Test
    @Tag("positive")
    public void RegexTest_586() {
        assertCompiles("RegexTest_586.xsd");
    }

    /**
     * TEST :branch : RegexTest_587
     */
    @Test
    @Tag("positive")
    public void RegexTest_587() {
        assertCompiles("RegexTest_587.xsd");
    }

    /**
     * TEST :branch : RegexTest_588
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_588() throws Exception {
        checkSignature("RegexTest_588.xsd");
    }

    /**
     * TEST :branch : RegexTest_589
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_589() throws Exception {
        checkSignature("RegexTest_589.xsd");
    }

    /**
     * TEST :branch : RegexTest_590
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_590() throws Exception {
        checkSignature("RegexTest_590.xsd");
    }

    /**
     * TEST :branch : RegexTest_591
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_591() throws Exception {
        checkSignature("RegexTest_591.xsd");
    }

    /**
     * TEST :branch : RegexTest_592
     */
    @Test
    @Tag("positive")
    public void RegexTest_592() {
        assertCompiles("RegexTest_592.xsd");
    }

    /**
     * TEST :branch : RegexTest_593
     */
    @Test
    @Tag("positive")
    public void RegexTest_593() {
        assertCompiles("RegexTest_593.xsd");
    }

    /**
     * TEST :branch : RegexTest_594
     */
    @Test
    @Tag("positive")
    public void RegexTest_594() {
        assertCompiles("RegexTest_594.xsd");
    }

    /**
     * TEST :branch : RegexTest_595
     */
    @Test
    @Tag("positive")
    public void RegexTest_595() {
        assertCompiles("RegexTest_595.xsd");
    }

    /**
     * TEST :branch : RegexTest_596
     */
    @Test
    @Tag("positive")
    public void RegexTest_596() {
        assertCompiles("RegexTest_596.xsd");
    }

    /**
     * TEST :branch : RegexTest_597
     */
    @Test
    @Tag("positive")
    public void RegexTest_597() {
        assertCompiles("RegexTest_597.xsd");
    }

    /**
     * TEST :branch : RegexTest_598
     */
    @Test
    @Tag("positive")
    public void RegexTest_598() {
        assertCompiles("RegexTest_598.xsd");
    }

    /**
     * TEST :branch : RegexTest_599
     */
    @Test
    @Tag("positive")
    public void RegexTest_599() {
        assertCompiles("RegexTest_599.xsd");
    }

    /**
     * TEST :branch : RegexTest_6
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_6() throws Exception {
        checkSignature("RegexTest_6.xsd");
    }

    /**
     * Legacy test case: RegexTest_6.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_6_document() throws Exception {
        validDocument("RegexTest_6.xsd", "RegexTest_6.xml", "regextest_6-RegexTest_6.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_6_validationCheck() throws Exception {
        validationCheck("RegexTest_6.xsd", "RegexTest_6.xml");
    }

    /**
     * TEST :branch : RegexTest_600
     */
    @Test
    @Tag("positive")
    public void RegexTest_600() {
        assertCompiles("RegexTest_600.xsd");
    }
}
