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
public class RegexTest_6Test extends MultiSchemaTestSupport {

    public RegexTest_6Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.regex");
    }

    /**
     * TEST :branch : RegexTest_1498
     */
    @Test
    @Tag("positive")
    public void RegexTest_1498() {
        assertCompiles("RegexTest_1498.xsd");
    }

    /**
     * TEST :branch : RegexTest_1499
     */
    @Test
    @Tag("positive")
    public void RegexTest_1499() {
        assertCompiles("RegexTest_1499.xsd");
    }

    /**
     * TEST :branch : RegexTest_15
     */
    @Test
    @Tag("positive")
    public void RegexTest_15() {
        assertCompiles("RegexTest_15.xsd");
    }

    /**
     * TEST :branch : RegexTest_150
     */
    @Test
    @Tag("positive")
    public void RegexTest_150() {
        assertCompiles("RegexTest_150.xsd");
    }

    /**
     * TEST :branch : RegexTest_1500
     */
    @Test
    @Tag("positive")
    public void RegexTest_1500() {
        assertCompiles("RegexTest_1500.xsd");
    }

    /**
     * TEST :branch : RegexTest_1501
     */
    @Test
    @Tag("positive")
    public void RegexTest_1501() {
        assertCompiles("RegexTest_1501.xsd");
    }

    /**
     * TEST :branch : RegexTest_1502
     */
    @Test
    @Tag("positive")
    public void RegexTest_1502() {
        assertCompiles("RegexTest_1502.xsd");
    }

    /**
     * TEST :branch : RegexTest_1503
     */
    @Test
    @Tag("positive")
    public void RegexTest_1503() {
        assertCompiles("RegexTest_1503.xsd");
    }

    /**
     * TEST :branch : RegexTest_1504
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1504() throws Exception {
        checkSignature("RegexTest_1504.xsd");
    }

    /**
     * TEST :branch : RegexTest_1505
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1505() throws Exception {
        checkSignature("RegexTest_1505.xsd");
    }

    /**
     * TEST :branch : RegexTest_1506
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1506() throws Exception {
        checkSignature("RegexTest_1506.xsd");
    }

    /**
     * TEST :branch : RegexTest_1507
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1507() throws Exception {
        checkSignature("RegexTest_1507.xsd");
    }

    /**
     * TEST :branch : RegexTest_1508
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1508() throws Exception {
        checkSignature("RegexTest_1508.xsd");
    }

    /**
     * TEST :branch : RegexTest_1509
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1509() throws Exception {
        checkSignature("RegexTest_1509.xsd");
    }

    /**
     * TEST :branch : RegexTest_151
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_151() throws Exception {
        checkSignature("RegexTest_151.xsd");
    }

    /**
     * TEST :branch : RegexTest_1510
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1510() throws Exception {
        checkSignature("RegexTest_1510.xsd");
    }

    /**
     * TEST :branch : RegexTest_1511
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1511() throws Exception {
        checkSignature("RegexTest_1511.xsd");
    }

    /**
     * TEST :branch : RegexTest_1512
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1512() throws Exception {
        checkSignature("RegexTest_1512.xsd");
    }

    /**
     * TEST :branch : RegexTest_1513
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1513() throws Exception {
        checkSignature("RegexTest_1513.xsd");
    }

    /**
     * TEST :branch : RegexTest_1514
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1514() throws Exception {
        checkSignature("RegexTest_1514.xsd");
    }

    /**
     * TEST :branch : RegexTest_1515
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1515() throws Exception {
        checkSignature("RegexTest_1515.xsd");
    }

    /**
     * TEST :branch : RegexTest_1516
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1516() throws Exception {
        checkSignature("RegexTest_1516.xsd");
    }

    /**
     * TEST :branch : RegexTest_1517
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1517() throws Exception {
        checkSignature("RegexTest_1517.xsd");
    }

    /**
     * TEST :branch : RegexTest_1518
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1518() throws Exception {
        checkSignature("RegexTest_1518.xsd");
    }

    /**
     * TEST :branch : RegexTest_1519
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1519() throws Exception {
        checkSignature("RegexTest_1519.xsd");
    }

    /**
     * TEST :branch : RegexTest_152
     */
    @Test
    @Tag("positive")
    public void RegexTest_152() {
        assertCompiles("RegexTest_152.xsd");
    }

    /**
     * TEST :branch : RegexTest_1520
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1520() throws Exception {
        checkSignature("RegexTest_1520.xsd");
    }

    /**
     * TEST :branch : RegexTest_1521
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1521() throws Exception {
        checkSignature("RegexTest_1521.xsd");
    }

    /**
     * TEST :branch : RegexTest_1522
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1522() throws Exception {
        checkSignature("RegexTest_1522.xsd");
    }

    /**
     * TEST :branch : RegexTest_1523
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1523() throws Exception {
        checkSignature("RegexTest_1523.xsd");
    }

    /**
     * TEST :branch : RegexTest_1524
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1524() throws Exception {
        checkSignature("RegexTest_1524.xsd");
    }

    /**
     * TEST :branch : RegexTest_1525
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1525() throws Exception {
        checkSignature("RegexTest_1525.xsd");
    }

    /**
     * TEST :branch : RegexTest_1526
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1526() throws Exception {
        checkSignature("RegexTest_1526.xsd");
    }

    /**
     * TEST :branch : RegexTest_1527
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1527() throws Exception {
        checkSignature("RegexTest_1527.xsd");
    }

    /**
     * TEST :branch : RegexTest_1528
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1528() throws Exception {
        checkSignature("RegexTest_1528.xsd");
    }

    /**
     * TEST :branch : RegexTest_1529
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1529() throws Exception {
        checkSignature("RegexTest_1529.xsd");
    }

    /**
     * TEST :branch : RegexTest_1530
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1530() throws Exception {
        checkSignature("RegexTest_1530.xsd");
    }

    /**
     * TEST :branch : RegexTest_1531
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1531() throws Exception {
        checkSignature("RegexTest_1531.xsd");
    }

    /**
     * TEST :branch : RegexTest_1532
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1532() throws Exception {
        checkSignature("RegexTest_1532.xsd");
    }

    /**
     * TEST :branch : RegexTest_1533
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1533() throws Exception {
        checkSignature("RegexTest_1533.xsd");
    }

    /**
     * TEST :branch : RegexTest_1534
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1534() throws Exception {
        checkSignature("RegexTest_1534.xsd");
    }

    /**
     * TEST :branch : RegexTest_1535
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1535() throws Exception {
        checkSignature("RegexTest_1535.xsd");
    }

    /**
     * TEST :branch : RegexTest_1536
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1536() throws Exception {
        checkSignature("RegexTest_1536.xsd");
    }

    /**
     * TEST :branch : RegexTest_1537
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1537() throws Exception {
        checkSignature("RegexTest_1537.xsd");
    }

    /**
     * TEST :branch : RegexTest_1538
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1538() throws Exception {
        checkSignature("RegexTest_1538.xsd");
    }

    /**
     * TEST :branch : RegexTest_1539
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1539() throws Exception {
        checkSignature("RegexTest_1539.xsd");
    }

    /**
     * TEST :branch : RegexTest_154
     */
    @Test
    @Tag("positive")
    public void RegexTest_154() {
        assertCompiles("RegexTest_154.xsd");
    }

    /**
     * TEST :branch : RegexTest_1540
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1540() throws Exception {
        checkSignature("RegexTest_1540.xsd");
    }

    /**
     * TEST :branch : RegexTest_1541
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_1541() throws Exception {
        checkSignature("RegexTest_1541.xsd");
    }

    /**
     * TEST :branch : RegexTest_1543
     */
    @Test
    @Tag("positive")
    public void RegexTest_1543() {
        assertCompiles("RegexTest_1543.xsd");
    }

    /**
     * TEST :branch : RegexTest_1544
     */
    @Test
    @Tag("positive")
    public void RegexTest_1544() {
        assertCompiles("RegexTest_1544.xsd");
    }

    /**
     * TEST :branch : RegexTest_155
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_155() throws Exception {
        checkSignature("RegexTest_155.xsd");
    }

    /**
     * TEST :branch : RegexTest_156
     */
    @Test
    @Tag("positive")
    public void RegexTest_156() {
        assertCompiles("RegexTest_156.xsd");
    }

    /**
     * TEST :branch : RegexTest_157
     */
    @Test
    @Tag("positive")
    public void RegexTest_157() {
        assertCompiles("RegexTest_157.xsd");
    }

    /**
     * TEST :branch : RegexTest_158
     */
    @Test
    @Tag("positive")
    public void RegexTest_158() {
        assertCompiles("RegexTest_158.xsd");
    }

    /**
     * TEST :branch : RegexTest_16
     */
    @Test
    @Tag("positive")
    public void RegexTest_16() {
        assertCompiles("RegexTest_16.xsd");
    }

    /**
     * TEST :branch : RegexTest_163
     */
    @Test
    @Tag("positive")
    public void RegexTest_163() {
        assertCompiles("RegexTest_163.xsd");
    }

    /**
     * TEST :branch : RegexTest_164
     */
    @Test
    @Tag("positive")
    public void RegexTest_164() {
        assertCompiles("RegexTest_164.xsd");
    }

    /**
     * TEST :branch : RegexTest_165
     */
    @Test
    @Tag("positive")
    public void RegexTest_165() {
        assertCompiles("RegexTest_165.xsd");
    }

    /**
     * TEST :branch : RegexTest_166
     */
    @Test
    @Tag("positive")
    public void RegexTest_166() {
        assertCompiles("RegexTest_166.xsd");
    }

    /**
     * TEST :branch : RegexTest_167
     */
    @Test
    @Tag("positive")
    public void RegexTest_167() {
        assertCompiles("RegexTest_167.xsd");
    }

    /**
     * TEST :branch : RegexTest_168
     */
    @Test
    @Tag("positive")
    public void RegexTest_168() {
        assertCompiles("RegexTest_168.xsd");
    }

    /**
     * TEST :branch : RegexTest_169
     */
    @Test
    @Tag("positive")
    public void RegexTest_169() {
        assertCompiles("RegexTest_169.xsd");
    }

    /**
     * TEST :branch : RegexTest_17
     */
    @Test
    @Tag("positive")
    public void RegexTest_17() {
        assertCompiles("RegexTest_17.xsd");
    }

    /**
     * TEST :branch : RegexTest_170
     */
    @Test
    @Tag("positive")
    public void RegexTest_170() {
        assertCompiles("RegexTest_170.xsd");
    }

    /**
     * TEST :branch : RegexTest_171
     */
    @Test
    @Tag("positive")
    public void RegexTest_171() {
        assertCompiles("RegexTest_171.xsd");
    }

    /**
     * TEST :branch : RegexTest_172
     */
    @Test
    @Tag("positive")
    public void RegexTest_172() {
        assertCompiles("RegexTest_172.xsd");
    }

    /**
     * TEST :branch : RegexTest_173
     */
    @Test
    @Tag("positive")
    public void RegexTest_173() {
        assertCompiles("RegexTest_173.xsd");
    }

    /**
     * TEST :branch : RegexTest_174
     */
    @Test
    @Tag("positive")
    public void RegexTest_174() {
        assertCompiles("RegexTest_174.xsd");
    }

    /**
     * TEST :branch : RegexTest_175
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_175() throws Exception {
        checkSignature("RegexTest_175.xsd");
    }

    /**
     * TEST :branch : RegexTest_176
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_176() throws Exception {
        checkSignature("RegexTest_176.xsd");
    }

    /**
     * TEST :branch : RegexTest_177
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_177() throws Exception {
        checkSignature("RegexTest_177.xsd");
    }

    /**
     * TEST :branch : RegexTest_178
     */
    @Test
    @Tag("positive")
    public void RegexTest_178() {
        assertCompiles("RegexTest_178.xsd");
    }

    /**
     * TEST :branch : RegexTest_180
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_180() throws Exception {
        checkSignature("RegexTest_180.xsd");
    }

    /**
     * TEST :branch : RegexTest_181
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_181() throws Exception {
        checkSignature("RegexTest_181.xsd");
    }

    /**
     * TEST :branch : RegexTest_182
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_182() throws Exception {
        checkSignature("RegexTest_182.xsd");
    }

    /**
     * TEST :branch : RegexTest_194
     */
    @Test
    @Tag("positive")
    public void RegexTest_194() {
        assertCompiles("RegexTest_194.xsd");
    }

    /**
     * Legacy test case: RegexTest_194.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_194_document() throws Exception {
        validDocument("RegexTest_194.xsd", "RegexTest_194.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_194_validationCheck() throws Exception {
        validationCheck("RegexTest_194.xsd", "RegexTest_194.xml");
    }

    /**
     * TEST :branch : RegexTest_195
     */
    @Test
    @Tag("positive")
    public void RegexTest_195() {
        assertCompiles("RegexTest_195.xsd");
    }

    /**
     * Legacy test case: RegexTest_195.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_195_document() throws Exception {
        validDocument("RegexTest_195.xsd", "RegexTest_195.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_195_validationCheck() throws Exception {
        validationCheck("RegexTest_195.xsd", "RegexTest_195.xml");
    }

    /**
     * TEST :branch : RegexTest_196
     */
    @Test
    @Tag("positive")
    public void RegexTest_196() {
        assertCompiles("RegexTest_196.xsd");
    }

    /**
     * Legacy test case: RegexTest_196.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_196_document() throws Exception {
        validDocument("RegexTest_196.xsd", "RegexTest_196.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_196_validationCheck() throws Exception {
        validationCheck("RegexTest_196.xsd", "RegexTest_196.xml");
    }

    /**
     * TEST :branch : RegexTest_197
     */
    @Test
    @Tag("positive")
    public void RegexTest_197() {
        assertCompiles("RegexTest_197.xsd");
    }

    /**
     * TEST :branch : RegexTest_198
     */
    @Test
    @Tag("positive")
    public void RegexTest_198() {
        assertCompiles("RegexTest_198.xsd");
    }

    /**
     * TEST :branch : RegexTest_199
     */
    @Test
    @Tag("positive")
    public void RegexTest_199() {
        assertCompiles("RegexTest_199.xsd");
    }

    /**
     * TEST :branch : RegexTest_2
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_2() throws Exception {
        checkSignature("RegexTest_2.xsd");
    }

    /**
     * Legacy test case: RegexTest_2.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_2_document() throws Exception {
        validDocument("RegexTest_2.xsd", "RegexTest_2.xml", "regextest_2-RegexTest_2.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_2_validationCheck() throws Exception {
        validationCheck("RegexTest_2.xsd", "RegexTest_2.xml");
    }

    /**
     * TEST :branch : RegexTest_20
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void RegexTest_20() throws Exception {
        checkSignature("RegexTest_20.xsd");
    }

    /**
     * Legacy test case: RegexTest_20.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_20_document() throws Exception {
        validDocument("RegexTest_20.xsd", "RegexTest_20.xml", "regextest_20-RegexTest_20.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_20_validationCheck() throws Exception {
        validationCheck("RegexTest_20.xsd", "RegexTest_20.xml");
    }

    /**
     * TEST :branch : RegexTest_200
     */
    @Test
    @Tag("positive")
    public void RegexTest_200() {
        assertCompiles("RegexTest_200.xsd");
    }

    /**
     * Legacy test case: RegexTest_200.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_200_document() throws Exception {
        validDocument("RegexTest_200.xsd", "RegexTest_200.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_200_validationCheck() throws Exception {
        validationCheck("RegexTest_200.xsd", "RegexTest_200.xml");
    }

    /**
     * TEST :branch : RegexTest_201
     */
    @Test
    @Tag("positive")
    public void RegexTest_201() {
        assertCompiles("RegexTest_201.xsd");
    }

    /**
     * Legacy test case: RegexTest_201.v
     */
    @Test
    @Tag("positive")
    public void RegexTest_201_document() throws Exception {
        validDocument("RegexTest_201.xsd", "RegexTest_201.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void RegexTest_201_validationCheck() throws Exception {
        validationCheck("RegexTest_201.xsd", "RegexTest_201.xml");
    }
}
